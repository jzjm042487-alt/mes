{
  "Header" : {
    "Code" : "MoveStoreWH",
    "Type" : "Form",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMLJEJKLJCRK.DGMOMGLFGMLJEJKLJCRK.Front",
    "CertId" : null,
    "Name" : "移库弹窗",
    "FileName" : "MoveStoreWH.frm",
    "BizobjectID" : "e4ca6269-6433-35bc-95bc-65eabfc962d4",
    "Language" : null,
    "Extendable" : false,
    "ID" : "6b2d9910-00e1-4a76-9d52-9341c9f05322",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "8b739700-74c1-443d-b15f-d6ba265d1d9f",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMLJEJKLJCRK.DGMOMGLFGMLJEJKLJCRK.Front",
      "Code" : "MoveStoreWH.frm",
      "Name" : "MoveStoreWH.frm",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "e4ca6269-6433-35bc-95bc-65eabfc962d4"
    }
  } ],
  "Content" : {
    "code" : null,
    "name" : null,
    "Id" : "6b2d9910-00e1-4a76-9d52-9341c9f05322",
    "Contents" : {
      "module" : {
        "id" : "MoveStoreWH",
        "code" : "MoveStoreWH",
        "name" : "移库弹窗",
        "caption" : "移库弹窗",
        "type" : "Module",
        "creator" : "hqy",
        "creationDate" : "2023-10-19T03:45:06.341Z",
        "updateVersion" : "191104",
        "showTitle" : true,
        "bootstrap" : "card-fill-in-form-template",
        "templateId" : "card-fill-in-form-template",
        "schemas" : [ {
          "eapiId" : "1c54841e-cc70-4bc2-9d30-22ec70e4a76c",
          "eapiCode" : "MoveStoreWH_frm",
          "eapiName" : "移库弹窗_frm",
          "eapiNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMLJEJKLJCRK.DGMOMGLFGMLJEJKLJCRK.Front",
          "voPath" : "DGMOMPT/DGMOMGL/DGMOMGLFGMLJEJKLJCRK/bo-dgmomglfgmljejkljcrk-front/metadata/components",
          "voNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMLJEJKLJCRK.DGMOMGLFGMLJEJKLJCRK.Front",
          "entities" : [ {
            "type" : {
              "$type" : "EntityType",
              "entities" : [ ],
              "fields" : [ {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "require" : true,
                "defaultValue" : "",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "id" : "07709a61-7641-43b7-a875-bf29df9c3fb2",
                "path" : "ID",
                "originalId" : "07709a61-7641-43b7-a875-bf29df9c3fb2",
                "label" : "id",
                "code" : "ID",
                "bindingPath" : "id",
                "bindingField" : "id",
                "name" : "主键"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "readonly" : false,
                "require" : false,
                "defaultValue" : "",
                "type" : {
                  "$type" : "DateTimeType",
                  "displayName" : "日期时间",
                  "name" : "DateTime"
                },
                "id" : "71574edd-d248-45dc-9408-1557c9663485",
                "path" : "Version",
                "originalId" : "71574edd-d248-45dc-9408-1557c9663485",
                "label" : "version",
                "code" : "Version",
                "bindingPath" : "version",
                "bindingField" : "version",
                "name" : "版本"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "require" : false,
                "defaultValue" : "",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "id" : "105cc611-913c-4872-bbe1-661804c02294",
                "path" : "MomTaskId",
                "originalId" : "105cc611-913c-4872-bbe1-661804c02294",
                "label" : "momTaskId",
                "code" : "MomTaskId",
                "bindingPath" : "momTaskId",
                "bindingField" : "momTaskId",
                "name" : "任务编号"
              }, {
                "$type" : "ComplexField",
                "type" : {
                  "$type" : "EntityType",
                  "entities" : [ ],
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "id" : "35de9fa4-3420-439d-bfb4-290dc71080a0",
                    "path" : "MomWarehouseId.MomWarehouseId",
                    "originalId" : "35de9fa4-3420-439d-bfb4-290dc71080a0",
                    "label" : "momWarehouseId",
                    "code" : "MomWarehouseId",
                    "bindingPath" : "momWarehouseId.momWarehouseId",
                    "bindingField" : "momWarehouseId",
                    "name" : "入库仓库id"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "id" : "1d3b8b47-2767-4cdc-9987-79ad21ddc238",
                    "path" : "MomWarehouseId.MomWarehouseId_ID",
                    "originalId" : "1d3b8b47-2767-4cdc-9987-79ad21ddc238",
                    "label" : "momWarehouseId_ID",
                    "code" : "ID",
                    "bindingPath" : "momWarehouseId.momWarehouseId_ID",
                    "bindingField" : "momWarehouseId_MomWarehouseId_ID",
                    "name" : "主键"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 100,
                      "name" : "String"
                    },
                    "id" : "d60fecf1-2fbf-4477-b6f0-fa8843b02c9d",
                    "path" : "MomWarehouseId.MomWarehouseId_MomWarehouseName",
                    "originalId" : "d60fecf1-2fbf-4477-b6f0-fa8843b02c9d",
                    "label" : "momWarehouseId_MomWarehouseName",
                    "code" : "MomWarehouseName",
                    "bindingPath" : "momWarehouseId.momWarehouseId_MomWarehouseName",
                    "bindingField" : "momWarehouseId_MomWarehouseId_MomWarehouseName",
                    "name" : "仓库名称"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 30,
                      "name" : "String"
                    },
                    "id" : "8339f63e-3e0f-4691-9d27-0fe077b2e919",
                    "path" : "MomWarehouseId.MomWarehouseId_MomWarehouseCode",
                    "originalId" : "8339f63e-3e0f-4691-9d27-0fe077b2e919",
                    "label" : "momWarehouseId_MomWarehouseCode",
                    "code" : "MomWarehouseCode",
                    "bindingPath" : "momWarehouseId.momWarehouseId_MomWarehouseCode",
                    "bindingField" : "momWarehouseId_MomWarehouseId_MomWarehouseCode",
                    "name" : "仓库编码"
                  } ],
                  "primary" : "momWarehouseId",
                  "displayName" : "仓库信息",
                  "name" : "DGMOMGLLJJCKGLCKXX35de"
                },
                "id" : "cbc053e2-5e43-42a8-84de-bb84ca58170e",
                "path" : "MomWarehouseId",
                "originalId" : "cbc053e2-5e43-42a8-84de-bb84ca58170e",
                "label" : "momWarehouseId",
                "code" : "MomWarehouseId",
                "bindingPath" : "momWarehouseId",
                "bindingField" : "momWarehouseId",
                "name" : "入库仓库id"
              }, {
                "$type" : "ComplexField",
                "type" : {
                  "$type" : "EntityType",
                  "entities" : [ ],
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "id" : "437125c6-729c-46e7-9766-b303b8ad7aab",
                    "path" : "MomProductionPlan.MomProductionPlan",
                    "originalId" : "437125c6-729c-46e7-9766-b303b8ad7aab",
                    "label" : "momProductionPlan",
                    "code" : "MomProductionPlan",
                    "bindingPath" : "momProductionPlan.momProductionPlan",
                    "bindingField" : "momProductionPlan",
                    "name" : "生产计划id"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "id" : "3a70ccef-d9f0-4683-870f-420c7c2b19c7",
                    "path" : "MomProductionPlan.MomProductionPlan_ID",
                    "originalId" : "3a70ccef-d9f0-4683-870f-420c7c2b19c7",
                    "label" : "momProductionPlan_ID",
                    "code" : "ID",
                    "bindingPath" : "momProductionPlan.momProductionPlan_ID",
                    "bindingField" : "momProductionPlan_MomProductionPlan_ID",
                    "name" : "主键"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "id" : "b4a9ef4d-ee04-4c8a-ac4d-561400dded5b",
                    "path" : "MomProductionPlan.MomProductionPlan_momJobNumber",
                    "originalId" : "b4a9ef4d-ee04-4c8a-ac4d-561400dded5b",
                    "label" : "momProductionPlan_momJobNumber",
                    "code" : "momJobNumber",
                    "bindingPath" : "momProductionPlan.momProductionPlan_momJobNumber",
                    "bindingField" : "momProductionPlan_MomProductionPlan_momJobNumber",
                    "name" : "工号"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "id" : "2cb5ac15-0aa2-42fa-8994-81fec76ec762",
                    "path" : "MomProductionPlan.MomProductionPlan_momPartsDrawingNumber",
                    "originalId" : "2cb5ac15-0aa2-42fa-8994-81fec76ec762",
                    "label" : "momProductionPlan_momPartsDrawingNumber",
                    "code" : "momPartsDrawingNumber",
                    "bindingPath" : "momProductionPlan.momProductionPlan_momPartsDrawingNumber",
                    "bindingField" : "momProductionPlan_MomProductionPlan_momPartsDrawingNumber",
                    "name" : "部件图号"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "id" : "2b8a3529-6b50-4e8b-b75c-e4d729345a2b",
                    "path" : "MomProductionPlan.MomProductionPlan_momPartsDrawingName",
                    "originalId" : "2b8a3529-6b50-4e8b-b75c-e4d729345a2b",
                    "label" : "momProductionPlan_momPartsDrawingName",
                    "code" : "momPartsDrawingName",
                    "bindingPath" : "momProductionPlan.momProductionPlan_momPartsDrawingName",
                    "bindingField" : "momProductionPlan_MomProductionPlan_momPartsDrawingName",
                    "name" : "部件名称"
                  } ],
                  "primary" : "momProductionPlan",
                  "displayName" : "生产管理",
                  "name" : "DGMOMGLCLFSCGL4371"
                },
                "id" : "e02fb1c5-d332-44ba-9dca-3a5d737fba20",
                "path" : "MomProductionPlan",
                "originalId" : "e02fb1c5-d332-44ba-9dca-3a5d737fba20",
                "label" : "momProductionPlan",
                "code" : "MomProductionPlan",
                "bindingPath" : "momProductionPlan",
                "bindingField" : "momProductionPlan",
                "name" : "生产计划id"
              }, {
                "$type" : "ComplexField",
                "type" : {
                  "$type" : "EntityType",
                  "entities" : [ ],
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "id" : "7f9332da-b9aa-4645-955b-c39777302ed9",
                    "path" : "MomPartList.MomPartList",
                    "originalId" : "7f9332da-b9aa-4645-955b-c39777302ed9",
                    "label" : "momPartList",
                    "code" : "MomPartList",
                    "bindingPath" : "momPartList.momPartList",
                    "bindingField" : "momPartList",
                    "name" : "零件清单id"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "id" : "6555351b-9616-47c1-9f72-ef899614ad53",
                    "path" : "MomPartList.MomPartList_ID",
                    "originalId" : "6555351b-9616-47c1-9f72-ef899614ad53",
                    "label" : "momPartList_ID",
                    "code" : "ID",
                    "bindingPath" : "momPartList.momPartList_ID",
                    "bindingField" : "momPartList_MomPartList_ID",
                    "name" : "主键"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "id" : "62f7da4a-f397-41ad-8631-964824168047",
                    "path" : "MomPartList.MomPartList_Drawing",
                    "originalId" : "62f7da4a-f397-41ad-8631-964824168047",
                    "label" : "momPartList_Drawing",
                    "code" : "Drawing",
                    "bindingPath" : "momPartList.momPartList_Drawing",
                    "bindingField" : "momPartList_MomPartList_Drawing",
                    "name" : "图号(零件图)"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "id" : "0c8fb02a-e930-40c2-819a-c05bd335eb75",
                    "path" : "MomPartList.MomPartList_CompCode",
                    "originalId" : "0c8fb02a-e930-40c2-819a-c05bd335eb75",
                    "label" : "momPartList_CompCode",
                    "code" : "CompCode",
                    "bindingPath" : "momPartList.momPartList_CompCode",
                    "bindingField" : "momPartList_MomPartList_CompCode",
                    "name" : "零件编码"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "id" : "69a62987-d012-466b-ba1d-5275c28c8926",
                    "path" : "MomPartList.MomPartList_CompName",
                    "originalId" : "69a62987-d012-466b-ba1d-5275c28c8926",
                    "label" : "momPartList_CompName",
                    "code" : "CompName",
                    "bindingPath" : "momPartList.momPartList_CompName",
                    "bindingField" : "momPartList_MomPartList_CompName",
                    "name" : "零件名称"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "id" : "ff233686-e693-4b20-9ebd-051579f6b745",
                    "path" : "MomPartList.MomPartList_Qty",
                    "originalId" : "ff233686-e693-4b20-9ebd-051579f6b745",
                    "label" : "momPartList_Qty",
                    "code" : "Qty",
                    "bindingPath" : "momPartList.momPartList_Qty",
                    "bindingField" : "momPartList_MomPartList_Qty",
                    "name" : "数量"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "id" : "ad11467d-89aa-4b28-b2da-d29025ff1bfb",
                    "path" : "MomPartList.MomPartList_Mrl",
                    "originalId" : "ad11467d-89aa-4b28-b2da-d29025ff1bfb",
                    "label" : "momPartList_Mrl",
                    "code" : "Mrl",
                    "bindingPath" : "momPartList.momPartList_Mrl",
                    "bindingField" : "momPartList_MomPartList_Mrl",
                    "name" : "材料"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "id" : "a4b2b577-3fab-4429-a636-1e3ccaf781a0",
                    "path" : "MomPartList.MomPartList_SingleWeight",
                    "originalId" : "a4b2b577-3fab-4429-a636-1e3ccaf781a0",
                    "label" : "momPartList_SingleWeight",
                    "code" : "SingleWeight",
                    "bindingPath" : "momPartList.momPartList_SingleWeight",
                    "bindingField" : "momPartList_MomPartList_SingleWeight",
                    "name" : "单重"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "id" : "d4fcb07d-7c0b-477e-b4da-1e4b614ee417",
                    "path" : "MomPartList.MomPartList_SumWeight",
                    "originalId" : "d4fcb07d-7c0b-477e-b4da-1e4b614ee417",
                    "label" : "momPartList_SumWeight",
                    "code" : "SumWeight",
                    "bindingPath" : "momPartList.momPartList_SumWeight",
                    "bindingField" : "momPartList_MomPartList_SumWeight",
                    "name" : "总重"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "id" : "9a6fc860-6d5a-4c85-abe0-f7a29d4d66cd",
                    "path" : "MomPartList.MomPartList_Diameter",
                    "originalId" : "9a6fc860-6d5a-4c85-abe0-f7a29d4d66cd",
                    "label" : "momPartList_Diameter",
                    "code" : "Diameter",
                    "bindingPath" : "momPartList.momPartList_Diameter",
                    "bindingField" : "momPartList_MomPartList_Diameter",
                    "name" : "直径"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "id" : "476769bc-6d13-47c1-b114-d755b960da13",
                    "path" : "MomPartList.MomPartList_WallThick",
                    "originalId" : "476769bc-6d13-47c1-b114-d755b960da13",
                    "label" : "momPartList_WallThick",
                    "code" : "WallThick",
                    "bindingPath" : "momPartList.momPartList_WallThick",
                    "bindingField" : "momPartList_MomPartList_WallThick",
                    "name" : "壁厚"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "id" : "258d2870-b125-4d1f-8eac-38a3f527dae2",
                    "path" : "MomPartList.MomPartList_Len",
                    "originalId" : "258d2870-b125-4d1f-8eac-38a3f527dae2",
                    "label" : "momPartList_Len",
                    "code" : "Len",
                    "bindingPath" : "momPartList.momPartList_Len",
                    "bindingField" : "momPartList_MomPartList_Len",
                    "name" : "长度"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "id" : "911908e5-4a12-495e-83ec-1049e6cbb9cd",
                    "path" : "MomPartList.MomPartList_Width",
                    "originalId" : "911908e5-4a12-495e-83ec-1049e6cbb9cd",
                    "label" : "momPartList_Width",
                    "code" : "Width",
                    "bindingPath" : "momPartList.momPartList_Width",
                    "bindingField" : "momPartList_MomPartList_Width",
                    "name" : "宽度"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "id" : "944271e2-56be-4cad-817b-4ae9ef68dbb0",
                    "path" : "MomPartList.MomPartList_Height",
                    "originalId" : "944271e2-56be-4cad-817b-4ae9ef68dbb0",
                    "label" : "momPartList_Height",
                    "code" : "Height",
                    "bindingPath" : "momPartList.momPartList_Height",
                    "bindingField" : "momPartList_MomPartList_Height",
                    "name" : "高度"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "id" : "a3729c8e-0a22-48c1-98b2-46774fc82fad",
                    "path" : "MomPartList.MomPartList_Thick",
                    "originalId" : "a3729c8e-0a22-48c1-98b2-46774fc82fad",
                    "label" : "momPartList_Thick",
                    "code" : "Thick",
                    "bindingPath" : "momPartList.momPartList_Thick",
                    "bindingField" : "momPartList_MomPartList_Thick",
                    "name" : "厚度"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "id" : "a5d5eb55-cb63-4e7c-b834-dab9209ad16d",
                    "path" : "MomPartList.MomPartList_BlankSize",
                    "originalId" : "a5d5eb55-cb63-4e7c-b834-dab9209ad16d",
                    "label" : "momPartList_BlankSize",
                    "code" : "BlankSize",
                    "bindingPath" : "momPartList.momPartList_BlankSize",
                    "bindingField" : "momPartList_MomPartList_BlankSize",
                    "name" : "下料尺寸"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "id" : "1a4c387e-99b4-4fc5-bc6a-c203a3886a61",
                    "path" : "MomPartList.MomPartList_RouteLine",
                    "originalId" : "1a4c387e-99b4-4fc5-bc6a-c203a3886a61",
                    "label" : "momPartList_RouteLine",
                    "code" : "RouteLine",
                    "bindingPath" : "momPartList.momPartList_RouteLine",
                    "bindingField" : "momPartList_MomPartList_RouteLine",
                    "name" : "工艺路线"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "id" : "f840e594-e64f-42d5-bced-6851d5768733",
                    "path" : "MomPartList.MomPartList_PlmGuige",
                    "originalId" : "f840e594-e64f-42d5-bced-6851d5768733",
                    "label" : "momPartList_PlmGuige",
                    "code" : "PlmGuige",
                    "bindingPath" : "momPartList.momPartList_PlmGuige",
                    "bindingField" : "momPartList_MomPartList_PlmGuige",
                    "name" : "PLM零件规格"
                  } ],
                  "primary" : "momPartList",
                  "displayName" : "零件清单实体",
                  "name" : "DgFgmComponent7f93"
                },
                "id" : "b46c8464-6a34-425e-b219-4323f97e86f2",
                "path" : "MomPartList",
                "originalId" : "b46c8464-6a34-425e-b219-4323f97e86f2",
                "label" : "momPartList",
                "code" : "MomPartList",
                "bindingPath" : "momPartList",
                "bindingField" : "momPartList",
                "name" : "零件清单id"
              }, {
                "$type" : "ComplexField",
                "type" : {
                  "$type" : "EntityType",
                  "entities" : [ ],
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "id" : "2da1b11c-a8fd-42e9-acd9-64dfa3dda119",
                    "path" : "MomReservoirAreaOut.MomReservoirAreaOut",
                    "originalId" : "2da1b11c-a8fd-42e9-acd9-64dfa3dda119",
                    "label" : "momReservoirAreaOut",
                    "code" : "MomReservoirAreaOut",
                    "bindingPath" : "momReservoirAreaOut.momReservoirAreaOut",
                    "bindingField" : "momReservoirAreaOut",
                    "name" : "移出库区"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "id" : "15807443-e34f-4555-940c-e923bc400ca6",
                    "path" : "MomReservoirAreaOut.MomReservoirAreaOut_ID",
                    "originalId" : "15807443-e34f-4555-940c-e923bc400ca6",
                    "label" : "momReservoirAreaOut_ID",
                    "code" : "ID",
                    "bindingPath" : "momReservoirAreaOut.momReservoirAreaOut_ID",
                    "bindingField" : "momReservoirAreaOut_MomReservoirAreaOut_ID",
                    "name" : "主键"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 99,
                      "name" : "String"
                    },
                    "id" : "55b57f02-6e78-4304-a35c-ed94accb1883",
                    "path" : "MomReservoirAreaOut.MomReservoirAreaOut_MomReservoirAreaName",
                    "originalId" : "55b57f02-6e78-4304-a35c-ed94accb1883",
                    "label" : "momReservoirAreaOut_MomReservoirAreaName",
                    "code" : "MomReservoirAreaName",
                    "bindingPath" : "momReservoirAreaOut.momReservoirAreaOut_MomReservoirAreaName",
                    "bindingField" : "momReservoirAreaOut_MomReservoirAreaOut_MomReservoirAreaName",
                    "name" : "库区名称"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 30,
                      "name" : "String"
                    },
                    "id" : "82f1a260-2eb7-4f8d-a0a7-68ced9aad8fa",
                    "path" : "MomReservoirAreaOut.MomReservoirAreaOut_MomReservoirAreaCode",
                    "originalId" : "82f1a260-2eb7-4f8d-a0a7-68ced9aad8fa",
                    "label" : "momReservoirAreaOut_MomReservoirAreaCode",
                    "code" : "MomReservoirAreaCode",
                    "bindingPath" : "momReservoirAreaOut.momReservoirAreaOut_MomReservoirAreaCode",
                    "bindingField" : "momReservoirAreaOut_MomReservoirAreaOut_MomReservoirAreaCode",
                    "name" : "库区编码"
                  } ],
                  "primary" : "momReservoirAreaOut",
                  "displayName" : "库区信息",
                  "name" : "DGMOMGLLJJCKGLKQXX2da1"
                },
                "id" : "6576d88a-cd21-4fc1-a1d4-1dcd486ccc2d",
                "path" : "MomReservoirAreaOut",
                "originalId" : "6576d88a-cd21-4fc1-a1d4-1dcd486ccc2d",
                "label" : "momReservoirAreaOut",
                "code" : "MomReservoirAreaOut",
                "bindingPath" : "momReservoirAreaOut",
                "bindingField" : "momReservoirAreaOut",
                "name" : "移出库区"
              }, {
                "$type" : "ComplexField",
                "type" : {
                  "$type" : "EntityType",
                  "entities" : [ ],
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "id" : "65df3767-dddd-4a26-8e4c-e6dc6559efcc",
                    "path" : "MomReservoirAreaIn.MomReservoirAreaIn",
                    "originalId" : "65df3767-dddd-4a26-8e4c-e6dc6559efcc",
                    "label" : "momReservoirAreaIn",
                    "code" : "MomReservoirAreaIn",
                    "bindingPath" : "momReservoirAreaIn.momReservoirAreaIn",
                    "bindingField" : "momReservoirAreaIn",
                    "name" : "移入库区"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "id" : "f5f722f6-cb94-45a0-84fd-a5e8a1ed8475",
                    "path" : "MomReservoirAreaIn.MomReservoirAreaIn_ID",
                    "originalId" : "f5f722f6-cb94-45a0-84fd-a5e8a1ed8475",
                    "label" : "momReservoirAreaIn_ID",
                    "code" : "ID",
                    "bindingPath" : "momReservoirAreaIn.momReservoirAreaIn_ID",
                    "bindingField" : "momReservoirAreaIn_MomReservoirAreaIn_ID",
                    "name" : "主键"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 99,
                      "name" : "String"
                    },
                    "id" : "e5db839c-1571-46f4-a699-517a47fd32ca",
                    "path" : "MomReservoirAreaIn.MomReservoirAreaIn_MomReservoirAreaName",
                    "originalId" : "e5db839c-1571-46f4-a699-517a47fd32ca",
                    "label" : "momReservoirAreaIn_MomReservoirAreaName",
                    "code" : "MomReservoirAreaName",
                    "bindingPath" : "momReservoirAreaIn.momReservoirAreaIn_MomReservoirAreaName",
                    "bindingField" : "momReservoirAreaIn_MomReservoirAreaIn_MomReservoirAreaName",
                    "name" : "库区名称"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 30,
                      "name" : "String"
                    },
                    "id" : "c86d186e-8669-4085-970c-0b80b65fd2c0",
                    "path" : "MomReservoirAreaIn.MomReservoirAreaIn_MomReservoirAreaCode",
                    "originalId" : "c86d186e-8669-4085-970c-0b80b65fd2c0",
                    "label" : "momReservoirAreaIn_MomReservoirAreaCode",
                    "code" : "MomReservoirAreaCode",
                    "bindingPath" : "momReservoirAreaIn.momReservoirAreaIn_MomReservoirAreaCode",
                    "bindingField" : "momReservoirAreaIn_MomReservoirAreaIn_MomReservoirAreaCode",
                    "name" : "库区编码"
                  } ],
                  "primary" : "momReservoirAreaIn",
                  "displayName" : "库区信息",
                  "name" : "DGMOMGLLJJCKGLKQXX65df"
                },
                "id" : "f84d4159-800f-4580-a567-db3fb24468ee",
                "path" : "MomReservoirAreaIn",
                "originalId" : "f84d4159-800f-4580-a567-db3fb24468ee",
                "label" : "momReservoirAreaIn",
                "code" : "MomReservoirAreaIn",
                "bindingPath" : "momReservoirAreaIn",
                "bindingField" : "momReservoirAreaIn",
                "name" : "移入库区"
              }, {
                "$type" : "ComplexField",
                "type" : {
                  "$type" : "EntityType",
                  "entities" : [ ],
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "id" : "5d145e2f-0b19-439a-b802-21bca6bb5a19",
                    "path" : "MomGoodsAllocationOut.MomGoodsAllocationOut",
                    "originalId" : "5d145e2f-0b19-439a-b802-21bca6bb5a19",
                    "label" : "momGoodsAllocationOut",
                    "code" : "MomGoodsAllocationOut",
                    "bindingPath" : "momGoodsAllocationOut.momGoodsAllocationOut",
                    "bindingField" : "momGoodsAllocationOut",
                    "name" : "移出货位"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "id" : "6088a226-928f-425c-9730-a92f7ba44e4b",
                    "path" : "MomGoodsAllocationOut.MomGoodsAllocationOut_ID",
                    "originalId" : "6088a226-928f-425c-9730-a92f7ba44e4b",
                    "label" : "momGoodsAllocationOut_ID",
                    "code" : "ID",
                    "bindingPath" : "momGoodsAllocationOut.momGoodsAllocationOut_ID",
                    "bindingField" : "momGoodsAllocationOut_MomGoodsAllocationOut_ID",
                    "name" : "主键"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 99,
                      "name" : "String"
                    },
                    "id" : "d9fe4d66-36e5-436b-8327-7fc67f9330c0",
                    "path" : "MomGoodsAllocationOut.MomGoodsAllocationOut_MomGoodsAllocation",
                    "originalId" : "d9fe4d66-36e5-436b-8327-7fc67f9330c0",
                    "label" : "momGoodsAllocationOut_MomGoodsAllocation",
                    "code" : "MomGoodsAllocation",
                    "bindingPath" : "momGoodsAllocationOut.momGoodsAllocationOut_MomGoodsAllocation",
                    "bindingField" : "momGoodsAllocationOut_MomGoodsAllocationOut_MomGoodsAllocation",
                    "name" : "货位"
                  } ],
                  "primary" : "momGoodsAllocationOut",
                  "displayName" : "货位信息",
                  "name" : "DGMOMGLLJJCKGLHWXX5d14"
                },
                "id" : "81bf92c4-659d-4633-b021-b32a18939766",
                "path" : "MomGoodsAllocationOut",
                "originalId" : "81bf92c4-659d-4633-b021-b32a18939766",
                "label" : "momGoodsAllocationOut",
                "code" : "MomGoodsAllocationOut",
                "bindingPath" : "momGoodsAllocationOut",
                "bindingField" : "momGoodsAllocationOut",
                "name" : "移出货位"
              }, {
                "$type" : "ComplexField",
                "type" : {
                  "$type" : "EntityType",
                  "entities" : [ ],
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "id" : "995083d5-db65-457b-ad76-63aefcc5e56b",
                    "path" : "MomGoodsAllocationIn.MomGoodsAllocationIn",
                    "originalId" : "995083d5-db65-457b-ad76-63aefcc5e56b",
                    "label" : "momGoodsAllocationIn",
                    "code" : "MomGoodsAllocationIn",
                    "bindingPath" : "momGoodsAllocationIn.momGoodsAllocationIn",
                    "bindingField" : "momGoodsAllocationIn",
                    "name" : "移入货位"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "id" : "08f654b9-fb5b-4bc5-94df-4a4ed440f48e",
                    "path" : "MomGoodsAllocationIn.MomGoodsAllocationIn_ID",
                    "originalId" : "08f654b9-fb5b-4bc5-94df-4a4ed440f48e",
                    "label" : "momGoodsAllocationIn_ID",
                    "code" : "ID",
                    "bindingPath" : "momGoodsAllocationIn.momGoodsAllocationIn_ID",
                    "bindingField" : "momGoodsAllocationIn_MomGoodsAllocationIn_ID",
                    "name" : "主键"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 99,
                      "name" : "String"
                    },
                    "id" : "0df5cdc1-6c26-4217-af86-49fe6bbb4d0d",
                    "path" : "MomGoodsAllocationIn.MomGoodsAllocationIn_MomGoodsAllocation",
                    "originalId" : "0df5cdc1-6c26-4217-af86-49fe6bbb4d0d",
                    "label" : "momGoodsAllocationIn_MomGoodsAllocation",
                    "code" : "MomGoodsAllocation",
                    "bindingPath" : "momGoodsAllocationIn.momGoodsAllocationIn_MomGoodsAllocation",
                    "bindingField" : "momGoodsAllocationIn_MomGoodsAllocationIn_MomGoodsAllocation",
                    "name" : "货位"
                  } ],
                  "primary" : "momGoodsAllocationIn",
                  "displayName" : "货位信息",
                  "name" : "DGMOMGLLJJCKGLHWXX9950"
                },
                "id" : "ae7a0511-04ab-483c-a58f-3d6c83541110",
                "path" : "MomGoodsAllocationIn",
                "originalId" : "ae7a0511-04ab-483c-a58f-3d6c83541110",
                "label" : "momGoodsAllocationIn",
                "code" : "MomGoodsAllocationIn",
                "bindingPath" : "momGoodsAllocationIn",
                "bindingField" : "momGoodsAllocationIn",
                "name" : "移入货位"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "require" : false,
                "defaultValue" : "",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "id" : "9b800bdb-1716-44ca-b78c-7c73dbb6dc81",
                "path" : "MomBoxNoOut",
                "originalId" : "9b800bdb-1716-44ca-b78c-7c73dbb6dc81",
                "label" : "momBoxNoOut",
                "code" : "MomBoxNoOut",
                "bindingPath" : "momBoxNoOut",
                "bindingField" : "momBoxNoOut",
                "name" : "移出箱号"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "require" : false,
                "defaultValue" : "",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "id" : "1c11cff7-ad0d-481f-bfd6-1bd2b64aa064",
                "path" : "MomBoxNoIn",
                "originalId" : "1c11cff7-ad0d-481f-bfd6-1bd2b64aa064",
                "label" : "momBoxNoIn",
                "code" : "MomBoxNoIn",
                "bindingPath" : "momBoxNoIn",
                "bindingField" : "momBoxNoIn",
                "name" : "移入箱号"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "readonly" : false,
                "require" : false,
                "defaultValue" : "",
                "type" : {
                  "$type" : "DateTimeType",
                  "displayName" : "日期时间",
                  "name" : "DateTime"
                },
                "id" : "740c37f2-c273-4e1f-b468-822ceabe4d60",
                "path" : "MomDataTime",
                "originalId" : "740c37f2-c273-4e1f-b468-822ceabe4d60",
                "label" : "momDataTime",
                "code" : "MomDataTime",
                "bindingPath" : "momDataTime",
                "bindingField" : "momDataTime",
                "name" : "移库时间"
              }, {
                "$type" : "ComplexField",
                "type" : {
                  "$type" : "ObjectType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 256,
                      "name" : "String"
                    },
                    "id" : "28e23964-cbd0-415b-b9b5-2dd85c02e3d8",
                    "path" : "MomCreateEdit.CreatedBy",
                    "originalId" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8",
                    "label" : "createdBy",
                    "code" : "CreatedBy",
                    "bindingPath" : "momCreateEdit.createdBy",
                    "bindingField" : "momCreateEdit_CreatedBy",
                    "name" : "创建人"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "DateTimeType",
                      "displayName" : "日期时间",
                      "name" : "DateTime"
                    },
                    "id" : "28e23964-1961-459e-8e08-c613ea144d1c",
                    "path" : "MomCreateEdit.CreatedOn",
                    "originalId" : "c4b07f76-1961-459e-8e08-c613ea144d1c",
                    "label" : "createdOn",
                    "code" : "CreatedOn",
                    "bindingPath" : "momCreateEdit.createdOn",
                    "bindingField" : "momCreateEdit_CreatedOn",
                    "name" : "创建时间"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 256,
                      "name" : "String"
                    },
                    "id" : "28e23964-db7d-4441-a911-2d11ca7e8a44",
                    "path" : "MomCreateEdit.LastChangedBy",
                    "originalId" : "980fa808-db7d-4441-a911-2d11ca7e8a44",
                    "label" : "lastChangedBy",
                    "code" : "LastChangedBy",
                    "bindingPath" : "momCreateEdit.lastChangedBy",
                    "bindingField" : "momCreateEdit_LastChangedBy",
                    "name" : "最后修改人"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "DateTimeType",
                      "displayName" : "日期时间",
                      "name" : "DateTime"
                    },
                    "id" : "28e23964-495b-4f29-a8fa-30644dd72fe6",
                    "path" : "MomCreateEdit.LastChangedOn",
                    "originalId" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6",
                    "label" : "lastChangedOn",
                    "code" : "LastChangedOn",
                    "bindingPath" : "momCreateEdit.lastChangedOn",
                    "bindingField" : "momCreateEdit_LastChangedOn",
                    "name" : "最后修改时间"
                  } ],
                  "name" : "AdministrativeInfo28e2",
                  "displayName" : "更新信息"
                },
                "id" : "28e23964-d7ab-4269-94cb-6f6f32187f62",
                "path" : "MomCreateEdit",
                "originalId" : "28e23964-d7ab-4269-94cb-6f6f32187f62",
                "label" : "momCreateEdit",
                "code" : "MomCreateEdit",
                "bindingPath" : "momCreateEdit",
                "bindingField" : "momCreateEdit",
                "name" : "新增和更新的人和时间"
              }, {
                "$type" : "ComplexField",
                "type" : {
                  "$type" : "EntityType",
                  "entities" : [ ],
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "id" : "32a9a412-2e6e-47ad-ae68-1dc45773f95f",
                    "path" : "MomHandledBy.MomHandledBy",
                    "originalId" : "32a9a412-2e6e-47ad-ae68-1dc45773f95f",
                    "label" : "momHandledBy",
                    "code" : "MomHandledBy",
                    "bindingPath" : "momHandledBy.momHandledBy",
                    "bindingField" : "momHandledBy",
                    "name" : "操作人员"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "id" : "37cac552-a377-4d33-81cf-8c626e7502d0",
                    "path" : "MomHandledBy.MomHandledBy_ID",
                    "originalId" : "37cac552-a377-4d33-81cf-8c626e7502d0",
                    "label" : "momHandledBy_ID",
                    "code" : "ID",
                    "bindingPath" : "momHandledBy.momHandledBy_ID",
                    "bindingField" : "momHandledBy_MomHandledBy_ID",
                    "name" : "ID"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "id" : "464521d6-b53a-4de9-a62a-0a93780a7061",
                    "path" : "MomHandledBy.MomHandledBy_Name",
                    "originalId" : "464521d6-b53a-4de9-a62a-0a93780a7061",
                    "label" : "momHandledBy_Name",
                    "code" : "Name",
                    "bindingPath" : "momHandledBy.momHandledBy_Name",
                    "bindingField" : "momHandledBy_MomHandledBy_Name",
                    "name" : "名称"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "id" : "961b59c6-de2d-46cc-9642-62602980f79a",
                    "path" : "MomHandledBy.MomHandledBy_Code",
                    "originalId" : "961b59c6-de2d-46cc-9642-62602980f79a",
                    "label" : "momHandledBy_Code",
                    "code" : "Code",
                    "bindingPath" : "momHandledBy.momHandledBy_Code",
                    "bindingField" : "momHandledBy_MomHandledBy_Code",
                    "name" : "编号"
                  } ],
                  "primary" : "momHandledBy",
                  "displayName" : "用户",
                  "name" : "GspUser32a9"
                },
                "id" : "6f974b4c-5a1f-431d-91db-edca799960a5",
                "path" : "MomHandledBy",
                "originalId" : "6f974b4c-5a1f-431d-91db-edca799960a5",
                "label" : "momHandledBy",
                "code" : "MomHandledBy",
                "bindingPath" : "momHandledBy",
                "bindingField" : "momHandledBy",
                "name" : "操作人员"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "NumericBox"
                },
                "readonly" : false,
                "require" : false,
                "defaultValue" : "",
                "type" : {
                  "$type" : "NumericType",
                  "displayName" : "数字",
                  "precision" : 2,
                  "length" : 18,
                  "name" : "Number"
                },
                "id" : "1a711bb5-1df6-4125-a352-f9aa9ec315f4",
                "path" : "MoveNumber",
                "originalId" : "1a711bb5-1df6-4125-a352-f9aa9ec315f4",
                "label" : "moveNumber",
                "code" : "MoveNumber",
                "bindingPath" : "moveNumber",
                "bindingField" : "moveNumber",
                "name" : "移库数量"
              } ],
              "primary" : "id",
              "displayName" : "零件移库明细",
              "name" : "DGMOMGLWJLJYKMX"
            },
            "id" : "1e12691c-2b62-4495-9010-e2bcce79adc8",
            "label" : "dgmomglwjljykmxs",
            "code" : "DGMOMGLWJLJYKMX",
            "name" : "零件移库明细"
          } ],
          "variables" : [ ],
          "sourceType" : "vo",
          "id" : "174eff66-9278-451f-b952-4353bd4e2f97",
          "sourceUri" : "api/dgmompt/dgmomgl/v1.0/MoveStoreWH_frm",
          "extendProperties" : {
            "enableStdTimeFormat" : true
          },
          "code" : "MoveStoreWH_frm",
          "name" : "移库弹窗_frm"
        } ],
        "states" : [ ],
        "contents" : [ ],
        "stateMachines" : [ {
          "id" : "MoveStoreWH_state_machine",
          "name" : "移库弹窗_frm",
          "uri" : "ad0c3a34-6d08-4a58-bc99-97aa4e7c13d2",
          "code" : "MoveStoreWH_frm",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMLJEJKLJCRK.DGMOMGLFGMLJEJKLJCRK.Front"
        } ],
        "viewmodels" : [ {
          "id" : "root-viewmodel",
          "code" : "root-viewmodel",
          "name" : "零件移库明细",
          "fields" : [ ],
          "stateMachine" : "MoveStoreWH_state_machine",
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
            "isInvalid" : false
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
            "id" : "1ebcd70d-f502-4b60-ba37-1f56a02dd907",
            "code" : "buttonClick",
            "name" : "保存点击事件",
            "params" : [ {
              "name" : "id",
              "shownName" : "id",
              "value" : "{DATA~/#{root-component}/id}"
            } ],
            "handlerName" : "buttonClick",
            "cmpId" : "0549e8f9-70fe-4679-93bb-9df0bec07f6a",
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "7aa09b13-c8e0-4b06-9846-59fc0742f91a",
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
            "isInvalid" : false
          }, {
            "id" : "508ac072-6741-4ad8-858a-061299d5fdf2",
            "code" : "rootviewmodelClose1",
            "name" : "关闭1",
            "params" : [ ],
            "handlerName" : "Close",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "root-component"
          } ],
          "states" : [ {
            "id" : "12610c30-059b-41c6-b42c-b6e26fa96a09",
            "code" : "momstoreid",
            "name" : "仓库id",
            "defaultValue" : "",
            "type" : "String",
            "category" : "remote"
          }, {
            "id" : "b62093be-44d3-45de-b43f-0bb80a0dd8c6",
            "code" : "momjobnumberplanid",
            "name" : "工号生产计划id",
            "defaultValue" : "",
            "type" : "String",
            "category" : "remote"
          }, {
            "id" : "a551598e-7f51-4d33-ab29-fb386e2a13d6",
            "code" : "originalid",
            "name" : "原始数据id",
            "defaultValue" : "",
            "type" : "String",
            "category" : "remote"
          }, {
            "id" : "837dc0b9-5eba-4f3d-a248-31c54ea16021",
            "code" : "reservoirareaid",
            "name" : "库区id",
            "defaultValue" : "",
            "type" : "String",
            "category" : "remote"
          } ],
          "bindTo" : "/",
          "enableUnifiedSession" : false
        }, {
          "id" : "basic-form-viewmodel",
          "code" : "basic-form-viewmodel",
          "name" : "零件移库明细",
          "fields" : [ {
            "type" : "Form",
            "id" : "e5db839c-1571-46f4-a699-517a47fd32ca",
            "fieldName" : "momReservoirAreaIn_MomReservoirAreaIn_MomReservoirAreaName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "移入库区",
              "require" : true,
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "0df5cdc1-6c26-4217-af86-49fe6bbb4d0d",
            "fieldName" : "momGoodsAllocationIn_MomGoodsAllocationIn_MomGoodsAllocation",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "LookupEdit",
                "dataSource" : {
                  "uri" : "DGMOMGLWJLJYKMX.momGoodsAllocationIn_MomGoodsAllocationIn_MomGoodsAllocation",
                  "displayName" : "货位帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "valueField" : "id",
                "textField" : "momGoodsAllocation",
                "displayType" : "List",
                "mapFields" : "{'id':'momGoodsAllocationIn.momGoodsAllocationIn','momGoodsAllocation':'momGoodsAllocationIn.momGoodsAllocationIn_MomGoodsAllocation','momReservoirAreaMessage.momReservoirAreaMessage':'momReservoirAreaIn.momReservoirAreaIn','momReservoirAreaMessage.momReservoirAreaName_MomReservoirAreaName':'momReservoirAreaIn.momReservoirAreaIn_MomReservoirAreaName'}",
                "helpId" : "1c19c50b-0560-4fd1-939b-3ed3025cf424"
              },
              "name" : "移入货位",
              "require" : true,
              "readonly" : false
            }
          }, {
            "type" : "Form",
            "id" : "1c11cff7-ad0d-481f-bfd6-1bd2b64aa064",
            "fieldName" : "momBoxNoIn",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "箱号",
              "require" : false
            }
          }, {
            "type" : "Form",
            "id" : "1a711bb5-1df6-4125-a352-f9aa9ec315f4",
            "fieldName" : "moveNumber",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "require" : true,
              "editor" : {
                "minValue" : 0
              }
            }
          } ],
          "serviceRefs" : [ ],
          "commands" : [ {
            "id" : "5b495eb6-efab-440c-a038-0f59609c545c",
            "code" : "momGoodsAllocationInMomGoodsAllocationInMomGoodsAllocationBeforeShow",
            "name" : "移入货位面板显示前事件",
            "params" : [ ],
            "handlerName" : "momGoodsAllocationInMomGoodsAllocationInMomGoodsAllocationBeforeShow",
            "cmpId" : "0549e8f9-70fe-4679-93bb-9df0bec07f6a",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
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
              "class" : "f-page f-page-card  f-page-is-midcard"
            },
            "size" : null,
            "contents" : [ {
              "id" : "page-layout",
              "type" : "ContentContainer",
              "appearance" : {
                "class" : "f-page-layout"
              },
              "size" : null,
              "contents" : [ {
                "id" : "page-container",
                "type" : "ContentContainer",
                "appearance" : {
                  "class" : "f-page-container d-block"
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
                        "html" : "<span class=\"f-title-icon f-text-orna-bill\"><i class=\"f-icon f-icon-page-title-record\"></i></span><h4 class=\"f-title-text\">{{'title'|lang:lang:'移库弹窗'}}</h4>"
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
                        "visible" : false,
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
                        "visible" : false,
                        "click" : "Edit1",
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
                  "id" : "basic-form-component-ref",
                  "type" : "ComponentRef",
                  "component" : "basic-form-component",
                  "visible" : true
                }, {
                  "id" : "footer-buttons",
                  "type" : "ContentContainer",
                  "appearance" : {
                    "class" : "f-btn-wrapper d-block"
                  },
                  "size" : null,
                  "contents" : [ {
                    "id" : "button-save",
                    "type" : "Button",
                    "text" : "保存",
                    "appearance" : {
                      "class" : "btn btn-secondary btn-lg"
                    },
                    "disable" : "!viewModel.stateMachine['canSave']",
                    "visible" : true,
                    "click" : "buttonClick",
                    "dataSourceType" : "static",
                    "usageMode" : "button"
                  }, {
                    "id" : "button-cancel",
                    "type" : "Button",
                    "text" : "取消",
                    "appearance" : {
                      "class" : "btn btn-secondary btn-lg"
                    },
                    "disable" : "!viewModel.stateMachine['canCancel']",
                    "visible" : true,
                    "click" : "rootviewmodelClose1",
                    "dataSourceType" : "static",
                    "usageMode" : "button"
                  } ],
                  "visible" : true,
                  "isScrollspyContainer" : false,
                  "isLikeCardContainer" : false
                } ],
                "visible" : true,
                "isScrollspyContainer" : false,
                "isLikeCardContainer" : false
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
          "componentType" : "form-col-2",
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
                "class" : "f-form-layout farris-form-auto farris-form farris-form-controls-inline"
              },
              "size" : null,
              "contents" : [ {
                "id" : "momGoodsAllocationIn_MomGoodsAllocationIn_MomGoodsAllocation_0df5cdc1_1uzv",
                "type" : "LookupEdit",
                "titleSourceType" : "static",
                "title" : "移入货位",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momGoodsAllocationIn_MomGoodsAllocationIn_MomGoodsAllocation",
                  "field" : "0df5cdc1-6c26-4217-af86-49fe6bbb4d0d",
                  "fullPath" : "MomGoodsAllocationIn.MomGoodsAllocationIn_MomGoodsAllocation"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : true,
                "disable" : false,
                "placeHolder" : "",
                "dataSource" : {
                  "uri" : "DGMOMGLWJLJYKMX.momGoodsAllocationIn_MomGoodsAllocationIn_MomGoodsAllocation",
                  "displayName" : "货位帮助",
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
                "mapFields" : "{'id':'momGoodsAllocationIn.momGoodsAllocationIn','momGoodsAllocation':'momGoodsAllocationIn.momGoodsAllocationIn_MomGoodsAllocation','momReservoirAreaMessage.momReservoirAreaMessage':'momReservoirAreaIn.momReservoirAreaIn','momReservoirAreaMessage.momReservoirAreaName_MomReservoirAreaName':'momReservoirAreaIn.momReservoirAreaIn_MomReservoirAreaName'}",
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
                "beforeShow" : "momGoodsAllocationInMomGoodsAllocationInMomGoodsAllocationBeforeShow",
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
                "path" : "momGoodsAllocationIn.momGoodsAllocationIn_MomGoodsAllocation",
                "isRTControl" : false,
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "helpId" : "1c19c50b-0560-4fd1-939b-3ed3025cf424"
              }, {
                "id" : "momReservoirAreaIn_MomReservoirAreaIn_MomReservoirAreaName_e5db839c_90bt",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "移入库区",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momReservoirAreaIn_MomReservoirAreaIn_MomReservoirAreaName",
                  "field" : "e5db839c-1571-46f4-a699-517a47fd32ca",
                  "fullPath" : "MomReservoirAreaIn.MomReservoirAreaIn_MomReservoirAreaName"
                },
                "readonly" : true,
                "require" : true,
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
                "path" : "momReservoirAreaIn.momReservoirAreaIn_MomReservoirAreaName",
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
                "id" : "moveNumber_1a711bb5_626k",
                "type" : "NumericBox",
                "titleSourceType" : "static",
                "title" : "移库数量",
                "controlSource" : "Farris",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "moveNumber",
                  "field" : "1a711bb5-1df6-4125-a352-f9aa9ec315f4",
                  "fullPath" : "MoveNumber"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : true,
                "disable" : false,
                "placeHolder" : "",
                "textAlign" : "left",
                "precisionSourceType" : "static",
                "precision" : 2,
                "validation" : null,
                "maxValue" : null,
                "minValue" : 0,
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
                "path" : "moveNumber",
                "localization" : false,
                "enableAppend" : false,
                "inputAppendType" : "button",
                "inputAppendDisabled" : false,
                "autoHeight" : false,
                "maxHeight" : 500,
                "labelAutoOverflow" : false,
                "updateOn" : "blur"
              }, {
                "id" : "momBoxNoIn_1c11cff7_d14a",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "箱号",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momBoxNoIn",
                  "field" : "1c11cff7-ad0d-481f-bfd6-1bd2b64aa064",
                  "fullPath" : "MomBoxNoIn"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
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
                "path" : "momBoxNoIn",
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
            "host" : "7aa09b13-c8e0-4b06-9846-59fc0742f91a",
            "handler" : "SaveAndClose"
          }, {
            "host" : "508ac072-6741-4ad8-858a-061299d5fdf2",
            "handler" : "Close"
          } ],
          "code" : "CardController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        }, {
          "id" : "0549e8f9-70fe-4679-93bb-9df0bec07f6a",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLFGMLJEJKLJCRK/bo-dgmomglfgmljejkljcrk-front/metadata/components",
          "name" : "MoveStoreWH_frm_Controller.webcmd",
          "refedHandlers" : [ {
            "host" : "5b495eb6-efab-440c-a038-0f59609c545c",
            "handler" : "momGoodsAllocationInMomGoodsAllocationInMomGoodsAllocationBeforeShow"
          }, {
            "host" : "1ebcd70d-f502-4b60-ba37-1f56a02dd907",
            "handler" : "buttonClick"
          } ],
          "code" : "MoveStoreWH_frm_Controller",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMLJEJKLJCRK.DGMOMGLFGMLJEJKLJCRK.Front"
        } ],
        "serviceRefs" : [ ],
        "projectName" : "bo-dgmomglfgmljejkljcrk-front",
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
            "path" : "root-component.root-layout.page-layout.page-container.footer-buttons.button-save",
            "params" : [ ],
            "type" : "controlEvent"
          } ],
          "commands" : [ ],
          "states" : [ ]
        },
        "subscriptions" : [ ],
        "extraImports" : [ ],
        "expressions" : [ {
          "fieldId" : "1a711bb5-1df6-4125-a352-f9aa9ec315f4",
          "expression" : [ {
            "id" : "1a711bb5-1df6-4125-a352-f9aa9ec315f4_validate",
            "type" : "validate",
            "value" : "{\"expr\":\"DGMOMGLWJLJYKMX.moveNumber!==0\",\"sexpr\":\"\"}",
            "message" : "移库数量不能为0！"
          } ]
        } ],
        "metadataId" : "6b2d9910-00e1-4a76-9d52-9341c9f05322",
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
                "id" : "1ebcd70d-f502-4b60-ba37-1f56a02dd907",
                "label" : "buttonClick",
                "name" : "保存点击事件",
                "handlerName" : "buttonClick",
                "params" : [ {
                  "name" : "id",
                  "shownName" : "id",
                  "value" : "{DATA~/#{root-component}/id}"
                } ],
                "cmpId" : "0549e8f9-70fe-4679-93bb-9df0bec07f6a",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "0549e8f9-70fe-4679-93bb-9df0bec07f6a",
                "label" : "MoveStoreWH_frm_Controller",
                "name" : "移库弹窗_frm_Controller"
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
                "id" : "508ac072-6741-4ad8-858a-061299d5fdf2",
                "label" : "rootviewmodelClose1",
                "name" : "关闭1",
                "handlerName" : "Close",
                "params" : [ ],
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
            "id" : "momGoodsAllocationIn_MomGoodsAllocationIn_MomGoodsAllocation_0df5cdc1_1uzv",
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
                "id" : "5b495eb6-efab-440c-a038-0f59609c545c",
                "label" : "momGoodsAllocationInMomGoodsAllocationInMomGoodsAllocationBeforeShow",
                "name" : "移入货位面板显示前事件",
                "handlerName" : "momGoodsAllocationInMomGoodsAllocationInMomGoodsAllocationBeforeShow",
                "params" : [ ],
                "cmpId" : "0549e8f9-70fe-4679-93bb-9df0bec07f6a",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "0549e8f9-70fe-4679-93bb-9df0bec07f6a",
                "label" : "MoveStoreWH_frm_Controller",
                "name" : "移库弹窗_frm_Controller"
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
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLFGMLJEJKLJCRK/bo-dgmomglfgmljejkljcrk-front/metadata/components",
  "ExtendProperty" : "",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}