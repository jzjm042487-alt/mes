{
  "Header" : {
    "Code" : "DGMOMGLSYMPDRW",
    "Type" : "Form",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYPD.DGMOMGLHQYPD.Front",
    "CertId" : null,
    "Name" : "盘点任务",
    "FileName" : "DGMOMGLSYMPDRW.frm",
    "BizobjectID" : "ae9f1123-c4cc-495a-a600-379f0f159a2c",
    "Language" : null,
    "Extendable" : false,
    "ID" : "6f3ca016-15c0-45ef-9d5b-691bdc9064e8",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "b3c6c9d6-fa42-4110-9644-bebbb0fa7910",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYPD.DGMOMGLHQYPD.Front",
      "Code" : "DGMOMGLSYMPDRW.frm",
      "Name" : "DGMOMGLSYMPDRW.frm",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "ae9f1123-c4cc-495a-a600-379f0f159a2c"
    }
  } ],
  "Content" : {
    "code" : null,
    "name" : null,
    "Id" : "6f3ca016-15c0-45ef-9d5b-691bdc9064e8",
    "Contents" : {
      "module" : {
        "id" : "DGMOMGLSYMPDRW",
        "code" : "DGMOMGLSYMPDRW",
        "name" : "盘点任务",
        "caption" : "盘点任务",
        "type" : "Module",
        "creator" : "sym",
        "creationDate" : "2023-10-04T08:10:04.355Z",
        "updateVersion" : "191104",
        "showTitle" : true,
        "bootstrap" : "list-template",
        "templateId" : "list-template",
        "schemas" : [ {
          "eapiId" : "aa2d169e-e968-4d03-a0b8-b02bb90292df",
          "eapiCode" : "DGMOMGLSYMPDRW_frm",
          "eapiName" : "盘点任务_frm",
          "eapiNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYPD.DGMOMGLHQYPD.Front",
          "voPath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYPD/bo-dgmomglhqypd-front/metadata/components",
          "voNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYPD.DGMOMGLHQYPD.Front",
          "name" : "盘点任务_frm",
          "id" : "6fc3f396-2a64-4e56-a7bb-d234eca2e6fb",
          "sourceType" : "vo",
          "entities" : [ {
            "name" : "盘点任务",
            "id" : "c62dd6f2-a8ca-439e-8641-3aa4aa7f65b1",
            "type" : {
              "$type" : "EntityType",
              "fields" : [ {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "require" : true,
                "name" : "主键",
                "id" : "508ea9a6-05c5-4c63-a689-228088510afd",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "ID",
                "bindingPath" : "id",
                "bindingField" : "id",
                "code" : "ID",
                "label" : "id",
                "originalId" : "508ea9a6-05c5-4c63-a689-228088510afd"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "readonly" : false,
                "require" : false,
                "name" : "版本",
                "id" : "9bdfd234-bc39-4c6e-9869-783246c9e04c",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                },
                "path" : "Version",
                "bindingPath" : "version",
                "bindingField" : "version",
                "code" : "Version",
                "label" : "version",
                "originalId" : "9bdfd234-bc39-4c6e-9869-783246c9e04c"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "require" : false,
                "name" : "任务编号",
                "id" : "4cc0690f-4220-4e25-8afd-c8cf0caa75e4",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomTaskCode",
                "bindingPath" : "momTaskCode",
                "bindingField" : "momTaskCode",
                "code" : "MomTaskCode",
                "label" : "momTaskCode",
                "originalId" : "4cc0690f-4220-4e25-8afd-c8cf0caa75e4"
              }, {
                "$type" : "ComplexField",
                "name" : "盘点仓库",
                "id" : "42ce9a91-8581-4632-a215-4759edd81233",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "盘点仓库",
                    "id" : "fd34ae99-6fa2-4891-8111-4e4511852644",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWareHouseId.MomWareHouseId",
                    "bindingPath" : "momWareHouseId.momWareHouseId",
                    "bindingField" : "momWareHouseId",
                    "code" : "MomWareHouseId",
                    "label" : "momWareHouseId",
                    "originalId" : "fd34ae99-6fa2-4891-8111-4e4511852644"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "主键",
                    "id" : "909666b5-be5d-4d1f-af50-26341d86708b",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWareHouseId.MomWareHouseId_ID",
                    "bindingPath" : "momWareHouseId.momWareHouseId_ID",
                    "bindingField" : "momWareHouseId_MomWareHouseId_ID",
                    "code" : "ID",
                    "label" : "momWareHouseId_ID",
                    "originalId" : "909666b5-be5d-4d1f-af50-26341d86708b"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "仓库名称",
                    "id" : "2f21225e-9853-42c6-8559-70fb98dea5d1",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 100,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWareHouseId.MomWareHouseId_MomWarehouseName",
                    "bindingPath" : "momWareHouseId.momWareHouseId_MomWarehouseName",
                    "bindingField" : "momWareHouseId_MomWareHouseId_MomWarehouseName",
                    "code" : "MomWarehouseName",
                    "label" : "momWareHouseId_MomWarehouseName",
                    "originalId" : "2f21225e-9853-42c6-8559-70fb98dea5d1"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "仓库编码",
                    "id" : "3123c4df-9a99-4aad-aa05-080433ad816c",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 30,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWareHouseId.MomWareHouseId_MomWarehouseCode",
                    "bindingPath" : "momWareHouseId.momWareHouseId_MomWarehouseCode",
                    "bindingField" : "momWareHouseId_MomWareHouseId_MomWarehouseCode",
                    "code" : "MomWarehouseCode",
                    "label" : "momWareHouseId_MomWarehouseCode",
                    "originalId" : "3123c4df-9a99-4aad-aa05-080433ad816c"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "仓库负责人",
                    "id" : "2b3dc4fc-c566-43e6-b220-7e8105b0b0ad",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 100,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWareHouseId.MomWareHouseId_MomWarehouseHead",
                    "bindingPath" : "momWareHouseId.momWareHouseId_MomWarehouseHead",
                    "bindingField" : "momWareHouseId_MomWareHouseId_MomWarehouseHead",
                    "code" : "MomWarehouseHead",
                    "label" : "momWareHouseId_MomWarehouseHead",
                    "originalId" : "2b3dc4fc-c566-43e6-b220-7e8105b0b0ad"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "所属工厂",
                    "id" : "a3419f63-f8a2-49c4-bd93-72ad1a29b3c8",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 100,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWareHouseId.MomWareHouseId_MomAffiliatedFactory",
                    "bindingPath" : "momWareHouseId.momWareHouseId_MomAffiliatedFactory",
                    "bindingField" : "momWareHouseId_MomWareHouseId_MomAffiliatedFactory",
                    "code" : "MomAffiliatedFactory",
                    "label" : "momWareHouseId_MomAffiliatedFactory",
                    "originalId" : "a3419f63-f8a2-49c4-bd93-72ad1a29b3c8"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "ID",
                    "id" : "0edf9c20-63cc-4d36-96b8-712e3072e04d",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWareHouseId.MomWareHouseId_MomWarehouseHead_ID",
                    "bindingPath" : "momWareHouseId.momWareHouseId_MomWarehouseHead_ID",
                    "bindingField" : "momWareHouseId_MomWareHouseId_MomWarehouseHead_ID",
                    "code" : "ID(MomWarehouseHead)",
                    "label" : "momWareHouseId_MomWarehouseHead_ID",
                    "originalId" : "0edf9c20-63cc-4d36-96b8-712e3072e04d"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "名称",
                    "id" : "652c738c-1d51-42ae-82a6-cd5894c2ee95",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWareHouseId.MomWareHouseId_MomWarehouseHead_Name",
                    "bindingPath" : "momWareHouseId.momWareHouseId_MomWarehouseHead_Name",
                    "bindingField" : "momWareHouseId_MomWareHouseId_MomWarehouseHead_Name",
                    "code" : "Name(MomWarehouseHead)",
                    "label" : "momWareHouseId_MomWarehouseHead_Name",
                    "originalId" : "652c738c-1d51-42ae-82a6-cd5894c2ee95"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "数据所属车间",
                    "id" : "de7b8d96-e731-4f07-903a-1a2a443d669b",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWareHouseId.MomWareHouseId_Workshopld",
                    "bindingPath" : "momWareHouseId.momWareHouseId_Workshopld",
                    "bindingField" : "momWareHouseId_MomWareHouseId_Workshopld",
                    "code" : "Workshopld",
                    "label" : "momWareHouseId_Workshopld",
                    "originalId" : "de7b8d96-e731-4f07-903a-1a2a443d669b"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "主键",
                    "id" : "548be6bd-6cf0-4c1a-b6fa-5047af483715",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWareHouseId.MomWareHouseId_MomAffiliatedFactory_ID",
                    "bindingPath" : "momWareHouseId.momWareHouseId_MomAffiliatedFactory_ID",
                    "bindingField" : "momWareHouseId_MomWareHouseId_MomAffiliatedFactory_ID",
                    "code" : "ID(MomAffiliatedFactory)",
                    "label" : "momWareHouseId_MomAffiliatedFactory_ID",
                    "originalId" : "548be6bd-6cf0-4c1a-b6fa-5047af483715"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "工厂名称",
                    "id" : "ec053d8a-2ab7-44ca-85f6-2393a1af74c0",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWareHouseId.MomWareHouseId_MomAffiliatedFactory_MomFactoryName",
                    "bindingPath" : "momWareHouseId.momWareHouseId_MomAffiliatedFactory_MomFactoryName",
                    "bindingField" : "momWareHouseId_MomWareHouseId_MomAffiliatedFactory_MomFactoryName",
                    "code" : "MomFactoryName(MomAffiliatedFactory)",
                    "label" : "momWareHouseId_MomAffiliatedFactory_MomFactoryName",
                    "originalId" : "ec053d8a-2ab7-44ca-85f6-2393a1af74c0"
                  } ],
                  "entities" : [ ],
                  "primary" : "momWareHouseId",
                  "name" : "DGMOMGLLJJCKGLCKXXFd34",
                  "displayName" : "仓库信息"
                },
                "path" : "MomWareHouseId",
                "bindingPath" : "momWareHouseId",
                "bindingField" : "momWareHouseId",
                "code" : "MomWareHouseId",
                "label" : "momWareHouseId",
                "originalId" : "42ce9a91-8581-4632-a215-4759edd81233"
              }, {
                "$type" : "ComplexField",
                "name" : "库存明细id",
                "id" : "141d2827-8e09-4845-a35c-eaccbf89dc99",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "库存明细id",
                    "id" : "119acb36-80be-4e57-a13c-45521a3cec4f",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId",
                    "bindingField" : "momInventoryDetailsId",
                    "code" : "MomInventoryDetailsId",
                    "label" : "momInventoryDetailsId",
                    "originalId" : "119acb36-80be-4e57-a13c-45521a3cec4f"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "主键",
                    "id" : "f5036bda-4213-4a18-8fc3-0b2c919bc43a",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_ID",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_ID",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_ID",
                    "code" : "ID",
                    "label" : "momInventoryDetailsId_ID",
                    "originalId" : "f5036bda-4213-4a18-8fc3-0b2c919bc43a"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "可用库存",
                    "id" : "ed96c445-4a55-4378-ac43-d17bbd91fbad",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 18,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 2
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomAvailableStock",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomAvailableStock",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomAvailableStock",
                    "code" : "MomAvailableStock",
                    "label" : "momInventoryDetailsId_MomAvailableStock",
                    "originalId" : "ed96c445-4a55-4378-ac43-d17bbd91fbad"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "待出库数量",
                    "id" : "55f0c9ae-bcd5-4dc5-b0fb-ed436fa5ed7e",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 18,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 2
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomOutBoundQuantity",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomOutBoundQuantity",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomOutBoundQuantity",
                    "code" : "MomOutBoundQuantity",
                    "label" : "momInventoryDetailsId_MomOutBoundQuantity",
                    "originalId" : "55f0c9ae-bcd5-4dc5-b0fb-ed436fa5ed7e"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "实物库存",
                    "id" : "8c1b28ce-f4a6-469d-bb0c-7d9d853fe1de",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 18,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 2
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomPhysicallnventory",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomPhysicallnventory",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomPhysicallnventory",
                    "code" : "MomPhysicallnventory",
                    "label" : "momInventoryDetailsId_MomPhysicallnventory",
                    "originalId" : "8c1b28ce-f4a6-469d-bb0c-7d9d853fe1de"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "可领用库存",
                    "id" : "7a2fd8fa-bd99-4c80-a3a0-58f95665a741",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 18,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 2
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomCollectibleQuantity",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomCollectibleQuantity",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomCollectibleQuantity",
                    "code" : "MomCollectibleQuantity",
                    "label" : "momInventoryDetailsId_MomCollectibleQuantity",
                    "originalId" : "7a2fd8fa-bd99-4c80-a3a0-58f95665a741"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "出入库明细id",
                    "id" : "f53d8d28-d89e-4954-9652-480c21c69836",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomlnOrOutBoundId",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomlnOrOutBoundId",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomlnOrOutBoundId",
                    "code" : "MomlnOrOutBoundId",
                    "label" : "momInventoryDetailsId_MomlnOrOutBoundId",
                    "originalId" : "f53d8d28-d89e-4954-9652-480c21c69836"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "仓库id",
                    "id" : "02d5d9aa-95aa-4cb3-b338-b60544881482",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomWarehouseId",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomWarehouseId",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomWarehouseId",
                    "code" : "MomWarehouseId",
                    "label" : "momInventoryDetailsId_MomWarehouseId",
                    "originalId" : "02d5d9aa-95aa-4cb3-b338-b60544881482"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "库区id",
                    "id" : "db85309a-a8c0-41a4-9c74-f49118e15be9",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomReservoirAreaId",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomReservoirAreaId",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomReservoirAreaId",
                    "code" : "MomReservoirAreaId",
                    "label" : "momInventoryDetailsId_MomReservoirAreaId",
                    "originalId" : "db85309a-a8c0-41a4-9c74-f49118e15be9"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "物料信息id",
                    "id" : "cd259552-ad8a-4b96-afe2-4c16499798b3",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId",
                    "code" : "MomMaterialId",
                    "label" : "momInventoryDetailsId_MomMaterialId",
                    "originalId" : "cd259552-ad8a-4b96-afe2-4c16499798b3"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "货位id",
                    "id" : "49c2df88-ecb3-4c21-8d9c-0bf9a1e781f5",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomGoodsAllocationId",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomGoodsAllocationId",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomGoodsAllocationId",
                    "code" : "MomGoodsAllocationId",
                    "label" : "momInventoryDetailsId_MomGoodsAllocationId",
                    "originalId" : "49c2df88-ecb3-4c21-8d9c-0bf9a1e781f5"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "开始烘焙时间",
                    "id" : "63e4d47f-b27a-47df-a3fa-e1ce44df2727",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomStartBakingTime",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomStartBakingTime",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomStartBakingTime",
                    "code" : "MomStartBakingTime",
                    "label" : "momInventoryDetailsId_MomStartBakingTime",
                    "originalId" : "63e4d47f-b27a-47df-a3fa-e1ce44df2727"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "完成烘焙时间",
                    "id" : "fd7c3b5f-a73a-4d0d-8d03-699ee28f1ae5",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomEndBakingTime",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomEndBakingTime",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomEndBakingTime",
                    "code" : "MomEndBakingTime",
                    "label" : "momInventoryDetailsId_MomEndBakingTime",
                    "originalId" : "fd7c3b5f-a73a-4d0d-8d03-699ee28f1ae5"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "物料编码",
                    "id" : "494b1f58-ef97-4224-9377-18cd659b3ff1",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 99,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomMaterialCode",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomMaterialCode",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialCode",
                    "code" : "MomMaterialCode(MomMaterialId)",
                    "label" : "momInventoryDetailsId_MomMaterialId_MomMaterialCode",
                    "originalId" : "494b1f58-ef97-4224-9377-18cd659b3ff1"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "物料名称",
                    "id" : "9f2bad51-c171-4167-a29a-01aa4b96d00a",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 99,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomMaterialName",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomMaterialName",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName",
                    "code" : "MomMaterialName(MomMaterialId)",
                    "label" : "momInventoryDetailsId_MomMaterialId_MomMaterialName",
                    "originalId" : "9f2bad51-c171-4167-a29a-01aa4b96d00a"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "规格",
                    "id" : "518f0c99-86ed-4e3a-a1a3-ffe2a30d2177",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 99,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomSpecifications",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomSpecifications",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomSpecifications",
                    "code" : "MomSpecifications(MomMaterialId)",
                    "label" : "momInventoryDetailsId_MomMaterialId_MomSpecifications",
                    "originalId" : "518f0c99-86ed-4e3a-a1a3-ffe2a30d2177"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "牌号",
                    "id" : "b99418a6-435d-4d9b-aeee-a2293472220a",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 99,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomMark",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomMark",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMark",
                    "code" : "MomMark(MomMaterialId)",
                    "label" : "momInventoryDetailsId_MomMaterialId_MomMark",
                    "originalId" : "b99418a6-435d-4d9b-aeee-a2293472220a"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "单位",
                    "id" : "9fe5b6e3-c83d-4575-b848-537f0afd79cd",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomUnit",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomUnit",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomUnit",
                    "code" : "MomUnit(MomMaterialId)",
                    "label" : "momInventoryDetailsId_MomMaterialId_MomUnit",
                    "originalId" : "9fe5b6e3-c83d-4575-b848-537f0afd79cd"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "有效期",
                    "id" : "887abb7c-ed66-402e-a4f0-c07a6bb9d7de",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomPeriodValidity",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomPeriodValidity",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomPeriodValidity",
                    "code" : "MomPeriodValidity(MomMaterialId)",
                    "label" : "momInventoryDetailsId_MomMaterialId_MomPeriodValidity",
                    "originalId" : "887abb7c-ed66-402e-a4f0-c07a6bb9d7de"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "仓库名称",
                    "id" : "3a730dd3-e086-4ad0-a88b-b7a10a0e939b",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 100,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomWarehouse_MomWarehouseName",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomWarehouse_MomWarehouseName",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomWarehouse_MomWarehouseName",
                    "code" : "MomWarehouseName(MomWarehouseId)",
                    "label" : "momInventoryDetailsId_MomWarehouse_MomWarehouseName",
                    "originalId" : "3a730dd3-e086-4ad0-a88b-b7a10a0e939b"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "仓库编码",
                    "id" : "3517519a-8297-4530-91e4-00ad93c5d528",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 30,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomWarehouse_MomWarehouseCode",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomWarehouse_MomWarehouseCode",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomWarehouse_MomWarehouseCode",
                    "code" : "MomWarehouseCode(MomWarehouseId)",
                    "label" : "momInventoryDetailsId_MomWarehouse_MomWarehouseCode",
                    "originalId" : "3517519a-8297-4530-91e4-00ad93c5d528"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "数量",
                    "id" : "52c3ce8f-d26a-4fd4-9e52-b7cfe704c513",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 0,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 0
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomQuantity",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomQuantity",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomQuantity",
                    "code" : "MomQuantity(MomMaterialId)",
                    "label" : "momInventoryDetailsId_MomMaterialId_MomQuantity",
                    "originalId" : "52c3ce8f-d26a-4fd4-9e52-b7cfe704c513"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "超期时间",
                    "id" : "89046842-cecf-49d5-8df6-038a94a80aed",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomOverdueTime",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomOverdueTime",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomOverdueTime",
                    "code" : "MomOverdueTime(MomMaterialId)",
                    "label" : "momInventoryDetailsId_MomMaterialId_MomOverdueTime",
                    "originalId" : "89046842-cecf-49d5-8df6-038a94a80aed"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "工号",
                    "id" : "0dda4231-c208-44e9-a096-bd5781c64dc9",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomJobNumber",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomJobNumber",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomJobNumber",
                    "code" : "MomJobNumber(MomMaterialId)",
                    "label" : "momInventoryDetailsId_MomMaterialId_MomJobNumber",
                    "originalId" : "0dda4231-c208-44e9-a096-bd5781c64dc9"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "检验编码",
                    "id" : "c274c616-68ad-432d-96dc-dbeeb4c78470",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomInspectionCode",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomInspectionCode",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomInspectionCode",
                    "code" : "MomInspectionCode(MomMaterialId)",
                    "label" : "momInventoryDetailsId_MomMaterialId_MomInspectionCode",
                    "originalId" : "c274c616-68ad-432d-96dc-dbeeb4c78470"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "发放时间",
                    "id" : "684957fc-d5ff-4941-927e-e8d90fedbb31",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomDistributionTime",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomDistributionTime",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomDistributionTime",
                    "code" : "MomDistributionTime(MomMaterialId)",
                    "label" : "momInventoryDetailsId_MomMaterialId_MomDistributionTime",
                    "originalId" : "684957fc-d5ff-4941-927e-e8d90fedbb31"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "库存上限",
                    "id" : "1834007c-4d38-407d-9ada-9292911d69a8",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 0,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 0
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomInventoryUpperLimit",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomInventoryUpperLimit",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomInventoryUpperLimit",
                    "code" : "MomInventoryUpperLimit(MomMaterialId)",
                    "label" : "momInventoryDetailsId_MomMaterialId_MomInventoryUpperLimit",
                    "originalId" : "1834007c-4d38-407d-9ada-9292911d69a8"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "库存下限",
                    "id" : "172fe4d4-30df-49df-b00f-7fbcae3bc2b5",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 0,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 0
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomInventoryLowerLimit",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomInventoryLowerLimit",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomInventoryLowerLimit",
                    "code" : "MomInventoryLowerLimit(MomMaterialId)",
                    "label" : "momInventoryDetailsId_MomMaterialId_MomInventoryLowerLimit",
                    "originalId" : "172fe4d4-30df-49df-b00f-7fbcae3bc2b5"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "货位",
                    "id" : "1c862c24-b4b8-4dcf-b066-64c89ca2a944",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 99,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation",
                    "code" : "MomGoodsAllocation(MomGoodsAllocationId)",
                    "label" : "momInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation",
                    "originalId" : "1c862c24-b4b8-4dcf-b066-64c89ca2a944"
                  } ],
                  "entities" : [ ],
                  "primary" : "momInventoryDetailsId",
                  "name" : "DGMOMGLLJJCKGLKCMX119a",
                  "displayName" : "库存明细"
                },
                "path" : "MomInventoryDetailsId",
                "bindingPath" : "momInventoryDetailsId",
                "bindingField" : "momInventoryDetailsId",
                "code" : "MomInventoryDetailsId",
                "label" : "momInventoryDetailsId",
                "originalId" : "141d2827-8e09-4845-a35c-eaccbf89dc99"
              }, {
                "$type" : "SimpleField",
                "name" : "指定人员id",
                "id" : "dd411127-4898-400c-aa8f-8f85f5b73374",
                "type" : {
                  "$type" : "StringType",
                  "length" : 4000,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomDesignatedPeopleId",
                "bindingPath" : "momDesignatedPeopleId",
                "bindingField" : "momDesignatedPeopleId",
                "code" : "MomDesignatedPeopleId",
                "label" : "momDesignatedPeopleId",
                "originalId" : "dd411127-4898-400c-aa8f-8f85f5b73374",
                "defaultValue" : "",
                "multiLanguage" : false,
                "readonly" : false,
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                }
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "EnumField"
                },
                "readonly" : false,
                "require" : false,
                "name" : "盘点状态",
                "id" : "5ebf5621-b2d5-4dc2-829c-e409db392ba7",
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
                    "name" : "未盘点",
                    "value" : "0"
                  }, {
                    "name" : "盘点中",
                    "value" : "1"
                  }, {
                    "name" : "已完成",
                    "value" : "2"
                  }, {
                    "name" : "提交待审核",
                    "value" : "3"
                  } ]
                },
                "path" : "MomInventoryState",
                "bindingPath" : "momInventoryState",
                "bindingField" : "momInventoryState",
                "code" : "MomInventoryState",
                "label" : "momInventoryState",
                "originalId" : "5ebf5621-b2d5-4dc2-829c-e409db392ba7"
              }, {
                "$type" : "ComplexField",
                "name" : "数据新增和更新的人和时间",
                "id" : "0f53ae17-da75-44d6-ba85-747575c12121",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "AdministrativeInfo0f53",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "创建人",
                    "id" : "0f53ae17-cbd0-415b-b9b5-2dd85c02e3d8",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 256,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCreateEdit.CreatedBy",
                    "bindingPath" : "momCreateEdit.createdBy",
                    "bindingField" : "momCreateEdit_CreatedBy",
                    "code" : "CreatedBy",
                    "label" : "createdBy",
                    "originalId" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "创建时间",
                    "id" : "0f53ae17-1961-459e-8e08-c613ea144d1c",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomCreateEdit.CreatedOn",
                    "bindingPath" : "momCreateEdit.createdOn",
                    "bindingField" : "momCreateEdit_CreatedOn",
                    "code" : "CreatedOn",
                    "label" : "createdOn",
                    "originalId" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "最后修改人",
                    "id" : "0f53ae17-db7d-4441-a911-2d11ca7e8a44",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 256,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCreateEdit.LastChangedBy",
                    "bindingPath" : "momCreateEdit.lastChangedBy",
                    "bindingField" : "momCreateEdit_LastChangedBy",
                    "code" : "LastChangedBy",
                    "label" : "lastChangedBy",
                    "originalId" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "最后修改时间",
                    "id" : "0f53ae17-495b-4f29-a8fa-30644dd72fe6",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomCreateEdit.LastChangedOn",
                    "bindingPath" : "momCreateEdit.lastChangedOn",
                    "bindingField" : "momCreateEdit_LastChangedOn",
                    "code" : "LastChangedOn",
                    "label" : "lastChangedOn",
                    "originalId" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
                  } ],
                  "displayName" : "更新信息"
                },
                "path" : "MomCreateEdit",
                "bindingPath" : "momCreateEdit",
                "bindingField" : "momCreateEdit",
                "code" : "MomCreateEdit",
                "label" : "momCreateEdit",
                "originalId" : "0f53ae17-da75-44d6-ba85-747575c12121"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "CheckBox"
                },
                "readonly" : false,
                "require" : false,
                "name" : "数据状态（0：有效 1：无效）",
                "id" : "6b747487-e8f2-4b41-924a-524296ae664d",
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
                "originalId" : "6b747487-e8f2-4b41-924a-524296ae664d"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "multiLanguage" : false,
                "readonly" : false,
                "require" : false,
                "name" : "指定人员名称",
                "id" : "30124fee-20e0-4b1a-94a0-00dbcf50ed76",
                "type" : {
                  "$type" : "StringType",
                  "length" : 4000,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomDesignatedPeopleName",
                "originalId" : "30124fee-20e0-4b1a-94a0-00dbcf50ed76",
                "bindingField" : "momDesignatedPeopleName",
                "bindingPath" : "momDesignatedPeopleName",
                "code" : "MomDesignatedPeopleName",
                "label" : "momDesignatedPeopleName"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "multiLanguage" : false,
                "readonly" : false,
                "require" : false,
                "name" : "盘点进度",
                "id" : "0e2c3bde-2de6-4bbf-b967-ea5553bfd34e",
                "type" : {
                  "$type" : "StringType",
                  "length" : 3000,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomWareProcess",
                "originalId" : "0e2c3bde-2de6-4bbf-b967-ea5553bfd34e",
                "bindingField" : "momWareProcess",
                "bindingPath" : "momWareProcess",
                "code" : "MomWareProcess",
                "label" : "momWareProcess"
              }, {
                "$type" : "ComplexField",
                "name" : "盘点库区",
                "id" : "cece54ae-92a1-4d1d-9dad-53f7fcb7d304",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "盘点库区",
                    "id" : "af847124-3b27-4515-a8b9-a5e1dd729269",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomReservoirArea.MomReservoirArea",
                    "code" : "MomReservoirArea",
                    "label" : "momReservoirArea",
                    "originalId" : "af847124-3b27-4515-a8b9-a5e1dd729269",
                    "bindingField" : "momReservoirArea",
                    "bindingPath" : "momReservoirArea.momReservoirArea"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "主键",
                    "id" : "abb1a5bb-cead-495b-816a-bd8f9c20aef1",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomReservoirArea.MomReservoirArea_ID",
                    "code" : "ID",
                    "label" : "momReservoirArea_ID",
                    "originalId" : "abb1a5bb-cead-495b-816a-bd8f9c20aef1",
                    "bindingField" : "momReservoirArea_MomReservoirArea_ID",
                    "bindingPath" : "momReservoirArea.momReservoirArea_ID"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "库区编码",
                    "id" : "210d9bd8-0d76-4ca6-8dff-e4c40ad14a14",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 30,
                      "name" : "String"
                    },
                    "path" : "MomReservoirArea.MomReservoirArea_MomReservoirAreaCode",
                    "code" : "MomReservoirAreaCode",
                    "label" : "momReservoirArea_MomReservoirAreaCode",
                    "originalId" : "210d9bd8-0d76-4ca6-8dff-e4c40ad14a14",
                    "bindingField" : "momReservoirArea_MomReservoirArea_MomReservoirAreaCode",
                    "bindingPath" : "momReservoirArea.momReservoirArea_MomReservoirAreaCode"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "库区名称",
                    "id" : "190d6812-8c94-441e-85ca-f5b158eb735e",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 99,
                      "name" : "String"
                    },
                    "path" : "MomReservoirArea.MomReservoirArea_MomReservoirAreaName",
                    "code" : "MomReservoirAreaName",
                    "label" : "momReservoirArea_MomReservoirAreaName",
                    "originalId" : "190d6812-8c94-441e-85ca-f5b158eb735e",
                    "bindingField" : "momReservoirArea_MomReservoirArea_MomReservoirAreaName",
                    "bindingPath" : "momReservoirArea.momReservoirArea_MomReservoirAreaName"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "EnumField"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "库区类型",
                    "id" : "28387b81-7f02-48e6-aadc-3c7151ae7e70",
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
                    "path" : "MomReservoirArea.MomReservoirArea_MomReservoirAreaType",
                    "code" : "MomReservoirAreaType",
                    "label" : "momReservoirArea_MomReservoirAreaType",
                    "originalId" : "28387b81-7f02-48e6-aadc-3c7151ae7e70",
                    "bindingField" : "momReservoirArea_MomReservoirArea_MomReservoirAreaType",
                    "bindingPath" : "momReservoirArea.momReservoirArea_MomReservoirAreaType"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "所属作业组",
                    "id" : "b23b8ab1-cd58-4c04-a629-ea98b56558c1",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomReservoirArea.MomReservoirArea_MomAssignmentGroup",
                    "code" : "MomAssignmentGroup",
                    "label" : "momReservoirArea_MomAssignmentGroup",
                    "originalId" : "b23b8ab1-cd58-4c04-a629-ea98b56558c1",
                    "bindingField" : "momReservoirArea_MomReservoirArea_MomAssignmentGroup",
                    "bindingPath" : "momReservoirArea.momReservoirArea_MomAssignmentGroup"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "主键",
                    "id" : "77cd67f9-3e61-4185-8e35-e0211a4e3fa8",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomReservoirArea.MomReservoirArea_MomWarehouseName_ID",
                    "code" : "ID(MomWarehouseName)",
                    "label" : "momReservoirArea_MomWarehouseName_ID",
                    "originalId" : "77cd67f9-3e61-4185-8e35-e0211a4e3fa8",
                    "bindingField" : "momReservoirArea_MomReservoirArea_MomWarehouseName_ID",
                    "bindingPath" : "momReservoirArea.momReservoirArea_MomWarehouseName_ID"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "仓库名称",
                    "id" : "bd918cd5-7b35-4f16-a3c8-c8bb678d5023",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 99,
                      "name" : "String"
                    },
                    "path" : "MomReservoirArea.MomReservoirArea_MomWarehouseName_MomWarehouseName",
                    "code" : "MomWarehouseName(MomWarehouseName)",
                    "label" : "momReservoirArea_MomWarehouseName_MomWarehouseName",
                    "originalId" : "bd918cd5-7b35-4f16-a3c8-c8bb678d5023",
                    "bindingField" : "momReservoirArea_MomReservoirArea_MomWarehouseName_MomWarehouseName",
                    "bindingPath" : "momReservoirArea.momReservoirArea_MomWarehouseName_MomWarehouseName"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "主键",
                    "id" : "fa48e900-b885-4ca0-9438-dd5b46e09b53",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomReservoirArea.MomReservoirArea_MomAssignmentGroup_ID",
                    "code" : "ID(MomAssignmentGroup)",
                    "label" : "momReservoirArea_MomAssignmentGroup_ID",
                    "originalId" : "fa48e900-b885-4ca0-9438-dd5b46e09b53",
                    "bindingField" : "momReservoirArea_MomReservoirArea_MomAssignmentGroup_ID",
                    "bindingPath" : "momReservoirArea.momReservoirArea_MomAssignmentGroup_ID"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "班组名称",
                    "id" : "a15623b2-3a88-435d-9dc5-a0f916c71694",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomReservoirArea.MomReservoirArea_MomAssignmentGroup_MomTeamName",
                    "code" : "MomTeamName(MomAssignmentGroup)",
                    "label" : "momReservoirArea_MomAssignmentGroup_MomTeamName",
                    "originalId" : "a15623b2-3a88-435d-9dc5-a0f916c71694",
                    "bindingField" : "momReservoirArea_MomReservoirArea_MomAssignmentGroup_MomTeamName",
                    "bindingPath" : "momReservoirArea.momReservoirArea_MomAssignmentGroup_MomTeamName"
                  } ],
                  "entities" : [ ],
                  "primary" : "momReservoirArea",
                  "displayName" : "库区信息",
                  "name" : "DGMOMGLLJJCKGLKQXXAf84"
                },
                "path" : "MomReservoirArea",
                "originalId" : "cece54ae-92a1-4d1d-9dad-53f7fcb7d304",
                "bindingPath" : "momReservoirArea",
                "bindingField" : "momReservoirArea",
                "code" : "MomReservoirArea",
                "label" : "momReservoirArea"
              } ],
              "entities" : [ {
                "name" : "盘点任务明细",
                "id" : "cb9beb3b-4813-4539-a111-85afdfde447b",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : true,
                    "name" : "主键",
                    "id" : "ff5ab8f5-3149-4c2d-bbf9-0a5e7f4a78d2",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "ID",
                    "bindingPath" : "id",
                    "bindingField" : "id",
                    "code" : "ID",
                    "label" : "id",
                    "originalId" : "ff5ab8f5-3149-4c2d-bbf9-0a5e7f4a78d2"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : true,
                    "name" : "上级对象主键",
                    "id" : "1a7f2534-0b03-4760-973c-edcf75221285",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "ParentID",
                    "bindingPath" : "parentID",
                    "bindingField" : "parentID",
                    "code" : "ParentID",
                    "label" : "parentID",
                    "originalId" : "1a7f2534-0b03-4760-973c-edcf75221285"
                  }, {
                    "$type" : "ComplexField",
                    "name" : "库存明细id",
                    "id" : "85525088-7bb1-4394-979d-be252e5a0145",
                    "type" : {
                      "$type" : "EntityType",
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "name" : "库存明细id",
                        "id" : "bd64429c-b208-459c-a702-d5b2bd1edb86",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId",
                        "bindingField" : "momInventoryDetailsId",
                        "code" : "MomInventoryDetailsId",
                        "label" : "momInventoryDetailsId",
                        "originalId" : "bd64429c-b208-459c-a702-d5b2bd1edb86"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "name" : "主键",
                        "id" : "c0814866-5416-4032-a36b-7281c8dae2b2",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_ID",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_ID",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_ID",
                        "code" : "ID",
                        "label" : "momInventoryDetailsId_ID",
                        "originalId" : "c0814866-5416-4032-a36b-7281c8dae2b2"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "NumericBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "name" : "可用库存",
                        "id" : "a561842f-d990-4caa-bf53-5366cd377e6c",
                        "type" : {
                          "$type" : "NumericType",
                          "length" : 18,
                          "name" : "Number",
                          "displayName" : "数字",
                          "precision" : 2
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomAvailableStock",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomAvailableStock",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomAvailableStock",
                        "code" : "MomAvailableStock",
                        "label" : "momInventoryDetailsId_MomAvailableStock",
                        "originalId" : "a561842f-d990-4caa-bf53-5366cd377e6c"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "NumericBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "name" : "待出库数量",
                        "id" : "df4fe675-74cb-4eeb-8660-6283e398569e",
                        "type" : {
                          "$type" : "NumericType",
                          "length" : 18,
                          "name" : "Number",
                          "displayName" : "数字",
                          "precision" : 2
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomOutBoundQuantity",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomOutBoundQuantity",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomOutBoundQuantity",
                        "code" : "MomOutBoundQuantity",
                        "label" : "momInventoryDetailsId_MomOutBoundQuantity",
                        "originalId" : "df4fe675-74cb-4eeb-8660-6283e398569e"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "NumericBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "name" : "实物库存",
                        "id" : "001c4377-181d-45eb-86c6-4019f7572f67",
                        "type" : {
                          "$type" : "NumericType",
                          "length" : 18,
                          "name" : "Number",
                          "displayName" : "数字",
                          "precision" : 2
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomPhysicallnventory",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomPhysicallnventory",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomPhysicallnventory",
                        "code" : "MomPhysicallnventory",
                        "label" : "momInventoryDetailsId_MomPhysicallnventory",
                        "originalId" : "001c4377-181d-45eb-86c6-4019f7572f67"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "NumericBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "name" : "可领用库存",
                        "id" : "2a04b8a7-4ec1-43c2-a141-d60d3bdacaf2",
                        "type" : {
                          "$type" : "NumericType",
                          "length" : 18,
                          "name" : "Number",
                          "displayName" : "数字",
                          "precision" : 2
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomCollectibleQuantity",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomCollectibleQuantity",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomCollectibleQuantity",
                        "code" : "MomCollectibleQuantity",
                        "label" : "momInventoryDetailsId_MomCollectibleQuantity",
                        "originalId" : "2a04b8a7-4ec1-43c2-a141-d60d3bdacaf2"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "name" : "仓库id",
                        "id" : "1187372c-39fc-4979-9df3-f878341504e9",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomWarehouseId",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomWarehouseId",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomWarehouseId",
                        "code" : "MomWarehouseId",
                        "label" : "momInventoryDetailsId_MomWarehouseId",
                        "originalId" : "1187372c-39fc-4979-9df3-f878341504e9"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "name" : "库区id",
                        "id" : "da9bd321-b866-4909-bd74-911f2f2efdae",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomReservoirAreaId",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomReservoirAreaId",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomReservoirAreaId",
                        "code" : "MomReservoirAreaId",
                        "label" : "momInventoryDetailsId_MomReservoirAreaId",
                        "originalId" : "da9bd321-b866-4909-bd74-911f2f2efdae"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "name" : "物料信息id",
                        "id" : "412ae6a0-a9ea-460b-adda-71a098ea1bee",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId",
                        "code" : "MomMaterialId",
                        "label" : "momInventoryDetailsId_MomMaterialId",
                        "originalId" : "412ae6a0-a9ea-460b-adda-71a098ea1bee"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "name" : "货位id",
                        "id" : "3f94d5e6-5f2a-4b2d-816b-eb055878fd5c",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomGoodsAllocationId",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomGoodsAllocationId",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomGoodsAllocationId",
                        "code" : "MomGoodsAllocationId",
                        "label" : "momInventoryDetailsId_MomGoodsAllocationId",
                        "originalId" : "3f94d5e6-5f2a-4b2d-816b-eb055878fd5c"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "DateBox",
                          "format" : "'yyyy-MM-dd'"
                        },
                        "readonly" : false,
                        "require" : false,
                        "name" : "开始烘焙时间",
                        "id" : "41b77d23-39d4-47dc-9dc8-5b1061db7568",
                        "type" : {
                          "$type" : "DateTimeType",
                          "name" : "DateTime",
                          "displayName" : "日期时间"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomStartBakingTime",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomStartBakingTime",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomStartBakingTime",
                        "code" : "MomStartBakingTime",
                        "label" : "momInventoryDetailsId_MomStartBakingTime",
                        "originalId" : "41b77d23-39d4-47dc-9dc8-5b1061db7568"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "DateBox",
                          "format" : "'yyyy-MM-dd'"
                        },
                        "readonly" : false,
                        "require" : false,
                        "name" : "完成烘焙时间",
                        "id" : "d54e771c-9a32-48bd-9e22-dd94e8c71033",
                        "type" : {
                          "$type" : "DateTimeType",
                          "name" : "DateTime",
                          "displayName" : "日期时间"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomEndBakingTime",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomEndBakingTime",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomEndBakingTime",
                        "code" : "MomEndBakingTime",
                        "label" : "momInventoryDetailsId_MomEndBakingTime",
                        "originalId" : "d54e771c-9a32-48bd-9e22-dd94e8c71033"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "name" : "仓库名称",
                        "id" : "aaa06681-6a9d-4341-ae8a-c725dc362780",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 100,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomWarehouse_MomWarehouseName",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomWarehouse_MomWarehouseName",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomWarehouse_MomWarehouseName",
                        "code" : "MomWarehouseName(MomWarehouseId)",
                        "label" : "momInventoryDetailsId_MomWarehouse_MomWarehouseName",
                        "originalId" : "aaa06681-6a9d-4341-ae8a-c725dc362780"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "name" : "仓库编码",
                        "id" : "0db05c8d-943b-4be5-9af0-bdb96f0d01aa",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 30,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomWarehouse_MomWarehouseCode",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomWarehouse_MomWarehouseCode",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomWarehouse_MomWarehouseCode",
                        "code" : "MomWarehouseCode(MomWarehouseId)",
                        "label" : "momInventoryDetailsId_MomWarehouse_MomWarehouseCode",
                        "originalId" : "0db05c8d-943b-4be5-9af0-bdb96f0d01aa"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "name" : "物料编码",
                        "id" : "45c7dce0-e778-4b99-87ac-326e48609126",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 99,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomMaterialCode",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomMaterialCode",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialCode",
                        "code" : "MomMaterialCode(MomMaterialId)",
                        "label" : "momInventoryDetailsId_MomMaterialId_MomMaterialCode",
                        "originalId" : "45c7dce0-e778-4b99-87ac-326e48609126"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "name" : "物料名称",
                        "id" : "44cc0219-ac77-41af-8891-efcd8f194e4b",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 99,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomMaterialName",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomMaterialName",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName",
                        "code" : "MomMaterialName(MomMaterialId)",
                        "label" : "momInventoryDetailsId_MomMaterialId_MomMaterialName",
                        "originalId" : "44cc0219-ac77-41af-8891-efcd8f194e4b"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "name" : "规格",
                        "id" : "44afd168-7be2-4b5f-9d53-7ccb3c2e8ce9",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 99,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomSpecifications",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomSpecifications",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomSpecifications",
                        "code" : "MomSpecifications(MomMaterialId)",
                        "label" : "momInventoryDetailsId_MomMaterialId_MomSpecifications",
                        "originalId" : "44afd168-7be2-4b5f-9d53-7ccb3c2e8ce9"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "name" : "牌号",
                        "id" : "edab6029-ff9d-41e9-9f6d-6bec840a3eec",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 99,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomMark",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomMark",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMark",
                        "code" : "MomMark(MomMaterialId)",
                        "label" : "momInventoryDetailsId_MomMaterialId_MomMark",
                        "originalId" : "edab6029-ff9d-41e9-9f6d-6bec840a3eec"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "DateBox",
                          "format" : "'yyyy-MM-dd'"
                        },
                        "readonly" : false,
                        "require" : false,
                        "name" : "有效期",
                        "id" : "d2290c0e-7166-4ce6-b173-f89eb7be4f02",
                        "type" : {
                          "$type" : "DateTimeType",
                          "name" : "DateTime",
                          "displayName" : "日期时间"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomPeriodValidity",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomPeriodValidity",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomPeriodValidity",
                        "code" : "MomPeriodValidity(MomMaterialId)",
                        "label" : "momInventoryDetailsId_MomMaterialId_MomPeriodValidity",
                        "originalId" : "d2290c0e-7166-4ce6-b173-f89eb7be4f02"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "name" : "单位",
                        "id" : "9f514485-829b-450e-ad4e-9d6047887a1b",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 255,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomUnit",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomUnit",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomUnit",
                        "code" : "MomUnit(MomMaterialId)",
                        "label" : "momInventoryDetailsId_MomMaterialId_MomUnit",
                        "originalId" : "9f514485-829b-450e-ad4e-9d6047887a1b"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "NumericBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "name" : "数量",
                        "id" : "fbc182f9-c434-4191-b0eb-472ef283a789",
                        "type" : {
                          "$type" : "NumericType",
                          "length" : 0,
                          "name" : "Number",
                          "displayName" : "数字",
                          "precision" : 0
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomQuantity",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomQuantity",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomQuantity",
                        "code" : "MomQuantity(MomMaterialId)",
                        "label" : "momInventoryDetailsId_MomMaterialId_MomQuantity",
                        "originalId" : "fbc182f9-c434-4191-b0eb-472ef283a789"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "DateBox",
                          "format" : "'yyyy-MM-dd'"
                        },
                        "readonly" : false,
                        "require" : false,
                        "name" : "超期时间",
                        "id" : "f4df9ef6-55ad-4c3e-a7d5-4be7447da238",
                        "type" : {
                          "$type" : "DateTimeType",
                          "name" : "DateTime",
                          "displayName" : "日期时间"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomOverdueTime",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomOverdueTime",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomOverdueTime",
                        "code" : "MomOverdueTime(MomMaterialId)",
                        "label" : "momInventoryDetailsId_MomMaterialId_MomOverdueTime",
                        "originalId" : "f4df9ef6-55ad-4c3e-a7d5-4be7447da238"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "name" : "工号",
                        "id" : "5d27fdff-723a-4353-a70b-67c59c5d26df",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 255,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomJobNumber",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomJobNumber",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomJobNumber",
                        "code" : "MomJobNumber(MomMaterialId)",
                        "label" : "momInventoryDetailsId_MomMaterialId_MomJobNumber",
                        "originalId" : "5d27fdff-723a-4353-a70b-67c59c5d26df"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "name" : "检验编码",
                        "id" : "b697d13d-46a9-451d-8ec6-531a5b6a02fe",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 255,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomInspectionCode",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomInspectionCode",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomInspectionCode",
                        "code" : "MomInspectionCode(MomMaterialId)",
                        "label" : "momInventoryDetailsId_MomMaterialId_MomInspectionCode",
                        "originalId" : "b697d13d-46a9-451d-8ec6-531a5b6a02fe"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "DateBox",
                          "format" : "'yyyy-MM-dd'"
                        },
                        "readonly" : false,
                        "require" : false,
                        "name" : "发放时间",
                        "id" : "21efa023-5624-445e-badc-7d12ecbde17e",
                        "type" : {
                          "$type" : "DateTimeType",
                          "name" : "DateTime",
                          "displayName" : "日期时间"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomDistributionTime",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomDistributionTime",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomDistributionTime",
                        "code" : "MomDistributionTime(MomMaterialId)",
                        "label" : "momInventoryDetailsId_MomMaterialId_MomDistributionTime",
                        "originalId" : "21efa023-5624-445e-badc-7d12ecbde17e"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "NumericBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "name" : "库存上限",
                        "id" : "0377d0c3-b895-4c37-add9-5d92e7e553e7",
                        "type" : {
                          "$type" : "NumericType",
                          "length" : 0,
                          "name" : "Number",
                          "displayName" : "数字",
                          "precision" : 0
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomInventoryUpperLimit",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomInventoryUpperLimit",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomInventoryUpperLimit",
                        "code" : "MomInventoryUpperLimit(MomMaterialId)",
                        "label" : "momInventoryDetailsId_MomMaterialId_MomInventoryUpperLimit",
                        "originalId" : "0377d0c3-b895-4c37-add9-5d92e7e553e7"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "NumericBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "name" : "库存下限",
                        "id" : "778ecb0d-0aff-4cde-83c9-94521aac553c",
                        "type" : {
                          "$type" : "NumericType",
                          "length" : 0,
                          "name" : "Number",
                          "displayName" : "数字",
                          "precision" : 0
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomInventoryLowerLimit",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomInventoryLowerLimit",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomInventoryLowerLimit",
                        "code" : "MomInventoryLowerLimit(MomMaterialId)",
                        "label" : "momInventoryDetailsId_MomMaterialId_MomInventoryLowerLimit",
                        "originalId" : "778ecb0d-0aff-4cde-83c9-94521aac553c"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "name" : "货位",
                        "id" : "1437438a-67ad-4384-86da-b639a329d181",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 99,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation",
                        "code" : "MomGoodsAllocation(MomGoodsAllocationId)",
                        "label" : "momInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation",
                        "originalId" : "1437438a-67ad-4384-86da-b639a329d181"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "name" : "检验编码",
                        "id" : "dec4a0ca-027d-4842-aceb-139892e53df7",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 255,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomInspectionCode",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomInspectionCode",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomInspectionCode",
                        "code" : "MomInspectionCode",
                        "originalId" : "dec4a0ca-027d-4842-aceb-139892e53df7",
                        "label" : "momInventoryDetailsId_MomInspectionCode"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "DateBox",
                          "format" : "'yyyy-MM-dd'"
                        },
                        "require" : false,
                        "name" : "有效期",
                        "id" : "f8c84acf-4acd-4f7e-8c20-ccb0337c8984",
                        "type" : {
                          "$type" : "DateTimeType",
                          "name" : "DateTime",
                          "displayName" : "日期时间"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomPeriodValidity",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomPeriodValidity",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomPeriodValidity",
                        "code" : "MomPeriodValidity",
                        "originalId" : "f8c84acf-4acd-4f7e-8c20-ccb0337c8984",
                        "label" : "momInventoryDetailsId_MomPeriodValidity"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "multiLanguage" : false,
                        "name" : "库区名称",
                        "id" : "0ffe2fb2-e4d1-4cb3-b0ab-41d6d42b5e79",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 99,
                          "name" : "String"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName",
                        "code" : "MomReservoirAreaName(MomReservoirAreaId)",
                        "label" : "momInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName",
                        "originalId" : "0ffe2fb2-e4d1-4cb3-b0ab-41d6d42b5e79",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "EnumField"
                        },
                        "readonly" : false,
                        "require" : false,
                        "multiLanguage" : false,
                        "name" : "库区类型",
                        "id" : "75f02210-3c4b-4e3c-9df0-2360d9b466e1",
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
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaType",
                        "code" : "MomReservoirAreaType(MomReservoirAreaId)",
                        "label" : "momInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaType",
                        "originalId" : "75f02210-3c4b-4e3c-9df0-2360d9b466e1",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaType",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaType"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "multiLanguage" : false,
                        "name" : "库区编码",
                        "id" : "3aec8514-86be-4bcc-bb92-f527d79e6e75",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 30,
                          "name" : "String"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaCode",
                        "code" : "MomReservoirAreaCode(MomReservoirAreaId)",
                        "label" : "momInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaCode",
                        "originalId" : "3aec8514-86be-4bcc-bb92-f527d79e6e75",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaCode",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaCode"
                      } ],
                      "entities" : [ ],
                      "primary" : "momInventoryDetailsId",
                      "name" : "DGMOMGLLJJCKGLKCMXBd64",
                      "displayName" : "库存明细"
                    },
                    "path" : "MomInventoryDetailsId",
                    "bindingPath" : "momInventoryDetailsId",
                    "bindingField" : "momInventoryDetailsId",
                    "code" : "MomInventoryDetailsId",
                    "label" : "momInventoryDetailsId",
                    "originalId" : "85525088-7bb1-4394-979d-be252e5a0145"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "盘点数量",
                    "id" : "7270c653-199b-4166-b29d-ee5cb41190b9",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 18,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 2
                    },
                    "path" : "MomInventoryNumber",
                    "bindingPath" : "momInventoryNumber",
                    "bindingField" : "momInventoryNumber",
                    "code" : "MomInventoryNumber",
                    "label" : "momInventoryNumber",
                    "originalId" : "7270c653-199b-4166-b29d-ee5cb41190b9"
                  }, {
                    "$type" : "ComplexField",
                    "name" : "操作人员",
                    "id" : "21468b86-e11c-4a81-b701-b2eb303fcb03",
                    "type" : {
                      "$type" : "EntityType",
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "name" : "操作人员",
                        "id" : "2ad34c58-c381-4670-a19a-f9a7f5625cd2",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomEmployeeId.MomEmployeeId",
                        "bindingPath" : "momEmployeeId.momEmployeeId",
                        "bindingField" : "momEmployeeId",
                        "code" : "MomEmployeeId",
                        "label" : "momEmployeeId",
                        "originalId" : "2ad34c58-c381-4670-a19a-f9a7f5625cd2"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "name" : "ID",
                        "id" : "9c52a3d5-caf5-4b29-a1eb-99035bb3a529",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomEmployeeId.MomEmployeeId_ID",
                        "bindingPath" : "momEmployeeId.momEmployeeId_ID",
                        "bindingField" : "momEmployeeId_MomEmployeeId_ID",
                        "code" : "ID",
                        "label" : "momEmployeeId_ID",
                        "originalId" : "9c52a3d5-caf5-4b29-a1eb-99035bb3a529"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "name" : "编号",
                        "id" : "bfc86986-e81e-4c0d-914f-5af01a827743",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomEmployeeId.MomEmployeeId_Code",
                        "bindingPath" : "momEmployeeId.momEmployeeId_Code",
                        "bindingField" : "momEmployeeId_MomEmployeeId_Code",
                        "code" : "Code",
                        "label" : "momEmployeeId_Code",
                        "originalId" : "bfc86986-e81e-4c0d-914f-5af01a827743"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "name" : "名称",
                        "id" : "c11f8e72-4294-4eb1-96d5-54a4626e186e",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomEmployeeId.MomEmployeeId_Name",
                        "bindingPath" : "momEmployeeId.momEmployeeId_Name",
                        "bindingField" : "momEmployeeId_MomEmployeeId_Name",
                        "code" : "Name",
                        "label" : "momEmployeeId_Name",
                        "originalId" : "c11f8e72-4294-4eb1-96d5-54a4626e186e"
                      } ],
                      "entities" : [ ],
                      "primary" : "momEmployeeId",
                      "name" : "GspUser2ad3",
                      "displayName" : "用户"
                    },
                    "path" : "MomEmployeeId",
                    "bindingPath" : "momEmployeeId",
                    "bindingField" : "momEmployeeId",
                    "code" : "MomEmployeeId",
                    "label" : "momEmployeeId",
                    "originalId" : "21468b86-e11c-4a81-b701-b2eb303fcb03"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "盘点时间",
                    "id" : "33f98c48-8567-4372-8099-44ca70ade730",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomInventoryTime",
                    "bindingPath" : "momInventoryTime",
                    "bindingField" : "momInventoryTime",
                    "code" : "MomInventoryTime",
                    "label" : "momInventoryTime",
                    "originalId" : "33f98c48-8567-4372-8099-44ca70ade730"
                  }, {
                    "$type" : "ComplexField",
                    "name" : "数据新增和更新的人和时间",
                    "id" : "80e383f4-ef32-4b1a-8928-4c03f1e73a8e",
                    "type" : {
                      "$type" : "ObjectType",
                      "name" : "AdministrativeInfo80e3",
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "name" : "创建人",
                        "id" : "80e383f4-cbd0-415b-b9b5-2dd85c02e3d8",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 256,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomCreateEdit.CreatedBy",
                        "bindingPath" : "momCreateEdit.createdBy",
                        "bindingField" : "momCreateEdit_CreatedBy",
                        "code" : "CreatedBy",
                        "label" : "createdBy",
                        "originalId" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "DateBox",
                          "format" : "'yyyy-MM-dd'"
                        },
                        "readonly" : false,
                        "require" : false,
                        "name" : "创建时间",
                        "id" : "80e383f4-1961-459e-8e08-c613ea144d1c",
                        "type" : {
                          "$type" : "DateTimeType",
                          "name" : "DateTime",
                          "displayName" : "日期时间"
                        },
                        "path" : "MomCreateEdit.CreatedOn",
                        "bindingPath" : "momCreateEdit.createdOn",
                        "bindingField" : "momCreateEdit_CreatedOn",
                        "code" : "CreatedOn",
                        "label" : "createdOn",
                        "originalId" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "name" : "最后修改人",
                        "id" : "80e383f4-db7d-4441-a911-2d11ca7e8a44",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 256,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomCreateEdit.LastChangedBy",
                        "bindingPath" : "momCreateEdit.lastChangedBy",
                        "bindingField" : "momCreateEdit_LastChangedBy",
                        "code" : "LastChangedBy",
                        "label" : "lastChangedBy",
                        "originalId" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "DateBox",
                          "format" : "'yyyy-MM-dd'"
                        },
                        "readonly" : false,
                        "require" : false,
                        "name" : "最后修改时间",
                        "id" : "80e383f4-495b-4f29-a8fa-30644dd72fe6",
                        "type" : {
                          "$type" : "DateTimeType",
                          "name" : "DateTime",
                          "displayName" : "日期时间"
                        },
                        "path" : "MomCreateEdit.LastChangedOn",
                        "bindingPath" : "momCreateEdit.lastChangedOn",
                        "bindingField" : "momCreateEdit_LastChangedOn",
                        "code" : "LastChangedOn",
                        "label" : "lastChangedOn",
                        "originalId" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
                      } ],
                      "displayName" : "更新信息"
                    },
                    "path" : "MomCreateEdit",
                    "bindingPath" : "momCreateEdit",
                    "bindingField" : "momCreateEdit",
                    "code" : "MomCreateEdit",
                    "label" : "momCreateEdit",
                    "originalId" : "80e383f4-ef32-4b1a-8928-4c03f1e73a8e"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "CheckBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "数据状态（0：有效 1：无效）",
                    "id" : "243604eb-39b3-4eea-98ba-59fcc8b5c536",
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
                    "originalId" : "243604eb-39b3-4eea-98ba-59fcc8b5c536"
                  }, {
                    "$type" : "ComplexField",
                    "name" : "申领出入库信息",
                    "id" : "6ab02b04-d8dc-4a0b-a92d-fc19cb205d5c",
                    "type" : {
                      "$type" : "EntityType",
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "name" : "申领出入库信息",
                        "id" : "e9f863cc-e8c7-4a6c-9785-380282d5b44e",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomSLCRKMX.MomSLCRKMX",
                        "originalId" : "e9f863cc-e8c7-4a6c-9785-380282d5b44e",
                        "bindingField" : "momSLCRKMX",
                        "bindingPath" : "momSLCRKMX.momSLCRKMX",
                        "label" : "momSLCRKMX",
                        "code" : "MomSLCRKMX"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "name" : "主键",
                        "id" : "a9de9fb2-aa34-4dfb-9863-da3a7dadb176",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomSLCRKMX.MomSLCRKMX_ID",
                        "originalId" : "a9de9fb2-aa34-4dfb-9863-da3a7dadb176",
                        "bindingField" : "momSLCRKMX_MomSLCRKMX_ID",
                        "bindingPath" : "momSLCRKMX.momSLCRKMX_ID",
                        "label" : "momSLCRKMX_ID",
                        "code" : "ID"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "name" : "上级对象主键",
                        "id" : "a64dd56b-e035-483d-abff-214cce783ad7",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomSLCRKMX.MomSLCRKMX_ParentID",
                        "originalId" : "a64dd56b-e035-483d-abff-214cce783ad7",
                        "bindingField" : "momSLCRKMX_MomSLCRKMX_ParentID",
                        "bindingPath" : "momSLCRKMX.momSLCRKMX_ParentID",
                        "label" : "momSLCRKMX_ParentID",
                        "code" : "ParentID"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "name" : "物料id",
                        "id" : "b93a3535-21ae-4ed4-bc50-7759b9154f7b",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomSLCRKMX.MomSLCRKMX_MomMaterialId",
                        "originalId" : "b93a3535-21ae-4ed4-bc50-7759b9154f7b",
                        "bindingField" : "momSLCRKMX_MomSLCRKMX_MomMaterialId",
                        "bindingPath" : "momSLCRKMX.momSLCRKMX_MomMaterialId",
                        "label" : "momSLCRKMX_MomMaterialId",
                        "code" : "MomMaterialId"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "readonly" : false,
                        "editor" : {
                          "$type" : "NumericBox"
                        },
                        "require" : false,
                        "name" : "出入库数量",
                        "id" : "16638e7c-950e-4127-92cf-d6d48d3aa78c",
                        "type" : {
                          "$type" : "NumericType",
                          "length" : 0,
                          "name" : "Number",
                          "displayName" : "数字",
                          "precision" : 0
                        },
                        "path" : "MomSLCRKMX.MomSLCRKMX_MomQuantity",
                        "originalId" : "16638e7c-950e-4127-92cf-d6d48d3aa78c",
                        "bindingField" : "momSLCRKMX_MomSLCRKMX_MomQuantity",
                        "bindingPath" : "momSLCRKMX.momSLCRKMX_MomQuantity",
                        "label" : "momSLCRKMX_MomQuantity",
                        "code" : "MomQuantity"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "name" : "出入库货位",
                        "id" : "a49cdc3e-2477-4b5f-9765-1d81a411e5f8",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomSLCRKMX.MomSLCRKMX_MomGoodsAllocation",
                        "originalId" : "a49cdc3e-2477-4b5f-9765-1d81a411e5f8",
                        "bindingField" : "momSLCRKMX_MomSLCRKMX_MomGoodsAllocation",
                        "bindingPath" : "momSLCRKMX.momSLCRKMX_MomGoodsAllocation",
                        "label" : "momSLCRKMX_MomGoodsAllocation",
                        "code" : "MomGoodsAllocation"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "name" : "备注",
                        "id" : "9f953301-f54c-491f-9c0d-cc9e6645665f",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 4000,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomSLCRKMX.MomSLCRKMX_MomWorkOrderRemarks",
                        "originalId" : "9f953301-f54c-491f-9c0d-cc9e6645665f",
                        "bindingField" : "momSLCRKMX_MomSLCRKMX_MomWorkOrderRemarks",
                        "bindingPath" : "momSLCRKMX.momSLCRKMX_MomWorkOrderRemarks",
                        "label" : "momSLCRKMX_MomWorkOrderRemarks",
                        "code" : "MomWorkOrderRemarks"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "readonly" : false,
                        "editor" : {
                          "$type" : "NumericBox"
                        },
                        "require" : false,
                        "name" : "可用库存",
                        "id" : "1a6a4a67-9cd5-4cb7-ac69-0b0ac59b2043",
                        "type" : {
                          "$type" : "NumericType",
                          "length" : 0,
                          "name" : "Number",
                          "displayName" : "数字",
                          "precision" : 0
                        },
                        "path" : "MomSLCRKMX.MomSLCRKMX_MomAvailableStock",
                        "originalId" : "1a6a4a67-9cd5-4cb7-ac69-0b0ac59b2043",
                        "bindingField" : "momSLCRKMX_MomSLCRKMX_MomAvailableStock",
                        "bindingPath" : "momSLCRKMX.momSLCRKMX_MomAvailableStock",
                        "label" : "momSLCRKMX_MomAvailableStock",
                        "code" : "MomAvailableStock"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "name" : "出入库货区",
                        "id" : "88d325fb-3b91-4c52-a01f-af8aebbbb941",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomSLCRKMX.MomSLCRKMX_MomReservoirArea",
                        "originalId" : "88d325fb-3b91-4c52-a01f-af8aebbbb941",
                        "bindingField" : "momSLCRKMX_MomSLCRKMX_MomReservoirArea",
                        "bindingPath" : "momSLCRKMX.momSLCRKMX_MomReservoirArea",
                        "label" : "momSLCRKMX_MomReservoirArea",
                        "code" : "MomReservoirArea"
                      } ],
                      "entities" : [ ],
                      "primary" : "momSLCRKMX",
                      "name" : "DGMOMGLLJJCKGLSLCRKE9f8",
                      "displayName" : "申领出入库信息"
                    },
                    "path" : "MomSLCRKMX",
                    "originalId" : "6ab02b04-d8dc-4a0b-a92d-fc19cb205d5c",
                    "bindingField" : "momSLCRKMX",
                    "bindingPath" : "momSLCRKMX",
                    "label" : "momSLCRKMX",
                    "code" : "MomSLCRKMX"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "multiLanguage" : false,
                    "name" : "盈亏数",
                    "id" : "38edcbb8-5bc0-4585-96cd-63012df9608c",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 18,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 2
                    },
                    "path" : "ProfitLossFigures",
                    "label" : "profitLossFigures",
                    "code" : "ProfitLossFigures",
                    "originalId" : "38edcbb8-5bc0-4585-96cd-63012df9608c",
                    "bindingPath" : "profitLossFigures",
                    "bindingField" : "profitLossFigures"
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
                    "id" : "f72d4c36-b981-4187-a7d1-49ce16829a85",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 18,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 2
                    },
                    "path" : "MomPhysicalInventory",
                    "label" : "momPhysicalInventory",
                    "code" : "MomPhysicalInventory",
                    "originalId" : "f72d4c36-b981-4187-a7d1-49ce16829a85",
                    "bindingPath" : "momPhysicalInventory",
                    "bindingField" : "momPhysicalInventory"
                  } ],
                  "entities" : [ ],
                  "primary" : "id",
                  "name" : "DGMOMGLSYMPDMX",
                  "displayName" : "盘点任务明细"
                },
                "code" : "DGMOMGLSYMPDMX",
                "label" : "dgmomglsympdmxs"
              } ],
              "primary" : "id",
              "name" : "DGMOMGLSYMPD",
              "displayName" : "盘点任务"
            },
            "code" : "DGMOMGLSYMPD",
            "label" : "dgmomglsympds"
          } ],
          "code" : "DGMOMGLSYMPDRW_frm",
          "variables" : [ ],
          "extendProperties" : {
            "enableStdTimeFormat" : true
          },
          "sourceUri" : "api/dgmompt/dgmomgl/v1.0/DGMOMGLSYMPDRW_frm"
        } ],
        "states" : [ ],
        "contents" : [ ],
        "stateMachines" : [ {
          "id" : "DGMOMGLSYMPDRW_state_machine",
          "name" : "盘点任务_frm",
          "uri" : "5f9e594c-d970-41c5-b7b8-ef6cb4b1b812",
          "code" : "DGMOMGLSYMPDRW_frm",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYPD.DGMOMGLHQYPD.Front"
        } ],
        "viewmodels" : [ {
          "id" : "root-viewmodel",
          "code" : "root-viewmodel",
          "name" : "盘点任务",
          "fields" : [ ],
          "stateMachine" : "DGMOMGLSYMPDRW_state_machine",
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
            "id" : "050fdf46-af49-4e1f-a63f-f4b1273a41a4",
            "code" : "rootviewmodelopenDialog1",
            "name" : "弹出窗口1",
            "params" : [ {
              "name" : "config",
              "shownName" : "模态框配置",
              "value" : "{\"width\":\"1200\",\"height\":\"800\",\"cancelChanges\":true,\"title\":\"\"}",
              "defaultValue" : null
            }, {
              "name" : "modalId",
              "shownName" : "模态框内的组件",
              "value" : "modalcontainer_2776",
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
            "id" : "61d0ffbc-0e71-44ff-9343-0804d85fe0aa",
            "code" : "rootviewmodelRemoveRows1",
            "name" : "删除多行数据1",
            "params" : [ {
              "name" : "ids",
              "shownName" : "待删除数据的标识",
              "value" : "{UISTATE~/#{data-grid-component}/ids}"
            }, {
              "name" : "refreshCommandName",
              "shownName" : "删除后回调方法",
              "value" : "Load1"
            }, {
              "name" : "refreshCommandFrameId",
              "shownName" : "目标组件",
              "value" : ""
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
            "id" : "1c707767-f527-4c97-8697-14ed84b73ac4",
            "code" : "rootviewmodelopenDialog2",
            "name" : "弹出窗口2",
            "params" : [ {
              "name" : "config",
              "shownName" : "模态框配置",
              "value" : "{\"width\":\"1200\",\"height\":\"800\",\"cancelChanges\":true,\"title\":\"盘点明细\"}",
              "defaultValue" : null
            }, {
              "name" : "modalId",
              "shownName" : "模态框内的组件",
              "value" : "modalcontainer_2776",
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
          "name" : "盘点任务",
          "fields" : [ {
            "type" : "Form",
            "id" : "4cc0690f-4220-4e25-8afd-c8cf0caa75e4",
            "fieldName" : "momTaskCode",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "2f21225e-9853-42c6-8559-70fb98dea5d1",
            "fieldName" : "momWareHouseId_MomWareHouseId_MomWarehouseName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "5ebf5621-b2d5-4dc2-829c-e409db392ba7",
            "fieldName" : "momInventoryState",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "change",
            "fieldSchema" : {
              "type" : {
                "enumValues" : [ {
                  "name" : "未盘点",
                  "value" : "0"
                }, {
                  "name" : "盘点中",
                  "value" : "1"
                }, {
                  "name" : "已完成",
                  "value" : "2"
                }, {
                  "value" : "3",
                  "name" : "提交待审核"
                } ]
              }
            }
          }, {
            "type" : "Form",
            "id" : "30124fee-20e0-4b1a-94a0-00dbcf50ed76",
            "fieldName" : "momDesignatedPeopleName",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "0e2c3bde-2de6-4bbf-b967-ea5553bfd34e",
            "fieldName" : "momWareProcess",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "9bdfd234-bc39-4c6e-9869-783246c9e04c",
            "fieldName" : "version",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "时间"
            }
          }, {
            "type" : "Form",
            "id" : "190d6812-8c94-441e-85ca-f5b158eb735e",
            "fieldName" : "momReservoirArea_MomReservoirArea_MomReservoirAreaName",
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
            "isInvalid" : false
          }, {
            "id" : "25e55b57-c4b7-4b54-ae2d-e9e0e5f32f25",
            "code" : "datagridcomponentviewmodelopenDialog1",
            "name" : "弹出窗口1",
            "params" : [ {
              "name" : "config",
              "shownName" : "模态框配置",
              "value" : "{\"width\":\"1200\",\"height\":\"800\",\"cancelChanges\":true}",
              "defaultValue" : null
            }, {
              "name" : "modalId",
              "shownName" : "模态框内的组件",
              "value" : "modalcontainer_0593",
              "defaultValue" : null
            }, {
              "name" : "params",
              "shownName" : "传递给弹框的表单变量",
              "value" : "{\"id\":\"{DATA~/#{data-grid-component}/id}\",\"action\":\"LoadAndEdit1\",\"mainId\":\"{DATA~/#{data-grid-component}/id}\",\"pandianstate\":\"{DATA~/#{data-grid-component}/momInventoryState}\"}",
              "defaultValue" : null
            } ],
            "handlerName" : "openDialog",
            "cmpId" : "622b5a66-ea4e-4b29-a9ba-7fa59622aafa",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "44babbec-168a-4a93-8059-382037fa65fe",
            "code" : "datagridcomponentviewmodelinventoryover1",
            "name" : "结束盘点1",
            "params" : [ {
              "name" : "id",
              "shownName" : "id",
              "value" : "{DATA~/#{data-grid-component}/id}",
              "defaultValue" : null
            }, {
              "name" : "status",
              "shownName" : "status",
              "value" : "{DATA~/#{data-grid-component}/momInventoryState}",
              "defaultValue" : null
            }, {
              "name" : "val",
              "shownName" : "val",
              "value" : "{DATA~/#{data-grid-component}/momWareProcess}",
              "defaultValue" : null
            } ],
            "handlerName" : "inventoryover",
            "cmpId" : "842cd6e6-920a-450b-8c45-fd9f0326354a",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "c0b4d576-c13b-4ac7-9947-6d9134e23aa5",
            "code" : "datagridcomponentviewmodeltableopen1",
            "name" : "表格自定义弹窗1",
            "params" : [ {
              "name" : "val",
              "shownName" : "val",
              "value" : "{DATA~/#{data-grid-component}/momWareProcess}",
              "defaultValue" : null
            } ],
            "handlerName" : "tableopen",
            "cmpId" : "842cd6e6-920a-450b-8c45-fd9f0326354a",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "38766f58-bca0-4ea3-8273-e23b52b3d4b3",
            "code" : "datagridReject1",
            "name" : "驳回（审核不通过）1",
            "params" : [ {
              "name" : "id",
              "shownName" : "id",
              "value" : "{DATA~/#{data-grid-component}/id}",
              "defaultValue" : null
            }, {
              "name" : "status",
              "shownName" : "status",
              "value" : "{DATA~/#{data-grid-component}/momInventoryState}",
              "defaultValue" : null
            }, {
              "name" : "val",
              "shownName" : "val",
              "value" : "{DATA~/#{data-grid-component}/momWareProcess}",
              "defaultValue" : null
            } ],
            "handlerName" : "reject",
            "cmpId" : "842cd6e6-920a-450b-8c45-fd9f0326354a",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : true
          }, {
            "id" : "cba53d43-11ce-483d-99a1-821e77e16ec9",
            "code" : "datagridPassthrough1",
            "name" : "审核通过1",
            "params" : [ {
              "name" : "id",
              "shownName" : "id",
              "value" : "{DATA~/#{data-grid-component}/id}",
              "defaultValue" : null
            }, {
              "name" : "status",
              "shownName" : "status",
              "value" : "{DATA~/#{data-grid-component}/momInventoryState}",
              "defaultValue" : null
            }, {
              "name" : "val",
              "shownName" : "val",
              "value" : "{DATA~/#{data-grid-component}/momWareProcess}",
              "defaultValue" : null
            } ],
            "handlerName" : "passthrough",
            "cmpId" : "842cd6e6-920a-450b-8c45-fd9f0326354a",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : true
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
                  "id" : "508ea9a6-05c5-4c63-a689-228088510afd",
                  "labelCode" : "ID",
                  "code" : "ID",
                  "name" : "主键",
                  "control" : {
                    "id" : "508ea9a6-05c5-4c63-a689-228088510afd",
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
                  "id" : "9bdfd234-bc39-4c6e-9869-783246c9e04c",
                  "labelCode" : "Version",
                  "code" : "Version",
                  "name" : "版本",
                  "control" : {
                    "id" : "9bdfd234-bc39-4c6e-9869-783246c9e04c",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false,
                    "startFieldCode" : "Version",
                    "endFieldCode" : "Version"
                  }
                }, {
                  "id" : "4cc0690f-4220-4e25-8afd-c8cf0caa75e4",
                  "labelCode" : "MomTaskCode",
                  "code" : "MomTaskCode",
                  "name" : "任务编号",
                  "control" : {
                    "id" : "4cc0690f-4220-4e25-8afd-c8cf0caa75e4",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "fd34ae99-6fa2-4891-8111-4e4511852644",
                  "labelCode" : "MomWareHouseId.MomWareHouseId",
                  "code" : "MomWareHouseId",
                  "name" : "盘点仓库",
                  "control" : {
                    "id" : "fd34ae99-6fa2-4891-8111-4e4511852644",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "909666b5-be5d-4d1f-af50-26341d86708b",
                  "labelCode" : "MomWareHouseId.MomWareHouseId_ID",
                  "code" : "ID",
                  "name" : "主键",
                  "control" : {
                    "id" : "909666b5-be5d-4d1f-af50-26341d86708b",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "2f21225e-9853-42c6-8559-70fb98dea5d1",
                  "labelCode" : "MomWareHouseId.MomWareHouseId_MomWarehouseName",
                  "code" : "MomWarehouseName",
                  "name" : "仓库名称",
                  "control" : {
                    "id" : "2f21225e-9853-42c6-8559-70fb98dea5d1",
                    "controltype" : "help",
                    "require" : false,
                    "helpId" : "4a786305-4f06-4aa5-a02a-ec5306445d33",
                    "uri" : "DGMOMGLSYMPD.momWareHouseId_MomWareHouseId_MomWarehouseName",
                    "idField" : "id",
                    "valueField" : "id",
                    "textField" : "momWarehouseName",
                    "displayType" : "List",
                    "enableExtendLoadMethod" : true,
                    "enableFullTree" : false,
                    "loadTreeDataType" : "default",
                    "multiSelect" : false,
                    "enableCascade" : false,
                    "cascadeStatus" : "enable",
                    "expandLevel" : -1,
                    "className" : "",
                    "nosearch" : false,
                    "displayFields" : "",
                    "clearFields" : "",
                    "editable" : false,
                    "pageList" : "10,20,30,50",
                    "pageSize" : 20,
                    "dialogTitle" : "",
                    "panelHeight" : null,
                    "panelWidth" : null,
                    "quickSelect" : {
                      "enable" : false,
                      "showItemsCount" : 10,
                      "formatter" : null,
                      "showMore" : true
                    },
                    "conditions" : [ ],
                    "mapFields" : "{'id':'momWareHouseId.momWareHouseId','momWarehouseHead.momWarehouseHead_Name':'momWareHouseId.momWareHouseId_MomWarehouseName'}"
                  }
                }, {
                  "id" : "3123c4df-9a99-4aad-aa05-080433ad816c",
                  "labelCode" : "MomWareHouseId.MomWareHouseId_MomWarehouseCode",
                  "code" : "MomWarehouseCode",
                  "name" : "仓库编码",
                  "control" : {
                    "id" : "3123c4df-9a99-4aad-aa05-080433ad816c",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "2b3dc4fc-c566-43e6-b220-7e8105b0b0ad",
                  "labelCode" : "MomWareHouseId.MomWareHouseId_MomWarehouseHead",
                  "code" : "MomWarehouseHead",
                  "name" : "仓库负责人",
                  "control" : {
                    "id" : "2b3dc4fc-c566-43e6-b220-7e8105b0b0ad",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "a3419f63-f8a2-49c4-bd93-72ad1a29b3c8",
                  "labelCode" : "MomWareHouseId.MomWareHouseId_MomAffiliatedFactory",
                  "code" : "MomAffiliatedFactory",
                  "name" : "所属工厂",
                  "control" : {
                    "id" : "a3419f63-f8a2-49c4-bd93-72ad1a29b3c8",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "0edf9c20-63cc-4d36-96b8-712e3072e04d",
                  "labelCode" : "MomWareHouseId.MomWareHouseId_MomWarehouseHead_ID",
                  "code" : "ID(MomWarehouseHead)",
                  "name" : "ID",
                  "control" : {
                    "id" : "0edf9c20-63cc-4d36-96b8-712e3072e04d",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "652c738c-1d51-42ae-82a6-cd5894c2ee95",
                  "labelCode" : "MomWareHouseId.MomWareHouseId_MomWarehouseHead_Name",
                  "code" : "Name(MomWarehouseHead)",
                  "name" : "名称",
                  "control" : {
                    "id" : "652c738c-1d51-42ae-82a6-cd5894c2ee95",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "de7b8d96-e731-4f07-903a-1a2a443d669b",
                  "labelCode" : "MomWareHouseId.MomWareHouseId_Workshopld",
                  "code" : "Workshopld",
                  "name" : "数据所属车间",
                  "control" : {
                    "id" : "de7b8d96-e731-4f07-903a-1a2a443d669b",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "548be6bd-6cf0-4c1a-b6fa-5047af483715",
                  "labelCode" : "MomWareHouseId.MomWareHouseId_MomAffiliatedFactory_ID",
                  "code" : "ID(MomAffiliatedFactory)",
                  "name" : "主键",
                  "control" : {
                    "id" : "548be6bd-6cf0-4c1a-b6fa-5047af483715",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "ec053d8a-2ab7-44ca-85f6-2393a1af74c0",
                  "labelCode" : "MomWareHouseId.MomWareHouseId_MomAffiliatedFactory_MomFactoryName",
                  "code" : "MomFactoryName(MomAffiliatedFactory)",
                  "name" : "工厂名称",
                  "control" : {
                    "id" : "ec053d8a-2ab7-44ca-85f6-2393a1af74c0",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "119acb36-80be-4e57-a13c-45521a3cec4f",
                  "labelCode" : "MomInventoryDetailsId.MomInventoryDetailsId",
                  "code" : "MomInventoryDetailsId",
                  "name" : "库存明细id",
                  "control" : {
                    "id" : "119acb36-80be-4e57-a13c-45521a3cec4f",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "f5036bda-4213-4a18-8fc3-0b2c919bc43a",
                  "labelCode" : "MomInventoryDetailsId.MomInventoryDetailsId_ID",
                  "code" : "ID",
                  "name" : "主键",
                  "control" : {
                    "id" : "f5036bda-4213-4a18-8fc3-0b2c919bc43a",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "ed96c445-4a55-4378-ac43-d17bbd91fbad",
                  "labelCode" : "MomInventoryDetailsId.MomInventoryDetailsId_MomAvailableStock",
                  "code" : "MomAvailableStock",
                  "name" : "可用库存",
                  "control" : {
                    "id" : "ed96c445-4a55-4378-ac43-d17bbd91fbad",
                    "controltype" : "number",
                    "require" : false,
                    "className" : "",
                    "textAlign" : "left",
                    "precision" : 0,
                    "isBigNumber" : false
                  }
                }, {
                  "id" : "55f0c9ae-bcd5-4dc5-b0fb-ed436fa5ed7e",
                  "labelCode" : "MomInventoryDetailsId.MomInventoryDetailsId_MomOutBoundQuantity",
                  "code" : "MomOutBoundQuantity",
                  "name" : "待出库数量",
                  "control" : {
                    "id" : "55f0c9ae-bcd5-4dc5-b0fb-ed436fa5ed7e",
                    "controltype" : "number",
                    "require" : false,
                    "className" : "",
                    "textAlign" : "left",
                    "precision" : 0,
                    "isBigNumber" : false
                  }
                }, {
                  "id" : "8c1b28ce-f4a6-469d-bb0c-7d9d853fe1de",
                  "labelCode" : "MomInventoryDetailsId.MomInventoryDetailsId_MomPhysicallnventory",
                  "code" : "MomPhysicallnventory",
                  "name" : "实物库存",
                  "control" : {
                    "id" : "8c1b28ce-f4a6-469d-bb0c-7d9d853fe1de",
                    "controltype" : "number",
                    "require" : false,
                    "className" : "",
                    "textAlign" : "left",
                    "precision" : 0,
                    "isBigNumber" : false
                  }
                }, {
                  "id" : "7a2fd8fa-bd99-4c80-a3a0-58f95665a741",
                  "labelCode" : "MomInventoryDetailsId.MomInventoryDetailsId_MomCollectibleQuantity",
                  "code" : "MomCollectibleQuantity",
                  "name" : "可领用库存",
                  "control" : {
                    "id" : "7a2fd8fa-bd99-4c80-a3a0-58f95665a741",
                    "controltype" : "number",
                    "require" : false,
                    "className" : "",
                    "textAlign" : "left",
                    "precision" : 0,
                    "isBigNumber" : false
                  }
                }, {
                  "id" : "f53d8d28-d89e-4954-9652-480c21c69836",
                  "labelCode" : "MomInventoryDetailsId.MomInventoryDetailsId_MomlnOrOutBoundId",
                  "code" : "MomlnOrOutBoundId",
                  "name" : "出入库明细id",
                  "control" : {
                    "id" : "f53d8d28-d89e-4954-9652-480c21c69836",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "02d5d9aa-95aa-4cb3-b338-b60544881482",
                  "labelCode" : "MomInventoryDetailsId.MomInventoryDetailsId_MomWarehouseId",
                  "code" : "MomWarehouseId",
                  "name" : "仓库id",
                  "control" : {
                    "id" : "02d5d9aa-95aa-4cb3-b338-b60544881482",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "db85309a-a8c0-41a4-9c74-f49118e15be9",
                  "labelCode" : "MomInventoryDetailsId.MomInventoryDetailsId_MomReservoirAreaId",
                  "code" : "MomReservoirAreaId",
                  "name" : "库区id",
                  "control" : {
                    "id" : "db85309a-a8c0-41a4-9c74-f49118e15be9",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "cd259552-ad8a-4b96-afe2-4c16499798b3",
                  "labelCode" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId",
                  "code" : "MomMaterialId",
                  "name" : "物料信息id",
                  "control" : {
                    "id" : "cd259552-ad8a-4b96-afe2-4c16499798b3",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "49c2df88-ecb3-4c21-8d9c-0bf9a1e781f5",
                  "labelCode" : "MomInventoryDetailsId.MomInventoryDetailsId_MomGoodsAllocationId",
                  "code" : "MomGoodsAllocationId",
                  "name" : "货位id",
                  "control" : {
                    "id" : "49c2df88-ecb3-4c21-8d9c-0bf9a1e781f5",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "63e4d47f-b27a-47df-a3fa-e1ce44df2727",
                  "labelCode" : "MomInventoryDetailsId.MomInventoryDetailsId_MomStartBakingTime",
                  "code" : "MomStartBakingTime",
                  "name" : "开始烘焙时间",
                  "control" : {
                    "id" : "63e4d47f-b27a-47df-a3fa-e1ce44df2727",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false,
                    "startFieldCode" : "MomStartBakingTime",
                    "endFieldCode" : "MomStartBakingTime"
                  }
                }, {
                  "id" : "fd7c3b5f-a73a-4d0d-8d03-699ee28f1ae5",
                  "labelCode" : "MomInventoryDetailsId.MomInventoryDetailsId_MomEndBakingTime",
                  "code" : "MomEndBakingTime",
                  "name" : "完成烘焙时间",
                  "control" : {
                    "id" : "fd7c3b5f-a73a-4d0d-8d03-699ee28f1ae5",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false,
                    "startFieldCode" : "MomEndBakingTime",
                    "endFieldCode" : "MomEndBakingTime"
                  }
                }, {
                  "id" : "494b1f58-ef97-4224-9377-18cd659b3ff1",
                  "labelCode" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomMaterialCode",
                  "code" : "MomMaterialCode(MomMaterialId)",
                  "name" : "物料编码",
                  "control" : {
                    "id" : "494b1f58-ef97-4224-9377-18cd659b3ff1",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "9f2bad51-c171-4167-a29a-01aa4b96d00a",
                  "labelCode" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomMaterialName",
                  "code" : "MomMaterialName(MomMaterialId)",
                  "name" : "物料名称",
                  "control" : {
                    "id" : "9f2bad51-c171-4167-a29a-01aa4b96d00a",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "518f0c99-86ed-4e3a-a1a3-ffe2a30d2177",
                  "labelCode" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomSpecifications",
                  "code" : "MomSpecifications(MomMaterialId)",
                  "name" : "规格",
                  "control" : {
                    "id" : "518f0c99-86ed-4e3a-a1a3-ffe2a30d2177",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "b99418a6-435d-4d9b-aeee-a2293472220a",
                  "labelCode" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomMark",
                  "code" : "MomMark(MomMaterialId)",
                  "name" : "牌号",
                  "control" : {
                    "id" : "b99418a6-435d-4d9b-aeee-a2293472220a",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "9fe5b6e3-c83d-4575-b848-537f0afd79cd",
                  "labelCode" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomUnit",
                  "code" : "MomUnit(MomMaterialId)",
                  "name" : "单位",
                  "control" : {
                    "id" : "9fe5b6e3-c83d-4575-b848-537f0afd79cd",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "887abb7c-ed66-402e-a4f0-c07a6bb9d7de",
                  "labelCode" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomPeriodValidity",
                  "code" : "MomPeriodValidity(MomMaterialId)",
                  "name" : "有效期",
                  "control" : {
                    "id" : "887abb7c-ed66-402e-a4f0-c07a6bb9d7de",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false,
                    "startFieldCode" : "MomPeriodValidity(MomMaterialId)",
                    "endFieldCode" : "MomPeriodValidity(MomMaterialId)"
                  }
                }, {
                  "id" : "3a730dd3-e086-4ad0-a88b-b7a10a0e939b",
                  "labelCode" : "MomInventoryDetailsId.MomInventoryDetailsId_MomWarehouse_MomWarehouseName",
                  "code" : "MomWarehouseName(MomWarehouseId)",
                  "name" : "仓库名称",
                  "control" : {
                    "id" : "3a730dd3-e086-4ad0-a88b-b7a10a0e939b",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "3517519a-8297-4530-91e4-00ad93c5d528",
                  "labelCode" : "MomInventoryDetailsId.MomInventoryDetailsId_MomWarehouse_MomWarehouseCode",
                  "code" : "MomWarehouseCode(MomWarehouseId)",
                  "name" : "仓库编码",
                  "control" : {
                    "id" : "3517519a-8297-4530-91e4-00ad93c5d528",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "52c3ce8f-d26a-4fd4-9e52-b7cfe704c513",
                  "labelCode" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomQuantity",
                  "code" : "MomQuantity(MomMaterialId)",
                  "name" : "数量",
                  "control" : {
                    "id" : "52c3ce8f-d26a-4fd4-9e52-b7cfe704c513",
                    "controltype" : "number",
                    "require" : false,
                    "className" : "",
                    "textAlign" : "left",
                    "precision" : 0,
                    "isBigNumber" : false
                  }
                }, {
                  "id" : "89046842-cecf-49d5-8df6-038a94a80aed",
                  "labelCode" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomOverdueTime",
                  "code" : "MomOverdueTime(MomMaterialId)",
                  "name" : "超期时间",
                  "control" : {
                    "id" : "89046842-cecf-49d5-8df6-038a94a80aed",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false,
                    "startFieldCode" : "MomOverdueTime(MomMaterialId)",
                    "endFieldCode" : "MomOverdueTime(MomMaterialId)"
                  }
                }, {
                  "id" : "0dda4231-c208-44e9-a096-bd5781c64dc9",
                  "labelCode" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomJobNumber",
                  "code" : "MomJobNumber(MomMaterialId)",
                  "name" : "工号",
                  "control" : {
                    "id" : "0dda4231-c208-44e9-a096-bd5781c64dc9",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "c274c616-68ad-432d-96dc-dbeeb4c78470",
                  "labelCode" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomInspectionCode",
                  "code" : "MomInspectionCode(MomMaterialId)",
                  "name" : "检验编码",
                  "control" : {
                    "id" : "c274c616-68ad-432d-96dc-dbeeb4c78470",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "684957fc-d5ff-4941-927e-e8d90fedbb31",
                  "labelCode" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomDistributionTime",
                  "code" : "MomDistributionTime(MomMaterialId)",
                  "name" : "发放时间",
                  "control" : {
                    "id" : "684957fc-d5ff-4941-927e-e8d90fedbb31",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false,
                    "startFieldCode" : "MomDistributionTime(MomMaterialId)",
                    "endFieldCode" : "MomDistributionTime(MomMaterialId)"
                  }
                }, {
                  "id" : "1834007c-4d38-407d-9ada-9292911d69a8",
                  "labelCode" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomInventoryUpperLimit",
                  "code" : "MomInventoryUpperLimit(MomMaterialId)",
                  "name" : "库存上限",
                  "control" : {
                    "id" : "1834007c-4d38-407d-9ada-9292911d69a8",
                    "controltype" : "number",
                    "require" : false,
                    "className" : "",
                    "textAlign" : "left",
                    "precision" : 0,
                    "isBigNumber" : false
                  }
                }, {
                  "id" : "172fe4d4-30df-49df-b00f-7fbcae3bc2b5",
                  "labelCode" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomInventoryLowerLimit",
                  "code" : "MomInventoryLowerLimit(MomMaterialId)",
                  "name" : "库存下限",
                  "control" : {
                    "id" : "172fe4d4-30df-49df-b00f-7fbcae3bc2b5",
                    "controltype" : "number",
                    "require" : false,
                    "className" : "",
                    "textAlign" : "left",
                    "precision" : 0,
                    "isBigNumber" : false
                  }
                }, {
                  "id" : "1c862c24-b4b8-4dcf-b066-64c89ca2a944",
                  "labelCode" : "MomInventoryDetailsId.MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation",
                  "code" : "MomGoodsAllocation(MomGoodsAllocationId)",
                  "name" : "货位",
                  "control" : {
                    "id" : "1c862c24-b4b8-4dcf-b066-64c89ca2a944",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "5ebf5621-b2d5-4dc2-829c-e409db392ba7",
                  "labelCode" : "MomInventoryState",
                  "code" : "MomInventoryState",
                  "name" : "盘点状态",
                  "control" : {
                    "id" : "5ebf5621-b2d5-4dc2-829c-e409db392ba7",
                    "controltype" : "dropdown",
                    "require" : false,
                    "valueType" : "1",
                    "enumValues" : [ {
                      "name" : "未盘点",
                      "value" : "0"
                    }, {
                      "name" : "盘点中",
                      "value" : "1"
                    }, {
                      "name" : "已完成",
                      "value" : "2"
                    } ],
                    "className" : "",
                    "multiSelect" : false,
                    "panelHeight" : null,
                    "idField" : "value",
                    "textField" : "name",
                    "uri" : ""
                  }
                }, {
                  "id" : "0f53ae17-cbd0-415b-b9b5-2dd85c02e3d8",
                  "labelCode" : "MomCreateEdit.CreatedBy",
                  "code" : "CreatedBy",
                  "name" : "创建人",
                  "control" : {
                    "id" : "0f53ae17-cbd0-415b-b9b5-2dd85c02e3d8",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "0f53ae17-1961-459e-8e08-c613ea144d1c",
                  "labelCode" : "MomCreateEdit.CreatedOn",
                  "code" : "CreatedOn",
                  "name" : "创建时间",
                  "control" : {
                    "id" : "0f53ae17-1961-459e-8e08-c613ea144d1c",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false,
                    "startFieldCode" : "CreatedOn",
                    "endFieldCode" : "CreatedOn"
                  }
                }, {
                  "id" : "0f53ae17-db7d-4441-a911-2d11ca7e8a44",
                  "labelCode" : "MomCreateEdit.LastChangedBy",
                  "code" : "LastChangedBy",
                  "name" : "最后修改人",
                  "control" : {
                    "id" : "0f53ae17-db7d-4441-a911-2d11ca7e8a44",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "0f53ae17-495b-4f29-a8fa-30644dd72fe6",
                  "labelCode" : "MomCreateEdit.LastChangedOn",
                  "code" : "LastChangedOn",
                  "name" : "最后修改时间",
                  "control" : {
                    "id" : "0f53ae17-495b-4f29-a8fa-30644dd72fe6",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false,
                    "startFieldCode" : "LastChangedOn",
                    "endFieldCode" : "LastChangedOn"
                  }
                }, {
                  "id" : "6b747487-e8f2-4b41-924a-524296ae664d",
                  "labelCode" : "MomDataState",
                  "code" : "MomDataState",
                  "name" : "数据状态（0：有效 1：无效）",
                  "control" : {
                    "id" : "6b747487-e8f2-4b41-924a-524296ae664d",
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
                } ],
                "presetFieldConfigs" : [ {
                  "id" : "4cc0690f-4220-4e25-8afd-c8cf0caa75e4",
                  "labelCode" : "MomTaskCode",
                  "code" : "MomTaskCode",
                  "name" : "任务编号",
                  "control" : {
                    "id" : "4cc0690f-4220-4e25-8afd-c8cf0caa75e4",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "2f21225e-9853-42c6-8559-70fb98dea5d1",
                  "labelCode" : "MomWareHouseId.MomWareHouseId_MomWarehouseName",
                  "code" : "MomWarehouseName",
                  "name" : "仓库名称",
                  "control" : {
                    "id" : "2f21225e-9853-42c6-8559-70fb98dea5d1",
                    "controltype" : "help",
                    "require" : false,
                    "helpId" : "4a786305-4f06-4aa5-a02a-ec5306445d33",
                    "uri" : "DGMOMGLSYMPD.momWareHouseId_MomWareHouseId_MomWarehouseName",
                    "idField" : "id",
                    "valueField" : "id",
                    "textField" : "momWarehouseName",
                    "displayType" : "List",
                    "enableExtendLoadMethod" : true,
                    "enableFullTree" : false,
                    "loadTreeDataType" : "default",
                    "multiSelect" : false,
                    "enableCascade" : false,
                    "cascadeStatus" : "enable",
                    "expandLevel" : -1,
                    "className" : "",
                    "nosearch" : false,
                    "displayFields" : "",
                    "clearFields" : "",
                    "editable" : false,
                    "pageList" : "10,20,30,50",
                    "pageSize" : 20,
                    "dialogTitle" : "",
                    "panelHeight" : null,
                    "panelWidth" : null,
                    "quickSelect" : {
                      "enable" : false,
                      "showItemsCount" : 10,
                      "formatter" : null,
                      "showMore" : true
                    },
                    "conditions" : [ ],
                    "mapFields" : "{'id':'momWareHouseId.momWareHouseId','momWarehouseHead.momWarehouseHead_Name':'momWareHouseId.momWareHouseId_MomWarehouseName'}"
                  }
                }, {
                  "id" : "5ebf5621-b2d5-4dc2-829c-e409db392ba7",
                  "labelCode" : "MomInventoryState",
                  "code" : "MomInventoryState",
                  "name" : "盘点状态",
                  "control" : {
                    "id" : "5ebf5621-b2d5-4dc2-829c-e409db392ba7",
                    "controltype" : "dropdown",
                    "require" : false,
                    "valueType" : "1",
                    "enumValues" : [ {
                      "name" : "未盘点",
                      "value" : "0"
                    }, {
                      "name" : "盘点中",
                      "value" : "1"
                    }, {
                      "name" : "已完成",
                      "value" : "2"
                    } ],
                    "className" : "",
                    "multiSelect" : false,
                    "panelHeight" : null,
                    "idField" : "value",
                    "textField" : "name",
                    "uri" : ""
                  }
                } ],
                "formId" : "DGMOMGLSYMPDRW",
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
                    "html" : "<span class=\"f-title-icon f-text-orna-manage\"><i class=\"f-icon f-icon-page-title-administer\"></i></span><h4 class=\"f-title-text\">{{'title'|lang:lang:'盘点任务'}}</h4>"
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
                    "click" : "rootviewmodelopenDialog1",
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
                    "click" : "rootviewmodelopenDialog2",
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
                "id" : "modalcontainer_2776",
                "type" : "ModalContainer",
                "appearance" : null,
                "visible" : true,
                "contentType" : "form",
                "externalCmp" : "DGMOMGLSYMPDWH-uzyb-component",
                "url" : null,
                "useIsolateJs" : false,
                "component" : "DGMOMGLSYMPDWH-uzyb-component-DGMOMGLSYMPDWH-root-component"
              }, {
                "id" : "data-grid-component-ref",
                "type" : "ComponentRef",
                "component" : "data-grid-component",
                "visible" : true
              }, {
                "id" : "modalcontainer_0593",
                "type" : "ModalContainer",
                "appearance" : null,
                "visible" : true,
                "contentType" : "form",
                "externalCmp" : "DGMOMGLHQYPDMXForm-kr2r-component",
                "url" : null,
                "useIsolateJs" : false,
                "component" : "DGMOMGLHQYPDMXForm-kr2r-component-DGMOMGLHQYPDMXForm-root-component"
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
              "dataSource" : "dgmomglsympds",
              "fields" : [ {
                "id" : "momTaskCode_4cc0690f_ifr7",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "任务编号",
                "captionTemplate" : null,
                "dataField" : "momTaskCode",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momTaskCode",
                  "field" : "4cc0690f-4220-4e25-8afd-c8cf0caa75e4",
                  "fullPath" : "MomTaskCode"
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
                "enableFilter" : true,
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
                "id" : "momReservoirArea_MomReservoirArea_MomReservoirAreaName_190d6812_16po",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "库区名称",
                "binding" : {
                  "type" : "Form",
                  "path" : "momReservoirArea_MomReservoirArea_MomReservoirAreaName",
                  "field" : "190d6812-8c94-441e-85ca-f5b158eb735e",
                  "fullPath" : "MomReservoirArea.MomReservoirArea_MomReservoirAreaName"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momReservoirArea.momReservoirArea_MomReservoirAreaName",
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
                "id" : "momWareHouseId_MomWareHouseId_MomWarehouseName_2f21225e_t519",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "仓库名称",
                "captionTemplate" : null,
                "dataField" : "momWareHouseId.momWareHouseId_MomWarehouseName",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momWareHouseId_MomWareHouseId_MomWarehouseName",
                  "field" : "2f21225e-9853-42c6-8559-70fb98dea5d1",
                  "fullPath" : "MomWareHouseId.MomWareHouseId_MomWarehouseName"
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
                "enableFilter" : true,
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
                "id" : "momInventoryState_5ebf5621_mvku",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "盘点状态",
                "captionTemplate" : null,
                "dataField" : "momInventoryState",
                "dataType" : "enum",
                "binding" : {
                  "type" : "Form",
                  "path" : "momInventoryState",
                  "field" : "5ebf5621-b2d5-4dc2-829c-e409db392ba7",
                  "fullPath" : "MomInventoryState"
                },
                "enumData" : [ {
                  "name" : "未盘点",
                  "value" : "0"
                }, {
                  "name" : "盘点中",
                  "value" : "1"
                }, {
                  "name" : "已完成",
                  "value" : "2"
                }, {
                  "value" : "3",
                  "name" : "提交待审核"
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
                "enableFilter" : true,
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
                "id" : "momWareProcess_0e2c3bde_r0gc",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "盘点进度",
                "binding" : {
                  "type" : "Form",
                  "path" : "momWareProcess",
                  "field" : "0e2c3bde-2de6-4bbf-b967-ea5553bfd34e",
                  "fullPath" : "MomWareProcess"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momWareProcess",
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
                "id" : "version_9bdfd234_53t8",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "时间",
                "binding" : {
                  "type" : "Form",
                  "path" : "version",
                  "field" : "9bdfd234-bc39-4c6e-9869-783246c9e04c",
                  "fullPath" : "Version"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "version",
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
                  "dateFormat" : "yyyy-MM-dd"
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
                "localizationType" : "DateTime"
              }, {
                "id" : "momDesignatedPeopleName_30124fee_4jyj",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "指定人员名称",
                "binding" : {
                  "type" : "Form",
                  "path" : "momDesignatedPeopleName",
                  "field" : "30124fee-20e0-4b1a-94a0-00dbcf50ed76",
                  "fullPath" : "MomDesignatedPeopleName"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momDesignatedPeopleName",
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
              "enableFilterRow" : true,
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
              "enableCommandColumn" : "custom",
              "onEditClicked" : "",
              "onDeleteClicked" : "",
              "commandColumnWidth" : 180,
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
              "customCommandColumnTempl" : "<div class=\"f-btn-group \">\r\n\r\n\t<div class=\"btn-group-sm btn-group f-btn-group-links\">\r\n        <button (click)=\"this.viewModel.datagridcomponentviewmodeltableopen1()\" class=\"btn-link btn ng-star-inserted\">查看</button>\r\n\t\t<!-- <button (click)=\"this.viewModel.datagridcomponentviewmodelinventoryover1()\" class=\"btn-link btn ng-star-inserted\">结束盘点</button> -->\r\n\t\t<button (click)=\"this.viewModel.datagridPassthrough1()\" class=\"btn-link btn ng-star-inserted\">审核通过</button>\r\n\t\t<button (click)=\"this.viewModel.datagridReject1()\" class=\"btn-link btn ng-star-inserted\">驳回</button>        \r\n\t</div>\r\n</div>"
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
          }, {
            "host" : "61d0ffbc-0e71-44ff-9343-0804d85fe0aa",
            "handler" : "RemoveRows"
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
          "id" : "622b5a66-ea4e-4b29-a9ba-7fa59622aafa",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLHQYPD/bo-dgmomglhqypd-front/metadata/components",
          "name" : "DialogController.webcmd",
          "refedHandlers" : [ {
            "host" : "050fdf46-af49-4e1f-a63f-f4b1273a41a4",
            "handler" : "openDialog"
          }, {
            "host" : "25e55b57-c4b7-4b54-ae2d-e9e0e5f32f25",
            "handler" : "openDialog"
          }, {
            "host" : "1c707767-f527-4c97-8697-14ed84b73ac4",
            "handler" : "openDialog"
          } ],
          "code" : "DialogController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        }, {
          "id" : "842cd6e6-920a-450b-8c45-fd9f0326354a",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLHQYPD/bo-dgmomglhqypd-front/metadata/components",
          "name" : "DGMOMGLSYMPDRW_frm_Controller.webcmd",
          "refedHandlers" : [ {
            "host" : "44babbec-168a-4a93-8059-382037fa65fe",
            "handler" : "inventoryover"
          }, {
            "host" : "c0b4d576-c13b-4ac7-9947-6d9134e23aa5",
            "handler" : "tableopen"
          }, {
            "host" : "38766f58-bca0-4ea3-8273-e23b52b3d4b3",
            "handler" : "reject"
          }, {
            "host" : "cba53d43-11ce-483d-99a1-821e77e16ec9",
            "handler" : "passthrough"
          } ],
          "code" : "DGMOMGLSYMPDRW_frm_Controller",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYPD.DGMOMGLHQYPD.Front"
        } ],
        "serviceRefs" : [ ],
        "projectName" : "bo-dgmomglhqypd-front",
        "showType" : "page",
        "toolbar" : {
          "items" : { },
          "configs" : { }
        },
        "declarations" : {
          "events" : [ ],
          "commands" : [ {
            "code" : "load",
            "name" : "加载",
            "command" : "Load1",
            "path" : "root-viewmodel.Load1",
            "componentId" : "root-component"
          } ],
          "states" : [ ]
        },
        "subscriptions" : [ {
          "sourceComponent" : "DGMOMGLSYMPDWH-uzyb-component",
          "subscribeOn" : "saveclick",
          "targetComponent" : "DGMOMGLSYMPDRW",
          "invoke" : "load",
          "invokeComponentId" : "root-component",
          "paramMappings" : [ ]
        }, {
          "sourceComponent" : "DGMOMGLSYMPDWH-uzyb-component",
          "subscribeOn" : "editsaveclick",
          "targetComponent" : "DGMOMGLSYMPDRW",
          "invoke" : "load",
          "invokeComponentId" : "root-component",
          "paramMappings" : [ ]
        } ],
        "extraImports" : [ ],
        "expressions" : [ ],
        "metadataId" : "6f3ca016-15c0-45ef-9d5b-691bdc9064e8",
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
                "id" : "050fdf46-af49-4e1f-a63f-f4b1273a41a4",
                "label" : "rootviewmodelopenDialog1",
                "name" : "弹出窗口1",
                "handlerName" : "openDialog",
                "params" : [ {
                  "name" : "config",
                  "shownName" : "模态框配置",
                  "value" : "{\"width\":\"1200\",\"height\":\"800\",\"cancelChanges\":true,\"title\":\"\"}",
                  "defaultValue" : null
                }, {
                  "name" : "modalId",
                  "shownName" : "模态框内的组件",
                  "value" : "modalcontainer_2776",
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
                "id" : "1c707767-f527-4c97-8697-14ed84b73ac4",
                "label" : "rootviewmodelopenDialog2",
                "name" : "弹出窗口2",
                "handlerName" : "openDialog",
                "params" : [ {
                  "name" : "config",
                  "shownName" : "模态框配置",
                  "value" : "{\"width\":\"1200\",\"height\":\"800\",\"cancelChanges\":true,\"title\":\"盘点明细\"}",
                  "defaultValue" : null
                }, {
                  "name" : "modalId",
                  "shownName" : "模态框内的组件",
                  "value" : "modalcontainer_2776",
                  "defaultValue" : null
                }, {
                  "name" : "params",
                  "shownName" : "传递给弹框的表单变量",
                  "value" : "{\"action\":\"LoadAndEdit1\",\"id\":\"{DATA~/#{root-component}/id}\"}",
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
                "id" : "61d0ffbc-0e71-44ff-9343-0804d85fe0aa",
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
                  "value" : "Load1"
                }, {
                  "name" : "refreshCommandFrameId",
                  "shownName" : "目标组件",
                  "value" : ""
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
          "id" : "DGMOMGLSYMPDWH-uzyb-component",
          "uri" : "f295e66e-eb5f-4a7a-8f36-1ecbf888dc5d",
          "name" : "盘点任务维护",
          "code" : "DGMOMGLSYMPDWH",
          "fileName" : "DGMOMGLSYMPDWH.frm",
          "filePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYPD/bo-dgmomglhqypd-front/metadata/components",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYPD.DGMOMGLHQYPD.Front",
          "declarations" : {
            "events" : [ {
              "code" : "saveclick",
              "name" : "点击保存",
              "event" : "click",
              "path" : "root-component.root-layout.page-header.header-nav.page-header-toolbar.button-save",
              "params" : [ ],
              "type" : "controlEvent"
            }, {
              "code" : "editsaveclick",
              "name" : "编辑点击保存",
              "event" : "click",
              "path" : "root-component.root-layout.page-header.header-nav.page-header-toolbar.toolBarItem-e33n",
              "params" : [ ],
              "type" : "controlEvent"
            } ],
            "commands" : [ ],
            "states" : [ ]
          },
          "type" : "ModalContainer",
          "containerId" : "modalcontainer_2776",
          "useIsolateJs" : false,
          "projectName" : "bo-dgmomglhqypd-front",
          "serviceUnitPath" : "DGMOMPT/DGMOMGL",
          "contentType" : "form"
        }, {
          "id" : "DGMOMGLHQYPDMXForm-kr2r-component",
          "uri" : "3aefe5f5-ae6a-4348-9bd9-d445ac7ef3c8",
          "name" : "盘点明细表单",
          "code" : "DGMOMGLHQYPDMXForm",
          "fileName" : "DGMOMGLHQYPDMXForm.frm",
          "filePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYPD/bo-dgmomglhqypd-front/metadata/components",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYPD.DGMOMGLHQYPD.Front",
          "declarations" : {
            "events" : [ ],
            "commands" : [ ],
            "states" : [ ]
          },
          "type" : "ModalContainer",
          "containerId" : "modalcontainer_0593",
          "useIsolateJs" : false,
          "projectName" : "bo-dgmomglhqypd-front",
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
    },
    "CreationDate" : null
  },
  "ExtendRule" : null,
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYPD/bo-dgmomglhqypd-front/metadata/components",
  "ExtendProperty" : "",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}