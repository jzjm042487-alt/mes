{
  "Header" : {
    "Code" : "MigrationTask",
    "Type" : "Form",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMLJEJKLJCRK.DGMOMGLFGMLJEJKLJCRK.Front",
    "CertId" : null,
    "Name" : "移库任务明细",
    "FileName" : "MigrationTask.frm",
    "BizobjectID" : "e4ca6269-6433-35bc-95bc-65eabfc962d4",
    "Language" : null,
    "Extendable" : false,
    "ID" : "8c6f65ff-f6f0-4e06-9e27-872b95abcc6d",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "391a59bd-b1fc-41b4-b705-0bf1a046e38f",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMLJEJKLJCRK.DGMOMGLFGMLJEJKLJCRK.Front",
      "Code" : "MigrationTask.frm",
      "Name" : "MigrationTask.frm",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "e4ca6269-6433-35bc-95bc-65eabfc962d4"
    }
  } ],
  "Content" : {
    "code" : null,
    "name" : null,
    "Contents" : {
      "module" : {
        "id" : "MigrationTask",
        "code" : "MigrationTask",
        "name" : "移库任务明细",
        "caption" : "移库任务明细",
        "type" : "Module",
        "creator" : "hqy",
        "creationDate" : "2023-10-19T03:38:26.181Z",
        "updateVersion" : "191104",
        "showTitle" : true,
        "bootstrap" : "list-template",
        "templateId" : "list-template",
        "schemas" : [ {
          "eapiId" : "bd33592f-616b-4967-9a04-6622d25152fe",
          "eapiCode" : "MigrationTask_frm",
          "eapiName" : "移库任务明细_frm",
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
                "id" : "61a35e50-78c5-4989-9571-c61b67447006",
                "path" : "ID",
                "originalId" : "61a35e50-78c5-4989-9571-c61b67447006",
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
                "id" : "9dab7b7d-3cde-4c3c-b981-b5095fb6bbc9",
                "path" : "Version",
                "originalId" : "9dab7b7d-3cde-4c3c-b981-b5095fb6bbc9",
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
                "id" : "5d20bc03-3179-4999-a039-2aa2592da6b7",
                "path" : "MomTaskId",
                "originalId" : "5d20bc03-3179-4999-a039-2aa2592da6b7",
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
                    "id" : "723f49d8-939c-447f-988b-cc131bf069ee",
                    "path" : "MomWarehouseId.MomWarehouseId_ID",
                    "originalId" : "723f49d8-939c-447f-988b-cc131bf069ee",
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
                    "id" : "495e6b81-e813-4292-bd01-ed256143f686",
                    "path" : "MomWarehouseId.MomWarehouseId_MomWarehouseName",
                    "originalId" : "495e6b81-e813-4292-bd01-ed256143f686",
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
                    "id" : "dbf61d05-db22-4507-a593-333e90738319",
                    "path" : "MomWarehouseId.MomWarehouseId_MomWarehouseCode",
                    "originalId" : "dbf61d05-db22-4507-a593-333e90738319",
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
                "id" : "97851631-7498-4083-ae0d-59863a283331",
                "path" : "MomWarehouseId",
                "originalId" : "97851631-7498-4083-ae0d-59863a283331",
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
                    "id" : "b20ac1dc-2eef-40c2-a5f6-ee694e0dc3b4",
                    "path" : "MomProductionPlan.MomProductionPlan_ID",
                    "originalId" : "b20ac1dc-2eef-40c2-a5f6-ee694e0dc3b4",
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
                    "id" : "d19acfa5-8748-413c-ad70-1fd4620c2cc5",
                    "path" : "MomProductionPlan.MomProductionPlan_momJobNumber",
                    "originalId" : "d19acfa5-8748-413c-ad70-1fd4620c2cc5",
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
                    "id" : "dcb0154a-acff-4de8-be07-9a599a9bf7ad",
                    "path" : "MomProductionPlan.MomProductionPlan_momPartsDrawingNumber",
                    "originalId" : "dcb0154a-acff-4de8-be07-9a599a9bf7ad",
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
                    "id" : "b0ead1e0-9732-4d33-bb69-603d09333710",
                    "path" : "MomProductionPlan.MomProductionPlan_momPartsDrawingName",
                    "originalId" : "b0ead1e0-9732-4d33-bb69-603d09333710",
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
                "id" : "04b68d4b-d1f4-4c32-bff2-cf7595caf3b0",
                "path" : "MomProductionPlan",
                "originalId" : "04b68d4b-d1f4-4c32-bff2-cf7595caf3b0",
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
                    "id" : "0289d428-e4f8-4b91-b2f9-f93d67de4593",
                    "path" : "MomPartList.MomPartList_ID",
                    "originalId" : "0289d428-e4f8-4b91-b2f9-f93d67de4593",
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
                    "id" : "340770d4-1afc-4a38-887f-3aa8adfe7e6b",
                    "path" : "MomPartList.MomPartList_Drawing",
                    "originalId" : "340770d4-1afc-4a38-887f-3aa8adfe7e6b",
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
                    "id" : "7f944fdc-0a43-4d95-8753-b6a6598b8634",
                    "path" : "MomPartList.MomPartList_CompCode",
                    "originalId" : "7f944fdc-0a43-4d95-8753-b6a6598b8634",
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
                    "id" : "418565d3-b679-48ed-b410-6a7680a9d6cb",
                    "path" : "MomPartList.MomPartList_CompName",
                    "originalId" : "418565d3-b679-48ed-b410-6a7680a9d6cb",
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
                    "id" : "a8394161-b365-47f2-ba68-9831fb20a5c1",
                    "path" : "MomPartList.MomPartList_Qty",
                    "originalId" : "a8394161-b365-47f2-ba68-9831fb20a5c1",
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
                    "id" : "4925a540-4df4-41f2-9696-504985a69eef",
                    "path" : "MomPartList.MomPartList_Mrl",
                    "originalId" : "4925a540-4df4-41f2-9696-504985a69eef",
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
                    "id" : "13bc01b4-35a5-413e-af6f-9f611fd51fde",
                    "path" : "MomPartList.MomPartList_SingleWeight",
                    "originalId" : "13bc01b4-35a5-413e-af6f-9f611fd51fde",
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
                    "id" : "963ce1cd-e43f-4166-93a5-781e9a578eb9",
                    "path" : "MomPartList.MomPartList_SumWeight",
                    "originalId" : "963ce1cd-e43f-4166-93a5-781e9a578eb9",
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
                    "id" : "2689d861-4b1a-4ec6-822c-fa7532a3fbf9",
                    "path" : "MomPartList.MomPartList_Diameter",
                    "originalId" : "2689d861-4b1a-4ec6-822c-fa7532a3fbf9",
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
                    "id" : "bbdd0762-e2a3-4e4c-a50f-7368b5a99da7",
                    "path" : "MomPartList.MomPartList_WallThick",
                    "originalId" : "bbdd0762-e2a3-4e4c-a50f-7368b5a99da7",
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
                    "id" : "36968b9e-04ed-48b9-87a8-84c61210d327",
                    "path" : "MomPartList.MomPartList_Len",
                    "originalId" : "36968b9e-04ed-48b9-87a8-84c61210d327",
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
                    "id" : "d96ed2df-33c6-4c9f-b494-c922e8cb74bc",
                    "path" : "MomPartList.MomPartList_Width",
                    "originalId" : "d96ed2df-33c6-4c9f-b494-c922e8cb74bc",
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
                    "id" : "328fc26a-c641-4247-b052-e4bf23d17439",
                    "path" : "MomPartList.MomPartList_Height",
                    "originalId" : "328fc26a-c641-4247-b052-e4bf23d17439",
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
                    "id" : "5efb75c5-40f7-4ed4-986d-3e7f1edfbf08",
                    "path" : "MomPartList.MomPartList_Thick",
                    "originalId" : "5efb75c5-40f7-4ed4-986d-3e7f1edfbf08",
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
                    "id" : "48c48275-ee79-44bc-8a73-d58c3d446fe3",
                    "path" : "MomPartList.MomPartList_BlankSize",
                    "originalId" : "48c48275-ee79-44bc-8a73-d58c3d446fe3",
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
                    "id" : "c47a8b5d-62a7-43a8-9f5e-77b8c443a105",
                    "path" : "MomPartList.MomPartList_RouteLine",
                    "originalId" : "c47a8b5d-62a7-43a8-9f5e-77b8c443a105",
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
                    "id" : "e565cccf-9116-4b7a-af72-863a56163109",
                    "path" : "MomPartList.MomPartList_PlmGuige",
                    "originalId" : "e565cccf-9116-4b7a-af72-863a56163109",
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
                "id" : "f5accea3-7a7f-496c-bdad-07a7968b82e6",
                "path" : "MomPartList",
                "originalId" : "f5accea3-7a7f-496c-bdad-07a7968b82e6",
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
                    "id" : "c5aaae90-b082-495e-bebc-31c4552bc643",
                    "path" : "MomReservoirAreaOut.MomReservoirAreaOut_ID",
                    "originalId" : "c5aaae90-b082-495e-bebc-31c4552bc643",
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
                    "id" : "544db75f-1a0e-478f-b08e-c3f280d82870",
                    "path" : "MomReservoirAreaOut.MomReservoirAreaOut_MomReservoirAreaName",
                    "originalId" : "544db75f-1a0e-478f-b08e-c3f280d82870",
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
                    "id" : "c696c85a-f1f5-47e2-8ec1-f35132de3f20",
                    "path" : "MomReservoirAreaOut.MomReservoirAreaOut_MomReservoirAreaCode",
                    "originalId" : "c696c85a-f1f5-47e2-8ec1-f35132de3f20",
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
                "id" : "50003b6f-1fb9-44c2-b1d5-701e274184db",
                "path" : "MomReservoirAreaOut",
                "originalId" : "50003b6f-1fb9-44c2-b1d5-701e274184db",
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
                    "id" : "473ed55d-d8e4-4813-9090-03ae680f1985",
                    "path" : "MomReservoirAreaIn.MomReservoirAreaIn_ID",
                    "originalId" : "473ed55d-d8e4-4813-9090-03ae680f1985",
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
                    "id" : "a8dad8ed-ef42-4a66-a5ff-e4a27ef6e95f",
                    "path" : "MomReservoirAreaIn.MomReservoirAreaIn_MomReservoirAreaName",
                    "originalId" : "a8dad8ed-ef42-4a66-a5ff-e4a27ef6e95f",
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
                    "id" : "81ea9da8-5b69-4083-bf38-ceda856c1b07",
                    "path" : "MomReservoirAreaIn.MomReservoirAreaIn_MomReservoirAreaCode",
                    "originalId" : "81ea9da8-5b69-4083-bf38-ceda856c1b07",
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
                "id" : "4c02867d-05dd-4654-802b-a4aa778dafb5",
                "path" : "MomReservoirAreaIn",
                "originalId" : "4c02867d-05dd-4654-802b-a4aa778dafb5",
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
                    "id" : "892f5b7d-be44-4cb8-ba85-4ad7220604a5",
                    "path" : "MomGoodsAllocationOut.MomGoodsAllocationOut_ID",
                    "originalId" : "892f5b7d-be44-4cb8-ba85-4ad7220604a5",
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
                    "id" : "09fd900b-181e-4255-a590-6a2458fa52d2",
                    "path" : "MomGoodsAllocationOut.MomGoodsAllocationOut_MomGoodsAllocation",
                    "originalId" : "09fd900b-181e-4255-a590-6a2458fa52d2",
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
                "id" : "c5049625-35bf-4d18-adf4-0a7b3e928960",
                "path" : "MomGoodsAllocationOut",
                "originalId" : "c5049625-35bf-4d18-adf4-0a7b3e928960",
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
                    "id" : "66474a93-9b54-459b-81fc-a3756ca35618",
                    "path" : "MomGoodsAllocationIn.MomGoodsAllocationIn_ID",
                    "originalId" : "66474a93-9b54-459b-81fc-a3756ca35618",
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
                    "id" : "e2863d81-b30b-4c8f-b28e-fe4184fdea1d",
                    "path" : "MomGoodsAllocationIn.MomGoodsAllocationIn_MomGoodsAllocation",
                    "originalId" : "e2863d81-b30b-4c8f-b28e-fe4184fdea1d",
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
                "id" : "a0cf4503-35e9-430b-9d9d-521bc31923fa",
                "path" : "MomGoodsAllocationIn",
                "originalId" : "a0cf4503-35e9-430b-9d9d-521bc31923fa",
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
                "id" : "a6fa816f-33ed-4a51-92db-956f2609cd7a",
                "path" : "MomBoxNoOut",
                "originalId" : "a6fa816f-33ed-4a51-92db-956f2609cd7a",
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
                "id" : "c6ccf413-d852-46b2-ba93-b86c3f9c0d41",
                "path" : "MomBoxNoIn",
                "originalId" : "c6ccf413-d852-46b2-ba93-b86c3f9c0d41",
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
                "id" : "cb7be4a9-a84c-44bc-a1cc-ef26c96ddccb",
                "path" : "MomDataTime",
                "originalId" : "cb7be4a9-a84c-44bc-a1cc-ef26c96ddccb",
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
                    "id" : "6af243b8-cbd0-415b-b9b5-2dd85c02e3d8",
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
                    "id" : "6af243b8-1961-459e-8e08-c613ea144d1c",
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
                    "id" : "6af243b8-db7d-4441-a911-2d11ca7e8a44",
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
                    "id" : "6af243b8-495b-4f29-a8fa-30644dd72fe6",
                    "path" : "MomCreateEdit.LastChangedOn",
                    "originalId" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6",
                    "label" : "lastChangedOn",
                    "code" : "LastChangedOn",
                    "bindingPath" : "momCreateEdit.lastChangedOn",
                    "bindingField" : "momCreateEdit_LastChangedOn",
                    "name" : "最后修改时间"
                  } ],
                  "name" : "AdministrativeInfo6af2",
                  "displayName" : "更新信息"
                },
                "id" : "6af243b8-6e1d-4869-9f41-42cce4e7a434",
                "path" : "MomCreateEdit",
                "originalId" : "6af243b8-6e1d-4869-9f41-42cce4e7a434",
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
                    "id" : "ee460f34-f3a2-45fb-95f2-58dfececa514",
                    "path" : "MomHandledBy.MomHandledBy_ID",
                    "originalId" : "ee460f34-f3a2-45fb-95f2-58dfececa514",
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
                    "id" : "a8952ba5-96ab-47d2-bbb4-abaa48908d90",
                    "path" : "MomHandledBy.MomHandledBy_Name",
                    "originalId" : "a8952ba5-96ab-47d2-bbb4-abaa48908d90",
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
                    "id" : "931d2f1e-9218-460e-b6bf-b36368aba5ad",
                    "path" : "MomHandledBy.MomHandledBy_Code",
                    "originalId" : "931d2f1e-9218-460e-b6bf-b36368aba5ad",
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
                "id" : "587ef4be-4f8f-41aa-9191-981b040e717c",
                "path" : "MomHandledBy",
                "originalId" : "587ef4be-4f8f-41aa-9191-981b040e717c",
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
                "id" : "9d5f250b-a5f7-421b-9097-92311ac9fd90",
                "path" : "MoveNumber",
                "originalId" : "9d5f250b-a5f7-421b-9097-92311ac9fd90",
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
            "id" : "0eddb4fb-f050-42a1-8719-3d9d55953f5a",
            "label" : "dgmomglwjljykmxs",
            "code" : "DGMOMGLWJLJYKMX",
            "name" : "零件移库明细"
          } ],
          "variables" : [ ],
          "sourceType" : "vo",
          "id" : "3812a289-7f3f-4cf1-8e09-2ab7f3a82243",
          "sourceUri" : "api/dgmompt/dgmomgl/v1.0/MigrationTask_frm",
          "extendProperties" : {
            "enableStdTimeFormat" : true
          },
          "code" : "MigrationTask_frm",
          "name" : "移库任务明细_frm"
        } ],
        "states" : [ ],
        "contents" : [ ],
        "stateMachines" : [ {
          "id" : "MigrationTask_state_machine",
          "name" : "移库任务明细_frm",
          "uri" : "55e0d0ec-92ee-4a81-ba2a-76ae083817aa",
          "code" : "MigrationTask_frm",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMLJEJKLJCRK.DGMOMGLFGMLJEJKLJCRK.Front"
        } ],
        "viewmodels" : [ {
          "id" : "root-viewmodel",
          "code" : "root-viewmodel",
          "name" : "零件移库明细",
          "fields" : [ ],
          "stateMachine" : "MigrationTask_state_machine",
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
          "name" : "零件移库明细",
          "fields" : [ {
            "type" : "Form",
            "id" : "5d20bc03-3179-4999-a039-2aa2592da6b7",
            "fieldName" : "momTaskId",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "495e6b81-e813-4292-bd01-ed256143f686",
            "fieldName" : "momWarehouseId_MomWarehouseId_MomWarehouseName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "d19acfa5-8748-413c-ad70-1fd4620c2cc5",
            "fieldName" : "momProductionPlan_MomProductionPlan_momJobNumber",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "dcb0154a-acff-4de8-be07-9a599a9bf7ad",
            "fieldName" : "momProductionPlan_MomProductionPlan_momPartsDrawingNumber",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "b0ead1e0-9732-4d33-bb69-603d09333710",
            "fieldName" : "momProductionPlan_MomProductionPlan_momPartsDrawingName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "340770d4-1afc-4a38-887f-3aa8adfe7e6b",
            "fieldName" : "momPartList_MomPartList_Drawing",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "零件图号"
            }
          }, {
            "type" : "Form",
            "id" : "418565d3-b679-48ed-b410-6a7680a9d6cb",
            "fieldName" : "momPartList_MomPartList_CompName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "544db75f-1a0e-478f-b08e-c3f280d82870",
            "fieldName" : "momReservoirAreaOut_MomReservoirAreaOut_MomReservoirAreaName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "a8dad8ed-ef42-4a66-a5ff-e4a27ef6e95f",
            "fieldName" : "momReservoirAreaIn_MomReservoirAreaIn_MomReservoirAreaName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "09fd900b-181e-4255-a590-6a2458fa52d2",
            "fieldName" : "momGoodsAllocationOut_MomGoodsAllocationOut_MomGoodsAllocation",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "e2863d81-b30b-4c8f-b28e-fe4184fdea1d",
            "fieldName" : "momGoodsAllocationIn_MomGoodsAllocationIn_MomGoodsAllocation",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "a6fa816f-33ed-4a51-92db-956f2609cd7a",
            "fieldName" : "momBoxNoOut",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "c6ccf413-d852-46b2-ba93-b86c3f9c0d41",
            "fieldName" : "momBoxNoIn",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "cb7be4a9-a84c-44bc-a1cc-ef26c96ddccb",
            "fieldName" : "momDataTime",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "a8952ba5-96ab-47d2-bbb4-abaa48908d90",
            "fieldName" : "momHandledBy_MomHandledBy_Name",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "操作人员"
            }
          }, {
            "type" : "Form",
            "id" : "9d5f250b-a5f7-421b-9097-92311ac9fd90",
            "fieldName" : "moveNumber",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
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
              "value" : "#{root-component}"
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
          "enableValidation" : false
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
                  "id" : "61a35e50-78c5-4989-9571-c61b67447006",
                  "labelCode" : "ID",
                  "code" : "ID",
                  "name" : "主键",
                  "control" : {
                    "id" : "61a35e50-78c5-4989-9571-c61b67447006",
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
                  "id" : "9dab7b7d-3cde-4c3c-b981-b5095fb6bbc9",
                  "labelCode" : "Version",
                  "code" : "Version",
                  "name" : "版本",
                  "control" : {
                    "id" : "9dab7b7d-3cde-4c3c-b981-b5095fb6bbc9",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false,
                    "startFieldCode" : "Version",
                    "endFieldCode" : "Version"
                  }
                }, {
                  "id" : "5d20bc03-3179-4999-a039-2aa2592da6b7",
                  "labelCode" : "MomTaskId",
                  "code" : "MomTaskId",
                  "name" : "任务编号",
                  "control" : {
                    "id" : "5d20bc03-3179-4999-a039-2aa2592da6b7",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "35de9fa4-3420-439d-bfb4-290dc71080a0",
                  "labelCode" : "MomWarehouseId.MomWarehouseId",
                  "code" : "MomWarehouseId",
                  "name" : "入库仓库id",
                  "control" : {
                    "id" : "35de9fa4-3420-439d-bfb4-290dc71080a0",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "723f49d8-939c-447f-988b-cc131bf069ee",
                  "labelCode" : "MomWarehouseId.MomWarehouseId_ID",
                  "code" : "ID",
                  "name" : "主键",
                  "control" : {
                    "id" : "723f49d8-939c-447f-988b-cc131bf069ee",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "495e6b81-e813-4292-bd01-ed256143f686",
                  "labelCode" : "MomWarehouseId.MomWarehouseId_MomWarehouseName",
                  "code" : "MomWarehouseName",
                  "name" : "仓库名称",
                  "control" : {
                    "id" : "495e6b81-e813-4292-bd01-ed256143f686",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "dbf61d05-db22-4507-a593-333e90738319",
                  "labelCode" : "MomWarehouseId.MomWarehouseId_MomWarehouseCode",
                  "code" : "MomWarehouseCode",
                  "name" : "仓库编码",
                  "control" : {
                    "id" : "dbf61d05-db22-4507-a593-333e90738319",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "437125c6-729c-46e7-9766-b303b8ad7aab",
                  "labelCode" : "MomProductionPlan.MomProductionPlan",
                  "code" : "MomProductionPlan",
                  "name" : "生产计划id",
                  "control" : {
                    "id" : "437125c6-729c-46e7-9766-b303b8ad7aab",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "b20ac1dc-2eef-40c2-a5f6-ee694e0dc3b4",
                  "labelCode" : "MomProductionPlan.MomProductionPlan_ID",
                  "code" : "ID",
                  "name" : "主键",
                  "control" : {
                    "id" : "b20ac1dc-2eef-40c2-a5f6-ee694e0dc3b4",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "d19acfa5-8748-413c-ad70-1fd4620c2cc5",
                  "labelCode" : "MomProductionPlan.MomProductionPlan_momJobNumber",
                  "code" : "momJobNumber",
                  "name" : "工号",
                  "control" : {
                    "id" : "d19acfa5-8748-413c-ad70-1fd4620c2cc5",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "dcb0154a-acff-4de8-be07-9a599a9bf7ad",
                  "labelCode" : "MomProductionPlan.MomProductionPlan_momPartsDrawingNumber",
                  "code" : "momPartsDrawingNumber",
                  "name" : "部件图号",
                  "control" : {
                    "id" : "dcb0154a-acff-4de8-be07-9a599a9bf7ad",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "b0ead1e0-9732-4d33-bb69-603d09333710",
                  "labelCode" : "MomProductionPlan.MomProductionPlan_momPartsDrawingName",
                  "code" : "momPartsDrawingName",
                  "name" : "部件名称",
                  "control" : {
                    "id" : "b0ead1e0-9732-4d33-bb69-603d09333710",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "7f9332da-b9aa-4645-955b-c39777302ed9",
                  "labelCode" : "MomPartList.MomPartList",
                  "code" : "MomPartList",
                  "name" : "零件清单id",
                  "control" : {
                    "id" : "7f9332da-b9aa-4645-955b-c39777302ed9",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "0289d428-e4f8-4b91-b2f9-f93d67de4593",
                  "labelCode" : "MomPartList.MomPartList_ID",
                  "code" : "ID",
                  "name" : "主键",
                  "control" : {
                    "id" : "0289d428-e4f8-4b91-b2f9-f93d67de4593",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "340770d4-1afc-4a38-887f-3aa8adfe7e6b",
                  "labelCode" : "MomPartList.MomPartList_Drawing",
                  "code" : "Drawing",
                  "name" : "零件图号",
                  "control" : {
                    "id" : "340770d4-1afc-4a38-887f-3aa8adfe7e6b",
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
                  "id" : "7f944fdc-0a43-4d95-8753-b6a6598b8634",
                  "labelCode" : "MomPartList.MomPartList_CompCode",
                  "code" : "CompCode",
                  "name" : "零件编码",
                  "control" : {
                    "id" : "7f944fdc-0a43-4d95-8753-b6a6598b8634",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "418565d3-b679-48ed-b410-6a7680a9d6cb",
                  "labelCode" : "MomPartList.MomPartList_CompName",
                  "code" : "CompName",
                  "name" : "零件名称",
                  "control" : {
                    "id" : "418565d3-b679-48ed-b410-6a7680a9d6cb",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "a8394161-b365-47f2-ba68-9831fb20a5c1",
                  "labelCode" : "MomPartList.MomPartList_Qty",
                  "code" : "Qty",
                  "name" : "数量",
                  "control" : {
                    "id" : "a8394161-b365-47f2-ba68-9831fb20a5c1",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "4925a540-4df4-41f2-9696-504985a69eef",
                  "labelCode" : "MomPartList.MomPartList_Mrl",
                  "code" : "Mrl",
                  "name" : "材料",
                  "control" : {
                    "id" : "4925a540-4df4-41f2-9696-504985a69eef",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "13bc01b4-35a5-413e-af6f-9f611fd51fde",
                  "labelCode" : "MomPartList.MomPartList_SingleWeight",
                  "code" : "SingleWeight",
                  "name" : "单重",
                  "control" : {
                    "id" : "13bc01b4-35a5-413e-af6f-9f611fd51fde",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "963ce1cd-e43f-4166-93a5-781e9a578eb9",
                  "labelCode" : "MomPartList.MomPartList_SumWeight",
                  "code" : "SumWeight",
                  "name" : "总重",
                  "control" : {
                    "id" : "963ce1cd-e43f-4166-93a5-781e9a578eb9",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "2689d861-4b1a-4ec6-822c-fa7532a3fbf9",
                  "labelCode" : "MomPartList.MomPartList_Diameter",
                  "code" : "Diameter",
                  "name" : "直径",
                  "control" : {
                    "id" : "2689d861-4b1a-4ec6-822c-fa7532a3fbf9",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "bbdd0762-e2a3-4e4c-a50f-7368b5a99da7",
                  "labelCode" : "MomPartList.MomPartList_WallThick",
                  "code" : "WallThick",
                  "name" : "壁厚",
                  "control" : {
                    "id" : "bbdd0762-e2a3-4e4c-a50f-7368b5a99da7",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "36968b9e-04ed-48b9-87a8-84c61210d327",
                  "labelCode" : "MomPartList.MomPartList_Len",
                  "code" : "Len",
                  "name" : "长度",
                  "control" : {
                    "id" : "36968b9e-04ed-48b9-87a8-84c61210d327",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "d96ed2df-33c6-4c9f-b494-c922e8cb74bc",
                  "labelCode" : "MomPartList.MomPartList_Width",
                  "code" : "Width",
                  "name" : "宽度",
                  "control" : {
                    "id" : "d96ed2df-33c6-4c9f-b494-c922e8cb74bc",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "328fc26a-c641-4247-b052-e4bf23d17439",
                  "labelCode" : "MomPartList.MomPartList_Height",
                  "code" : "Height",
                  "name" : "高度",
                  "control" : {
                    "id" : "328fc26a-c641-4247-b052-e4bf23d17439",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "5efb75c5-40f7-4ed4-986d-3e7f1edfbf08",
                  "labelCode" : "MomPartList.MomPartList_Thick",
                  "code" : "Thick",
                  "name" : "厚度",
                  "control" : {
                    "id" : "5efb75c5-40f7-4ed4-986d-3e7f1edfbf08",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "48c48275-ee79-44bc-8a73-d58c3d446fe3",
                  "labelCode" : "MomPartList.MomPartList_BlankSize",
                  "code" : "BlankSize",
                  "name" : "下料尺寸",
                  "control" : {
                    "id" : "48c48275-ee79-44bc-8a73-d58c3d446fe3",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "c47a8b5d-62a7-43a8-9f5e-77b8c443a105",
                  "labelCode" : "MomPartList.MomPartList_RouteLine",
                  "code" : "RouteLine",
                  "name" : "工艺路线",
                  "control" : {
                    "id" : "c47a8b5d-62a7-43a8-9f5e-77b8c443a105",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "e565cccf-9116-4b7a-af72-863a56163109",
                  "labelCode" : "MomPartList.MomPartList_PlmGuige",
                  "code" : "PlmGuige",
                  "name" : "PLM零件规格",
                  "control" : {
                    "id" : "e565cccf-9116-4b7a-af72-863a56163109",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "2da1b11c-a8fd-42e9-acd9-64dfa3dda119",
                  "labelCode" : "MomReservoirAreaOut.MomReservoirAreaOut",
                  "code" : "MomReservoirAreaOut",
                  "name" : "移出库区",
                  "control" : {
                    "id" : "2da1b11c-a8fd-42e9-acd9-64dfa3dda119",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "c5aaae90-b082-495e-bebc-31c4552bc643",
                  "labelCode" : "MomReservoirAreaOut.MomReservoirAreaOut_ID",
                  "code" : "ID",
                  "name" : "主键",
                  "control" : {
                    "id" : "c5aaae90-b082-495e-bebc-31c4552bc643",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "544db75f-1a0e-478f-b08e-c3f280d82870",
                  "labelCode" : "MomReservoirAreaOut.MomReservoirAreaOut_MomReservoirAreaName",
                  "code" : "MomReservoirAreaName",
                  "name" : "库区名称",
                  "control" : {
                    "id" : "544db75f-1a0e-478f-b08e-c3f280d82870",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "c696c85a-f1f5-47e2-8ec1-f35132de3f20",
                  "labelCode" : "MomReservoirAreaOut.MomReservoirAreaOut_MomReservoirAreaCode",
                  "code" : "MomReservoirAreaCode",
                  "name" : "库区编码",
                  "control" : {
                    "id" : "c696c85a-f1f5-47e2-8ec1-f35132de3f20",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "65df3767-dddd-4a26-8e4c-e6dc6559efcc",
                  "labelCode" : "MomReservoirAreaIn.MomReservoirAreaIn",
                  "code" : "MomReservoirAreaIn",
                  "name" : "移入库区",
                  "control" : {
                    "id" : "65df3767-dddd-4a26-8e4c-e6dc6559efcc",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "473ed55d-d8e4-4813-9090-03ae680f1985",
                  "labelCode" : "MomReservoirAreaIn.MomReservoirAreaIn_ID",
                  "code" : "ID",
                  "name" : "主键",
                  "control" : {
                    "id" : "473ed55d-d8e4-4813-9090-03ae680f1985",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "a8dad8ed-ef42-4a66-a5ff-e4a27ef6e95f",
                  "labelCode" : "MomReservoirAreaIn.MomReservoirAreaIn_MomReservoirAreaName",
                  "code" : "MomReservoirAreaName",
                  "name" : "库区名称",
                  "control" : {
                    "id" : "a8dad8ed-ef42-4a66-a5ff-e4a27ef6e95f",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "81ea9da8-5b69-4083-bf38-ceda856c1b07",
                  "labelCode" : "MomReservoirAreaIn.MomReservoirAreaIn_MomReservoirAreaCode",
                  "code" : "MomReservoirAreaCode",
                  "name" : "库区编码",
                  "control" : {
                    "id" : "81ea9da8-5b69-4083-bf38-ceda856c1b07",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "5d145e2f-0b19-439a-b802-21bca6bb5a19",
                  "labelCode" : "MomGoodsAllocationOut.MomGoodsAllocationOut",
                  "code" : "MomGoodsAllocationOut",
                  "name" : "移出货位",
                  "control" : {
                    "id" : "5d145e2f-0b19-439a-b802-21bca6bb5a19",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "892f5b7d-be44-4cb8-ba85-4ad7220604a5",
                  "labelCode" : "MomGoodsAllocationOut.MomGoodsAllocationOut_ID",
                  "code" : "ID",
                  "name" : "主键",
                  "control" : {
                    "id" : "892f5b7d-be44-4cb8-ba85-4ad7220604a5",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "09fd900b-181e-4255-a590-6a2458fa52d2",
                  "labelCode" : "MomGoodsAllocationOut.MomGoodsAllocationOut_MomGoodsAllocation",
                  "code" : "MomGoodsAllocation",
                  "name" : "货位",
                  "control" : {
                    "id" : "09fd900b-181e-4255-a590-6a2458fa52d2",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "995083d5-db65-457b-ad76-63aefcc5e56b",
                  "labelCode" : "MomGoodsAllocationIn.MomGoodsAllocationIn",
                  "code" : "MomGoodsAllocationIn",
                  "name" : "移入货位",
                  "control" : {
                    "id" : "995083d5-db65-457b-ad76-63aefcc5e56b",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "66474a93-9b54-459b-81fc-a3756ca35618",
                  "labelCode" : "MomGoodsAllocationIn.MomGoodsAllocationIn_ID",
                  "code" : "ID",
                  "name" : "主键",
                  "control" : {
                    "id" : "66474a93-9b54-459b-81fc-a3756ca35618",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "e2863d81-b30b-4c8f-b28e-fe4184fdea1d",
                  "labelCode" : "MomGoodsAllocationIn.MomGoodsAllocationIn_MomGoodsAllocation",
                  "code" : "MomGoodsAllocation",
                  "name" : "货位",
                  "control" : {
                    "id" : "e2863d81-b30b-4c8f-b28e-fe4184fdea1d",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "a6fa816f-33ed-4a51-92db-956f2609cd7a",
                  "labelCode" : "MomBoxNoOut",
                  "code" : "MomBoxNoOut",
                  "name" : "移出箱号",
                  "control" : {
                    "id" : "a6fa816f-33ed-4a51-92db-956f2609cd7a",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "c6ccf413-d852-46b2-ba93-b86c3f9c0d41",
                  "labelCode" : "MomBoxNoIn",
                  "code" : "MomBoxNoIn",
                  "name" : "移入箱号",
                  "control" : {
                    "id" : "c6ccf413-d852-46b2-ba93-b86c3f9c0d41",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "cb7be4a9-a84c-44bc-a1cc-ef26c96ddccb",
                  "labelCode" : "MomDataTime",
                  "code" : "MomDataTime",
                  "name" : "移库时间",
                  "control" : {
                    "id" : "cb7be4a9-a84c-44bc-a1cc-ef26c96ddccb",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false,
                    "startFieldCode" : "MomDataTime",
                    "endFieldCode" : "MomDataTime"
                  }
                }, {
                  "id" : "6af243b8-cbd0-415b-b9b5-2dd85c02e3d8",
                  "labelCode" : "MomCreateEdit.CreatedBy",
                  "code" : "CreatedBy",
                  "name" : "创建人",
                  "control" : {
                    "id" : "6af243b8-cbd0-415b-b9b5-2dd85c02e3d8",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "6af243b8-1961-459e-8e08-c613ea144d1c",
                  "labelCode" : "MomCreateEdit.CreatedOn",
                  "code" : "CreatedOn",
                  "name" : "创建时间",
                  "control" : {
                    "id" : "6af243b8-1961-459e-8e08-c613ea144d1c",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false,
                    "startFieldCode" : "CreatedOn",
                    "endFieldCode" : "CreatedOn"
                  }
                }, {
                  "id" : "6af243b8-db7d-4441-a911-2d11ca7e8a44",
                  "labelCode" : "MomCreateEdit.LastChangedBy",
                  "code" : "LastChangedBy",
                  "name" : "最后修改人",
                  "control" : {
                    "id" : "6af243b8-db7d-4441-a911-2d11ca7e8a44",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "6af243b8-495b-4f29-a8fa-30644dd72fe6",
                  "labelCode" : "MomCreateEdit.LastChangedOn",
                  "code" : "LastChangedOn",
                  "name" : "最后修改时间",
                  "control" : {
                    "id" : "6af243b8-495b-4f29-a8fa-30644dd72fe6",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false,
                    "startFieldCode" : "LastChangedOn",
                    "endFieldCode" : "LastChangedOn"
                  }
                }, {
                  "id" : "32a9a412-2e6e-47ad-ae68-1dc45773f95f",
                  "labelCode" : "MomHandledBy.MomHandledBy",
                  "code" : "MomHandledBy",
                  "name" : "操作人员",
                  "control" : {
                    "id" : "32a9a412-2e6e-47ad-ae68-1dc45773f95f",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "ee460f34-f3a2-45fb-95f2-58dfececa514",
                  "labelCode" : "MomHandledBy.MomHandledBy_ID",
                  "code" : "ID",
                  "name" : "ID",
                  "control" : {
                    "id" : "ee460f34-f3a2-45fb-95f2-58dfececa514",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "a8952ba5-96ab-47d2-bbb4-abaa48908d90",
                  "labelCode" : "MomHandledBy.MomHandledBy_Name",
                  "code" : "Name",
                  "name" : "操作人员",
                  "control" : {
                    "id" : "a8952ba5-96ab-47d2-bbb4-abaa48908d90",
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
                  "id" : "931d2f1e-9218-460e-b6bf-b36368aba5ad",
                  "labelCode" : "MomHandledBy.MomHandledBy_Code",
                  "code" : "Code",
                  "name" : "编号",
                  "control" : {
                    "id" : "931d2f1e-9218-460e-b6bf-b36368aba5ad",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "9d5f250b-a5f7-421b-9097-92311ac9fd90",
                  "labelCode" : "MoveNumber",
                  "code" : "MoveNumber",
                  "name" : "移库数量",
                  "control" : {
                    "id" : "9d5f250b-a5f7-421b-9097-92311ac9fd90",
                    "controltype" : "number",
                    "require" : false,
                    "className" : "",
                    "textAlign" : "left",
                    "precision" : 2,
                    "isBigNumber" : false
                  }
                } ],
                "presetFieldConfigs" : [ {
                  "id" : "5d20bc03-3179-4999-a039-2aa2592da6b7",
                  "labelCode" : "MomTaskId",
                  "code" : "MomTaskId",
                  "name" : "任务编号",
                  "control" : {
                    "id" : "5d20bc03-3179-4999-a039-2aa2592da6b7",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "d19acfa5-8748-413c-ad70-1fd4620c2cc5",
                  "labelCode" : "MomProductionPlan.MomProductionPlan_momJobNumber",
                  "code" : "momJobNumber",
                  "name" : "工号",
                  "control" : {
                    "id" : "d19acfa5-8748-413c-ad70-1fd4620c2cc5",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "dcb0154a-acff-4de8-be07-9a599a9bf7ad",
                  "labelCode" : "MomProductionPlan.MomProductionPlan_momPartsDrawingNumber",
                  "code" : "momPartsDrawingNumber",
                  "name" : "部件图号",
                  "control" : {
                    "id" : "dcb0154a-acff-4de8-be07-9a599a9bf7ad",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "340770d4-1afc-4a38-887f-3aa8adfe7e6b",
                  "labelCode" : "MomPartList.MomPartList_Drawing",
                  "code" : "Drawing",
                  "name" : "零件图号",
                  "control" : {
                    "id" : "340770d4-1afc-4a38-887f-3aa8adfe7e6b",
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
                  "id" : "7f944fdc-0a43-4d95-8753-b6a6598b8634",
                  "labelCode" : "MomPartList.MomPartList_CompCode",
                  "code" : "CompCode",
                  "name" : "零件编码",
                  "control" : {
                    "id" : "7f944fdc-0a43-4d95-8753-b6a6598b8634",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "a8952ba5-96ab-47d2-bbb4-abaa48908d90",
                  "labelCode" : "MomHandledBy.MomHandledBy_Name",
                  "code" : "Name",
                  "name" : "操作人员",
                  "control" : {
                    "id" : "a8952ba5-96ab-47d2-bbb4-abaa48908d90",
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
                  "id" : "495e6b81-e813-4292-bd01-ed256143f686",
                  "labelCode" : "MomWarehouseId.MomWarehouseId_MomWarehouseName",
                  "code" : "MomWarehouseName",
                  "name" : "仓库名称",
                  "control" : {
                    "id" : "495e6b81-e813-4292-bd01-ed256143f686",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                } ],
                "formId" : "MigrationTask",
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
                    "html" : "<span class=\"f-title-icon f-text-orna-manage\"><i class=\"f-icon f-icon-page-title-administer\"></i></span><h4 class=\"f-title-text\">{{'title'|lang:lang:'移库任务明细'}}</h4>"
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
              "dataSource" : "dgmomglwjljykmxs",
              "fields" : [ {
                "id" : "momTaskId_5d20bc03_06qa",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "任务编号",
                "captionTemplate" : null,
                "dataField" : "momTaskId",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momTaskId",
                  "field" : "5d20bc03-3179-4999-a039-2aa2592da6b7",
                  "fullPath" : "MomTaskId"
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
                "id" : "momWarehouseId_MomWarehouseId_MomWarehouseName_495e6b81_h3cw",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "仓库名称",
                "captionTemplate" : null,
                "dataField" : "momWarehouseId.momWarehouseId_MomWarehouseName",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momWarehouseId_MomWarehouseId_MomWarehouseName",
                  "field" : "495e6b81-e813-4292-bd01-ed256143f686",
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
                "localizationType" : "Date"
              }, {
                "id" : "momProductionPlan_MomProductionPlan_momJobNumber_d19acfa5_73hw",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "工号",
                "captionTemplate" : null,
                "dataField" : "momProductionPlan.momProductionPlan_momJobNumber",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momProductionPlan_MomProductionPlan_momJobNumber",
                  "field" : "d19acfa5-8748-413c-ad70-1fd4620c2cc5",
                  "fullPath" : "MomProductionPlan.MomProductionPlan_momJobNumber"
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
                "id" : "momProductionPlan_MomProductionPlan_momPartsDrawingNumber_dcb0154a_n04g",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "部件图号",
                "captionTemplate" : null,
                "dataField" : "momProductionPlan.momProductionPlan_momPartsDrawingNumber",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momProductionPlan_MomProductionPlan_momPartsDrawingNumber",
                  "field" : "dcb0154a-acff-4de8-be07-9a599a9bf7ad",
                  "fullPath" : "MomProductionPlan.MomProductionPlan_momPartsDrawingNumber"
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
                "id" : "momProductionPlan_MomProductionPlan_momPartsDrawingName_b0ead1e0_hfk5",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "部件名称",
                "captionTemplate" : null,
                "dataField" : "momProductionPlan.momProductionPlan_momPartsDrawingName",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momProductionPlan_MomProductionPlan_momPartsDrawingName",
                  "field" : "b0ead1e0-9732-4d33-bb69-603d09333710",
                  "fullPath" : "MomProductionPlan.MomProductionPlan_momPartsDrawingName"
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
                "id" : "momPartList_MomPartList_Drawing_340770d4_6z69",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "零件图号",
                "captionTemplate" : null,
                "dataField" : "momPartList.momPartList_Drawing",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momPartList_MomPartList_Drawing",
                  "field" : "340770d4-1afc-4a38-887f-3aa8adfe7e6b",
                  "fullPath" : "MomPartList.MomPartList_Drawing"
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
                "id" : "momPartList_MomPartList_CompName_418565d3_gbvt",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "零件名称",
                "captionTemplate" : null,
                "dataField" : "momPartList.momPartList_CompName",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momPartList_MomPartList_CompName",
                  "field" : "418565d3-b679-48ed-b410-6a7680a9d6cb",
                  "fullPath" : "MomPartList.MomPartList_CompName"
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
                "id" : "momReservoirAreaOut_MomReservoirAreaOut_MomReservoirAreaName_544db75f_tkra",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "库区名称",
                "captionTemplate" : null,
                "dataField" : "momReservoirAreaOut.momReservoirAreaOut_MomReservoirAreaName",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momReservoirAreaOut_MomReservoirAreaOut_MomReservoirAreaName",
                  "field" : "544db75f-1a0e-478f-b08e-c3f280d82870",
                  "fullPath" : "MomReservoirAreaOut.MomReservoirAreaOut_MomReservoirAreaName"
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
                "id" : "momReservoirAreaIn_MomReservoirAreaIn_MomReservoirAreaName_a8dad8ed_x87i",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "库区名称",
                "captionTemplate" : null,
                "dataField" : "momReservoirAreaIn.momReservoirAreaIn_MomReservoirAreaName",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momReservoirAreaIn_MomReservoirAreaIn_MomReservoirAreaName",
                  "field" : "a8dad8ed-ef42-4a66-a5ff-e4a27ef6e95f",
                  "fullPath" : "MomReservoirAreaIn.MomReservoirAreaIn_MomReservoirAreaName"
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
                "id" : "momGoodsAllocationOut_MomGoodsAllocationOut_MomGoodsAllocation_09fd900b_l649",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "货位",
                "captionTemplate" : null,
                "dataField" : "momGoodsAllocationOut.momGoodsAllocationOut_MomGoodsAllocation",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momGoodsAllocationOut_MomGoodsAllocationOut_MomGoodsAllocation",
                  "field" : "09fd900b-181e-4255-a590-6a2458fa52d2",
                  "fullPath" : "MomGoodsAllocationOut.MomGoodsAllocationOut_MomGoodsAllocation"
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
                "id" : "momGoodsAllocationIn_MomGoodsAllocationIn_MomGoodsAllocation_e2863d81_b3c8",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "货位",
                "captionTemplate" : null,
                "dataField" : "momGoodsAllocationIn.momGoodsAllocationIn_MomGoodsAllocation",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momGoodsAllocationIn_MomGoodsAllocationIn_MomGoodsAllocation",
                  "field" : "e2863d81-b30b-4c8f-b28e-fe4184fdea1d",
                  "fullPath" : "MomGoodsAllocationIn.MomGoodsAllocationIn_MomGoodsAllocation"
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
                "id" : "momBoxNoOut_a6fa816f_mpxx",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "移出箱号",
                "captionTemplate" : null,
                "dataField" : "momBoxNoOut",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momBoxNoOut",
                  "field" : "a6fa816f-33ed-4a51-92db-956f2609cd7a",
                  "fullPath" : "MomBoxNoOut"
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
                "id" : "momBoxNoIn_c6ccf413_hzj0",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "移入箱号",
                "captionTemplate" : null,
                "dataField" : "momBoxNoIn",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momBoxNoIn",
                  "field" : "c6ccf413-d852-46b2-ba93-b86c3f9c0d41",
                  "fullPath" : "MomBoxNoIn"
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
                "id" : "momDataTime_cb7be4a9_k265",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "移库时间",
                "captionTemplate" : null,
                "dataField" : "momDataTime",
                "dataType" : "datetime",
                "binding" : {
                  "type" : "Form",
                  "path" : "momDataTime",
                  "field" : "cb7be4a9-a84c-44bc-a1cc-ef26c96ddccb",
                  "fullPath" : "MomDataTime"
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
                "captionTipStyler" : ""
              }, {
                "id" : "momHandledBy_MomHandledBy_Name_a8952ba5_apoq",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "操作人员",
                "captionTemplate" : null,
                "dataField" : "momHandledBy.momHandledBy_Name",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momHandledBy_MomHandledBy_Name",
                  "field" : "a8952ba5-96ab-47d2-bbb4-abaa48908d90",
                  "fullPath" : "MomHandledBy.MomHandledBy_Name"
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
                "id" : "moveNumber_9d5f250b_6t1w",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "移库数量",
                "captionTemplate" : null,
                "dataField" : "moveNumber",
                "dataType" : "number",
                "binding" : {
                  "type" : "Form",
                  "path" : "moveNumber",
                  "field" : "9d5f250b-a5f7-421b-9097-92311ac9fd90",
                  "fullPath" : "MoveNumber"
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
              "fitColumns" : false,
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
              "filterChanged" : null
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
        "projectName" : "bo-dgmomglfgmljejkljcrk-front",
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
        "metadataId" : "8c6f65ff-f6f0-4e06-9e27-872b95abcc6d",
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
                  "value" : "#{root-component}"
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
                  "value" : "#{root-component}"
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
                  "value" : "#{root-component}"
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
    "Id" : "8c6f65ff-f6f0-4e06-9e27-872b95abcc6d",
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