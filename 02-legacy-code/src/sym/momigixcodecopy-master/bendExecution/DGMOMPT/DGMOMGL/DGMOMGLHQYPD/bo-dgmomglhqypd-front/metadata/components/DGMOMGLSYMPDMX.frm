{
  "Header" : {
    "Code" : "DGMOMGLSYMPDMX",
    "Type" : "Form",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYPD.DGMOMGLHQYPD.Front",
    "CertId" : null,
    "Name" : "盘点任务明细",
    "FileName" : "DGMOMGLSYMPDMX.frm",
    "BizobjectID" : "ae9f1123-c4cc-495a-a600-379f0f159a2c",
    "Language" : null,
    "Extendable" : false,
    "ID" : "4f10dc74-d641-4c9a-b3c0-e430fbcb6354",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "5cb18288-fcdc-43ce-9d44-557ddcf798f6",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYPD.DGMOMGLHQYPD.Front",
      "Code" : "DGMOMGLSYMPDMX.frm",
      "Name" : "DGMOMGLSYMPDMX.frm",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "ae9f1123-c4cc-495a-a600-379f0f159a2c"
    }
  } ],
  "Content" : {
    "code" : null,
    "name" : null,
    "Id" : "4f10dc74-d641-4c9a-b3c0-e430fbcb6354",
    "Contents" : {
      "module" : {
        "id" : "DGMOMGLSYMPDMX",
        "code" : "DGMOMGLSYMPDMX",
        "name" : "盘点任务明细",
        "caption" : "盘点任务明细",
        "type" : "Module",
        "creator" : "sym",
        "creationDate" : "2023-10-04T10:06:23.259Z",
        "updateVersion" : "191104",
        "showTitle" : true,
        "bootstrap" : "list-template",
        "templateId" : "list-template",
        "schemas" : [ {
          "eapiId" : "42e075ad-a174-4f61-b048-3cf35a3256f2",
          "eapiCode" : "DGMOMGLSYMPDMXVO",
          "eapiName" : "盘点任务明细vo",
          "eapiNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYPD.DGMOMGLHQYPD.Front",
          "voPath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYPD/bo-dgmomglhqypd-front/metadata/bff",
          "voNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYPD.DGMOMGLHQYPD.Front",
          "name" : "盘点任务明细vo",
          "id" : "edc19a8d-0281-49e4-b4d3-86a916896155",
          "sourceType" : "vo",
          "entities" : [ {
            "name" : "盘点任务明细",
            "id" : "d60f1a03-98b3-4dfb-adca-5d0d2afb051e",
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
                "id" : "231ce527-d7af-4355-913a-83169443da2e",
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
                "originalId" : "231ce527-d7af-4355-913a-83169443da2e"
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
                "id" : "cca7a3f9-5b88-4e42-8635-fda170c140b2",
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
                "originalId" : "cca7a3f9-5b88-4e42-8635-fda170c140b2"
              }, {
                "$type" : "ComplexField",
                "name" : "库存明细id",
                "id" : "ac3549e0-53ba-45a1-82bd-111fd7a4f495",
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
                    "id" : "7f21a312-6ff1-4863-b95c-8fa22674d134",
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
                    "originalId" : "7f21a312-6ff1-4863-b95c-8fa22674d134"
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
                    "id" : "c4dff2e1-e478-43dc-b734-497c985e1f57",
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
                    "originalId" : "c4dff2e1-e478-43dc-b734-497c985e1f57"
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
                    "id" : "2ca6d857-7ed3-4a17-ac55-ce5e5dfa4e42",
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
                    "originalId" : "2ca6d857-7ed3-4a17-ac55-ce5e5dfa4e42"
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
                    "id" : "9407ca00-6f0c-4321-a0b4-9ea06887ee1c",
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
                    "originalId" : "9407ca00-6f0c-4321-a0b4-9ea06887ee1c"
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
                    "id" : "782f2edb-9d27-4d8b-8d4f-8b367ac71d33",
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
                    "originalId" : "782f2edb-9d27-4d8b-8d4f-8b367ac71d33"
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
                    "id" : "221efcc0-bc0b-4387-b4ac-23c708886888",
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
                    "originalId" : "221efcc0-bc0b-4387-b4ac-23c708886888"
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
                    "id" : "5df8dfb2-153a-418c-951d-18847b0fcd55",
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
                    "originalId" : "5df8dfb2-153a-418c-951d-18847b0fcd55"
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
                    "id" : "6936ec54-50f6-418a-b950-3560f22755b7",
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
                    "originalId" : "6936ec54-50f6-418a-b950-3560f22755b7"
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
                    "id" : "6b7cc574-4150-4c6a-8f04-e0e674c90711",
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
                    "originalId" : "6b7cc574-4150-4c6a-8f04-e0e674c90711"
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
                    "id" : "6b683d7f-f72f-41ca-b080-23ce773c2b4a",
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
                    "originalId" : "6b683d7f-f72f-41ca-b080-23ce773c2b4a"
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
                    "id" : "8f8be8ed-72ac-44d5-bb5a-1efb429af67f",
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
                    "originalId" : "8f8be8ed-72ac-44d5-bb5a-1efb429af67f"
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
                    "id" : "7ca9bcfa-ff5e-464d-9ac9-d92c624f3f83",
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
                    "originalId" : "7ca9bcfa-ff5e-464d-9ac9-d92c624f3f83"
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
                    "id" : "e90948e4-2335-4abd-aa8e-ec8bc4a20542",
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
                    "originalId" : "e90948e4-2335-4abd-aa8e-ec8bc4a20542"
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
                    "id" : "339fe032-0642-4389-84e0-79db254c151f",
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
                    "originalId" : "339fe032-0642-4389-84e0-79db254c151f"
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
                    "id" : "df610fdf-169a-4012-90dc-71265f5eec2e",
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
                    "originalId" : "df610fdf-169a-4012-90dc-71265f5eec2e"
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
                    "id" : "04339534-01f2-4514-9cae-ae8e5d4dbb22",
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
                    "originalId" : "04339534-01f2-4514-9cae-ae8e5d4dbb22"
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
                    "id" : "c9d90772-c313-430a-9469-36667fcc8196",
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
                    "originalId" : "c9d90772-c313-430a-9469-36667fcc8196"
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
                    "id" : "4348ebd8-6637-44e6-b77c-fc6fb8505bd3",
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
                    "originalId" : "4348ebd8-6637-44e6-b77c-fc6fb8505bd3"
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
                    "id" : "0eed7a21-87bb-428a-a4db-f7f9af771afe",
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
                    "originalId" : "0eed7a21-87bb-428a-a4db-f7f9af771afe"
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
                    "id" : "d689db5d-faa1-4408-818f-787e4994dc38",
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
                    "originalId" : "d689db5d-faa1-4408-818f-787e4994dc38"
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
                    "id" : "9149fa34-fbc2-4abb-83ff-005dd15b4b74",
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
                    "originalId" : "9149fa34-fbc2-4abb-83ff-005dd15b4b74"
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
                    "id" : "ae1a0960-5f93-4a76-b05d-37b3f5c0be2c",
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
                    "originalId" : "ae1a0960-5f93-4a76-b05d-37b3f5c0be2c"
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
                    "id" : "5e8035c5-5f2d-4fba-ac45-7e50f0983cb7",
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
                    "originalId" : "5e8035c5-5f2d-4fba-ac45-7e50f0983cb7"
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
                    "id" : "52e8ab82-1a1a-4531-90e9-91189154c69c",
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
                    "originalId" : "52e8ab82-1a1a-4531-90e9-91189154c69c"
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
                    "id" : "2b0e9601-800a-48ef-9c55-87e6939d77da",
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
                    "originalId" : "2b0e9601-800a-48ef-9c55-87e6939d77da"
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
                    "id" : "1558e9ca-d3bb-4a1e-a4e6-93608d2ea9c8",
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
                    "originalId" : "1558e9ca-d3bb-4a1e-a4e6-93608d2ea9c8"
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
                    "id" : "af17eff4-49b7-4209-8b31-72aec8faf2f6",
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
                    "originalId" : "af17eff4-49b7-4209-8b31-72aec8faf2f6"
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
                    "id" : "ca89ef6f-3ee1-41e3-97f2-75fd14e97ffe",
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
                    "originalId" : "ca89ef6f-3ee1-41e3-97f2-75fd14e97ffe",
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
                    "id" : "be9a954c-100f-45c7-bd20-28bfb6a3104e",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomPeriodValidity",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomPeriodValidity",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomPeriodValidity",
                    "code" : "MomPeriodValidity",
                    "originalId" : "be9a954c-100f-45c7-bd20-28bfb6a3104e",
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
                    "id" : "7c06ab81-2407-4f7a-8fbb-c286b5f8e56c",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 99,
                      "name" : "String"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName",
                    "code" : "MomReservoirAreaName(MomReservoirAreaId)",
                    "label" : "momInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName",
                    "originalId" : "7c06ab81-2407-4f7a-8fbb-c286b5f8e56c",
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
                    "id" : "c284c114-f2c1-40aa-8a92-3070b99954a5",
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
                    "originalId" : "c284c114-f2c1-40aa-8a92-3070b99954a5",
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
                    "id" : "af869245-470c-4bcf-8049-73a94f23d2bc",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 30,
                      "name" : "String"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaCode",
                    "code" : "MomReservoirAreaCode(MomReservoirAreaId)",
                    "label" : "momInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaCode",
                    "originalId" : "af869245-470c-4bcf-8049-73a94f23d2bc",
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
                "originalId" : "ac3549e0-53ba-45a1-82bd-111fd7a4f495"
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
                "id" : "df169cd4-ba48-4a89-abba-d9c857a1de17",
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
                "originalId" : "df169cd4-ba48-4a89-abba-d9c857a1de17"
              }, {
                "$type" : "ComplexField",
                "name" : "操作人员",
                "id" : "405b84f5-2f99-4d71-af0a-c05094e12985",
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
                    "id" : "d2264ff9-d0dd-4e29-bd27-2349c316a228",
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
                    "originalId" : "d2264ff9-d0dd-4e29-bd27-2349c316a228"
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
                    "id" : "eeb563d2-7c04-43f6-8e8b-3501d3e7cae3",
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
                    "originalId" : "eeb563d2-7c04-43f6-8e8b-3501d3e7cae3"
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
                    "id" : "7b392d84-8d96-42e4-b20c-8f778a22ee14",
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
                    "originalId" : "7b392d84-8d96-42e4-b20c-8f778a22ee14"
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
                "originalId" : "405b84f5-2f99-4d71-af0a-c05094e12985"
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
                "id" : "379cb292-e652-465c-a700-c85faad8cab9",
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
                "originalId" : "379cb292-e652-465c-a700-c85faad8cab9"
              }, {
                "$type" : "ComplexField",
                "name" : "数据新增和更新的人和时间",
                "id" : "e1949232-cd10-4aa1-b444-17e0dcf9ac1e",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "AdministrativeInfoE194",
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
                    "id" : "e1949232-cbd0-415b-b9b5-2dd85c02e3d8",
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
                    "id" : "e1949232-1961-459e-8e08-c613ea144d1c",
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
                    "id" : "e1949232-db7d-4441-a911-2d11ca7e8a44",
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
                    "id" : "e1949232-495b-4f29-a8fa-30644dd72fe6",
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
                "originalId" : "e1949232-cd10-4aa1-b444-17e0dcf9ac1e"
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
                "id" : "4cfdb75f-a503-438a-8b81-509244ec3afb",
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
                "originalId" : "4cfdb75f-a503-438a-8b81-509244ec3afb"
              }, {
                "$type" : "ComplexField",
                "name" : "申领出入库信息",
                "id" : "58db3843-7e46-4e69-b9a3-a93513e6ae12",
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
                    "name" : "申领出入库信息",
                    "id" : "e9f863cc-e8c7-4a6c-9785-380282d5b44e",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomSLCRKMX.MomSLCRKMX",
                    "bindingField" : "momSLCRKMX",
                    "bindingPath" : "momSLCRKMX.momSLCRKMX",
                    "code" : "MomSLCRKMX",
                    "originalId" : "e9f863cc-e8c7-4a6c-9785-380282d5b44e",
                    "label" : "momSLCRKMX"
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
                    "id" : "19e34ac1-88ff-417d-9c1e-833a0116b4e3",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomSLCRKMX.MomSLCRKMX_ID",
                    "bindingField" : "momSLCRKMX_MomSLCRKMX_ID",
                    "bindingPath" : "momSLCRKMX.momSLCRKMX_ID",
                    "code" : "ID",
                    "originalId" : "19e34ac1-88ff-417d-9c1e-833a0116b4e3",
                    "label" : "momSLCRKMX_ID"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "上级对象主键",
                    "id" : "60b34982-78e1-4947-a04b-5221e24f65eb",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomSLCRKMX.MomSLCRKMX_ParentID",
                    "bindingField" : "momSLCRKMX_MomSLCRKMX_ParentID",
                    "bindingPath" : "momSLCRKMX.momSLCRKMX_ParentID",
                    "code" : "ParentID",
                    "originalId" : "60b34982-78e1-4947-a04b-5221e24f65eb",
                    "label" : "momSLCRKMX_ParentID"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "物料id",
                    "id" : "8d6f09ac-aabc-43b6-9a3e-15c3780e8168",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomSLCRKMX.MomSLCRKMX_MomMaterialId",
                    "bindingField" : "momSLCRKMX_MomSLCRKMX_MomMaterialId",
                    "bindingPath" : "momSLCRKMX.momSLCRKMX_MomMaterialId",
                    "code" : "MomMaterialId",
                    "originalId" : "8d6f09ac-aabc-43b6-9a3e-15c3780e8168",
                    "label" : "momSLCRKMX_MomMaterialId"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "require" : false,
                    "name" : "出入库数量",
                    "id" : "f5ed92df-3801-40a9-840d-ee9c1e010f88",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 0,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 0
                    },
                    "path" : "MomSLCRKMX.MomSLCRKMX_MomQuantity",
                    "bindingField" : "momSLCRKMX_MomSLCRKMX_MomQuantity",
                    "bindingPath" : "momSLCRKMX.momSLCRKMX_MomQuantity",
                    "code" : "MomQuantity",
                    "originalId" : "f5ed92df-3801-40a9-840d-ee9c1e010f88",
                    "label" : "momSLCRKMX_MomQuantity"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "出入库货位",
                    "id" : "d8600814-5a5f-4cfd-b8bb-2ebbad39e612",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomSLCRKMX.MomSLCRKMX_MomGoodsAllocation",
                    "bindingField" : "momSLCRKMX_MomSLCRKMX_MomGoodsAllocation",
                    "bindingPath" : "momSLCRKMX.momSLCRKMX_MomGoodsAllocation",
                    "code" : "MomGoodsAllocation",
                    "originalId" : "d8600814-5a5f-4cfd-b8bb-2ebbad39e612",
                    "label" : "momSLCRKMX_MomGoodsAllocation"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "备注",
                    "id" : "c3e473d2-1a37-40af-bc95-2c35db4884fc",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 4000,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomSLCRKMX.MomSLCRKMX_MomWorkOrderRemarks",
                    "bindingField" : "momSLCRKMX_MomSLCRKMX_MomWorkOrderRemarks",
                    "bindingPath" : "momSLCRKMX.momSLCRKMX_MomWorkOrderRemarks",
                    "code" : "MomWorkOrderRemarks",
                    "originalId" : "c3e473d2-1a37-40af-bc95-2c35db4884fc",
                    "label" : "momSLCRKMX_MomWorkOrderRemarks"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "require" : false,
                    "name" : "可用库存",
                    "id" : "d7aaf249-0001-4105-a7d9-985d07f627f4",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 0,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 0
                    },
                    "path" : "MomSLCRKMX.MomSLCRKMX_MomAvailableStock",
                    "bindingField" : "momSLCRKMX_MomSLCRKMX_MomAvailableStock",
                    "bindingPath" : "momSLCRKMX.momSLCRKMX_MomAvailableStock",
                    "code" : "MomAvailableStock",
                    "originalId" : "d7aaf249-0001-4105-a7d9-985d07f627f4",
                    "label" : "momSLCRKMX_MomAvailableStock"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "出入库货区",
                    "id" : "b4892b88-224a-4815-a93a-a768570ea257",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomSLCRKMX.MomSLCRKMX_MomReservoirArea",
                    "bindingField" : "momSLCRKMX_MomSLCRKMX_MomReservoirArea",
                    "bindingPath" : "momSLCRKMX.momSLCRKMX_MomReservoirArea",
                    "code" : "MomReservoirArea",
                    "originalId" : "b4892b88-224a-4815-a93a-a768570ea257",
                    "label" : "momSLCRKMX_MomReservoirArea"
                  } ],
                  "entities" : [ ],
                  "primary" : "momSLCRKMX",
                  "name" : "DGMOMGLLJJCKGLSLCRKE9f8",
                  "displayName" : "申领出入库信息"
                },
                "path" : "MomSLCRKMX",
                "bindingField" : "momSLCRKMX",
                "bindingPath" : "momSLCRKMX",
                "code" : "MomSLCRKMX",
                "originalId" : "58db3843-7e46-4e69-b9a3-a93513e6ae12",
                "label" : "momSLCRKMX"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "NumericBox"
                },
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "name" : "盈亏数",
                "id" : "6e878594-4743-4f89-9250-1ef82be38705",
                "type" : {
                  "$type" : "NumericType",
                  "length" : 18,
                  "name" : "Number",
                  "displayName" : "数字",
                  "precision" : 2
                },
                "path" : "ProfitLossFigures",
                "bindingField" : "profitLossFigures",
                "bindingPath" : "profitLossFigures",
                "code" : "ProfitLossFigures",
                "label" : "profitLossFigures",
                "originalId" : "6e878594-4743-4f89-9250-1ef82be38705"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "NumericBox"
                },
                "require" : false,
                "name" : "实物库存",
                "id" : "1b6179b3-a19b-4744-baab-59456533816e",
                "type" : {
                  "$type" : "NumericType",
                  "displayName" : "数字",
                  "length" : 18,
                  "name" : "Number",
                  "precision" : 2
                },
                "path" : "MomPhysicalInventory",
                "label" : "momPhysicalInventory",
                "code" : "MomPhysicalInventory",
                "originalId" : "1b6179b3-a19b-4744-baab-59456533816e",
                "bindingField" : "momPhysicalInventory",
                "bindingPath" : "momPhysicalInventory"
              } ],
              "entities" : [ ],
              "primary" : "id",
              "name" : "DGMOMGLSYMPDMX",
              "displayName" : "盘点任务明细"
            },
            "code" : "DGMOMGLSYMPDMX",
            "label" : "dgmomglsympdmxs"
          } ],
          "code" : "DGMOMGLSYMPDMXVO",
          "variables" : [ ],
          "extendProperties" : {
            "enableStdTimeFormat" : true
          },
          "sourceUri" : "api/dgmompt/dgmomgl/v1.0/DGMOMGLSYMPDMXVO"
        } ],
        "states" : [ ],
        "contents" : [ ],
        "stateMachines" : [ {
          "id" : "DGMOMGLSYMPDMX_state_machine",
          "name" : "盘点任务明细_frm",
          "uri" : "b30217cd-047b-440a-a31f-6f0ffb686c15",
          "code" : "DGMOMGLSYMPDMX_frm",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYPD.DGMOMGLHQYPD.Front"
        } ],
        "viewmodels" : [ {
          "id" : "root-viewmodel",
          "code" : "root-viewmodel",
          "name" : "盘点任务明细",
          "fields" : [ ],
          "stateMachine" : "DGMOMGLSYMPDMX_state_machine",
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
            "id" : "19887d6f-4f66-4a1e-9970-f830fb1feca4",
            "code" : "toolBarItemClick",
            "name" : "报溢报损点击事件",
            "params" : [ ],
            "handlerName" : "toolBarItemClick",
            "cmpId" : "2e68aa07-7078-4724-965d-85b3716579fa",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "a7828a4f-437e-49de-a8b7-06873a0244e9",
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
            "id" : "b409881f-6e5f-400a-aaac-9580117b2df0",
            "code" : "mainId",
            "name" : "主表id",
            "defaultValue" : "",
            "type" : "String",
            "category" : "remote"
          } ],
          "bindTo" : "/",
          "enableUnifiedSession" : false
        }, {
          "id" : "data-grid-component-viewmodel",
          "code" : "data-grid-component-viewmodel",
          "name" : "盘点任务明细",
          "fields" : [ {
            "type" : "Form",
            "id" : "9407ca00-6f0c-4321-a0b4-9ea06887ee1c",
            "fieldName" : "momInventoryDetailsId_MomInventoryDetailsId_MomPhysicallnventory",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "339fe032-0642-4389-84e0-79db254c151f",
            "fieldName" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialCode",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "df610fdf-169a-4012-90dc-71265f5eec2e",
            "fieldName" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "04339534-01f2-4514-9cae-ae8e5d4dbb22",
            "fieldName" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomSpecifications",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "c9d90772-c313-430a-9469-36667fcc8196",
            "fieldName" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMark",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "af17eff4-49b7-4209-8b31-72aec8faf2f6",
            "fieldName" : "momInventoryDetailsId_MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "df169cd4-ba48-4a89-abba-d9c857a1de17",
            "fieldName" : "momInventoryNumber",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "minValue" : 0
              }
            },
            "valueChanging" : null,
            "valueChanged" : null
          }, {
            "type" : "Form",
            "id" : "7b392d84-8d96-42e4-b20c-8f778a22ee14",
            "fieldName" : "momEmployeeId_MomEmployeeId_Name",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "操作人员",
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "379cb292-e652-465c-a700-c85faad8cab9",
            "fieldName" : "momInventoryTime",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : false
            }
          }, {
            "type" : "Form",
            "id" : "ca89ef6f-3ee1-41e3-97f2-75fd14e97ffe",
            "fieldName" : "momInventoryDetailsId_MomInventoryDetailsId_MomInspectionCode",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "be9a954c-100f-45c7-bd20-28bfb6a3104e",
            "fieldName" : "momInventoryDetailsId_MomInventoryDetailsId_MomPeriodValidity",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "6e878594-4743-4f89-9250-1ef82be38705",
            "fieldName" : "profitLossFigures",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "minValue" : null
              }
            }
          }, {
            "type" : "Form",
            "id" : "7c06ab81-2407-4f7a-8fbb-c286b5f8e56c",
            "fieldName" : "momInventoryDetailsId_MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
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
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "2fd7c8ad-d9a3-4f98-b37e-a5774047fbc0",
            "code" : "momInventoryNumberFieldValueChanged",
            "name" : "盘点数量绑定字段值变化后事件",
            "params" : [ {
              "name" : "pdsl",
              "shownName" : "pdsl",
              "value" : "{DATA~/#{data-grid-component}/momInventoryNumber}"
            }, {
              "name" : "kucun",
              "shownName" : "kucun",
              "value" : "{DATA~/#{data-grid-component}/momInventoryDetailsId/momInventoryDetailsId_MomPhysicallnventory}"
            } ],
            "handlerName" : "momInventoryNumberFieldValueChanged",
            "cmpId" : "2e68aa07-7078-4724-965d-85b3716579fa",
            "isInvalid" : true,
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
              "class" : "f-page f-page-is-managelist "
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
                    "html" : "<span class=\"f-title-icon f-text-orna-manage\"><i class=\"f-icon f-icon-page-title-administer\"></i></span><h4 class=\"f-title-text\">{{'title'|lang:lang:'盘点任务明细'}}</h4>"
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
                  }, {
                    "id" : "toolBarItem-drpk",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : false,
                    "text" : "报溢报损",
                    "items" : [ ],
                    "visible" : false,
                    "click" : "toolBarItemClick",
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
                    "id" : "toolBarItem-r9oa",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : false,
                    "text" : "按钮",
                    "items" : [ ],
                    "visible" : true,
                    "click" : "",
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
              "dataSource" : "dgmomglsympdmxs",
              "fields" : [ {
                "id" : "momInventoryDetailsId_MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation_af17eff4_jt0r",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "货位",
                "captionTemplate" : null,
                "dataField" : "momInventoryDetailsId.momInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momInventoryDetailsId_MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation",
                  "field" : "af17eff4-49b7-4209-8b31-72aec8faf2f6",
                  "fullPath" : "MomInventoryDetailsId.MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momInventoryDetailsId_MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation_af17eff4_9fxi",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "货位",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momInventoryDetailsId_MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation",
                    "field" : "af17eff4-49b7-4209-8b31-72aec8faf2f6"
                  },
                  "readonly" : false,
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
                  "path" : "momInventoryDetailsId.momInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation",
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
                "id" : "momInventoryDetailsId_MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName_7c06ab81_8zyo",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "库区名称",
                "binding" : {
                  "type" : "Form",
                  "path" : "momInventoryDetailsId_MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName",
                  "field" : "7c06ab81-2407-4f7a-8fbb-c286b5f8e56c",
                  "fullPath" : "MomInventoryDetailsId.MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momInventoryDetailsId.momInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName",
                "dataType" : "string",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momInventoryDetailsId_MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName_7c06ab81_4lmr",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "库区名称",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momInventoryDetailsId_MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName",
                    "field" : "7c06ab81-2407-4f7a-8fbb-c286b5f8e56c",
                    "fullPath" : "MomInventoryDetailsId.MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName"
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
                  "path" : "momInventoryDetailsId.momInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName",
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
                "id" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialCode_339fe032_aoh2",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "物料编码",
                "captionTemplate" : null,
                "dataField" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomMaterialCode",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialCode",
                  "field" : "339fe032-0642-4389-84e0-79db254c151f",
                  "fullPath" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomMaterialCode"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialCode_339fe032_t1k5",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "物料编码",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialCode",
                    "field" : "339fe032-0642-4389-84e0-79db254c151f"
                  },
                  "readonly" : false,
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
                  "path" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomMaterialCode",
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
                "id" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName_df610fdf_ahsg",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "物料名称",
                "captionTemplate" : null,
                "dataField" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomMaterialName",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName",
                  "field" : "df610fdf-169a-4012-90dc-71265f5eec2e",
                  "fullPath" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomMaterialName"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName_df610fdf_57ve",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "物料名称",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName",
                    "field" : "df610fdf-169a-4012-90dc-71265f5eec2e"
                  },
                  "readonly" : false,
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
                  "path" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomMaterialName",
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
                "id" : "momInventoryDetailsId_MomInventoryDetailsId_MomInspectionCode_ca89ef6f_fowj",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "检验编码",
                "binding" : {
                  "type" : "Form",
                  "path" : "momInventoryDetailsId_MomInventoryDetailsId_MomInspectionCode",
                  "field" : "ca89ef6f-3ee1-41e3-97f2-75fd14e97ffe",
                  "fullPath" : "MomInventoryDetailsId.MomInventoryDetailsId_MomInspectionCode"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momInventoryDetailsId.momInventoryDetailsId_MomInspectionCode",
                "dataType" : "string",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momInventoryDetailsId_MomInventoryDetailsId_MomInspectionCode_ca89ef6f_bduf",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "检验编码",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momInventoryDetailsId_MomInventoryDetailsId_MomInspectionCode",
                    "field" : "ca89ef6f-3ee1-41e3-97f2-75fd14e97ffe",
                    "fullPath" : "MomInventoryDetailsId.MomInventoryDetailsId_MomInspectionCode"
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
                  "path" : "momInventoryDetailsId.momInventoryDetailsId_MomInspectionCode",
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
                "id" : "momInventoryDetailsId_MomInventoryDetailsId_MomPeriodValidity_be9a954c_6fqc",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "有效期",
                "binding" : {
                  "type" : "Form",
                  "path" : "momInventoryDetailsId_MomInventoryDetailsId_MomPeriodValidity",
                  "field" : "be9a954c-100f-45c7-bd20-28bfb6a3104e",
                  "fullPath" : "MomInventoryDetailsId.MomInventoryDetailsId_MomPeriodValidity"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momInventoryDetailsId.momInventoryDetailsId_MomPeriodValidity",
                "dataType" : "datetime",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momInventoryDetailsId_MomInventoryDetailsId_MomPeriodValidity_be9a954c_lpqs",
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
                    "path" : "momInventoryDetailsId_MomInventoryDetailsId_MomPeriodValidity",
                    "field" : "be9a954c-100f-45c7-bd20-28bfb6a3104e",
                    "fullPath" : "MomInventoryDetailsId.MomInventoryDetailsId_MomPeriodValidity"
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
                  "path" : "momInventoryDetailsId.momInventoryDetailsId_MomPeriodValidity",
                  "localizationType" : "DateTime",
                  "format" : "'yyyy-MM-dd'",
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
                "id" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomSpecifications_04339534_ui48",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "规格",
                "captionTemplate" : null,
                "dataField" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomSpecifications",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomSpecifications",
                  "field" : "04339534-01f2-4514-9cae-ae8e5d4dbb22",
                  "fullPath" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomSpecifications"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomSpecifications_04339534_wo42",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "规格",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomSpecifications",
                    "field" : "04339534-01f2-4514-9cae-ae8e5d4dbb22"
                  },
                  "readonly" : false,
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
                  "path" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomSpecifications",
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
                "id" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMark_c9d90772_it4j",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "牌号",
                "captionTemplate" : null,
                "dataField" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomMark",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMark",
                  "field" : "c9d90772-c313-430a-9469-36667fcc8196",
                  "fullPath" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomMark"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMark_c9d90772_94f9",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "牌号",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMark",
                    "field" : "c9d90772-c313-430a-9469-36667fcc8196"
                  },
                  "readonly" : false,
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
                  "path" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomMark",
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
                "id" : "momInventoryDetailsId_MomInventoryDetailsId_MomPhysicallnventory_9407ca00_d6vs",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "实物库存",
                "captionTemplate" : null,
                "dataField" : "momInventoryDetailsId.momInventoryDetailsId_MomPhysicallnventory",
                "dataType" : "number",
                "binding" : {
                  "type" : "Form",
                  "path" : "momInventoryDetailsId_MomInventoryDetailsId_MomPhysicallnventory",
                  "field" : "9407ca00-6f0c-4321-a0b4-9ea06887ee1c",
                  "fullPath" : "MomInventoryDetailsId.MomInventoryDetailsId_MomPhysicallnventory"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momInventoryDetailsId_MomInventoryDetailsId_MomPhysicallnventory_9407ca00_u9r8",
                  "type" : "NumericBox",
                  "titleSourceType" : "static",
                  "title" : "实物库存",
                  "controlSource" : "Farris",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momInventoryDetailsId_MomInventoryDetailsId_MomPhysicallnventory",
                    "field" : "9407ca00-6f0c-4321-a0b4-9ea06887ee1c"
                  },
                  "readonly" : false,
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
                  "showZero" : true,
                  "showButton" : true,
                  "path" : "momInventoryDetailsId.momInventoryDetailsId_MomPhysicallnventory",
                  "localization" : false,
                  "enableAppend" : false,
                  "inputAppendType" : "button",
                  "inputAppendDisabled" : false,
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
                  "type" : "number",
                  "precision" : 2,
                  "thousand" : ",",
                  "decimal" : "."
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
                "captionTipStyler" : ""
              }, {
                "id" : "momInventoryNumber_df169cd4_1azr",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "盘点数量",
                "captionTemplate" : null,
                "dataField" : "momInventoryNumber",
                "dataType" : "number",
                "binding" : {
                  "type" : "Form",
                  "path" : "momInventoryNumber",
                  "field" : "df169cd4-ba48-4a89-abba-d9c857a1de17",
                  "fullPath" : "MomInventoryNumber"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momInventoryNumber_df169cd4_o4x0",
                  "type" : "NumericBox",
                  "titleSourceType" : "static",
                  "title" : "盘点数量",
                  "controlSource" : "Farris",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momInventoryNumber",
                    "field" : "df169cd4-ba48-4a89-abba-d9c857a1de17"
                  },
                  "readonly" : false,
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "textAlign" : "left",
                  "precisionSourceType" : "static",
                  "precision" : 2,
                  "validation" : null,
                  "maxValue" : null,
                  "minValue" : 0,
                  "step" : 0.01,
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
                  "showZero" : true,
                  "showButton" : true,
                  "path" : "momInventoryNumber",
                  "localization" : false,
                  "enableAppend" : false,
                  "inputAppendType" : "button",
                  "inputAppendDisabled" : false,
                  "autoHeight" : false,
                  "maxHeight" : 500,
                  "updateOn" : "blur",
                  "fieldValueChanging" : null,
                  "fieldValueChanged" : null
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
                  "type" : "number",
                  "precision" : 2,
                  "thousand" : ",",
                  "decimal" : "."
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
                "id" : "profitLossFigures_6e878594_dtcv",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "盈亏数",
                "binding" : {
                  "type" : "Form",
                  "path" : "profitLossFigures",
                  "field" : "6e878594-4743-4f89-9250-1ef82be38705",
                  "fullPath" : "ProfitLossFigures"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "profitLossFigures",
                "dataType" : "number",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "profitLossFigures_6e878594_h37a",
                  "type" : "NumericBox",
                  "titleSourceType" : "static",
                  "title" : "盈亏数",
                  "controlSource" : "Farris",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "profitLossFigures",
                    "field" : "6e878594-4743-4f89-9250-1ef82be38705",
                    "fullPath" : "ProfitLossFigures"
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
                  "step" : 0.01,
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
                  "path" : "profitLossFigures",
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
                "id" : "momEmployeeId_MomEmployeeId_Name_7b392d84_h2md",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "操作人员",
                "captionTemplate" : null,
                "dataField" : "momEmployeeId.momEmployeeId_Name",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momEmployeeId_MomEmployeeId_Name",
                  "field" : "7b392d84-8d96-42e4-b20c-8f778a22ee14",
                  "fullPath" : "MomEmployeeId.MomEmployeeId_Name"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momEmployeeId_MomEmployeeId_Name_7b392d84_nh5z",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "操作人员",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momEmployeeId_MomEmployeeId_Name",
                    "field" : "7b392d84-8d96-42e4-b20c-8f778a22ee14"
                  },
                  "readonly" : false,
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
                  "path" : "momEmployeeId.momEmployeeId_Name",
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
                "id" : "momInventoryTime_379cb292_7lej",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "盘点时间",
                "captionTemplate" : null,
                "dataField" : "momInventoryTime",
                "dataType" : "datetime",
                "binding" : {
                  "type" : "Form",
                  "path" : "momInventoryTime",
                  "field" : "379cb292-e652-465c-a700-c85faad8cab9",
                  "fullPath" : "MomInventoryTime"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momInventoryTime_379cb292_mw4a",
                  "type" : "DateBox",
                  "titleSourceType" : "static",
                  "title" : "盘点时间",
                  "controlSource" : "Farris",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momInventoryTime",
                    "field" : "379cb292-e652-465c-a700-c85faad8cab9"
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
                  "path" : "momInventoryTime",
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
          "id" : "2e68aa07-7078-4724-965d-85b3716579fa",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLHQYPD/bo-dgmomglhqypd-front/metadata/components",
          "name" : "DGMOMGLSYMPDMX_frm_Controller.webcmd",
          "refedHandlers" : [ {
            "host" : "19887d6f-4f66-4a1e-9970-f830fb1feca4",
            "handler" : "toolBarItemClick"
          }, {
            "host" : "2fd7c8ad-d9a3-4f98-b37e-a5774047fbc0",
            "handler" : "momInventoryNumberFieldValueChanged"
          } ],
          "code" : "DGMOMGLSYMPDMX_frm_Controller",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYPD.DGMOMGLHQYPD.Front"
        }, {
          "id" : "54bddc89-5f7e-4b91-9c45-80dd6606cfe9",
          "path" : "igix/Web/WebCmp/bo-webcmp/metadata/webcmd/data-commands",
          "name" : "LoadCommands.webcmd",
          "refedHandlers" : [ {
            "host" : "a7828a4f-437e-49de-a8b7-06873a0244e9",
            "handler" : "Filter"
          } ],
          "code" : "LoadCommands",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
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
          "commands" : [ ],
          "states" : [ ]
        },
        "subscriptions" : [ ],
        "extraImports" : [ ],
        "expressions" : [ {
          "fieldId" : "7b392d84-8d96-42e4-b20c-8f778a22ee14",
          "expression" : [ {
            "id" : "7b392d84-8d96-42e4-b20c-8f778a22ee14_compute",
            "type" : "compute",
            "value" : "{\"expr\":\"DefaultFunction.GetSessionValue(\\\"UserName\\\")\",\"sexpr\":\"\"}"
          } ]
        }, {
          "fieldId" : "379cb292-e652-465c-a700-c85faad8cab9",
          "expression" : [ {
            "id" : "379cb292-e652-465c-a700-c85faad8cab9_compute",
            "type" : "compute",
            "value" : "{\"expr\":\"DefaultFunction.GetSessionValue(\\\"CurrentDateTime\\\")\",\"sexpr\":\"\"}"
          } ]
        }, {
          "fieldId" : "6e878594-4743-4f89-9250-1ef82be38705",
          "expression" : [ {
            "id" : "6e878594-4743-4f89-9250-1ef82be38705_compute",
            "type" : "compute",
            "value" : "{\"expr\":\"DGMOMGLSYMPDMX.momInventoryNumber-DGMOMGLSYMPDMX.momInventoryDetailsId.momInventoryDetailsId_MomPhysicallnventory\",\"sexpr\":\"\"}"
          } ]
        }, {
          "fieldId" : "df169cd4-ba48-4a89-abba-d9c857a1de17",
          "expression" : [ {
            "id" : "df169cd4-ba48-4a89-abba-d9c857a1de17_compute",
            "type" : "compute",
            "value" : "{\"expr\":\"DGMOMGLSYMPDMX.profitLossFigures=DGMOMGLSYMPDMX.momInventoryNumber-DGMOMGLSYMPDMX.momInventoryDetailsId.momInventoryDetailsId_MomPhysicallnventory\",\"sexpr\":\"\"}"
          } ]
        } ],
        "metadataId" : "4f10dc74-d641-4c9a-b3c0-e430fbcb6354",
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
                "id" : "9a011b2d-27e3-4e8f-b86d-46c58e5abffe",
                "label" : "Remove1",
                "name" : "删除当前数据",
                "handlerName" : "Remove",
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
            "id" : "toolBarItem-drpk",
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
                "id" : "19887d6f-4f66-4a1e-9970-f830fb1feca4",
                "label" : "toolBarItemClick",
                "name" : "报溢报损点击事件",
                "handlerName" : "toolBarItemClick",
                "params" : [ ],
                "cmpId" : "2e68aa07-7078-4724-965d-85b3716579fa",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "2e68aa07-7078-4724-965d-85b3716579fa",
                "label" : "DGMOMGLSYMPDMX_frm_Controller",
                "name" : "盘点任务明细_frm_Controller"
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
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYPD/bo-dgmomglhqypd-front/metadata/components",
  "ExtendProperty" : "",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}