{
  "Header" : {
    "Code" : "LJRKTAB",
    "Type" : "Form",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMLJEJKLJCRK.DGMOMGLFGMLJEJKLJCRK.Front",
    "CertId" : null,
    "Name" : "零件入库tab",
    "FileName" : "LJRKTAB.frm",
    "BizobjectID" : "e4ca6269-6433-35bc-95bc-65eabfc962d4",
    "Language" : null,
    "Extendable" : false,
    "NameLanguage" : null,
    "ID" : "69237e45-25c3-4ce3-b56b-c339997da292",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "aad36ca7-9f8c-43db-8e43-edae884ada1f",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMLJEJKLJCRK.DGMOMGLFGMLJEJKLJCRK.Front",
      "Code" : "LJRKTAB.frm",
      "Name" : "LJRKTAB.frm",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "e4ca6269-6433-35bc-95bc-65eabfc962d4"
    }
  } ],
  "Content" : {
    "code" : null,
    "name" : null,
    "CreationDate" : null,
    "Contents" : {
      "module" : {
        "id" : "LJRKTAB",
        "code" : "LJRKTAB",
        "name" : "零件入库tab",
        "caption" : "零件入库tab",
        "type" : "Module",
        "creator" : "sym",
        "creationDate" : "2023-10-10T09:35:33.365Z",
        "updateVersion" : "191104",
        "showTitle" : true,
        "bootstrap" : "list-template",
        "templateId" : "list-template",
        "schemas" : [ {
          "eapiId" : "1c5de882-3150-458a-bd63-9a8f8e9938d6",
          "eapiCode" : "LJRKTAB_frm",
          "eapiName" : "零件入库tab_frm",
          "eapiNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMLJEJKLJCRK.DGMOMGLFGMLJEJKLJCRK.Front",
          "voPath" : "DGMOMPT/DGMOMGL/DGMOMGLFGMLJEJKLJCRK/bo-dgmomglfgmljejkljcrk-front/metadata/components",
          "voNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMLJEJKLJCRK.DGMOMGLFGMLJEJKLJCRK.Front",
          "sourceType" : "vo",
          "extendProperties" : {
            "enableStdTimeFormat" : true
          },
          "variables" : [ ],
          "id" : "5d122525-8830-43b1-a57e-dae43d7953f6",
          "sourceUri" : "api/dgmompt/dgmomgl/v1.0/LJRKTAB_frm",
          "entities" : [ {
            "type" : {
              "$type" : "EntityType",
              "fields" : [ {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "defaultValue" : "",
                "readonly" : false,
                "require" : true,
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "path" : "ID",
                "id" : "f2782adb-49f8-4835-9298-c031666fa9a6",
                "originalId" : "f2782adb-49f8-4835-9298-c031666fa9a6",
                "label" : "id",
                "code" : "ID",
                "bindingField" : "id",
                "bindingPath" : "id",
                "name" : "主键"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "defaultValue" : "",
                "readonly" : false,
                "require" : false,
                "type" : {
                  "$type" : "DateTimeType",
                  "displayName" : "日期时间",
                  "name" : "DateTime"
                },
                "path" : "Version",
                "id" : "d160340d-e9ae-4d25-a0f5-95376d101358",
                "originalId" : "d160340d-e9ae-4d25-a0f5-95376d101358",
                "label" : "version",
                "code" : "Version",
                "bindingField" : "version",
                "bindingPath" : "version",
                "name" : "版本"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "defaultValue" : "",
                "readonly" : false,
                "require" : false,
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "path" : "MomCode",
                "id" : "79bcc219-85ed-4848-a5f0-cf2f1a612066",
                "originalId" : "79bcc219-85ed-4848-a5f0-cf2f1a612066",
                "label" : "momCode",
                "code" : "MomCode",
                "bindingField" : "momCode",
                "bindingPath" : "momCode",
                "name" : "单据编号"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "defaultValue" : "",
                "readonly" : false,
                "require" : false,
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "path" : "MomManufacturers",
                "id" : "4831c705-5332-43e0-b68d-4ffedde403ef",
                "originalId" : "4831c705-5332-43e0-b68d-4ffedde403ef",
                "label" : "momManufacturers",
                "code" : "MomManufacturers",
                "bindingField" : "momManufacturers",
                "bindingPath" : "momManufacturers",
                "name" : "厂商"
              }, {
                "$type" : "ComplexField",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomWarehouseId.MomWarehouseId",
                    "id" : "2b0741a6-00f4-4bd3-8aa7-272beaeff73d",
                    "originalId" : "2b0741a6-00f4-4bd3-8aa7-272beaeff73d",
                    "label" : "momWarehouseId",
                    "code" : "MomWarehouseId",
                    "bindingField" : "momWarehouseId",
                    "bindingPath" : "momWarehouseId.momWarehouseId",
                    "name" : "入库仓库id"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomWarehouseId.MomWarehouseId_ID",
                    "id" : "5dfbfde0-055a-4e84-acde-478de18cc540",
                    "originalId" : "5dfbfde0-055a-4e84-acde-478de18cc540",
                    "label" : "momWarehouseId_ID",
                    "code" : "ID",
                    "bindingField" : "momWarehouseId_MomWarehouseId_ID",
                    "bindingPath" : "momWarehouseId.momWarehouseId_ID",
                    "name" : "主键"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 100,
                      "name" : "String"
                    },
                    "path" : "MomWarehouseId.MomWarehouseId_MomWarehouseName",
                    "id" : "20dfc0d5-f21a-4aed-835f-9d542a37010f",
                    "originalId" : "20dfc0d5-f21a-4aed-835f-9d542a37010f",
                    "label" : "momWarehouseId_MomWarehouseName",
                    "code" : "MomWarehouseName",
                    "bindingField" : "momWarehouseId_MomWarehouseId_MomWarehouseName",
                    "bindingPath" : "momWarehouseId.momWarehouseId_MomWarehouseName",
                    "name" : "仓库名称"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 30,
                      "name" : "String"
                    },
                    "path" : "MomWarehouseId.MomWarehouseId_MomWarehouseCode",
                    "id" : "7e49dd80-d8af-4411-bcd9-960ee22d0958",
                    "originalId" : "7e49dd80-d8af-4411-bcd9-960ee22d0958",
                    "label" : "momWarehouseId_MomWarehouseCode",
                    "code" : "MomWarehouseCode",
                    "bindingField" : "momWarehouseId_MomWarehouseId_MomWarehouseCode",
                    "bindingPath" : "momWarehouseId.momWarehouseId_MomWarehouseCode",
                    "name" : "仓库编码"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 100,
                      "name" : "String"
                    },
                    "path" : "MomWarehouseId.MomWarehouseId_MomWarehouseHead",
                    "id" : "f7447ba0-3df4-4ca5-aede-06139d36f087",
                    "originalId" : "f7447ba0-3df4-4ca5-aede-06139d36f087",
                    "label" : "momWarehouseId_MomWarehouseHead",
                    "code" : "MomWarehouseHead",
                    "bindingField" : "momWarehouseId_MomWarehouseId_MomWarehouseHead",
                    "bindingPath" : "momWarehouseId.momWarehouseId_MomWarehouseHead",
                    "name" : "仓库负责人"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 100,
                      "name" : "String"
                    },
                    "path" : "MomWarehouseId.MomWarehouseId_MomAffiliatedFactory",
                    "id" : "0f62becd-18f5-4e6b-88c4-80e6c079f651",
                    "originalId" : "0f62becd-18f5-4e6b-88c4-80e6c079f651",
                    "label" : "momWarehouseId_MomAffiliatedFactory",
                    "code" : "MomAffiliatedFactory",
                    "bindingField" : "momWarehouseId_MomWarehouseId_MomAffiliatedFactory",
                    "bindingPath" : "momWarehouseId.momWarehouseId_MomAffiliatedFactory",
                    "name" : "所属工厂"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomWarehouseId.MomWarehouseId_MomWarehouseHead_ID",
                    "id" : "6bc81436-b830-4b70-bca5-5848b4dcebab",
                    "originalId" : "6bc81436-b830-4b70-bca5-5848b4dcebab",
                    "label" : "momWarehouseId_MomWarehouseHead_ID",
                    "code" : "ID(MomWarehouseHead)",
                    "bindingField" : "momWarehouseId_MomWarehouseId_MomWarehouseHead_ID",
                    "bindingPath" : "momWarehouseId.momWarehouseId_MomWarehouseHead_ID",
                    "name" : "ID"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomWarehouseId.MomWarehouseId_MomWarehouseHead_Name",
                    "id" : "ffa6252c-b2c3-46e6-b46f-2022a5bcb24c",
                    "originalId" : "ffa6252c-b2c3-46e6-b46f-2022a5bcb24c",
                    "label" : "momWarehouseId_MomWarehouseHead_Name",
                    "code" : "Name(MomWarehouseHead)",
                    "bindingField" : "momWarehouseId_MomWarehouseId_MomWarehouseHead_Name",
                    "bindingPath" : "momWarehouseId.momWarehouseId_MomWarehouseHead_Name",
                    "name" : "名称"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomWarehouseId.MomWarehouseId_MomAffiliatedFactory_ID",
                    "id" : "21b063c0-1fa0-41f8-8987-d82aa34dab83",
                    "originalId" : "21b063c0-1fa0-41f8-8987-d82aa34dab83",
                    "label" : "momWarehouseId_MomAffiliatedFactory_ID",
                    "code" : "ID(MomAffiliatedFactory)",
                    "bindingField" : "momWarehouseId_MomWarehouseId_MomAffiliatedFactory_ID",
                    "bindingPath" : "momWarehouseId.momWarehouseId_MomAffiliatedFactory_ID",
                    "name" : "主键"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomWarehouseId.MomWarehouseId_MomAffiliatedFactory_MomFactoryName",
                    "id" : "85e71640-20f9-487b-bff5-8a236dda868a",
                    "originalId" : "85e71640-20f9-487b-bff5-8a236dda868a",
                    "label" : "momWarehouseId_MomAffiliatedFactory_MomFactoryName",
                    "code" : "MomFactoryName(MomAffiliatedFactory)",
                    "bindingField" : "momWarehouseId_MomWarehouseId_MomAffiliatedFactory_MomFactoryName",
                    "bindingPath" : "momWarehouseId.momWarehouseId_MomAffiliatedFactory_MomFactoryName",
                    "name" : "工厂名称"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "path" : "MomWarehouseId.MomWarehouseId_Workshopld",
                    "id" : "09fb6943-0314-45c2-88e9-ae481c546338",
                    "originalId" : "09fb6943-0314-45c2-88e9-ae481c546338",
                    "label" : "momWarehouseId_Workshopld",
                    "code" : "Workshopld",
                    "bindingField" : "momWarehouseId_MomWarehouseId_Workshopld",
                    "bindingPath" : "momWarehouseId.momWarehouseId_Workshopld",
                    "name" : "数据所属车间"
                  } ],
                  "primary" : "momWarehouseId",
                  "entities" : [ ],
                  "displayName" : "仓库信息",
                  "name" : "DGMOMGLLJJCKGLCKXX2b07"
                },
                "path" : "MomWarehouseId",
                "id" : "caa6952e-dc90-41f0-9d1b-f074cbd08ee7",
                "originalId" : "caa6952e-dc90-41f0-9d1b-f074cbd08ee7",
                "label" : "momWarehouseId",
                "code" : "MomWarehouseId",
                "bindingField" : "momWarehouseId",
                "bindingPath" : "momWarehouseId",
                "name" : "入库仓库id"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "EnumField"
                },
                "defaultValue" : "",
                "readonly" : false,
                "require" : false,
                "type" : {
                  "$type" : "EnumType",
                  "displayName" : "枚举",
                  "enumValues" : [ {
                    "name" : "正常入库",
                    "value" : "0"
                  }, {
                    "name" : "正常出库",
                    "value" : "2"
                  }, {
                    "name" : "退库",
                    "value" : "3"
                  }, {
                    "name" : "报损入库",
                    "value" : "4"
                  }, {
                    "name" : "报溢入库",
                    "value" : "5"
                  } ],
                  "valueType" : {
                    "$type" : "StringType",
                    "displayName" : "字符串",
                    "length" : 36,
                    "name" : "String"
                  },
                  "name" : "Enum"
                },
                "path" : "MomDocumentType",
                "id" : "50ac7446-ec27-4569-9f90-732f0874b5eb",
                "originalId" : "50ac7446-ec27-4569-9f90-732f0874b5eb",
                "label" : "momDocumentType",
                "code" : "MomDocumentType",
                "bindingField" : "momDocumentType",
                "bindingPath" : "momDocumentType",
                "name" : "单据类型"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "defaultValue" : "",
                "readonly" : false,
                "require" : false,
                "type" : {
                  "$type" : "DateTimeType",
                  "displayName" : "日期时间",
                  "name" : "DateTime"
                },
                "path" : "MomDocumentTime",
                "id" : "caa8c0d0-5ebc-4c32-bc73-63c44eb771a6",
                "originalId" : "caa8c0d0-5ebc-4c32-bc73-63c44eb771a6",
                "label" : "momDocumentTime",
                "code" : "MomDocumentTime",
                "bindingField" : "momDocumentTime",
                "bindingPath" : "momDocumentTime",
                "name" : "单据时间"
              }, {
                "$type" : "ComplexField",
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
                    "name" : "经手人",
                    "id" : "361ea665-1457-4008-9766-eca493233bf6",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomHandledBy.MomHandledBy",
                    "label" : "momHandledBy",
                    "originalId" : "361ea665-1457-4008-9766-eca493233bf6",
                    "bindingField" : "momHandledBy",
                    "bindingPath" : "momHandledBy.momHandledBy",
                    "code" : "MomHandledBy"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "ID",
                    "id" : "47723316-1884-40c3-b4d7-8c0aaeb6be2b",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomHandledBy.MomHandledBy_ID",
                    "label" : "momHandledBy_ID",
                    "originalId" : "47723316-1884-40c3-b4d7-8c0aaeb6be2b",
                    "bindingField" : "momHandledBy_MomHandledBy_ID",
                    "bindingPath" : "momHandledBy.momHandledBy_ID",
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
                    "name" : "编号",
                    "id" : "1994c971-d689-4ea7-9566-ce2ef9eefff1",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomHandledBy.MomHandledBy_Code",
                    "label" : "momHandledBy_Code",
                    "originalId" : "1994c971-d689-4ea7-9566-ce2ef9eefff1",
                    "bindingField" : "momHandledBy_MomHandledBy_Code",
                    "bindingPath" : "momHandledBy.momHandledBy_Code",
                    "code" : "Code"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "名称",
                    "id" : "6a7b7350-4d5c-472c-a51b-6016397027c9",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomHandledBy.MomHandledBy_Name",
                    "label" : "momHandledBy_Name",
                    "originalId" : "6a7b7350-4d5c-472c-a51b-6016397027c9",
                    "bindingField" : "momHandledBy_MomHandledBy_Name",
                    "bindingPath" : "momHandledBy.momHandledBy_Name",
                    "code" : "Name"
                  } ],
                  "entities" : [ ],
                  "primary" : "momHandledBy",
                  "name" : "GspUser361e",
                  "displayName" : "用户"
                },
                "path" : "MomHandledBy",
                "id" : "1a8352b8-1741-475c-8dad-20cbe8d396db",
                "originalId" : "1a8352b8-1741-475c-8dad-20cbe8d396db",
                "label" : "momHandledBy",
                "code" : "MomHandledBy",
                "bindingField" : "momHandledBy",
                "bindingPath" : "momHandledBy",
                "name" : "经手人"
              }, {
                "$type" : "ComplexField",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomProductionPlan.MomProductionPlan",
                    "id" : "f8af019b-e9b6-4c2e-b590-82ffb01766ac",
                    "originalId" : "f8af019b-e9b6-4c2e-b590-82ffb01766ac",
                    "label" : "momProductionPlan",
                    "code" : "MomProductionPlan",
                    "bindingField" : "momProductionPlan",
                    "bindingPath" : "momProductionPlan.momProductionPlan",
                    "name" : "生产计划id"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "path" : "MomProductionPlan.MomProductionPlan_momJobNumber",
                    "id" : "75c3e28e-11a6-410b-8e50-51f1a9c3a38f",
                    "originalId" : "75c3e28e-11a6-410b-8e50-51f1a9c3a38f",
                    "label" : "momProductionPlan_momJobNumber",
                    "code" : "momJobNumber",
                    "bindingField" : "momProductionPlan_MomProductionPlan_momJobNumber",
                    "bindingPath" : "momProductionPlan.momProductionPlan_momJobNumber",
                    "name" : "工号"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "path" : "MomProductionPlan.MomProductionPlan_momPartsDrawingNumber",
                    "id" : "8502c2fb-dc24-46cb-8b95-b2fb8ddfade4",
                    "originalId" : "8502c2fb-dc24-46cb-8b95-b2fb8ddfade4",
                    "label" : "momProductionPlan_momPartsDrawingNumber",
                    "code" : "momPartsDrawingNumber",
                    "bindingField" : "momProductionPlan_MomProductionPlan_momPartsDrawingNumber",
                    "bindingPath" : "momProductionPlan.momProductionPlan_momPartsDrawingNumber",
                    "name" : "部件图号"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "path" : "MomProductionPlan.MomProductionPlan_momPartsDrawingName",
                    "id" : "ed26be23-88ae-45cb-9a90-b1bdeecce699",
                    "originalId" : "ed26be23-88ae-45cb-9a90-b1bdeecce699",
                    "label" : "momProductionPlan_momPartsDrawingName",
                    "code" : "momPartsDrawingName",
                    "bindingField" : "momProductionPlan_MomProductionPlan_momPartsDrawingName",
                    "bindingPath" : "momProductionPlan.momProductionPlan_momPartsDrawingName",
                    "name" : "部件名称"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomProductionPlan.MomProductionPlan_ID",
                    "id" : "17af16a2-9c93-4125-884e-b75a30a90616",
                    "originalId" : "17af16a2-9c93-4125-884e-b75a30a90616",
                    "label" : "momProductionPlan_ID",
                    "code" : "ID",
                    "bindingField" : "momProductionPlan_MomProductionPlan_ID",
                    "bindingPath" : "momProductionPlan.momProductionPlan_ID",
                    "name" : "主键"
                  } ],
                  "primary" : "momProductionPlan",
                  "entities" : [ ],
                  "displayName" : "生产管理",
                  "name" : "DGMOMGLCLFSCGLF8aF"
                },
                "path" : "MomProductionPlan",
                "id" : "dc1f8ff1-7858-4d6d-9218-54cddec30660",
                "originalId" : "dc1f8ff1-7858-4d6d-9218-54cddec30660",
                "label" : "momProductionPlan",
                "code" : "MomProductionPlan",
                "bindingField" : "momProductionPlan",
                "bindingPath" : "momProductionPlan",
                "name" : "生产计划id"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "CheckBox"
                },
                "defaultValue" : "",
                "readonly" : false,
                "require" : false,
                "type" : {
                  "$type" : "BooleanType",
                  "displayName" : "布尔",
                  "name" : "Boolean"
                },
                "path" : "MomDataState",
                "id" : "c63014ba-0c78-47ee-a302-e3ecbd4e5721",
                "originalId" : "c63014ba-0c78-47ee-a302-e3ecbd4e5721",
                "label" : "momDataState",
                "code" : "MomDataState",
                "bindingField" : "momDataState",
                "bindingPath" : "momDataState",
                "name" : "数据状态(0:有效，1:无效)"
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
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 256,
                      "name" : "String"
                    },
                    "path" : "MomCreateEdit.CreatedBy",
                    "id" : "f789d220-cbd0-415b-b9b5-2dd85c02e3d8",
                    "originalId" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8",
                    "label" : "createdBy",
                    "code" : "CreatedBy",
                    "bindingField" : "momCreateEdit_CreatedBy",
                    "bindingPath" : "momCreateEdit.createdBy",
                    "name" : "创建人"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "type" : {
                      "$type" : "DateTimeType",
                      "displayName" : "日期时间",
                      "name" : "DateTime"
                    },
                    "path" : "MomCreateEdit.CreatedOn",
                    "id" : "f789d220-1961-459e-8e08-c613ea144d1c",
                    "originalId" : "c4b07f76-1961-459e-8e08-c613ea144d1c",
                    "label" : "createdOn",
                    "code" : "CreatedOn",
                    "bindingField" : "momCreateEdit_CreatedOn",
                    "bindingPath" : "momCreateEdit.createdOn",
                    "name" : "创建时间"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 256,
                      "name" : "String"
                    },
                    "path" : "MomCreateEdit.LastChangedBy",
                    "id" : "f789d220-db7d-4441-a911-2d11ca7e8a44",
                    "originalId" : "980fa808-db7d-4441-a911-2d11ca7e8a44",
                    "label" : "lastChangedBy",
                    "code" : "LastChangedBy",
                    "bindingField" : "momCreateEdit_LastChangedBy",
                    "bindingPath" : "momCreateEdit.lastChangedBy",
                    "name" : "最后修改人"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "type" : {
                      "$type" : "DateTimeType",
                      "displayName" : "日期时间",
                      "name" : "DateTime"
                    },
                    "path" : "MomCreateEdit.LastChangedOn",
                    "id" : "f789d220-495b-4f29-a8fa-30644dd72fe6",
                    "originalId" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6",
                    "label" : "lastChangedOn",
                    "code" : "LastChangedOn",
                    "bindingField" : "momCreateEdit_LastChangedOn",
                    "bindingPath" : "momCreateEdit.lastChangedOn",
                    "name" : "最后修改时间"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "label" : "createdById",
                    "code" : "CreatedById",
                    "bindingField" : "momCreateEdit_CreatedById",
                    "bindingPath" : "momCreateEdit.createdById",
                    "name" : "创建人ID",
                    "id" : "f789d220-a671-4a90-82ba-273972ffa1ab",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCreateEdit.CreatedById",
                    "originalId" : "cd3da972-a671-4a90-82ba-273972ffa1ab"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "label" : "lastChangedById",
                    "code" : "LastChangedById",
                    "bindingField" : "momCreateEdit_LastChangedById",
                    "bindingPath" : "momCreateEdit.lastChangedById",
                    "name" : "最后修改人ID",
                    "id" : "f789d220-bc80-478d-a669-a4728588686c",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCreateEdit.LastChangedById",
                    "originalId" : "5001a33f-bc80-478d-a669-a4728588686c"
                  } ],
                  "name" : "AdministrativeInfoF789",
                  "displayName" : "更新信息"
                },
                "path" : "MomCreateEdit",
                "id" : "f789d220-1757-498f-ada5-fb5d9c965a71",
                "originalId" : "f789d220-1757-498f-ada5-fb5d9c965a71",
                "label" : "momCreateEdit",
                "code" : "MomCreateEdit",
                "bindingField" : "momCreateEdit",
                "bindingPath" : "momCreateEdit",
                "name" : "新增和更新的人和时间"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "MultiTextBox"
                },
                "defaultValue" : "",
                "readonly" : false,
                "require" : false,
                "type" : {
                  "$type" : "TextType",
                  "displayName" : "文本",
                  "length" : 0,
                  "name" : "Text"
                },
                "path" : "MomNotes",
                "id" : "9d5017e4-d763-4bd9-8bd5-5183bb390cfa",
                "originalId" : "9d5017e4-d763-4bd9-8bd5-5183bb390cfa",
                "label" : "momNotes",
                "code" : "MomNotes",
                "bindingField" : "momNotes",
                "bindingPath" : "momNotes",
                "name" : "备注"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "EnumField"
                },
                "defaultValue" : "",
                "readonly" : false,
                "require" : false,
                "type" : {
                  "$type" : "EnumType",
                  "displayName" : "枚举",
                  "enumValues" : [ {
                    "name" : "已完成",
                    "value" : "0"
                  }, {
                    "name" : "存草稿",
                    "value" : "1"
                  }, {
                    "name" : "已红冲",
                    "value" : "2"
                  }, {
                    "name" : "待出库",
                    "value" : "3"
                  }, {
                    "name" : "待入库",
                    "value" : "4"
                  } ],
                  "valueType" : {
                    "$type" : "StringType",
                    "displayName" : "字符串",
                    "length" : 36,
                    "name" : "String"
                  },
                  "name" : "Enum"
                },
                "path" : "MomDocumentState",
                "id" : "590ecb0d-a726-4602-9e08-f87d01e7948c",
                "originalId" : "590ecb0d-a726-4602-9e08-f87d01e7948c",
                "label" : "momDocumentState",
                "code" : "MomDocumentState",
                "bindingField" : "momDocumentState",
                "bindingPath" : "momDocumentState",
                "name" : "单据状态"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "NumericBox"
                },
                "defaultValue" : "",
                "readonly" : false,
                "require" : false,
                "type" : {
                  "$type" : "NumericType",
                  "displayName" : "数字",
                  "precision" : 2,
                  "length" : 18,
                  "name" : "Number"
                },
                "path" : "MomTotalNumber",
                "id" : "994a291e-fe3d-4cfe-ab30-ac32525edbd9",
                "originalId" : "994a291e-fe3d-4cfe-ab30-ac32525edbd9",
                "label" : "momTotalNumber",
                "code" : "MomTotalNumber",
                "bindingField" : "momTotalNumber",
                "bindingPath" : "momTotalNumber",
                "name" : "库存总数"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "零件编号",
                "id" : "fc31ee26-f24b-4612-8a27-c424d572f4cf",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomPartNumber",
                "label" : "momPartNumber",
                "code" : "MomPartNumber",
                "originalId" : "fc31ee26-f24b-4612-8a27-c424d572f4cf",
                "bindingField" : "momPartNumber",
                "bindingPath" : "momPartNumber"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "零件名称",
                "id" : "669128cb-7995-436d-81c3-71f81ed8b712",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomPartName",
                "label" : "momPartName",
                "code" : "MomPartName",
                "originalId" : "669128cb-7995-436d-81c3-71f81ed8b712",
                "bindingField" : "momPartName",
                "bindingPath" : "momPartName"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "零件图号",
                "id" : "02eb92fd-3c28-41cf-8f0f-20483f27ec81",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomPartDrawingNumber",
                "label" : "momPartDrawingNumber",
                "code" : "MomPartDrawingNumber",
                "originalId" : "02eb92fd-3c28-41cf-8f0f-20483f27ec81",
                "bindingField" : "momPartDrawingNumber",
                "bindingPath" : "momPartDrawingNumber"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "材质",
                "id" : "a80066fc-cd94-4529-a17b-207b0524304a",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomMaterialQuality",
                "label" : "momMaterialQuality",
                "code" : "MomMaterialQuality",
                "originalId" : "a80066fc-cd94-4529-a17b-207b0524304a",
                "bindingField" : "momMaterialQuality",
                "bindingPath" : "momMaterialQuality"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "规格",
                "id" : "87125d34-1995-44b5-aecb-7044841117e3",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomSpecifications",
                "label" : "momSpecifications",
                "code" : "MomSpecifications",
                "originalId" : "87125d34-1995-44b5-aecb-7044841117e3",
                "bindingField" : "momSpecifications",
                "bindingPath" : "momSpecifications"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "重量",
                "id" : "169b5826-5a60-4594-9155-8484a22aabe3",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomWeight",
                "label" : "momWeight",
                "code" : "MomWeight",
                "originalId" : "169b5826-5a60-4594-9155-8484a22aabe3",
                "bindingField" : "momWeight",
                "bindingPath" : "momWeight"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "入库数量",
                "id" : "6dfd5e5b-03b2-4cd5-a422-15a669025776",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomNumber",
                "label" : "momNumber",
                "code" : "MomNumber",
                "originalId" : "6dfd5e5b-03b2-4cd5-a422-15a669025776",
                "bindingField" : "momNumber",
                "bindingPath" : "momNumber"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "箱号",
                "id" : "ea690857-bb16-4bda-a206-131c583c5237",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBoxNo",
                "label" : "momBoxNo",
                "code" : "MomBoxNo",
                "originalId" : "ea690857-bb16-4bda-a206-131c583c5237",
                "bindingField" : "momBoxNo",
                "bindingPath" : "momBoxNo"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "工艺路线",
                "id" : "9b3388f5-be72-4841-a970-4b15c5e78733",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomProcessRoute",
                "label" : "momProcessRoute",
                "code" : "MomProcessRoute",
                "originalId" : "9b3388f5-be72-4841-a970-4b15c5e78733",
                "bindingField" : "momProcessRoute",
                "bindingPath" : "momProcessRoute"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "入库货位",
                "id" : "0fc66b09-9573-4e96-ba8b-19a5e38c6f18",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomGoodsAllocation",
                "label" : "momGoodsAllocation",
                "code" : "MomGoodsAllocation",
                "originalId" : "0fc66b09-9573-4e96-ba8b-19a5e38c6f18",
                "bindingField" : "momGoodsAllocation",
                "bindingPath" : "momGoodsAllocation"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "入库库区",
                "id" : "a98d49f5-a3f2-404d-8c00-d05d854f0260",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomReservoirArea",
                "label" : "momReservoirArea",
                "code" : "MomReservoirArea",
                "originalId" : "a98d49f5-a3f2-404d-8c00-d05d854f0260",
                "bindingField" : "momReservoirArea",
                "bindingPath" : "momReservoirArea"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "name" : "入库时间",
                "id" : "a39a15ee-e68a-4034-8fc9-db00ceaec59f",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                },
                "path" : "MomlnOrOutBoundTime",
                "label" : "momlnOrOutBoundTime",
                "code" : "MomlnOrOutBoundTime",
                "originalId" : "a39a15ee-e68a-4034-8fc9-db00ceaec59f",
                "bindingField" : "momlnOrOutBoundTime",
                "bindingPath" : "momlnOrOutBoundTime"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "出库单据编号",
                "id" : "c27af329-e083-47e8-8962-186af08f003a",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomOutCode",
                "label" : "momOutCode",
                "code" : "MomOutCode",
                "originalId" : "c27af329-e083-47e8-8962-186af08f003a",
                "bindingField" : "momOutCode",
                "bindingPath" : "momOutCode"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "name" : "子表数据id",
                "id" : "452ea4a8-2226-4475-a7b0-60de2a23e388",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "ChildId",
                "label" : "childId",
                "originalId" : "452ea4a8-2226-4475-a7b0-60de2a23e388",
                "bindingField" : "childId",
                "bindingPath" : "childId",
                "code" : "ChildId"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "name" : "退库单据编号",
                "id" : "26bc4bda-7751-463a-9028-ae7d5dfc287c",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomReturnNumber",
                "label" : "momReturnNumber",
                "originalId" : "26bc4bda-7751-463a-9028-ae7d5dfc287c",
                "bindingField" : "momReturnNumber",
                "bindingPath" : "momReturnNumber",
                "code" : "MomReturnNumber"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "code" : "MomReportLossesCode",
                "path" : "MomReportLossesCode",
                "originalId" : "fe3d0739-6d42-4a9d-b38b-f32c5fa79d69",
                "bindingPath" : "momReportLossesCode",
                "bindingField" : "momReportLossesCode",
                "label" : "momReportLossesCode",
                "name" : "报损编号",
                "id" : "fe3d0739-6d42-4a9d-b38b-f32c5fa79d69",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                }
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "code" : "MomReportOverflowCode",
                "path" : "MomReportOverflowCode",
                "originalId" : "e815b8d2-75d3-4993-80a0-7a02c31f9c9c",
                "bindingPath" : "momReportOverflowCode",
                "bindingField" : "momReportOverflowCode",
                "label" : "momReportOverflowCode",
                "name" : "报溢编号",
                "id" : "e815b8d2-75d3-4993-80a0-7a02c31f9c9c",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                }
              }, {
                "$type" : "ComplexField",
                "code" : "MomTeamId",
                "path" : "MomTeamId",
                "originalId" : "c754e05c-912e-4ea1-8395-0700b73e2a8e",
                "bindingPath" : "momTeamId",
                "bindingField" : "momTeamId",
                "label" : "momTeamId",
                "name" : "班组id",
                "id" : "c754e05c-912e-4ea1-8395-0700b73e2a8e",
                "type" : {
                  "$type" : "EntityType",
                  "primary" : "momTeamId",
                  "entities" : [ ],
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "code" : "MomTeamId",
                    "path" : "MomTeamId.MomTeamId",
                    "originalId" : "2a1d9482-106c-4e4a-bbf7-19af8dae5800",
                    "bindingPath" : "momTeamId.momTeamId",
                    "bindingField" : "momTeamId",
                    "label" : "momTeamId",
                    "name" : "班组id",
                    "id" : "2a1d9482-106c-4e4a-bbf7-19af8dae5800",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    }
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "code" : "ID",
                    "path" : "MomTeamId.MomTeamId_ID",
                    "originalId" : "c9a27af5-32c9-4527-9277-5b17ec9cb4cf",
                    "bindingPath" : "momTeamId.momTeamId_ID",
                    "bindingField" : "momTeamId_MomTeamId_ID",
                    "label" : "momTeamId_ID",
                    "name" : "主键",
                    "id" : "c9a27af5-32c9-4527-9277-5b17ec9cb4cf",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    }
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "code" : "MomTeamName",
                    "path" : "MomTeamId.MomTeamId_MomTeamName",
                    "originalId" : "4ff253bb-818c-4aa2-859a-5db8cf571870",
                    "bindingPath" : "momTeamId.momTeamId_MomTeamName",
                    "bindingField" : "momTeamId_MomTeamId_MomTeamName",
                    "label" : "momTeamId_MomTeamName",
                    "name" : "班组名称",
                    "id" : "4ff253bb-818c-4aa2-859a-5db8cf571870",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    }
                  } ],
                  "name" : "DGMOMGLHQYBZGL2a1d",
                  "displayName" : "班组管理"
                }
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "defaultValue" : "",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 100,
                  "name" : "String"
                },
                "id" : "a0f6ebea-4e08-44f3-bbc6-b335ba519f44",
                "bindingField" : "momJobNumber",
                "bindingPath" : "momJobNumber",
                "path" : "MomJobNumber",
                "originalId" : "a0f6ebea-4e08-44f3-bbc6-b335ba519f44",
                "label" : "momJobNumber",
                "code" : "MomJobNumber",
                "name" : "工号"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "defaultValue" : "",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 100,
                  "name" : "String"
                },
                "id" : "4ecd0e9f-98ec-455d-801f-1bc602c68418",
                "bindingField" : "momPartDrawingNo",
                "bindingPath" : "momPartDrawingNo",
                "path" : "MomPartDrawingNo",
                "originalId" : "4ecd0e9f-98ec-455d-801f-1bc602c68418",
                "label" : "momPartDrawingNo",
                "code" : "MomPartDrawingNo",
                "name" : "部件图号"
              }, {
                "$type" : "ComplexField",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "id" : "eadf4470-1e25-49a5-b9b9-e1eec7e07316",
                    "bindingField" : "momApplicant",
                    "bindingPath" : "momApplicant.momApplicant",
                    "path" : "MomApplicant.MomApplicant",
                    "originalId" : "eadf4470-1e25-49a5-b9b9-e1eec7e07316",
                    "label" : "momApplicant",
                    "code" : "MomApplicant",
                    "name" : "申请人"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "id" : "71142207-63ee-4036-9c5b-ba8bd15d8d0b",
                    "bindingField" : "momApplicant_MomApplicant_ID",
                    "bindingPath" : "momApplicant.momApplicant_ID",
                    "path" : "MomApplicant.MomApplicant_ID",
                    "originalId" : "71142207-63ee-4036-9c5b-ba8bd15d8d0b",
                    "label" : "momApplicant_ID",
                    "code" : "ID",
                    "name" : "ID"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "id" : "00493c19-5714-4765-9173-4df286d0c351",
                    "bindingField" : "momApplicant_MomApplicant_Code",
                    "bindingPath" : "momApplicant.momApplicant_Code",
                    "path" : "MomApplicant.MomApplicant_Code",
                    "originalId" : "00493c19-5714-4765-9173-4df286d0c351",
                    "label" : "momApplicant_Code",
                    "code" : "Code",
                    "name" : "编号"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "id" : "6b1ffe9f-b90f-46a0-9689-cd85660ed729",
                    "bindingField" : "momApplicant_MomApplicant_Name",
                    "bindingPath" : "momApplicant.momApplicant_Name",
                    "path" : "MomApplicant.MomApplicant_Name",
                    "originalId" : "6b1ffe9f-b90f-46a0-9689-cd85660ed729",
                    "label" : "momApplicant_Name",
                    "code" : "Name",
                    "name" : "名称"
                  } ],
                  "primary" : "momApplicant",
                  "entities" : [ ],
                  "displayName" : "用户",
                  "name" : "GspUserEadf"
                },
                "id" : "959c0db7-fa8b-4e1f-8301-8d18d56715b6",
                "bindingField" : "momApplicant",
                "bindingPath" : "momApplicant",
                "path" : "MomApplicant",
                "originalId" : "959c0db7-fa8b-4e1f-8301-8d18d56715b6",
                "label" : "momApplicant",
                "code" : "MomApplicant",
                "name" : "申请人"
              } ],
              "primary" : "id",
              "entities" : [ {
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : true,
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "ID",
                    "id" : "9d343dba-2889-4373-aef3-a4e445627910",
                    "originalId" : "9d343dba-2889-4373-aef3-a4e445627910",
                    "label" : "id",
                    "code" : "ID",
                    "bindingField" : "id",
                    "bindingPath" : "id",
                    "name" : "主键"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : true,
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "ParentID",
                    "id" : "953d2f45-d128-43f6-b10c-5e3258024b3a",
                    "originalId" : "953d2f45-d128-43f6-b10c-5e3258024b3a",
                    "label" : "parentID",
                    "code" : "ParentID",
                    "bindingField" : "parentID",
                    "bindingPath" : "parentID",
                    "name" : "上级对象主键"
                  }, {
                    "$type" : "ComplexField",
                    "type" : {
                      "$type" : "EntityType",
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "defaultValue" : "",
                        "readonly" : false,
                        "require" : false,
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 36,
                          "name" : "String"
                        },
                        "path" : "MomPartList.MomPartList",
                        "id" : "6bc38100-b755-4607-be35-d4d68550c5ca",
                        "originalId" : "6bc38100-b755-4607-be35-d4d68550c5ca",
                        "label" : "momPartList",
                        "code" : "MomPartList",
                        "bindingField" : "momPartList",
                        "bindingPath" : "momPartList.momPartList",
                        "name" : "零件清单id"
                      }, {
                        "$type" : "SimpleField",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "defaultValue" : "",
                        "readonly" : false,
                        "require" : false,
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 36,
                          "name" : "String"
                        },
                        "path" : "MomPartList.MomPartList_ID",
                        "id" : "92516c67-7b8a-4e6d-b33b-1e4facd1d395",
                        "originalId" : "92516c67-7b8a-4e6d-b33b-1e4facd1d395",
                        "label" : "momPartList_ID",
                        "code" : "ID",
                        "bindingField" : "momPartList_MomPartList_ID",
                        "bindingPath" : "momPartList.momPartList_ID",
                        "name" : "主键"
                      }, {
                        "$type" : "SimpleField",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "defaultValue" : "",
                        "readonly" : false,
                        "require" : false,
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 255,
                          "name" : "String"
                        },
                        "path" : "MomPartList.MomPartList_CompCode",
                        "id" : "4d523c0e-4d9f-44bd-8569-ff030b4e22df",
                        "originalId" : "4d523c0e-4d9f-44bd-8569-ff030b4e22df",
                        "label" : "momPartList_CompCode",
                        "code" : "CompCode",
                        "bindingField" : "momPartList_MomPartList_CompCode",
                        "bindingPath" : "momPartList.momPartList_CompCode",
                        "name" : "零件编码"
                      }, {
                        "$type" : "SimpleField",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "defaultValue" : "",
                        "readonly" : false,
                        "require" : false,
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 255,
                          "name" : "String"
                        },
                        "path" : "MomPartList.MomPartList_CompName",
                        "id" : "addbfc74-462c-4e20-962c-159dc5b5a4c8",
                        "originalId" : "addbfc74-462c-4e20-962c-159dc5b5a4c8",
                        "label" : "momPartList_CompName",
                        "code" : "CompName",
                        "bindingField" : "momPartList_MomPartList_CompName",
                        "bindingPath" : "momPartList.momPartList_CompName",
                        "name" : "零件名称"
                      }, {
                        "$type" : "SimpleField",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "defaultValue" : "",
                        "readonly" : false,
                        "require" : false,
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 255,
                          "name" : "String"
                        },
                        "path" : "MomPartList.MomPartList_Mrl",
                        "id" : "2d431b1b-49b2-4ff9-9a5e-a1ce0a9151b0",
                        "originalId" : "2d431b1b-49b2-4ff9-9a5e-a1ce0a9151b0",
                        "label" : "momPartList_Mrl",
                        "code" : "Mrl",
                        "bindingField" : "momPartList_MomPartList_Mrl",
                        "bindingPath" : "momPartList.momPartList_Mrl",
                        "name" : "材料"
                      }, {
                        "$type" : "SimpleField",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "defaultValue" : "",
                        "readonly" : false,
                        "require" : false,
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 255,
                          "name" : "String"
                        },
                        "path" : "MomPartList.MomPartList_SingleWeight",
                        "id" : "41b2a764-369c-4591-8e65-8e73a86ddab6",
                        "originalId" : "41b2a764-369c-4591-8e65-8e73a86ddab6",
                        "label" : "momPartList_SingleWeight",
                        "code" : "SingleWeight",
                        "bindingField" : "momPartList_MomPartList_SingleWeight",
                        "bindingPath" : "momPartList.momPartList_SingleWeight",
                        "name" : "单重"
                      }, {
                        "$type" : "SimpleField",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "defaultValue" : "",
                        "readonly" : false,
                        "require" : false,
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 255,
                          "name" : "String"
                        },
                        "path" : "MomPartList.MomPartList_PlmGuige",
                        "id" : "3c2c9591-5bde-406d-977b-08fd6d0c70fd",
                        "originalId" : "3c2c9591-5bde-406d-977b-08fd6d0c70fd",
                        "label" : "momPartList_PlmGuige",
                        "code" : "PlmGuige",
                        "bindingField" : "momPartList_MomPartList_PlmGuige",
                        "bindingPath" : "momPartList.momPartList_PlmGuige",
                        "name" : "PLM零件规格"
                      }, {
                        "$type" : "SimpleField",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "defaultValue" : "",
                        "readonly" : false,
                        "require" : false,
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 255,
                          "name" : "String"
                        },
                        "path" : "MomPartList.MomPartList_Drawing",
                        "id" : "db71d4e5-2179-47fa-a7e5-358cd1aad7ee",
                        "originalId" : "db71d4e5-2179-47fa-a7e5-358cd1aad7ee",
                        "label" : "momPartList_Drawing",
                        "code" : "Drawing",
                        "bindingField" : "momPartList_MomPartList_Drawing",
                        "bindingPath" : "momPartList.momPartList_Drawing",
                        "name" : "图号(零件图)"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "require" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "name" : "工艺路线",
                        "id" : "8d05241e-31e2-4991-adc5-e697f1bc19ff",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 255,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomPartList.MomPartList_RouteLine",
                        "label" : "momPartList_RouteLine",
                        "code" : "RouteLine",
                        "originalId" : "8d05241e-31e2-4991-adc5-e697f1bc19ff",
                        "bindingField" : "momPartList_MomPartList_RouteLine",
                        "bindingPath" : "momPartList.momPartList_RouteLine"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "multiLanguage" : false,
                        "require" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "name" : "所属部件GUID",
                        "id" : "58963dc5-1ed9-446a-a689-ca41b082ec47",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 255,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomPartList.MomPartList_SsbjGuid",
                        "label" : "momPartList_SsbjGuid",
                        "bindingField" : "momPartList_MomPartList_SsbjGuid",
                        "bindingPath" : "momPartList.momPartList_SsbjGuid",
                        "originalId" : "58963dc5-1ed9-446a-a689-ca41b082ec47",
                        "code" : "SsbjGuid"
                      } ],
                      "primary" : "momPartList",
                      "entities" : [ ],
                      "displayName" : "零件清单实体",
                      "name" : "DgFgmComponent6bc3"
                    },
                    "path" : "MomPartList",
                    "id" : "4182fb76-392e-4c1c-b219-faf36eacadf1",
                    "originalId" : "4182fb76-392e-4c1c-b219-faf36eacadf1",
                    "label" : "momPartList",
                    "code" : "MomPartList",
                    "bindingField" : "momPartList",
                    "bindingPath" : "momPartList",
                    "name" : "零件清单id"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "type" : {
                      "$type" : "NumericType",
                      "displayName" : "数字",
                      "precision" : 2,
                      "length" : 18,
                      "name" : "Number"
                    },
                    "path" : "MomCurrentInventory",
                    "id" : "3bca5935-87c8-4832-b942-2b7ba83f1bb2",
                    "originalId" : "3bca5935-87c8-4832-b942-2b7ba83f1bb2",
                    "label" : "momCurrentInventory",
                    "code" : "MomCurrentInventory",
                    "bindingField" : "momCurrentInventory",
                    "bindingPath" : "momCurrentInventory",
                    "name" : "当前库存"
                  }, {
                    "$type" : "ComplexField",
                    "type" : {
                      "$type" : "EntityType",
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "multiLanguage" : false,
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "defaultValue" : "",
                        "path" : "MomGoodsAllocation.MomGoodsAllocation",
                        "id" : "9de46035-b3ac-4a74-9830-f48a03195ba2",
                        "originalId" : "9de46035-b3ac-4a74-9830-f48a03195ba2",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 36,
                          "name" : "String"
                        },
                        "label" : "momGoodsAllocation",
                        "code" : "MomGoodsAllocation",
                        "bindingField" : "momGoodsAllocation",
                        "bindingPath" : "momGoodsAllocation.momGoodsAllocation",
                        "name" : "入库货位"
                      }, {
                        "$type" : "SimpleField",
                        "multiLanguage" : false,
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "defaultValue" : "",
                        "path" : "MomGoodsAllocation.MomGoodsAllocation_ID",
                        "id" : "c68d6c3f-531f-46db-9dee-0ae2e87e1598",
                        "originalId" : "c68d6c3f-531f-46db-9dee-0ae2e87e1598",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 36,
                          "name" : "String"
                        },
                        "label" : "momGoodsAllocation_ID",
                        "code" : "ID",
                        "bindingField" : "momGoodsAllocation_MomGoodsAllocation_ID",
                        "bindingPath" : "momGoodsAllocation.momGoodsAllocation_ID",
                        "name" : "主键"
                      }, {
                        "$type" : "SimpleField",
                        "multiLanguage" : false,
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "defaultValue" : "",
                        "path" : "MomGoodsAllocation.MomGoodsAllocation_MomWarehouseName",
                        "id" : "40473201-387d-4f2c-a644-675c977b1194",
                        "originalId" : "40473201-387d-4f2c-a644-675c977b1194",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 36,
                          "name" : "String"
                        },
                        "label" : "momGoodsAllocation_MomWarehouseName",
                        "code" : "MomWarehouseName",
                        "bindingField" : "momGoodsAllocation_MomGoodsAllocation_MomWarehouseName",
                        "bindingPath" : "momGoodsAllocation.momGoodsAllocation_MomWarehouseName",
                        "name" : "仓库名称"
                      }, {
                        "$type" : "SimpleField",
                        "multiLanguage" : false,
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "defaultValue" : "",
                        "path" : "MomGoodsAllocation.MomGoodsAllocation_MomReservoirAreaMessage",
                        "id" : "587e9cab-1abe-41bb-bb3c-211327da3339",
                        "originalId" : "587e9cab-1abe-41bb-bb3c-211327da3339",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 36,
                          "name" : "String"
                        },
                        "label" : "momGoodsAllocation_MomReservoirAreaMessage",
                        "code" : "MomReservoirAreaMessage",
                        "bindingField" : "momGoodsAllocation_MomGoodsAllocation_MomReservoirAreaMessage",
                        "bindingPath" : "momGoodsAllocation.momGoodsAllocation_MomReservoirAreaMessage",
                        "name" : "库区信息"
                      }, {
                        "$type" : "SimpleField",
                        "multiLanguage" : false,
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "defaultValue" : "",
                        "path" : "MomGoodsAllocation.MomGoodsAllocation_MomGoodsAllocation",
                        "id" : "325060cd-299e-42d8-ba58-b555822c27cd",
                        "originalId" : "325060cd-299e-42d8-ba58-b555822c27cd",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 99,
                          "name" : "String"
                        },
                        "label" : "momGoodsAllocation_MomGoodsAllocation",
                        "code" : "MomGoodsAllocation",
                        "bindingField" : "momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation",
                        "bindingPath" : "momGoodsAllocation.momGoodsAllocation_MomGoodsAllocation",
                        "name" : "货位"
                      }, {
                        "$type" : "SimpleField",
                        "multiLanguage" : false,
                        "readonly" : false,
                        "editor" : {
                          "$type" : "MultiTextBox"
                        },
                        "require" : false,
                        "defaultValue" : "",
                        "path" : "MomGoodsAllocation.MomGoodsAllocation_MomNotes",
                        "id" : "1f180800-b55d-464f-bef7-a270f1e33012",
                        "originalId" : "1f180800-b55d-464f-bef7-a270f1e33012",
                        "type" : {
                          "$type" : "TextType",
                          "displayName" : "文本",
                          "length" : 0,
                          "name" : "Text"
                        },
                        "label" : "momGoodsAllocation_MomNotes",
                        "code" : "MomNotes",
                        "bindingField" : "momGoodsAllocation_MomGoodsAllocation_MomNotes",
                        "bindingPath" : "momGoodsAllocation.momGoodsAllocation_MomNotes",
                        "name" : "备注"
                      }, {
                        "$type" : "SimpleField",
                        "multiLanguage" : false,
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "defaultValue" : "",
                        "path" : "MomGoodsAllocation.MomGoodsAllocation_MomWarehouseName_ID",
                        "id" : "bfdba0fe-8a85-4576-83a9-986e7c3bd1f8",
                        "originalId" : "bfdba0fe-8a85-4576-83a9-986e7c3bd1f8",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 36,
                          "name" : "String"
                        },
                        "label" : "momGoodsAllocation_MomWarehouseName_ID",
                        "code" : "ID(MomWarehouseName)",
                        "bindingField" : "momGoodsAllocation_MomGoodsAllocation_MomWarehouseName_ID",
                        "bindingPath" : "momGoodsAllocation.momGoodsAllocation_MomWarehouseName_ID",
                        "name" : "主键"
                      }, {
                        "$type" : "SimpleField",
                        "multiLanguage" : false,
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "defaultValue" : "",
                        "path" : "MomGoodsAllocation.MomGoodsAllocation_MomWarehouseName_MomWarehouseName",
                        "id" : "dada2071-95a3-407b-9b97-25fdfdd94345",
                        "originalId" : "dada2071-95a3-407b-9b97-25fdfdd94345",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 99,
                          "name" : "String"
                        },
                        "label" : "momGoodsAllocation_MomWarehouseName_MomWarehouseName",
                        "code" : "MomWarehouseName(MomWarehouseName)",
                        "bindingField" : "momGoodsAllocation_MomGoodsAllocation_MomWarehouseName_MomWarehouseName",
                        "bindingPath" : "momGoodsAllocation.momGoodsAllocation_MomWarehouseName_MomWarehouseName",
                        "name" : "仓库名称"
                      }, {
                        "$type" : "SimpleField",
                        "multiLanguage" : false,
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "defaultValue" : "",
                        "path" : "MomGoodsAllocation.MomGoodsAllocation_MomReservoirAreaMessage_MomReservoirAreaCode",
                        "id" : "a7021c15-dcbb-4a26-b489-eb79080cf6ba",
                        "originalId" : "a7021c15-dcbb-4a26-b489-eb79080cf6ba",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 30,
                          "name" : "String"
                        },
                        "label" : "momGoodsAllocation_MomReservoirAreaMessage_MomReservoirAreaCode",
                        "code" : "MomReservoirAreaCode(MomReservoirAreaMessage)",
                        "bindingField" : "momGoodsAllocation_MomGoodsAllocation_MomReservoirAreaMessage_MomReservoirAreaCode",
                        "bindingPath" : "momGoodsAllocation.momGoodsAllocation_MomReservoirAreaMessage_MomReservoirAreaCode",
                        "name" : "库区编码"
                      }, {
                        "$type" : "SimpleField",
                        "multiLanguage" : false,
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "defaultValue" : "",
                        "path" : "MomGoodsAllocation.MomGoodsAllocation_MomReservoirAreaMessage_MomReservoirAreaName",
                        "id" : "2fc07f12-c596-4e40-b655-9d17e0452ad1",
                        "originalId" : "2fc07f12-c596-4e40-b655-9d17e0452ad1",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 99,
                          "name" : "String"
                        },
                        "label" : "momGoodsAllocation_MomReservoirAreaMessage_MomReservoirAreaName",
                        "code" : "MomReservoirAreaName(MomReservoirAreaMessage)",
                        "bindingField" : "momGoodsAllocation_MomGoodsAllocation_MomReservoirAreaMessage_MomReservoirAreaName",
                        "bindingPath" : "momGoodsAllocation.momGoodsAllocation_MomReservoirAreaMessage_MomReservoirAreaName",
                        "name" : "库区名称"
                      }, {
                        "$type" : "SimpleField",
                        "multiLanguage" : false,
                        "readonly" : false,
                        "editor" : {
                          "$type" : "EnumField"
                        },
                        "require" : false,
                        "defaultValue" : "",
                        "path" : "MomGoodsAllocation.MomGoodsAllocation_MomReservoirAreaMessage_MomReservoirAreaType",
                        "id" : "ac7d931e-5fd3-4f49-bdc9-c14462cd9fa0",
                        "originalId" : "ac7d931e-5fd3-4f49-bdc9-c14462cd9fa0",
                        "type" : {
                          "$type" : "EnumType",
                          "displayName" : "枚举",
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
                          } ],
                          "name" : "Enum"
                        },
                        "label" : "momGoodsAllocation_MomReservoirAreaMessage_MomReservoirAreaType",
                        "code" : "MomReservoirAreaType(MomReservoirAreaMessage)",
                        "bindingField" : "momGoodsAllocation_MomGoodsAllocation_MomReservoirAreaMessage_MomReservoirAreaType",
                        "bindingPath" : "momGoodsAllocation.momGoodsAllocation_MomReservoirAreaMessage_MomReservoirAreaType",
                        "name" : "库区类型"
                      }, {
                        "$type" : "SimpleField",
                        "multiLanguage" : false,
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "defaultValue" : "",
                        "path" : "MomGoodsAllocation.MomGoodsAllocation_MomReservoirAreaMessage_ID",
                        "id" : "048d5890-74d0-42f7-a84f-2e92b85c1f43",
                        "originalId" : "048d5890-74d0-42f7-a84f-2e92b85c1f43",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 36,
                          "name" : "String"
                        },
                        "label" : "momGoodsAllocation_MomReservoirAreaMessage_ID",
                        "code" : "ID(MomReservoirAreaMessage)",
                        "bindingField" : "momGoodsAllocation_MomGoodsAllocation_MomReservoirAreaMessage_ID",
                        "bindingPath" : "momGoodsAllocation.momGoodsAllocation_MomReservoirAreaMessage_ID",
                        "name" : "主键"
                      } ],
                      "primary" : "momGoodsAllocation",
                      "entities" : [ ],
                      "displayName" : "货位信息",
                      "name" : "DGMOMGLLJJCKGLHWXX9de4"
                    },
                    "path" : "MomGoodsAllocation",
                    "id" : "69ef357d-c851-442d-b435-1b287dbcfd9a",
                    "originalId" : "69ef357d-c851-442d-b435-1b287dbcfd9a",
                    "label" : "momGoodsAllocation",
                    "code" : "MomGoodsAllocation",
                    "bindingField" : "momGoodsAllocation",
                    "bindingPath" : "momGoodsAllocation",
                    "name" : "入库货位"
                  }, {
                    "$type" : "ComplexField",
                    "type" : {
                      "$type" : "EntityType",
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "defaultValue" : "",
                        "readonly" : false,
                        "require" : false,
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 36,
                          "name" : "String"
                        },
                        "path" : "MomReservoirArea.MomReservoirArea",
                        "id" : "433339e7-a2cc-4755-a22e-4712496a7892",
                        "originalId" : "433339e7-a2cc-4755-a22e-4712496a7892",
                        "label" : "momReservoirArea",
                        "code" : "MomReservoirArea",
                        "bindingField" : "momReservoirArea",
                        "bindingPath" : "momReservoirArea.momReservoirArea",
                        "name" : "入库库区"
                      }, {
                        "$type" : "SimpleField",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "defaultValue" : "",
                        "readonly" : false,
                        "require" : false,
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 36,
                          "name" : "String"
                        },
                        "path" : "MomReservoirArea.MomReservoirArea_ID",
                        "id" : "29786443-d9ef-4ba5-ac8f-0b649965dd29",
                        "originalId" : "29786443-d9ef-4ba5-ac8f-0b649965dd29",
                        "label" : "momReservoirArea_ID",
                        "code" : "ID",
                        "bindingField" : "momReservoirArea_MomReservoirArea_ID",
                        "bindingPath" : "momReservoirArea.momReservoirArea_ID",
                        "name" : "主键"
                      }, {
                        "$type" : "SimpleField",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "defaultValue" : "",
                        "readonly" : false,
                        "require" : false,
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 36,
                          "name" : "String"
                        },
                        "path" : "MomReservoirArea.MomReservoirArea_MomWarehouseName",
                        "id" : "1e4fb521-73a0-4ee6-8b5d-7b03926e239a",
                        "originalId" : "1e4fb521-73a0-4ee6-8b5d-7b03926e239a",
                        "label" : "momReservoirArea_MomWarehouseName",
                        "code" : "MomWarehouseName",
                        "bindingField" : "momReservoirArea_MomReservoirArea_MomWarehouseName",
                        "bindingPath" : "momReservoirArea.momReservoirArea_MomWarehouseName",
                        "name" : "仓库名称"
                      }, {
                        "$type" : "SimpleField",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "defaultValue" : "",
                        "readonly" : false,
                        "require" : false,
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 30,
                          "name" : "String"
                        },
                        "path" : "MomReservoirArea.MomReservoirArea_MomReservoirAreaCode",
                        "id" : "9af453ae-f404-4c37-b1dd-968a0520bf37",
                        "originalId" : "9af453ae-f404-4c37-b1dd-968a0520bf37",
                        "label" : "momReservoirArea_MomReservoirAreaCode",
                        "code" : "MomReservoirAreaCode",
                        "bindingField" : "momReservoirArea_MomReservoirArea_MomReservoirAreaCode",
                        "bindingPath" : "momReservoirArea.momReservoirArea_MomReservoirAreaCode",
                        "name" : "库区编码"
                      }, {
                        "$type" : "SimpleField",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "defaultValue" : "",
                        "readonly" : false,
                        "require" : false,
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 99,
                          "name" : "String"
                        },
                        "path" : "MomReservoirArea.MomReservoirArea_MomReservoirAreaName",
                        "id" : "fcde7cb4-d215-4dcf-a6fc-3f11eadf1453",
                        "originalId" : "fcde7cb4-d215-4dcf-a6fc-3f11eadf1453",
                        "label" : "momReservoirArea_MomReservoirAreaName",
                        "code" : "MomReservoirAreaName",
                        "bindingField" : "momReservoirArea_MomReservoirArea_MomReservoirAreaName",
                        "bindingPath" : "momReservoirArea.momReservoirArea_MomReservoirAreaName",
                        "name" : "库区名称"
                      }, {
                        "$type" : "SimpleField",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "EnumField"
                        },
                        "defaultValue" : "",
                        "readonly" : false,
                        "require" : false,
                        "type" : {
                          "$type" : "EnumType",
                          "displayName" : "枚举",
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
                          } ],
                          "valueType" : {
                            "$type" : "StringType",
                            "displayName" : "字符串",
                            "length" : 36,
                            "name" : "String"
                          },
                          "name" : "Enum"
                        },
                        "path" : "MomReservoirArea.MomReservoirArea_MomReservoirAreaType",
                        "id" : "f7a2e8ba-442a-4f23-943a-e37fdb735151",
                        "originalId" : "f7a2e8ba-442a-4f23-943a-e37fdb735151",
                        "label" : "momReservoirArea_MomReservoirAreaType",
                        "code" : "MomReservoirAreaType",
                        "bindingField" : "momReservoirArea_MomReservoirArea_MomReservoirAreaType",
                        "bindingPath" : "momReservoirArea.momReservoirArea_MomReservoirAreaType",
                        "name" : "库区类型"
                      }, {
                        "$type" : "SimpleField",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "defaultValue" : "",
                        "readonly" : false,
                        "require" : false,
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 36,
                          "name" : "String"
                        },
                        "path" : "MomReservoirArea.MomReservoirArea_MomAssignmentGroup",
                        "id" : "88100a49-34d0-43d6-bd79-c450139a7d60",
                        "originalId" : "88100a49-34d0-43d6-bd79-c450139a7d60",
                        "label" : "momReservoirArea_MomAssignmentGroup",
                        "code" : "MomAssignmentGroup",
                        "bindingField" : "momReservoirArea_MomReservoirArea_MomAssignmentGroup",
                        "bindingPath" : "momReservoirArea.momReservoirArea_MomAssignmentGroup",
                        "name" : "所属作业组"
                      }, {
                        "$type" : "SimpleField",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "defaultValue" : "",
                        "readonly" : false,
                        "require" : false,
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 36,
                          "name" : "String"
                        },
                        "path" : "MomReservoirArea.MomReservoirArea_MomWarehouseName_ID",
                        "id" : "948409d8-be26-47db-b333-aad6c4d95630",
                        "originalId" : "948409d8-be26-47db-b333-aad6c4d95630",
                        "label" : "momReservoirArea_MomWarehouseName_ID",
                        "code" : "ID(MomWarehouseName)",
                        "bindingField" : "momReservoirArea_MomReservoirArea_MomWarehouseName_ID",
                        "bindingPath" : "momReservoirArea.momReservoirArea_MomWarehouseName_ID",
                        "name" : "主键"
                      }, {
                        "$type" : "SimpleField",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "defaultValue" : "",
                        "readonly" : false,
                        "require" : false,
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 99,
                          "name" : "String"
                        },
                        "path" : "MomReservoirArea.MomReservoirArea_MomWarehouseName_MomWarehouseName",
                        "id" : "b2a978ec-2591-48f0-be12-bdb403a978fb",
                        "originalId" : "b2a978ec-2591-48f0-be12-bdb403a978fb",
                        "label" : "momReservoirArea_MomWarehouseName_MomWarehouseName",
                        "code" : "MomWarehouseName(MomWarehouseName)",
                        "bindingField" : "momReservoirArea_MomReservoirArea_MomWarehouseName_MomWarehouseName",
                        "bindingPath" : "momReservoirArea.momReservoirArea_MomWarehouseName_MomWarehouseName",
                        "name" : "仓库名称"
                      }, {
                        "$type" : "SimpleField",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "defaultValue" : "",
                        "readonly" : false,
                        "require" : false,
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 36,
                          "name" : "String"
                        },
                        "path" : "MomReservoirArea.MomReservoirArea_MomAssignmentGroup_ID",
                        "id" : "69db169d-e695-4696-b63e-35ae29c1f131",
                        "originalId" : "69db169d-e695-4696-b63e-35ae29c1f131",
                        "label" : "momReservoirArea_MomAssignmentGroup_ID",
                        "code" : "ID(MomAssignmentGroup)",
                        "bindingField" : "momReservoirArea_MomReservoirArea_MomAssignmentGroup_ID",
                        "bindingPath" : "momReservoirArea.momReservoirArea_MomAssignmentGroup_ID",
                        "name" : "主键"
                      }, {
                        "$type" : "SimpleField",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "defaultValue" : "",
                        "readonly" : false,
                        "require" : false,
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 36,
                          "name" : "String"
                        },
                        "path" : "MomReservoirArea.MomReservoirArea_MomAssignmentGroup_MomTeamName",
                        "id" : "9443b5f4-b531-43e8-a11b-0a8ed48f99b1",
                        "originalId" : "9443b5f4-b531-43e8-a11b-0a8ed48f99b1",
                        "label" : "momReservoirArea_MomAssignmentGroup_MomTeamName",
                        "code" : "MomTeamName(MomAssignmentGroup)",
                        "bindingField" : "momReservoirArea_MomReservoirArea_MomAssignmentGroup_MomTeamName",
                        "bindingPath" : "momReservoirArea.momReservoirArea_MomAssignmentGroup_MomTeamName",
                        "name" : "班组名称"
                      } ],
                      "primary" : "momReservoirArea",
                      "entities" : [ ],
                      "displayName" : "库区信息",
                      "name" : "DGMOMGLLJJCKGLKQXX4333"
                    },
                    "path" : "MomReservoirArea",
                    "id" : "e7d6ca5b-1bf9-4b3c-bba1-45415954deb2",
                    "originalId" : "e7d6ca5b-1bf9-4b3c-bba1-45415954deb2",
                    "label" : "momReservoirArea",
                    "code" : "MomReservoirArea",
                    "bindingField" : "momReservoirArea",
                    "bindingPath" : "momReservoirArea",
                    "name" : "入库库区"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "type" : {
                      "$type" : "NumericType",
                      "displayName" : "数字",
                      "precision" : 2,
                      "length" : 18,
                      "name" : "Number"
                    },
                    "path" : "MomNumber",
                    "id" : "18e56bbb-670a-4ec5-9812-c9055c1a5c1b",
                    "originalId" : "18e56bbb-670a-4ec5-9812-c9055c1a5c1b",
                    "label" : "momNumber",
                    "code" : "MomNumber",
                    "bindingField" : "momNumber",
                    "bindingPath" : "momNumber",
                    "name" : "入库数量"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomBoxNo",
                    "id" : "5cbab0ab-eb91-4709-8583-a1b180d45e9a",
                    "originalId" : "5cbab0ab-eb91-4709-8583-a1b180d45e9a",
                    "label" : "momBoxNo",
                    "code" : "MomBoxNo",
                    "bindingField" : "momBoxNo",
                    "bindingPath" : "momBoxNo",
                    "name" : "箱号"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "MultiTextBox"
                    },
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "type" : {
                      "$type" : "TextType",
                      "displayName" : "文本",
                      "length" : 0,
                      "name" : "Text"
                    },
                    "path" : "MomNotes",
                    "id" : "9fb73b26-31de-4096-a570-d9f22ecf6798",
                    "originalId" : "9fb73b26-31de-4096-a570-d9f22ecf6798",
                    "label" : "momNotes",
                    "code" : "MomNotes",
                    "bindingField" : "momNotes",
                    "bindingPath" : "momNotes",
                    "name" : "备注"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "CheckBox"
                    },
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "type" : {
                      "$type" : "BooleanType",
                      "displayName" : "布尔",
                      "name" : "Boolean"
                    },
                    "path" : "MomDataState",
                    "id" : "4cef01da-e1e7-4105-a984-6599d69e2ee9",
                    "originalId" : "4cef01da-e1e7-4105-a984-6599d69e2ee9",
                    "label" : "momDataState",
                    "code" : "MomDataState",
                    "bindingField" : "momDataState",
                    "bindingPath" : "momDataState",
                    "name" : "数据状态(0:有效，1:无效)"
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
                        "defaultValue" : "",
                        "readonly" : false,
                        "require" : false,
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 256,
                          "name" : "String"
                        },
                        "path" : "MomCreateEdit.CreatedBy",
                        "id" : "81864ba8-cbd0-415b-b9b5-2dd85c02e3d8",
                        "originalId" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8",
                        "label" : "createdBy",
                        "code" : "CreatedBy",
                        "bindingField" : "momCreateEdit_CreatedBy",
                        "bindingPath" : "momCreateEdit.createdBy",
                        "name" : "创建人"
                      }, {
                        "$type" : "SimpleField",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "DateBox",
                          "format" : "'yyyy-MM-dd'"
                        },
                        "defaultValue" : "",
                        "readonly" : false,
                        "require" : false,
                        "type" : {
                          "$type" : "DateTimeType",
                          "displayName" : "日期时间",
                          "name" : "DateTime"
                        },
                        "path" : "MomCreateEdit.CreatedOn",
                        "id" : "81864ba8-1961-459e-8e08-c613ea144d1c",
                        "originalId" : "c4b07f76-1961-459e-8e08-c613ea144d1c",
                        "label" : "createdOn",
                        "code" : "CreatedOn",
                        "bindingField" : "momCreateEdit_CreatedOn",
                        "bindingPath" : "momCreateEdit.createdOn",
                        "name" : "创建时间"
                      }, {
                        "$type" : "SimpleField",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "defaultValue" : "",
                        "readonly" : false,
                        "require" : false,
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 256,
                          "name" : "String"
                        },
                        "path" : "MomCreateEdit.LastChangedBy",
                        "id" : "81864ba8-db7d-4441-a911-2d11ca7e8a44",
                        "originalId" : "980fa808-db7d-4441-a911-2d11ca7e8a44",
                        "label" : "lastChangedBy",
                        "code" : "LastChangedBy",
                        "bindingField" : "momCreateEdit_LastChangedBy",
                        "bindingPath" : "momCreateEdit.lastChangedBy",
                        "name" : "最后修改人"
                      }, {
                        "$type" : "SimpleField",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "DateBox",
                          "format" : "'yyyy-MM-dd'"
                        },
                        "defaultValue" : "",
                        "readonly" : false,
                        "require" : false,
                        "type" : {
                          "$type" : "DateTimeType",
                          "displayName" : "日期时间",
                          "name" : "DateTime"
                        },
                        "path" : "MomCreateEdit.LastChangedOn",
                        "id" : "81864ba8-495b-4f29-a8fa-30644dd72fe6",
                        "originalId" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6",
                        "label" : "lastChangedOn",
                        "code" : "LastChangedOn",
                        "bindingField" : "momCreateEdit_LastChangedOn",
                        "bindingPath" : "momCreateEdit.lastChangedOn",
                        "name" : "最后修改时间"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "defaultValue" : "",
                        "readonly" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "label" : "createdById",
                        "code" : "CreatedById",
                        "bindingField" : "momCreateEdit_CreatedById",
                        "bindingPath" : "momCreateEdit.createdById",
                        "name" : "创建人ID",
                        "id" : "81864ba8-a671-4a90-82ba-273972ffa1ab",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomCreateEdit.CreatedById",
                        "originalId" : "cd3da972-a671-4a90-82ba-273972ffa1ab"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "defaultValue" : "",
                        "readonly" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "label" : "lastChangedById",
                        "code" : "LastChangedById",
                        "bindingField" : "momCreateEdit_LastChangedById",
                        "bindingPath" : "momCreateEdit.lastChangedById",
                        "name" : "最后修改人ID",
                        "id" : "81864ba8-bc80-478d-a669-a4728588686c",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomCreateEdit.LastChangedById",
                        "originalId" : "5001a33f-bc80-478d-a669-a4728588686c"
                      } ],
                      "name" : "AdministrativeInfo8186",
                      "displayName" : "更新信息"
                    },
                    "path" : "MomCreateEdit",
                    "id" : "81864ba8-c552-41f2-ba79-f8b656acd02f",
                    "originalId" : "81864ba8-c552-41f2-ba79-f8b656acd02f",
                    "label" : "momCreateEdit",
                    "code" : "MomCreateEdit",
                    "bindingField" : "momCreateEdit",
                    "bindingPath" : "momCreateEdit",
                    "name" : "新增和更新的人和时间"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "EnumField"
                    },
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "type" : {
                      "$type" : "EnumType",
                      "displayName" : "枚举",
                      "enumValues" : [ {
                        "name" : "否",
                        "value" : "0"
                      }, {
                        "name" : "已红冲",
                        "value" : "1"
                      } ],
                      "valueType" : {
                        "$type" : "StringType",
                        "displayName" : "字符串",
                        "length" : 36,
                        "name" : "String"
                      },
                      "name" : "Enum"
                    },
                    "path" : "MomRedRush",
                    "id" : "be3b0223-91ec-42d7-b78c-a7a37954d0c7",
                    "originalId" : "be3b0223-91ec-42d7-b78c-a7a37954d0c7",
                    "label" : "momRedRush",
                    "code" : "MomRedRush",
                    "bindingField" : "momRedRush",
                    "bindingPath" : "momRedRush",
                    "name" : "是否红冲"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "type" : {
                      "$type" : "DateTimeType",
                      "displayName" : "日期时间",
                      "name" : "DateTime"
                    },
                    "path" : "MomlnOrOutBoundTime",
                    "id" : "69f1d9c9-dc1b-44ca-bb51-a915b2cffa81",
                    "originalId" : "69f1d9c9-dc1b-44ca-bb51-a915b2cffa81",
                    "label" : "momlnOrOutBoundTime",
                    "code" : "MomlnOrOutBoundTime",
                    "bindingField" : "momlnOrOutBoundTime",
                    "bindingPath" : "momlnOrOutBoundTime",
                    "name" : "出入库时间"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "红冲后新数据的id",
                    "id" : "fd70a4ab-b433-4da7-a6a0-51174f62ea30",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomFlag",
                    "label" : "momFlag",
                    "originalId" : "fd70a4ab-b433-4da7-a6a0-51174f62ea30",
                    "bindingField" : "momFlag",
                    "bindingPath" : "momFlag",
                    "code" : "MomFlag"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "id" : "037f59ae-ed83-4bf0-94f2-87da4d2dde59",
                    "originalId" : "037f59ae-ed83-4bf0-94f2-87da4d2dde59",
                    "label" : "momCopyId",
                    "code" : "MomCopyId",
                    "name" : "临时id映射用(帮助id)",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCopyId",
                    "bindingField" : "momCopyId",
                    "bindingPath" : "momCopyId"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "path" : "ReturnableInventoryQuantity",
                    "type" : {
                      "$type" : "NumericType",
                      "displayName" : "数字",
                      "precision" : 2,
                      "length" : 18,
                      "name" : "Number"
                    },
                    "label" : "returnableInventoryQuantity",
                    "id" : "52d36fd9-3a48-43b3-9c7c-b09cb5bc8f77",
                    "code" : "ReturnableInventoryQuantity",
                    "originalId" : "52d36fd9-3a48-43b3-9c7c-b09cb5bc8f77",
                    "bindingPath" : "returnableInventoryQuantity",
                    "bindingField" : "returnableInventoryQuantity",
                    "name" : "可退库数量"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "defaultValue" : "",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 100,
                      "name" : "String"
                    },
                    "id" : "ad927396-a39d-4d0c-83f3-3c9ce4cfe3f3",
                    "bindingField" : "momMaterialCode",
                    "bindingPath" : "momMaterialCode",
                    "path" : "MomMaterialCode",
                    "originalId" : "ad927396-a39d-4d0c-83f3-3c9ce4cfe3f3",
                    "label" : "momMaterialCode",
                    "code" : "MomMaterialCode",
                    "name" : "物料编码"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "EnumField"
                    },
                    "require" : false,
                    "defaultValue" : "",
                    "path" : "MomDistributionStatus",
                    "id" : "3238c648-4905-4f9a-91e1-0ecd2609d794",
                    "originalId" : "3238c648-4905-4f9a-91e1-0ecd2609d794",
                    "type" : {
                      "$type" : "EnumType",
                      "displayName" : "枚举",
                      "valueType" : {
                        "$type" : "StringType",
                        "displayName" : "字符串",
                        "length" : 36,
                        "name" : "String"
                      },
                      "enumValues" : [ {
                        "name" : "未发放",
                        "value" : "0"
                      }, {
                        "name" : "已发放",
                        "value" : "1"
                      }, {
                        "name" : "关闭",
                        "value" : "2"
                      }, {
                        "name" : "部分发放",
                        "value" : "3"
                      } ],
                      "name" : "Enum"
                    },
                    "label" : "momDistributionStatus",
                    "code" : "MomDistributionStatus",
                    "bindingField" : "momDistributionStatus",
                    "bindingPath" : "momDistributionStatus",
                    "name" : "发放状态"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "require" : false,
                    "defaultValue" : "",
                    "path" : "MomApplyNumber",
                    "id" : "c76d6979-0929-4f0e-84c7-0d1915b3155f",
                    "originalId" : "c76d6979-0929-4f0e-84c7-0d1915b3155f",
                    "type" : {
                      "$type" : "NumericType",
                      "displayName" : "数字",
                      "precision" : 2,
                      "length" : 18,
                      "name" : "Number"
                    },
                    "label" : "momApplyNumber",
                    "code" : "MomApplyNumber",
                    "bindingField" : "momApplyNumber",
                    "bindingPath" : "momApplyNumber",
                    "name" : "申请数量"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "defaultValue" : "",
                    "path" : "MomBBID",
                    "id" : "47eee470-abc6-410b-ab3b-08dccd492b90",
                    "originalId" : "47eee470-abc6-410b-ab3b-08dccd492b90",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "label" : "momBBID",
                    "code" : "MomBBID",
                    "bindingField" : "momBBID",
                    "bindingPath" : "momBBID",
                    "name" : "报表ID"
                  } ],
                  "primary" : "id",
                  "entities" : [ ],
                  "displayName" : "零件出入库明细",
                  "name" : "DGMOMLJCRKMXSYM"
                },
                "id" : "46b76c6f-aa5a-4ce9-89f9-ee60c1f43543",
                "label" : "dgmomljcrkmxsyms",
                "code" : "DGMOMLJCRKMXSYM",
                "name" : "零件出入库明细"
              } ],
              "displayName" : "零件出入库",
              "name" : "DGMOMLJCRKSYM"
            },
            "id" : "d65d7273-d037-422e-8d0b-fa40f2ae5747",
            "label" : "dgmomljcrksyms",
            "code" : "DGMOMLJCRKSYM",
            "name" : "零件出入库"
          } ],
          "code" : "LJRKTAB_frm",
          "name" : "零件入库tab_frm"
        } ],
        "states" : [ ],
        "contents" : [ ],
        "stateMachines" : [ {
          "id" : "LJRKTAB_state_machine",
          "name" : "零件入库tab_frm",
          "uri" : "7e6f7d9e-6d0e-48fe-9e0d-e1ed9988c093",
          "code" : "LJRKTAB_frm",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMLJEJKLJCRK.DGMOMGLFGMLJEJKLJCRK.Front"
        } ],
        "viewmodels" : [ {
          "id" : "root-viewmodel",
          "code" : "root-viewmodel",
          "name" : "零件出入库",
          "fields" : [ ],
          "stateMachine" : "LJRKTAB_state_machine",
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
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "2fed5edd-49d8-4327-8e22-59564259ce25",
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
              "value" : "modalcontainer_6460",
              "defaultValue" : null
            }, {
              "name" : "params",
              "shownName" : "传递给弹框的表单变量",
              "value" : "{\"action\":\"rootviewmodelinitadd1\"}",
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
            "id" : "b5c2f439-ceba-4134-830a-a169163059bb",
            "code" : "rootviewmodelopenDialog2",
            "name" : "弹出窗口2",
            "params" : [ {
              "name" : "config",
              "shownName" : "模态框配置",
              "value" : "{\"width\":\"1200\",\"height\":\"800\",\"cancelChanges\":true,\"title\":\"\"}",
              "defaultValue" : null
            }, {
              "name" : "modalId",
              "shownName" : "模态框内的组件",
              "value" : "modalcontainer_6460",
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
          }, {
            "id" : "0862837e-7eb7-4c5b-b456-1a89b795ab57",
            "code" : "toolBarItemClick",
            "name" : "复制点击事件",
            "params" : [ ],
            "handlerName" : "toolBarItemClick",
            "cmpId" : "a2b47a40-cbf8-4ba3-afb2-997cdbe171e2",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "d14fdb93-7ffd-4f65-a467-99cbb6f6a693",
            "code" : "rootviewmodelmymethod1",
            "name" : "选择单条数据1",
            "params" : [ {
              "name" : "method",
              "shownName" : "method",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "mymethod",
            "cmpId" : "a2b47a40-cbf8-4ba3-afb2-997cdbe171e2",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "01158b1f-89db-4e0f-8561-9b70beb359f5",
            "code" : "rootviewmodelmymethod2",
            "name" : "选择单条数据2",
            "params" : [ {
              "name" : "method",
              "shownName" : "method",
              "value" : "rootviewmodelopenDialog2",
              "defaultValue" : null
            } ],
            "handlerName" : "mymethod",
            "cmpId" : "a2b47a40-cbf8-4ba3-afb2-997cdbe171e2",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "0da8826b-7d24-4063-b398-bd1e4901c69b",
            "code" : "rootviewmodelopenDialog3",
            "name" : "弹出窗口3",
            "params" : [ {
              "name" : "config",
              "shownName" : "模态框配置",
              "value" : "{\"width\":\"1200\",\"height\":\"800\",\"cancelChanges\":true,\"title\":\"\"}",
              "defaultValue" : null
            }, {
              "name" : "modalId",
              "shownName" : "模态框内的组件",
              "value" : "modalcontainer_6460",
              "defaultValue" : null
            }, {
              "name" : "params",
              "shownName" : "传递给弹框的表单变量",
              "value" : "{\"id\":\"{DATA~/#{root-component}/id}\",\"action\":\"rootviewmodelcopy1\"}",
              "defaultValue" : null
            } ],
            "handlerName" : "openDialog",
            "cmpId" : "622b5a66-ea4e-4b29-a9ba-7fa59622aafa",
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
          "enableUnifiedSession" : false,
          "enableValidation" : false
        }, {
          "id" : "data-grid-component-viewmodel",
          "code" : "data-grid-component-viewmodel",
          "name" : "零件出入库",
          "fields" : [ {
            "type" : "Form",
            "id" : "79bcc219-85ed-4848-a5f0-cf2f1a612066",
            "fieldName" : "momCode",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "4831c705-5332-43e0-b68d-4ffedde403ef",
            "fieldName" : "momManufacturers",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "20dfc0d5-f21a-4aed-835f-9d542a37010f",
            "fieldName" : "momWarehouseId_MomWarehouseId_MomWarehouseName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "75c3e28e-11a6-410b-8e50-51f1a9c3a38f",
            "fieldName" : "momProductionPlan_MomProductionPlan_momJobNumber",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "8502c2fb-dc24-46cb-8b95-b2fb8ddfade4",
            "fieldName" : "momProductionPlan_MomProductionPlan_momPartsDrawingNumber",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "ed26be23-88ae-45cb-9a90-b1bdeecce699",
            "fieldName" : "momProductionPlan_MomProductionPlan_momPartsDrawingName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "9d5017e4-d763-4bd9-8bd5-5183bb390cfa",
            "fieldName" : "momNotes",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "590ecb0d-a726-4602-9e08-f87d01e7948c",
            "fieldName" : "momDocumentState",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "change"
          }, {
            "type" : "Form",
            "id" : "fc31ee26-f24b-4612-8a27-c424d572f4cf",
            "fieldName" : "momPartNumber",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "669128cb-7995-436d-81c3-71f81ed8b712",
            "fieldName" : "momPartName",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "02eb92fd-3c28-41cf-8f0f-20483f27ec81",
            "fieldName" : "momPartDrawingNumber",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "a80066fc-cd94-4529-a17b-207b0524304a",
            "fieldName" : "momMaterialQuality",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "87125d34-1995-44b5-aecb-7044841117e3",
            "fieldName" : "momSpecifications",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "169b5826-5a60-4594-9155-8484a22aabe3",
            "fieldName" : "momWeight",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "重量/kg"
            }
          }, {
            "type" : "Form",
            "id" : "6dfd5e5b-03b2-4cd5-a422-15a669025776",
            "fieldName" : "momNumber",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "入库数量"
            }
          }, {
            "type" : "Form",
            "id" : "ea690857-bb16-4bda-a206-131c583c5237",
            "fieldName" : "momBoxNo",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "9b3388f5-be72-4841-a970-4b15c5e78733",
            "fieldName" : "momProcessRoute",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "0fc66b09-9573-4e96-ba8b-19a5e38c6f18",
            "fieldName" : "momGoodsAllocation",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "a98d49f5-a3f2-404d-8c00-d05d854f0260",
            "fieldName" : "momReservoirArea",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "a39a15ee-e68a-4034-8fc9-db00ceaec59f",
            "fieldName" : "momlnOrOutBoundTime",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "6a7b7350-4d5c-472c-a51b-6016397027c9",
            "fieldName" : "momHandledBy_MomHandledBy_Name",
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
            "id" : "f1e7815b-ac49-45a9-8f4c-3d1f653d462a",
            "code" : "datagridcomponentviewmodelopenDialog1",
            "name" : "弹出窗口1",
            "params" : [ {
              "name" : "config",
              "shownName" : "模态框配置",
              "value" : "{\"width\":\"1200\",\"height\":\"800\",\"cancelChanges\":true,\"title\":\"\"}",
              "defaultValue" : null
            }, {
              "name" : "modalId",
              "shownName" : "模态框内的组件",
              "value" : "modalcontainer_8626",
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
                "fieldConfigs" : [ {
                  "id" : "f2782adb-49f8-4835-9298-c031666fa9a6",
                  "labelCode" : "ID",
                  "code" : "ID",
                  "name" : "主键",
                  "control" : {
                    "id" : "f2782adb-49f8-4835-9298-c031666fa9a6",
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
                  "id" : "d160340d-e9ae-4d25-a0f5-95376d101358",
                  "labelCode" : "Version",
                  "code" : "Version",
                  "name" : "版本",
                  "control" : {
                    "id" : "d160340d-e9ae-4d25-a0f5-95376d101358",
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
                  "id" : "79bcc219-85ed-4848-a5f0-cf2f1a612066",
                  "labelCode" : "MomCode",
                  "code" : "MomCode",
                  "name" : "单据编号",
                  "control" : {
                    "id" : "79bcc219-85ed-4848-a5f0-cf2f1a612066",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "4831c705-5332-43e0-b68d-4ffedde403ef",
                  "labelCode" : "MomManufacturers",
                  "code" : "MomManufacturers",
                  "name" : "厂商",
                  "control" : {
                    "id" : "4831c705-5332-43e0-b68d-4ffedde403ef",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "2b0741a6-00f4-4bd3-8aa7-272beaeff73d",
                  "labelCode" : "MomWarehouseId.MomWarehouseId",
                  "code" : "MomWarehouseId",
                  "name" : "入库仓库id",
                  "control" : {
                    "id" : "2b0741a6-00f4-4bd3-8aa7-272beaeff73d",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "5dfbfde0-055a-4e84-acde-478de18cc540",
                  "labelCode" : "MomWarehouseId.MomWarehouseId_ID",
                  "code" : "ID",
                  "name" : "主键",
                  "control" : {
                    "id" : "5dfbfde0-055a-4e84-acde-478de18cc540",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "20dfc0d5-f21a-4aed-835f-9d542a37010f",
                  "labelCode" : "MomWarehouseId.MomWarehouseId_MomWarehouseName",
                  "code" : "MomWarehouseName",
                  "name" : "仓库名称",
                  "control" : {
                    "id" : "20dfc0d5-f21a-4aed-835f-9d542a37010f",
                    "controltype" : "combolist-help",
                    "require" : false,
                    "className" : "",
                    "helpId" : "4a786305-4f06-4aa5-a02a-ec5306445d33",
                    "uri" : "DGMOMLJCRKSYM.momWarehouseId_MomWarehouseId_MomWarehouseName",
                    "idField" : "id",
                    "valueField" : "id",
                    "textField" : "momWarehouseName",
                    "displayType" : "List",
                    "enableExtendLoadMethod" : true,
                    "enableFullTree" : false,
                    "loadTreeDataType" : "default",
                    "multiSelect" : false,
                    "expandLevel" : -1,
                    "panelHeight" : null,
                    "panelWidth" : null,
                    "conditions" : [ ],
                    "pageList" : "10,20,30,50",
                    "pageSize" : 20,
                    "displayFields" : "",
                    "mapFields" : "{'id':'momWarehouseId.momWarehouseId','momWarehouseName':'momWarehouseId.momWarehouseId_MomWarehouseName'}"
                  }
                }, {
                  "id" : "7e49dd80-d8af-4411-bcd9-960ee22d0958",
                  "labelCode" : "MomWarehouseId.MomWarehouseId_MomWarehouseCode",
                  "code" : "MomWarehouseCode",
                  "name" : "仓库编码",
                  "control" : {
                    "id" : "7e49dd80-d8af-4411-bcd9-960ee22d0958",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "f7447ba0-3df4-4ca5-aede-06139d36f087",
                  "labelCode" : "MomWarehouseId.MomWarehouseId_MomWarehouseHead",
                  "code" : "MomWarehouseHead",
                  "name" : "仓库负责人",
                  "control" : {
                    "id" : "f7447ba0-3df4-4ca5-aede-06139d36f087",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "0f62becd-18f5-4e6b-88c4-80e6c079f651",
                  "labelCode" : "MomWarehouseId.MomWarehouseId_MomAffiliatedFactory",
                  "code" : "MomAffiliatedFactory",
                  "name" : "所属工厂",
                  "control" : {
                    "id" : "0f62becd-18f5-4e6b-88c4-80e6c079f651",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "6bc81436-b830-4b70-bca5-5848b4dcebab",
                  "labelCode" : "MomWarehouseId.MomWarehouseId_MomWarehouseHead_ID",
                  "code" : "ID(MomWarehouseHead)",
                  "name" : "ID",
                  "control" : {
                    "id" : "6bc81436-b830-4b70-bca5-5848b4dcebab",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "ffa6252c-b2c3-46e6-b46f-2022a5bcb24c",
                  "labelCode" : "MomWarehouseId.MomWarehouseId_MomWarehouseHead_Name",
                  "code" : "Name(MomWarehouseHead)",
                  "name" : "名称",
                  "control" : {
                    "id" : "ffa6252c-b2c3-46e6-b46f-2022a5bcb24c",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "21b063c0-1fa0-41f8-8987-d82aa34dab83",
                  "labelCode" : "MomWarehouseId.MomWarehouseId_MomAffiliatedFactory_ID",
                  "code" : "ID(MomAffiliatedFactory)",
                  "name" : "主键",
                  "control" : {
                    "id" : "21b063c0-1fa0-41f8-8987-d82aa34dab83",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "85e71640-20f9-487b-bff5-8a236dda868a",
                  "labelCode" : "MomWarehouseId.MomWarehouseId_MomAffiliatedFactory_MomFactoryName",
                  "code" : "MomFactoryName(MomAffiliatedFactory)",
                  "name" : "工厂名称",
                  "control" : {
                    "id" : "85e71640-20f9-487b-bff5-8a236dda868a",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "09fb6943-0314-45c2-88e9-ae481c546338",
                  "labelCode" : "MomWarehouseId.MomWarehouseId_Workshopld",
                  "code" : "Workshopld",
                  "name" : "数据所属车间",
                  "control" : {
                    "id" : "09fb6943-0314-45c2-88e9-ae481c546338",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "50ac7446-ec27-4569-9f90-732f0874b5eb",
                  "labelCode" : "MomDocumentType",
                  "code" : "MomDocumentType",
                  "name" : "单据类型",
                  "control" : {
                    "id" : "50ac7446-ec27-4569-9f90-732f0874b5eb",
                    "controltype" : "dropdown",
                    "require" : false,
                    "valueType" : "1",
                    "enumValues" : [ {
                      "name" : "正常入库",
                      "value" : "0"
                    }, {
                      "name" : "报溢入库",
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
                  "id" : "caa8c0d0-5ebc-4c32-bc73-63c44eb771a6",
                  "labelCode" : "MomDocumentTime",
                  "code" : "MomDocumentTime",
                  "name" : "单据时间",
                  "control" : {
                    "id" : "caa8c0d0-5ebc-4c32-bc73-63c44eb771a6",
                    "controltype" : "date-time",
                    "require" : false,
                    "enableCustomFormat" : true,
                    "format" : "yyyy-MM-dd HH:mm:ss",
                    "returnFormat" : "yyyy-MM-dd HH:mm:ss",
                    "className" : ""
                  }
                }, {
                  "id" : "f8af019b-e9b6-4c2e-b590-82ffb01766ac",
                  "labelCode" : "MomProductionPlan.MomProductionPlan",
                  "code" : "MomProductionPlan",
                  "name" : "生产计划id",
                  "control" : {
                    "id" : "f8af019b-e9b6-4c2e-b590-82ffb01766ac",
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
                  "id" : "75c3e28e-11a6-410b-8e50-51f1a9c3a38f",
                  "labelCode" : "MomProductionPlan.MomProductionPlan_momJobNumber",
                  "code" : "momJobNumber",
                  "name" : "工号",
                  "control" : {
                    "id" : "75c3e28e-11a6-410b-8e50-51f1a9c3a38f",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "8502c2fb-dc24-46cb-8b95-b2fb8ddfade4",
                  "labelCode" : "MomProductionPlan.MomProductionPlan_momPartsDrawingNumber",
                  "code" : "momPartsDrawingNumber",
                  "name" : "部件图号",
                  "control" : {
                    "id" : "8502c2fb-dc24-46cb-8b95-b2fb8ddfade4",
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
                  "id" : "ed26be23-88ae-45cb-9a90-b1bdeecce699",
                  "labelCode" : "MomProductionPlan.MomProductionPlan_momPartsDrawingName",
                  "code" : "momPartsDrawingName",
                  "name" : "零件图号",
                  "control" : {
                    "id" : "ed26be23-88ae-45cb-9a90-b1bdeecce699",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "17af16a2-9c93-4125-884e-b75a30a90616",
                  "labelCode" : "MomProductionPlan.MomProductionPlan_ID",
                  "code" : "ID",
                  "name" : "主键",
                  "control" : {
                    "id" : "17af16a2-9c93-4125-884e-b75a30a90616",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "c63014ba-0c78-47ee-a302-e3ecbd4e5721",
                  "labelCode" : "MomDataState",
                  "code" : "MomDataState",
                  "name" : "数据状态(0:有效，1:无效)",
                  "control" : {
                    "id" : "c63014ba-0c78-47ee-a302-e3ecbd4e5721",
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
                  "id" : "f789d220-cbd0-415b-b9b5-2dd85c02e3d8",
                  "labelCode" : "MomCreateEdit.CreatedBy",
                  "code" : "CreatedBy",
                  "name" : "创建人",
                  "control" : {
                    "id" : "f789d220-cbd0-415b-b9b5-2dd85c02e3d8",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "f789d220-1961-459e-8e08-c613ea144d1c",
                  "labelCode" : "MomCreateEdit.CreatedOn",
                  "code" : "CreatedOn",
                  "name" : "创建时间",
                  "control" : {
                    "id" : "f789d220-1961-459e-8e08-c613ea144d1c",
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
                  "id" : "f789d220-db7d-4441-a911-2d11ca7e8a44",
                  "labelCode" : "MomCreateEdit.LastChangedBy",
                  "code" : "LastChangedBy",
                  "name" : "最后修改人",
                  "control" : {
                    "id" : "f789d220-db7d-4441-a911-2d11ca7e8a44",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "f789d220-495b-4f29-a8fa-30644dd72fe6",
                  "labelCode" : "MomCreateEdit.LastChangedOn",
                  "code" : "LastChangedOn",
                  "name" : "最后修改时间",
                  "control" : {
                    "id" : "f789d220-495b-4f29-a8fa-30644dd72fe6",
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
                  "id" : "994a291e-fe3d-4cfe-ab30-ac32525edbd9",
                  "labelCode" : "MomTotalNumber",
                  "code" : "MomTotalNumber",
                  "name" : "库存总数",
                  "control" : {
                    "id" : "994a291e-fe3d-4cfe-ab30-ac32525edbd9",
                    "controltype" : "number",
                    "require" : false,
                    "className" : "",
                    "textAlign" : "left",
                    "precision" : 0,
                    "isBigNumber" : false
                  }
                }, {
                  "id" : "02eb92fd-3c28-41cf-8f0f-20483f27ec81",
                  "labelCode" : "MomPartDrawingNumber",
                  "code" : "MomPartDrawingNumber",
                  "name" : "零件图号",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "02eb92fd-3c28-41cf-8f0f-20483f27ec81",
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
                  "id" : "590ecb0d-a726-4602-9e08-f87d01e7948c",
                  "labelCode" : "MomDocumentState",
                  "code" : "MomDocumentState",
                  "name" : "单据状态",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "590ecb0d-a726-4602-9e08-f87d01e7948c",
                    "controltype" : "dropdown",
                    "require" : false,
                    "valueType" : "1",
                    "enumValues" : [ {
                      "name" : "已完成",
                      "value" : "0"
                    }, {
                      "name" : "存草稿",
                      "value" : "1"
                    }, {
                      "name" : "已红冲",
                      "value" : "2"
                    }, {
                      "name" : "待出库",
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
                  "id" : "669128cb-7995-436d-81c3-71f81ed8b712",
                  "labelCode" : "MomPartName",
                  "code" : "MomPartName",
                  "name" : "零件名称",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "669128cb-7995-436d-81c3-71f81ed8b712",
                    "controltype" : "text",
                    "require" : false
                  }
                }, {
                  "id" : "87125d34-1995-44b5-aecb-7044841117e3",
                  "labelCode" : "MomSpecifications",
                  "code" : "MomSpecifications",
                  "name" : "规格",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "87125d34-1995-44b5-aecb-7044841117e3",
                    "controltype" : "text",
                    "require" : false
                  }
                } ],
                "presetFieldConfigs" : [ {
                  "id" : "79bcc219-85ed-4848-a5f0-cf2f1a612066",
                  "labelCode" : "MomCode",
                  "code" : "MomCode",
                  "name" : "单据编号",
                  "control" : {
                    "id" : "79bcc219-85ed-4848-a5f0-cf2f1a612066",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "4831c705-5332-43e0-b68d-4ffedde403ef",
                  "labelCode" : "MomManufacturers",
                  "code" : "MomManufacturers",
                  "name" : "厂商",
                  "control" : {
                    "id" : "4831c705-5332-43e0-b68d-4ffedde403ef",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "75c3e28e-11a6-410b-8e50-51f1a9c3a38f",
                  "labelCode" : "MomProductionPlan.MomProductionPlan_momJobNumber",
                  "code" : "momJobNumber",
                  "name" : "工号",
                  "control" : {
                    "id" : "75c3e28e-11a6-410b-8e50-51f1a9c3a38f",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "caa8c0d0-5ebc-4c32-bc73-63c44eb771a6",
                  "labelCode" : "MomDocumentTime",
                  "code" : "MomDocumentTime",
                  "name" : "单据时间",
                  "control" : {
                    "id" : "caa8c0d0-5ebc-4c32-bc73-63c44eb771a6",
                    "controltype" : "date-time",
                    "require" : false,
                    "enableCustomFormat" : true,
                    "format" : "yyyy-MM-dd HH:mm:ss",
                    "returnFormat" : "yyyy-MM-dd HH:mm:ss",
                    "className" : ""
                  }
                }, {
                  "id" : "20dfc0d5-f21a-4aed-835f-9d542a37010f",
                  "labelCode" : "MomWarehouseId.MomWarehouseId_MomWarehouseName",
                  "code" : "MomWarehouseName",
                  "name" : "仓库名称",
                  "control" : {
                    "id" : "20dfc0d5-f21a-4aed-835f-9d542a37010f",
                    "controltype" : "combolist-help",
                    "require" : false,
                    "className" : "",
                    "helpId" : "4a786305-4f06-4aa5-a02a-ec5306445d33",
                    "uri" : "DGMOMLJCRKSYM.momWarehouseId_MomWarehouseId_MomWarehouseName",
                    "idField" : "id",
                    "valueField" : "id",
                    "textField" : "momWarehouseName",
                    "displayType" : "List",
                    "enableExtendLoadMethod" : true,
                    "enableFullTree" : false,
                    "loadTreeDataType" : "default",
                    "multiSelect" : false,
                    "expandLevel" : -1,
                    "panelHeight" : null,
                    "panelWidth" : null,
                    "conditions" : [ ],
                    "pageList" : "10,20,30,50",
                    "pageSize" : 20,
                    "displayFields" : "",
                    "mapFields" : "{'id':'momWarehouseId.momWarehouseId','momWarehouseName':'momWarehouseId.momWarehouseId_MomWarehouseName'}"
                  }
                }, {
                  "id" : "02eb92fd-3c28-41cf-8f0f-20483f27ec81",
                  "labelCode" : "MomPartDrawingNumber",
                  "code" : "MomPartDrawingNumber",
                  "name" : "零件图号",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "02eb92fd-3c28-41cf-8f0f-20483f27ec81",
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
                  "id" : "669128cb-7995-436d-81c3-71f81ed8b712",
                  "labelCode" : "MomPartName",
                  "code" : "MomPartName",
                  "name" : "零件名称",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "669128cb-7995-436d-81c3-71f81ed8b712",
                    "controltype" : "text",
                    "require" : false
                  }
                }, {
                  "id" : "8502c2fb-dc24-46cb-8b95-b2fb8ddfade4",
                  "labelCode" : "MomProductionPlan.MomProductionPlan_momPartsDrawingNumber",
                  "code" : "momPartsDrawingNumber",
                  "name" : "部件图号",
                  "control" : {
                    "id" : "8502c2fb-dc24-46cb-8b95-b2fb8ddfade4",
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
                  "id" : "87125d34-1995-44b5-aecb-7044841117e3",
                  "labelCode" : "MomSpecifications",
                  "code" : "MomSpecifications",
                  "name" : "规格",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "87125d34-1995-44b5-aecb-7044841117e3",
                    "controltype" : "text",
                    "require" : false
                  }
                } ],
                "formId" : "LJRKTAB",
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
                    "html" : "<span class=\"f-title-icon f-text-orna-manage\"><i class=\"f-icon f-icon-page-title-administer\"></i></span><h4 class=\"f-title-text\">{{'title'|lang:lang:'零件入库'}}</h4>"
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
                    "id" : "toolBarItem-oek9",
                    "type" : "ToolBarItem",
                    "appearance" : {
                      "class" : "btn-primary"
                    },
                    "disable" : "!viewModel.stateMachine['canView']",
                    "text" : "复制",
                    "items" : [ ],
                    "visible" : true,
                    "click" : "toolBarItemClick",
                    "usageMode" : "button",
                    "modalConfig" : null,
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true
                  }, {
                    "id" : "button-edit",
                    "type" : "ToolBarItem",
                    "appearance" : {
                      "class" : "btn-primary"
                    },
                    "disable" : "!viewModel.stateMachine['canEdit']",
                    "text" : "编辑",
                    "visible" : true,
                    "click" : "rootviewmodelmymethod2",
                    "items" : [ ],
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
                "id" : "modalcontainer_8626",
                "type" : "ModalContainer",
                "appearance" : null,
                "visible" : true,
                "contentType" : "form",
                "externalCmp" : "PartInehistory-lcgs-component",
                "url" : null,
                "useIsolateJs" : false,
                "component" : "PartInehistory-lcgs-component-PartInehistory-root-component"
              }, {
                "id" : "modalcontainer_6460",
                "type" : "ModalContainer",
                "appearance" : null,
                "visible" : true,
                "contentType" : "form",
                "externalCmp" : "LJRKWH-z71z-component",
                "url" : null,
                "useIsolateJs" : false,
                "component" : "LJRKWH-z71z-component-LJRKWH-root-component"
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
              "dataSource" : "dgmomljcrksyms",
              "fields" : [ {
                "id" : "momCode_79bcc219_v8j3",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "单据编号",
                "captionTemplate" : null,
                "dataField" : "momCode",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momCode",
                  "field" : "79bcc219-85ed-4848-a5f0-cf2f1a612066",
                  "fullPath" : "MomCode"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 150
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
                "showTips" : true,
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
                "id" : "momProductionPlan_MomProductionPlan_momJobNumber_75c3e28e_w4vc",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "工号",
                "captionTemplate" : null,
                "dataField" : "momProductionPlan.momProductionPlan_momJobNumber",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momProductionPlan_MomProductionPlan_momJobNumber",
                  "field" : "75c3e28e-11a6-410b-8e50-51f1a9c3a38f",
                  "fullPath" : "MomProductionPlan.MomProductionPlan_momJobNumber"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 150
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
                "showTips" : true,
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
                "id" : "momProductionPlan_MomProductionPlan_momPartsDrawingNumber_8502c2fb_o2vd",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "部件图号",
                "captionTemplate" : null,
                "dataField" : "momProductionPlan.momProductionPlan_momPartsDrawingNumber",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momProductionPlan_MomProductionPlan_momPartsDrawingNumber",
                  "field" : "8502c2fb-dc24-46cb-8b95-b2fb8ddfade4",
                  "fullPath" : "MomProductionPlan.MomProductionPlan_momPartsDrawingNumber"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 150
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
                "showTips" : true,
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
                "id" : "momPartDrawingNumber_02eb92fd_1v5q",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "零件图号",
                "binding" : {
                  "type" : "Form",
                  "path" : "momPartDrawingNumber",
                  "field" : "02eb92fd-3c28-41cf-8f0f-20483f27ec81",
                  "fullPath" : "MomPartDrawingNumber"
                },
                "appearance" : null,
                "size" : {
                  "width" : 150
                },
                "readonly" : false,
                "dataField" : "momPartDrawingNumber",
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
                "showTips" : true,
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
                "id" : "momPartName_669128cb_a76x",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "零件名称",
                "binding" : {
                  "type" : "Form",
                  "path" : "momPartName",
                  "field" : "669128cb-7995-436d-81c3-71f81ed8b712",
                  "fullPath" : "MomPartName"
                },
                "appearance" : null,
                "size" : {
                  "width" : 150
                },
                "readonly" : false,
                "dataField" : "momPartName",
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
                "showTips" : true,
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
                "id" : "momMaterialQuality_a80066fc_6atn",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "材质",
                "binding" : {
                  "type" : "Form",
                  "path" : "momMaterialQuality",
                  "field" : "a80066fc-cd94-4529-a17b-207b0524304a",
                  "fullPath" : "MomMaterialQuality"
                },
                "appearance" : null,
                "size" : {
                  "width" : 150
                },
                "readonly" : false,
                "dataField" : "momMaterialQuality",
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
                "showTips" : true,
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
                "id" : "momSpecifications_87125d34_sim2",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "规格",
                "binding" : {
                  "type" : "Form",
                  "path" : "momSpecifications",
                  "field" : "87125d34-1995-44b5-aecb-7044841117e3",
                  "fullPath" : "MomSpecifications"
                },
                "appearance" : null,
                "size" : {
                  "width" : 150
                },
                "readonly" : false,
                "dataField" : "momSpecifications",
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
                "showTips" : true,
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
                "id" : "momNumber_6dfd5e5b_ntcd",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "入库数量",
                "binding" : {
                  "type" : "Form",
                  "path" : "momNumber",
                  "field" : "6dfd5e5b-03b2-4cd5-a422-15a669025776",
                  "fullPath" : "MomNumber"
                },
                "appearance" : null,
                "size" : {
                  "width" : 150
                },
                "readonly" : false,
                "dataField" : "momNumber",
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
                  "precision" : 2,
                  "thousand" : ",",
                  "prefix" : "",
                  "suffix" : "",
                  "decimal" : ".",
                  "type" : "number"
                },
                "showTips" : true,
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
                "id" : "momlnOrOutBoundTime_a39a15ee_aht6",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "入库时间",
                "binding" : {
                  "type" : "Form",
                  "path" : "momlnOrOutBoundTime",
                  "field" : "a39a15ee-e68a-4034-8fc9-db00ceaec59f",
                  "fullPath" : "MomlnOrOutBoundTime"
                },
                "appearance" : null,
                "size" : {
                  "width" : 150
                },
                "readonly" : false,
                "dataField" : "momlnOrOutBoundTime",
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
                "showTips" : true,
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
                "localizationType" : "DateTime",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momManufacturers_4831c705_3gbr",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "厂商",
                "captionTemplate" : null,
                "dataField" : "momManufacturers",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momManufacturers",
                  "field" : "4831c705-5332-43e0-b68d-4ffedde403ef",
                  "fullPath" : "MomManufacturers"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 150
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
                "showTips" : true,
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
                "id" : "momReservoirArea_a98d49f5_enkx",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "入库库区",
                "binding" : {
                  "type" : "Form",
                  "path" : "momReservoirArea",
                  "field" : "a98d49f5-a3f2-404d-8c00-d05d854f0260",
                  "fullPath" : "MomReservoirArea"
                },
                "appearance" : null,
                "size" : {
                  "width" : 150
                },
                "readonly" : false,
                "dataField" : "momReservoirArea",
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
                "showTips" : true,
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
                "id" : "momGoodsAllocation_0fc66b09_v2bw",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "入库货位",
                "binding" : {
                  "type" : "Form",
                  "path" : "momGoodsAllocation",
                  "field" : "0fc66b09-9573-4e96-ba8b-19a5e38c6f18",
                  "fullPath" : "MomGoodsAllocation"
                },
                "appearance" : null,
                "size" : {
                  "width" : 150
                },
                "readonly" : false,
                "dataField" : "momGoodsAllocation",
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
                "showTips" : true,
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
                "id" : "momWarehouseId_MomWarehouseId_MomWarehouseName_20dfc0d5_2tts",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "仓库名称",
                "captionTemplate" : null,
                "dataField" : "momWarehouseId.momWarehouseId_MomWarehouseName",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momWarehouseId_MomWarehouseId_MomWarehouseName",
                  "field" : "20dfc0d5-f21a-4aed-835f-9d542a37010f",
                  "fullPath" : "MomWarehouseId.MomWarehouseId_MomWarehouseName"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 150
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
                "showTips" : true,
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
                "id" : "momPartNumber_fc31ee26_icri",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "零件编号",
                "binding" : {
                  "type" : "Form",
                  "path" : "momPartNumber",
                  "field" : "fc31ee26-f24b-4612-8a27-c424d572f4cf",
                  "fullPath" : "MomPartNumber"
                },
                "appearance" : null,
                "size" : {
                  "width" : 150
                },
                "readonly" : false,
                "dataField" : "momPartNumber",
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
                "showTips" : true,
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
                "id" : "momProductionPlan_MomProductionPlan_momPartsDrawingName_ed26be23_bxgk",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "部件名称",
                "captionTemplate" : null,
                "dataField" : "momProductionPlan.momProductionPlan_momPartsDrawingName",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momProductionPlan_MomProductionPlan_momPartsDrawingName",
                  "field" : "ed26be23-88ae-45cb-9a90-b1bdeecce699",
                  "fullPath" : "MomProductionPlan.MomProductionPlan_momPartsDrawingName"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 150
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
                "showTips" : true,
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
                "id" : "momHandledBy_MomHandledBy_Name_6a7b7350_6tn6",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "经手人",
                "binding" : {
                  "type" : "Form",
                  "path" : "momHandledBy_MomHandledBy_Name",
                  "field" : "6a7b7350-4d5c-472c-a51b-6016397027c9",
                  "fullPath" : "MomHandledBy.MomHandledBy_Name"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momHandledBy.momHandledBy_Name",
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
                "id" : "momDocumentState_590ecb0d_l0kx",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "单据状态",
                "captionTemplate" : null,
                "dataField" : "momDocumentState",
                "dataType" : "enum",
                "binding" : {
                  "type" : "Form",
                  "path" : "momDocumentState",
                  "field" : "590ecb0d-a726-4602-9e08-f87d01e7948c",
                  "fullPath" : "MomDocumentState"
                },
                "enumData" : [ {
                  "name" : "已完成",
                  "value" : "0"
                }, {
                  "name" : "存草稿",
                  "value" : "1"
                }, {
                  "name" : "已红冲",
                  "value" : "2"
                }, {
                  "name" : "待出库",
                  "value" : "3"
                }, {
                  "name" : "待入库",
                  "value" : "4"
                } ],
                "appearance" : null,
                "size" : {
                  "width" : 150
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
                "styler" : "(value, rowData, rowIndex) => {\r\n    if (value == '2') {\r\n        return {\r\n            style: {\r\n                color: 'red',\r\n                fontWeight: 800\r\n            }\r\n        };\r\n    } else if (value == '0') {\r\n       return {\r\n            style: {\r\n                color: '#67c23a',\r\n                fontWeight: 800\r\n            }\r\n        }; \r\n    }else {\r\n        return {\r\n            style: {\r\n                color: '#2d2f33',\r\n                fontWeight: 800\r\n            }\r\n        };\r\n    }\r\n}",
                "colTemplate" : null,
                "linkedLabelEnabled" : false,
                "linkedLabelClick" : null,
                "textAlign" : "left",
                "hAlign" : "left",
                "vAlign" : "middle",
                "formatter" : {
                  "type" : "none"
                },
                "showTips" : true,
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
                "id" : "momWeight_169b5826_ar5s",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "重量/kg",
                "binding" : {
                  "type" : "Form",
                  "path" : "momWeight",
                  "field" : "169b5826-5a60-4594-9155-8484a22aabe3",
                  "fullPath" : "MomWeight"
                },
                "appearance" : null,
                "size" : {
                  "width" : 150
                },
                "readonly" : false,
                "dataField" : "momWeight",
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
                "showTips" : true,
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
                "id" : "momBoxNo_ea690857_2vyb",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "箱号",
                "binding" : {
                  "type" : "Form",
                  "path" : "momBoxNo",
                  "field" : "ea690857-bb16-4bda-a206-131c583c5237",
                  "fullPath" : "MomBoxNo"
                },
                "appearance" : null,
                "size" : {
                  "width" : 150
                },
                "readonly" : false,
                "dataField" : "momBoxNo",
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
                "showTips" : true,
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
                "id" : "momProcessRoute_9b3388f5_ko6h",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "工艺路线",
                "binding" : {
                  "type" : "Form",
                  "path" : "momProcessRoute",
                  "field" : "9b3388f5-be72-4841-a970-4b15c5e78733",
                  "fullPath" : "MomProcessRoute"
                },
                "appearance" : null,
                "size" : {
                  "width" : 150
                },
                "readonly" : false,
                "dataField" : "momProcessRoute",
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
                "showTips" : true,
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
                "id" : "momNotes_9d5017e4_auba",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "备注",
                "captionTemplate" : null,
                "dataField" : "momNotes",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momNotes",
                  "field" : "9d5017e4-d763-4bd9-8bd5-5183bb390cfa",
                  "fullPath" : "MomNotes"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 150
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
                "showTips" : true,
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
              } ],
              "focusedItem" : null,
              "focusedIndex" : null,
              "identifyField" : null,
              "multiSelect" : true,
              "selectable" : null,
              "showCheckbox" : true,
              "showAllCheckbox" : true,
              "checkOnSelect" : true,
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
              "autoFitColumns" : true,
              "virtualized" : false,
              "virtualizedAsyncLoad" : false,
              "scrollYLoad" : "ChangePage1",
              "onSelectionChange" : "",
              "fieldEditable" : false,
              "appendRow" : null,
              "disable" : false,
              "pageChange" : "ChangePage1",
              "pageSizeChanged" : "ChangePage1",
              "styler" : null,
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
              "pagination" : true,
              "lockPagination" : "viewModel.stateMachine&&viewModel.stateMachine['editable']",
              "showPageSize" : true,
              "editable" : null,
              "fixedColumns" : [ ],
              "enableCommandColumn" : "custom",
              "onEditClicked" : "",
              "onDeleteClicked" : "",
              "commandColumnWidth" : 200,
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
              "showGotoInput" : true,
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
              "customCommandColumnTempl" : "<div class=\"f-btn-group \">\r\n    <div class=\"btn-group-sm btn-group f-btn-group-links\"><button (click)=\"this.viewModel.datagridcomponentviewmodelopenDialog1()\" class=\"btn-link btn ng-star-inserted\" >查看</button></div>\r\n</div>\r\n<span *ngIf=\"ctx.rowData.momDocumentState === '2'\">\r\n   <span class=\"badge-round-danger mr-2\"></span>已红冲\r\n</span>\r\n<span *ngIf=\"ctx.rowData.momDocumentState === '0'\">\r\n   <span class=\"badge-round-info mr-2\"></span>已完成\r\n</span>\r\n<span *ngIf=\"ctx.rowData.momDocumentState === '1'\">\r\n   <span class=\"badge-round-info mr-2\"></span>存草稿\r\n</span>",
              "idField" : "id",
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
          "id" : "622b5a66-ea4e-4b29-a9ba-7fa59622aafa",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLFGMLJEJKLJCRK/bo-dgmomglfgmljejkljcrk-front/metadata/components",
          "name" : "DialogController.webcmd",
          "refedHandlers" : [ {
            "host" : "2fed5edd-49d8-4327-8e22-59564259ce25",
            "handler" : "openDialog"
          }, {
            "host" : "b5c2f439-ceba-4134-830a-a169163059bb",
            "handler" : "openDialog"
          }, {
            "host" : "f1e7815b-ac49-45a9-8f4c-3d1f653d462a",
            "handler" : "openDialog"
          }, {
            "host" : "0da8826b-7d24-4063-b398-bd1e4901c69b",
            "handler" : "openDialog"
          } ],
          "code" : "DialogController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        }, {
          "id" : "a2b47a40-cbf8-4ba3-afb2-997cdbe171e2",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLFGMLJEJKLJCRK/bo-dgmomglfgmljejkljcrk-front/metadata/components",
          "name" : "LJRKTAB_frm_Controller.webcmd",
          "refedHandlers" : [ {
            "host" : "0862837e-7eb7-4c5b-b456-1a89b795ab57",
            "handler" : "toolBarItemClick"
          }, {
            "host" : "d14fdb93-7ffd-4f65-a467-99cbb6f6a693",
            "handler" : "mymethod"
          }, {
            "host" : "01158b1f-89db-4e0f-8561-9b70beb359f5",
            "handler" : "mymethod"
          } ],
          "code" : "LJRKTAB_frm_Controller",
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
          "events" : [ ],
          "commands" : [ {
            "code" : "load1",
            "name" : "加载1",
            "command" : "Filter1",
            "path" : "root-viewmodel.Filter1",
            "componentId" : "root-component"
          }, {
            "code" : "load2",
            "name" : "加载2",
            "command" : "Load1",
            "path" : "root-viewmodel.Load1",
            "componentId" : "root-component"
          } ],
          "states" : [ ]
        },
        "subscriptions" : [ {
          "sourceComponent" : "LJRKWH-z71z-component",
          "subscribeOn" : "saveclick",
          "targetComponent" : "LJRKTAB",
          "invoke" : "load1",
          "invokeComponentId" : "root-component",
          "paramMappings" : [ ]
        }, {
          "sourceComponent" : "LJRKWH-z71z-component",
          "subscribeOn" : "savecaogao",
          "targetComponent" : "LJRKTAB",
          "invoke" : "load2",
          "invokeComponentId" : "root-component",
          "paramMappings" : [ ]
        } ],
        "extraImports" : [ ],
        "expressions" : [ ],
        "metadataId" : "69237e45-25c3-4ce3-b56b-c339997da292",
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
                "id" : "2fed5edd-49d8-4327-8e22-59564259ce25",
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
                  "value" : "modalcontainer_6460",
                  "defaultValue" : null
                }, {
                  "name" : "params",
                  "shownName" : "传递给弹框的表单变量",
                  "value" : "{\"action\":\"rootviewmodelinitadd1\"}",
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
            "id" : "toolBarItem-oek9",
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
                "id" : "0862837e-7eb7-4c5b-b456-1a89b795ab57",
                "label" : "toolBarItemClick",
                "name" : "复制点击事件",
                "handlerName" : "toolBarItemClick",
                "params" : [ ],
                "cmpId" : "a2b47a40-cbf8-4ba3-afb2-997cdbe171e2",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "a2b47a40-cbf8-4ba3-afb2-997cdbe171e2",
                "label" : "LJRKTAB_frm_Controller",
                "name" : "零件入库tab_frm_Controller"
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
                "id" : "01158b1f-89db-4e0f-8561-9b70beb359f5",
                "label" : "rootviewmodelmymethod2",
                "name" : "选择单条数据2",
                "handlerName" : "mymethod",
                "params" : [ {
                  "name" : "method",
                  "shownName" : "method",
                  "value" : "rootviewmodelopenDialog2",
                  "defaultValue" : null
                } ],
                "cmpId" : "a2b47a40-cbf8-4ba3-afb2-997cdbe171e2",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "a2b47a40-cbf8-4ba3-afb2-997cdbe171e2",
                "label" : "LJRKTAB_frm_Controller",
                "name" : "零件入库tab_frm_Controller"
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
          "id" : "PartInehistory-lcgs-component",
          "uri" : "2fda994c-f5f3-445f-9584-3260784ca4f1",
          "name" : "零件入库历史查看",
          "code" : "PartInehistory",
          "fileName" : "PartInehistory.frm",
          "filePath" : "DGMOMPT/DGMOMGL/DGMOMGLFGMLJEJKLJCRK/bo-dgmomglfgmljejkljcrk-front/metadata/components",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMLJEJKLJCRK.DGMOMGLFGMLJEJKLJCRK.Front",
          "declarations" : {
            "events" : [ ],
            "commands" : [ {
              "code" : "load",
              "name" : "load",
              "command" : "Load1",
              "path" : "root-viewmodel.Load1",
              "componentId" : "root-component"
            } ],
            "states" : [ ]
          },
          "type" : "ModalContainer",
          "containerId" : "modalcontainer_8626",
          "useIsolateJs" : false,
          "projectName" : "bo-dgmomglfgmljejkljcrk-front",
          "serviceUnitPath" : "DGMOMPT/DGMOMGL",
          "contentType" : "form"
        }, {
          "id" : "LJRKWH-z71z-component",
          "uri" : "5390cb88-0dbe-4f1b-b7a1-c394806c0038",
          "name" : "零件入库维护",
          "code" : "LJRKWH",
          "fileName" : "LJRKWH.frm",
          "filePath" : "DGMOMPT/DGMOMGL/DGMOMGLFGMLJEJKLJCRK/bo-dgmomglfgmljejkljcrk-front/metadata/components",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMLJEJKLJCRK.DGMOMGLFGMLJEJKLJCRK.Front",
          "declarations" : {
            "events" : [ {
              "code" : "saveclick",
              "name" : "点击保存",
              "event" : "click",
              "path" : "root-component.root-layout.page-header.header-nav.page-header-toolbar.button-save",
              "params" : [ ],
              "type" : "controlEvent"
            }, {
              "code" : "savecaogao",
              "name" : "存草稿",
              "event" : "click",
              "path" : "root-component.root-layout.page-header.header-nav.page-header-toolbar.button-edit",
              "params" : [ ],
              "type" : "controlEvent"
            } ],
            "commands" : [ ],
            "states" : [ ]
          },
          "type" : "ModalContainer",
          "containerId" : "modalcontainer_6460",
          "useIsolateJs" : false,
          "projectName" : "bo-dgmomglfgmljejkljcrk-front",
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
        "enableServerSideChangeDetection" : false,
        "combineFormMode" : "custom"
      }
    },
    "Id" : "69237e45-25c3-4ce3-b56b-c339997da292"
  },
  "ExtendRule" : null,
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLFGMLJEJKLJCRK/bo-dgmomglfgmljejkljcrk-front/metadata/components",
  "ExtendProperty" : "",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}