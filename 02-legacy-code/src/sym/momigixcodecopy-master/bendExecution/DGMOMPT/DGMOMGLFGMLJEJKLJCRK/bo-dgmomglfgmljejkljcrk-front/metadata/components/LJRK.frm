{
  "Header" : {
    "Code" : "LJRK",
    "Type" : "Form",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMLJEJKLJCRK.DGMOMGLFGMLJEJKLJCRK.Front",
    "CertId" : null,
    "Name" : "零件入库sym",
    "FileName" : "LJRK.frm",
    "BizobjectID" : "e4ca6269-6433-35bc-95bc-65eabfc962d4",
    "Language" : null,
    "Extendable" : false,
    "ID" : "9f3bcc84-44a2-40c9-9e6c-f7106225c4e6",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "4e631ae4-6d86-4de4-862d-b43d0db04676",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMLJEJKLJCRK.DGMOMGLFGMLJEJKLJCRK.Front",
      "Code" : "LJRK.frm",
      "Name" : "LJRK.frm",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "e4ca6269-6433-35bc-95bc-65eabfc962d4"
    }
  } ],
  "Content" : {
    "code" : null,
    "name" : null,
    "Id" : "9f3bcc84-44a2-40c9-9e6c-f7106225c4e6",
    "Contents" : {
      "module" : {
        "id" : "LJRK",
        "code" : "LJRK",
        "name" : "零件入库sym",
        "caption" : "零件入库sym",
        "type" : "Module",
        "creator" : "sym",
        "creationDate" : "2023-10-10T09:15:50.638Z",
        "updateVersion" : "191104",
        "showTitle" : true,
        "bootstrap" : "list-template",
        "templateId" : "list-template",
        "schemas" : [ {
          "eapiId" : "6aa4c160-ff4a-40f9-a7ba-93ae9daafd00",
          "eapiCode" : "LJRK_frm",
          "eapiName" : "零件入库sym_frm",
          "eapiNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMLJEJKLJCRK.DGMOMGLFGMLJEJKLJCRK.Front",
          "voPath" : "DGMOMPT/DGMOMGL/DGMOMGLFGMLJEJKLJCRK/bo-dgmomglfgmljejkljcrk-front/metadata/components",
          "voNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMLJEJKLJCRK.DGMOMGLFGMLJEJKLJCRK.Front",
          "sourceType" : "vo",
          "extendProperties" : {
            "enableStdTimeFormat" : true
          },
          "variables" : [ ],
          "id" : "35d0641a-acf1-4a89-ba5b-8a0b30dbf335",
          "sourceUri" : "api/dgmompt/dgmomgl/v1.0/LJRK_frm",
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
                "id" : "d43d6043-12a1-41cf-b611-f1e162500086",
                "originalId" : "d43d6043-12a1-41cf-b611-f1e162500086",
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
                "id" : "1c680a56-c01a-4333-b398-46d8661adbb7",
                "originalId" : "1c680a56-c01a-4333-b398-46d8661adbb7",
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
                "id" : "538b7729-6517-4da9-b6c3-3816560a3417",
                "originalId" : "538b7729-6517-4da9-b6c3-3816560a3417",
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
                "id" : "1cd68707-6162-4c2d-84c2-5ea6fd1542dd",
                "originalId" : "1cd68707-6162-4c2d-84c2-5ea6fd1542dd",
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
                    "id" : "8908b421-0282-4884-9864-a4fe384698b2",
                    "originalId" : "8908b421-0282-4884-9864-a4fe384698b2",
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
                    "id" : "b0407ec2-fee4-4c26-adea-0ca0bf0654d0",
                    "originalId" : "b0407ec2-fee4-4c26-adea-0ca0bf0654d0",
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
                    "id" : "4e5a0be7-79d0-4cf1-8425-2eae6b354080",
                    "originalId" : "4e5a0be7-79d0-4cf1-8425-2eae6b354080",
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
                    "id" : "78e01012-f706-4e9d-81f7-3cbf4980971c",
                    "originalId" : "78e01012-f706-4e9d-81f7-3cbf4980971c",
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
                    "id" : "0e95f1ed-35c0-4d24-971e-36c0d6d96c67",
                    "originalId" : "0e95f1ed-35c0-4d24-971e-36c0d6d96c67",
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
                    "id" : "ccf724d0-2a99-4c2d-9b4f-45efe7a641a4",
                    "originalId" : "ccf724d0-2a99-4c2d-9b4f-45efe7a641a4",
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
                    "id" : "eba5820c-3db8-48c1-8882-a8c6b7b17713",
                    "originalId" : "eba5820c-3db8-48c1-8882-a8c6b7b17713",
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
                    "id" : "d814a29f-1bdd-447a-a4c6-08d82e919273",
                    "originalId" : "d814a29f-1bdd-447a-a4c6-08d82e919273",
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
                    "id" : "f0f21d56-2e8c-40fb-85f2-634c4c9ee2cd",
                    "originalId" : "f0f21d56-2e8c-40fb-85f2-634c4c9ee2cd",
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
                    "id" : "c3840137-e7fd-4fc3-9405-75d25a6dc95e",
                    "originalId" : "c3840137-e7fd-4fc3-9405-75d25a6dc95e",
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
                "id" : "e4be48a4-2b30-4a67-9a32-c1958f529d04",
                "originalId" : "e4be48a4-2b30-4a67-9a32-c1958f529d04",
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
                "id" : "8ca169fa-3c60-435c-b722-d9ce3a9c9adf",
                "originalId" : "8ca169fa-3c60-435c-b722-d9ce3a9c9adf",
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
                "id" : "03539172-0dd2-49d4-88d9-83b7faf1ce12",
                "originalId" : "03539172-0dd2-49d4-88d9-83b7faf1ce12",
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
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "readonly" : false,
                    "multiLanguage" : false,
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
                    "code" : "MomHandledBy",
                    "originalId" : "361ea665-1457-4008-9766-eca493233bf6",
                    "bindingPath" : "momHandledBy.momHandledBy",
                    "bindingField" : "momHandledBy"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "readonly" : false,
                    "multiLanguage" : false,
                    "name" : "ID",
                    "id" : "32b2ebd4-bef6-474c-8cdf-6363957f9d12",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomHandledBy.MomHandledBy_ID",
                    "label" : "momHandledBy_ID",
                    "code" : "ID",
                    "originalId" : "32b2ebd4-bef6-474c-8cdf-6363957f9d12",
                    "bindingPath" : "momHandledBy.momHandledBy_ID",
                    "bindingField" : "momHandledBy_MomHandledBy_ID"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "readonly" : false,
                    "multiLanguage" : false,
                    "name" : "编号",
                    "id" : "31e952b3-743f-42a4-bcd5-c0023732d90e",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomHandledBy.MomHandledBy_Code",
                    "label" : "momHandledBy_Code",
                    "code" : "Code",
                    "originalId" : "31e952b3-743f-42a4-bcd5-c0023732d90e",
                    "bindingPath" : "momHandledBy.momHandledBy_Code",
                    "bindingField" : "momHandledBy_MomHandledBy_Code"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "readonly" : false,
                    "multiLanguage" : false,
                    "name" : "名称",
                    "id" : "ae295cde-d3b9-4c29-a319-caacbc421680",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomHandledBy.MomHandledBy_Name",
                    "label" : "momHandledBy_Name",
                    "code" : "Name",
                    "originalId" : "ae295cde-d3b9-4c29-a319-caacbc421680",
                    "bindingPath" : "momHandledBy.momHandledBy_Name",
                    "bindingField" : "momHandledBy_MomHandledBy_Name"
                  } ],
                  "primary" : "momHandledBy",
                  "entities" : [ ],
                  "name" : "GspUser361e",
                  "displayName" : "用户"
                },
                "path" : "MomHandledBy",
                "id" : "33673676-0b8d-4614-ac15-c552a1395e89",
                "originalId" : "33673676-0b8d-4614-ac15-c552a1395e89",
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
                    "id" : "6fc281c4-8d43-4e81-bbc9-59eaaa6b0850",
                    "originalId" : "6fc281c4-8d43-4e81-bbc9-59eaaa6b0850",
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
                    "id" : "a6f88fbe-fd12-412e-9e64-f176c8d4eeab",
                    "originalId" : "a6f88fbe-fd12-412e-9e64-f176c8d4eeab",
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
                    "id" : "e836c782-80fa-4c21-87e9-2e3be29b8b58",
                    "originalId" : "e836c782-80fa-4c21-87e9-2e3be29b8b58",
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
                    "id" : "a5cc259e-b884-46d3-8080-c3823b360e51",
                    "originalId" : "a5cc259e-b884-46d3-8080-c3823b360e51",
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
                "id" : "022040ee-e97a-4b19-ae67-ff982de54d4a",
                "originalId" : "022040ee-e97a-4b19-ae67-ff982de54d4a",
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
                "id" : "7b60431d-7200-48f8-ba0c-22b3c41636d5",
                "originalId" : "7b60431d-7200-48f8-ba0c-22b3c41636d5",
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
                    "id" : "d0c7b568-cbd0-415b-b9b5-2dd85c02e3d8",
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
                    "id" : "d0c7b568-1961-459e-8e08-c613ea144d1c",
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
                    "id" : "d0c7b568-db7d-4441-a911-2d11ca7e8a44",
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
                    "id" : "d0c7b568-495b-4f29-a8fa-30644dd72fe6",
                    "originalId" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6",
                    "label" : "lastChangedOn",
                    "code" : "LastChangedOn",
                    "bindingField" : "momCreateEdit_LastChangedOn",
                    "bindingPath" : "momCreateEdit.lastChangedOn",
                    "name" : "最后修改时间"
                  } ],
                  "name" : "AdministrativeInfoD0c7",
                  "displayName" : "更新信息"
                },
                "path" : "MomCreateEdit",
                "id" : "d0c7b568-dbfa-4ff3-bd99-27e361726b3b",
                "originalId" : "d0c7b568-dbfa-4ff3-bd99-27e361726b3b",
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
                "id" : "4bf607b0-502c-4c09-98da-c2e99268097b",
                "originalId" : "4bf607b0-502c-4c09-98da-c2e99268097b",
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
                "id" : "0c3a1afa-e396-4029-b742-1404234d39bc",
                "originalId" : "0c3a1afa-e396-4029-b742-1404234d39bc",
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
                "id" : "9e614b18-b10a-4e0d-ae74-2ce81df8c98a",
                "originalId" : "9e614b18-b10a-4e0d-ae74-2ce81df8c98a",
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
                "name" : "出库单据编号",
                "id" : "58668cbb-f61d-4238-8c62-61c2f0c7996d",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomOutCode",
                "label" : "momOutCode",
                "code" : "MomOutCode",
                "originalId" : "58668cbb-f61d-4238-8c62-61c2f0c7996d",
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
                "name" : "退库单据编号",
                "id" : "2d59873a-d45c-4b07-beb5-bb84e24e183c",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomReturnNumber",
                "label" : "momReturnNumber",
                "originalId" : "2d59873a-d45c-4b07-beb5-bb84e24e183c",
                "bindingField" : "momReturnNumber",
                "bindingPath" : "momReturnNumber",
                "code" : "MomReturnNumber"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "报损编号",
                "id" : "070bb078-340f-4bf8-8684-5b2321bc4d2e",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomReportLossesCode",
                "label" : "momReportLossesCode",
                "bindingField" : "momReportLossesCode",
                "bindingPath" : "momReportLossesCode",
                "originalId" : "070bb078-340f-4bf8-8684-5b2321bc4d2e",
                "code" : "MomReportLossesCode"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "报溢编号",
                "id" : "320b9412-1495-4b34-a4e2-2b6a9787fafa",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomReportOverflowCode",
                "label" : "momReportOverflowCode",
                "bindingField" : "momReportOverflowCode",
                "bindingPath" : "momReportOverflowCode",
                "originalId" : "320b9412-1495-4b34-a4e2-2b6a9787fafa",
                "code" : "MomReportOverflowCode"
              }, {
                "$type" : "ComplexField",
                "name" : "班组id",
                "id" : "84e6115e-2f5e-4804-9950-ca3b01cbf614",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "班组id",
                    "id" : "2a1d9482-106c-4e4a-bbf7-19af8dae5800",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomTeamId.MomTeamId",
                    "label" : "momTeamId",
                    "bindingField" : "momTeamId",
                    "bindingPath" : "momTeamId.momTeamId",
                    "originalId" : "2a1d9482-106c-4e4a-bbf7-19af8dae5800",
                    "code" : "MomTeamId"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "主键",
                    "id" : "0744a82b-3ef7-4916-b01d-be2f41ad8574",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomTeamId.MomTeamId_ID",
                    "label" : "momTeamId_ID",
                    "bindingField" : "momTeamId_MomTeamId_ID",
                    "bindingPath" : "momTeamId.momTeamId_ID",
                    "originalId" : "0744a82b-3ef7-4916-b01d-be2f41ad8574",
                    "code" : "ID"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "班组名称",
                    "id" : "b469bcc9-b326-4b6e-bd98-c1326f421e9a",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomTeamId.MomTeamId_MomTeamName",
                    "label" : "momTeamId_MomTeamName",
                    "bindingField" : "momTeamId_MomTeamId_MomTeamName",
                    "bindingPath" : "momTeamId.momTeamId_MomTeamName",
                    "originalId" : "b469bcc9-b326-4b6e-bd98-c1326f421e9a",
                    "code" : "MomTeamName"
                  } ],
                  "primary" : "momTeamId",
                  "entities" : [ ],
                  "name" : "DGMOMGLHQYBZGL2a1d",
                  "displayName" : "班组管理"
                },
                "path" : "MomTeamId",
                "label" : "momTeamId",
                "bindingField" : "momTeamId",
                "bindingPath" : "momTeamId",
                "originalId" : "84e6115e-2f5e-4804-9950-ca3b01cbf614",
                "code" : "MomTeamId"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "工号",
                "id" : "2a044e3d-92d4-4f8a-8330-4f41e64f8c8f",
                "type" : {
                  "$type" : "StringType",
                  "length" : 100,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomJobNumber",
                "label" : "momJobNumber",
                "bindingField" : "momJobNumber",
                "bindingPath" : "momJobNumber",
                "originalId" : "2a044e3d-92d4-4f8a-8330-4f41e64f8c8f",
                "code" : "MomJobNumber"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "部件图号",
                "id" : "ae7ad00d-d40d-4e28-90a5-9e632e39933d",
                "type" : {
                  "$type" : "StringType",
                  "length" : 100,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomPartDrawingNo",
                "label" : "momPartDrawingNo",
                "bindingField" : "momPartDrawingNo",
                "bindingPath" : "momPartDrawingNo",
                "originalId" : "ae7ad00d-d40d-4e28-90a5-9e632e39933d",
                "code" : "MomPartDrawingNo"
              }, {
                "$type" : "ComplexField",
                "name" : "申请人",
                "id" : "fc135535-cdf9-4b9c-925b-ca3237815718",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "申请人",
                    "id" : "eadf4470-1e25-49a5-b9b9-e1eec7e07316",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomApplicant.MomApplicant",
                    "label" : "momApplicant",
                    "bindingField" : "momApplicant",
                    "bindingPath" : "momApplicant.momApplicant",
                    "originalId" : "eadf4470-1e25-49a5-b9b9-e1eec7e07316",
                    "code" : "MomApplicant"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "ID",
                    "id" : "61622844-76dc-46c3-a50b-ad820882dc58",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomApplicant.MomApplicant_ID",
                    "label" : "momApplicant_ID",
                    "bindingField" : "momApplicant_MomApplicant_ID",
                    "bindingPath" : "momApplicant.momApplicant_ID",
                    "originalId" : "61622844-76dc-46c3-a50b-ad820882dc58",
                    "code" : "ID"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "编号",
                    "id" : "40eb74df-31c3-4c8d-99a8-8109f3e59385",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomApplicant.MomApplicant_Code",
                    "label" : "momApplicant_Code",
                    "bindingField" : "momApplicant_MomApplicant_Code",
                    "bindingPath" : "momApplicant.momApplicant_Code",
                    "originalId" : "40eb74df-31c3-4c8d-99a8-8109f3e59385",
                    "code" : "Code"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "名称",
                    "id" : "67701fb4-2d38-4cc2-af12-a91edfd1ab57",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomApplicant.MomApplicant_Name",
                    "label" : "momApplicant_Name",
                    "bindingField" : "momApplicant_MomApplicant_Name",
                    "bindingPath" : "momApplicant.momApplicant_Name",
                    "originalId" : "67701fb4-2d38-4cc2-af12-a91edfd1ab57",
                    "code" : "Name"
                  } ],
                  "primary" : "momApplicant",
                  "entities" : [ ],
                  "name" : "GspUserEadf",
                  "displayName" : "用户"
                },
                "path" : "MomApplicant",
                "label" : "momApplicant",
                "bindingField" : "momApplicant",
                "bindingPath" : "momApplicant",
                "originalId" : "fc135535-cdf9-4b9c-925b-ca3237815718",
                "code" : "MomApplicant"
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
                    "id" : "9280d8bd-70e7-4c0f-b415-476befdd07b0",
                    "originalId" : "9280d8bd-70e7-4c0f-b415-476befdd07b0",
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
                    "id" : "3efd37d5-4882-45a9-a449-a3dfb1619f69",
                    "originalId" : "3efd37d5-4882-45a9-a449-a3dfb1619f69",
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
                        "id" : "5b5fc617-8567-432d-b2fe-91fdde8b427a",
                        "originalId" : "5b5fc617-8567-432d-b2fe-91fdde8b427a",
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
                        "id" : "6b510e47-3883-4e82-976b-2a8fb0e34f33",
                        "originalId" : "6b510e47-3883-4e82-976b-2a8fb0e34f33",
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
                        "id" : "c5b527b4-e675-4250-b692-41e6d3bd5a5a",
                        "originalId" : "c5b527b4-e675-4250-b692-41e6d3bd5a5a",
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
                        "id" : "b2c3d772-6e8d-4dfc-9e85-5a7f827414f3",
                        "originalId" : "b2c3d772-6e8d-4dfc-9e85-5a7f827414f3",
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
                        "id" : "8a536294-e007-4a76-b5a5-e29f23369602",
                        "originalId" : "8a536294-e007-4a76-b5a5-e29f23369602",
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
                        "id" : "751340cc-6741-4977-ba41-ea72055f1f36",
                        "originalId" : "751340cc-6741-4977-ba41-ea72055f1f36",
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
                        "id" : "97606ee7-c8c5-4b04-a8e1-44cbff3b7dea",
                        "originalId" : "97606ee7-c8c5-4b04-a8e1-44cbff3b7dea",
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
                        "id" : "50b8b3ee-70aa-4686-87ef-3b5701c33562",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 255,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomPartList.MomPartList_RouteLine",
                        "label" : "momPartList_RouteLine",
                        "code" : "RouteLine",
                        "originalId" : "50b8b3ee-70aa-4686-87ef-3b5701c33562",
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
                        "id" : "ed75ddf6-9c33-4200-bb4c-40fb7f1e42d8",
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
                        "originalId" : "ed75ddf6-9c33-4200-bb4c-40fb7f1e42d8",
                        "code" : "SsbjGuid"
                      } ],
                      "primary" : "momPartList",
                      "entities" : [ ],
                      "displayName" : "零件清单实体",
                      "name" : "DgFgmComponent6bc3"
                    },
                    "path" : "MomPartList",
                    "id" : "7c4b74f5-8e67-4fb9-86cc-14b89ca2b758",
                    "originalId" : "7c4b74f5-8e67-4fb9-86cc-14b89ca2b758",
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
                    "id" : "50dae346-a8f1-4323-90f6-e33b062b1c3c",
                    "originalId" : "50dae346-a8f1-4323-90f6-e33b062b1c3c",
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
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "readonly" : false,
                        "multiLanguage" : false,
                        "name" : "入库货位",
                        "id" : "fcfcec1a-852d-43ea-939b-dfadef7d9a2f",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomGoodsAllocation.MomGoodsAllocation",
                        "label" : "momGoodsAllocation",
                        "code" : "MomGoodsAllocation",
                        "originalId" : "fcfcec1a-852d-43ea-939b-dfadef7d9a2f",
                        "bindingPath" : "momGoodsAllocation.momGoodsAllocation",
                        "bindingField" : "momGoodsAllocation"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "readonly" : false,
                        "multiLanguage" : false,
                        "name" : "主键",
                        "id" : "48b14a03-7d71-4c73-8d42-9f33767b6620",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomGoodsAllocation.MomGoodsAllocation_ID",
                        "label" : "momGoodsAllocation_ID",
                        "code" : "ID",
                        "originalId" : "48b14a03-7d71-4c73-8d42-9f33767b6620",
                        "bindingPath" : "momGoodsAllocation.momGoodsAllocation_ID",
                        "bindingField" : "momGoodsAllocation_MomGoodsAllocation_ID"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "readonly" : false,
                        "multiLanguage" : false,
                        "name" : "仓库名称",
                        "id" : "eca65fcd-7550-4438-a593-a03739024786",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomGoodsAllocation.MomGoodsAllocation_MomWarehouseName",
                        "label" : "momGoodsAllocation_MomWarehouseName",
                        "code" : "MomWarehouseName",
                        "originalId" : "eca65fcd-7550-4438-a593-a03739024786",
                        "bindingPath" : "momGoodsAllocation.momGoodsAllocation_MomWarehouseName",
                        "bindingField" : "momGoodsAllocation_MomGoodsAllocation_MomWarehouseName"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "readonly" : false,
                        "multiLanguage" : false,
                        "name" : "库区信息",
                        "id" : "68f23380-2c1c-4f87-beca-ede363fb4164",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomGoodsAllocation.MomGoodsAllocation_MomReservoirAreaMessage",
                        "label" : "momGoodsAllocation_MomReservoirAreaMessage",
                        "code" : "MomReservoirAreaMessage",
                        "originalId" : "68f23380-2c1c-4f87-beca-ede363fb4164",
                        "bindingPath" : "momGoodsAllocation.momGoodsAllocation_MomReservoirAreaMessage",
                        "bindingField" : "momGoodsAllocation_MomGoodsAllocation_MomReservoirAreaMessage"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "readonly" : false,
                        "multiLanguage" : false,
                        "name" : "货位",
                        "id" : "5573f49f-e325-4e02-aa1e-872aae36f632",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 99,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomGoodsAllocation.MomGoodsAllocation_MomGoodsAllocation",
                        "label" : "momGoodsAllocation_MomGoodsAllocation",
                        "code" : "MomGoodsAllocation",
                        "originalId" : "5573f49f-e325-4e02-aa1e-872aae36f632",
                        "bindingPath" : "momGoodsAllocation.momGoodsAllocation_MomGoodsAllocation",
                        "bindingField" : "momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "readonly" : false,
                        "multiLanguage" : false,
                        "name" : "数据所属车间",
                        "id" : "707471e4-0352-4f99-a16d-41e1e1c349d5",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 255,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomGoodsAllocation.MomGoodsAllocation_Workshopld",
                        "label" : "momGoodsAllocation_Workshopld",
                        "code" : "Workshopld",
                        "originalId" : "707471e4-0352-4f99-a16d-41e1e1c349d5",
                        "bindingPath" : "momGoodsAllocation.momGoodsAllocation_Workshopld",
                        "bindingField" : "momGoodsAllocation_MomGoodsAllocation_Workshopld"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "readonly" : false,
                        "multiLanguage" : false,
                        "name" : "主键",
                        "id" : "cbb05aa9-e58f-406d-b1be-2a9cf1f65885",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomGoodsAllocation.MomGoodsAllocation_MomWarehouseName_ID",
                        "label" : "momGoodsAllocation_MomWarehouseName_ID",
                        "code" : "ID(MomWarehouseName)",
                        "originalId" : "cbb05aa9-e58f-406d-b1be-2a9cf1f65885",
                        "bindingPath" : "momGoodsAllocation.momGoodsAllocation_MomWarehouseName_ID",
                        "bindingField" : "momGoodsAllocation_MomGoodsAllocation_MomWarehouseName_ID"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "readonly" : false,
                        "multiLanguage" : false,
                        "name" : "仓库名称",
                        "id" : "562f66ac-8448-48b1-a33d-4fe2daca53bd",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 99,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomGoodsAllocation.MomGoodsAllocation_MomWarehouseName_MomWarehouseName",
                        "label" : "momGoodsAllocation_MomWarehouseName_MomWarehouseName",
                        "code" : "MomWarehouseName(MomWarehouseName)",
                        "originalId" : "562f66ac-8448-48b1-a33d-4fe2daca53bd",
                        "bindingPath" : "momGoodsAllocation.momGoodsAllocation_MomWarehouseName_MomWarehouseName",
                        "bindingField" : "momGoodsAllocation_MomGoodsAllocation_MomWarehouseName_MomWarehouseName"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "readonly" : false,
                        "multiLanguage" : false,
                        "name" : "库区编码",
                        "id" : "8c89f99e-2e3d-4bed-8112-49072d830995",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 30,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomGoodsAllocation.MomGoodsAllocation_MomReservoirAreaMessage_MomReservoirAreaCode",
                        "label" : "momGoodsAllocation_MomReservoirAreaMessage_MomReservoirAreaCode",
                        "code" : "MomReservoirAreaCode(MomReservoirAreaMessage)",
                        "originalId" : "8c89f99e-2e3d-4bed-8112-49072d830995",
                        "bindingPath" : "momGoodsAllocation.momGoodsAllocation_MomReservoirAreaMessage_MomReservoirAreaCode",
                        "bindingField" : "momGoodsAllocation_MomGoodsAllocation_MomReservoirAreaMessage_MomReservoirAreaCode"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "readonly" : false,
                        "multiLanguage" : false,
                        "name" : "库区名称",
                        "id" : "94726718-ee39-4fc8-82b7-0220d46c6ae9",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 99,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomGoodsAllocation.MomGoodsAllocation_MomReservoirAreaMessage_MomReservoirAreaName",
                        "label" : "momGoodsAllocation_MomReservoirAreaMessage_MomReservoirAreaName",
                        "code" : "MomReservoirAreaName(MomReservoirAreaMessage)",
                        "originalId" : "94726718-ee39-4fc8-82b7-0220d46c6ae9",
                        "bindingPath" : "momGoodsAllocation.momGoodsAllocation_MomReservoirAreaMessage_MomReservoirAreaName",
                        "bindingField" : "momGoodsAllocation_MomGoodsAllocation_MomReservoirAreaMessage_MomReservoirAreaName"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "EnumField"
                        },
                        "require" : false,
                        "readonly" : false,
                        "multiLanguage" : false,
                        "name" : "库区类型",
                        "id" : "cd86d8dc-53c4-425f-94e6-6a7e6593134f",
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
                        "path" : "MomGoodsAllocation.MomGoodsAllocation_MomReservoirAreaMessage_MomReservoirAreaType",
                        "label" : "momGoodsAllocation_MomReservoirAreaMessage_MomReservoirAreaType",
                        "code" : "MomReservoirAreaType(MomReservoirAreaMessage)",
                        "originalId" : "cd86d8dc-53c4-425f-94e6-6a7e6593134f",
                        "bindingPath" : "momGoodsAllocation.momGoodsAllocation_MomReservoirAreaMessage_MomReservoirAreaType",
                        "bindingField" : "momGoodsAllocation_MomGoodsAllocation_MomReservoirAreaMessage_MomReservoirAreaType"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "readonly" : false,
                        "multiLanguage" : false,
                        "name" : "主键",
                        "id" : "bfddad50-e774-4d8a-ba38-41952f4c0f12",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomGoodsAllocation.MomGoodsAllocation_MomReservoirAreaMessage_ID",
                        "label" : "momGoodsAllocation_MomReservoirAreaMessage_ID",
                        "code" : "ID(MomReservoirAreaMessage)",
                        "originalId" : "bfddad50-e774-4d8a-ba38-41952f4c0f12",
                        "bindingPath" : "momGoodsAllocation.momGoodsAllocation_MomReservoirAreaMessage_ID",
                        "bindingField" : "momGoodsAllocation_MomGoodsAllocation_MomReservoirAreaMessage_ID"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "MultiTextBox"
                        },
                        "require" : false,
                        "readonly" : false,
                        "multiLanguage" : false,
                        "name" : "备注",
                        "id" : "7a9db3d0-830e-4ce4-8989-9499e4d3d250",
                        "type" : {
                          "$type" : "TextType",
                          "length" : 0,
                          "name" : "Text",
                          "displayName" : "文本"
                        },
                        "path" : "MomGoodsAllocation.MomGoodsAllocation_MomNotes",
                        "label" : "momGoodsAllocation_MomNotes",
                        "code" : "MomNotes",
                        "originalId" : "7a9db3d0-830e-4ce4-8989-9499e4d3d250",
                        "bindingPath" : "momGoodsAllocation.momGoodsAllocation_MomNotes",
                        "bindingField" : "momGoodsAllocation_MomGoodsAllocation_MomNotes"
                      } ],
                      "primary" : "momGoodsAllocation",
                      "entities" : [ ],
                      "name" : "DGMOMGLLJJCKGLHWXXFcFc",
                      "displayName" : "货位信息"
                    },
                    "path" : "MomGoodsAllocation",
                    "id" : "46453895-8c1f-457b-a06f-83fdf3393aad",
                    "originalId" : "46453895-8c1f-457b-a06f-83fdf3393aad",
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
                        "id" : "898bda51-dce8-485d-87df-b8cd3a926384",
                        "originalId" : "898bda51-dce8-485d-87df-b8cd3a926384",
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
                        "id" : "135092bf-3ae4-46b2-b17a-48dd406f48a0",
                        "originalId" : "135092bf-3ae4-46b2-b17a-48dd406f48a0",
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
                        "id" : "9b2f2b48-d3ce-4817-b693-e2db5e2f4150",
                        "originalId" : "9b2f2b48-d3ce-4817-b693-e2db5e2f4150",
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
                        "id" : "d14f8259-adbe-4b91-bd64-b47d2fa87ea3",
                        "originalId" : "d14f8259-adbe-4b91-bd64-b47d2fa87ea3",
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
                        "id" : "c19f4a26-fb77-45c2-85b6-3c462f157835",
                        "originalId" : "c19f4a26-fb77-45c2-85b6-3c462f157835",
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
                        "id" : "fa6eb1cf-5a07-48d8-9859-60b5aeb20cb7",
                        "originalId" : "fa6eb1cf-5a07-48d8-9859-60b5aeb20cb7",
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
                        "id" : "64581442-2580-47b1-bc26-fee9d6214747",
                        "originalId" : "64581442-2580-47b1-bc26-fee9d6214747",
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
                        "id" : "3bac510e-aa33-4f76-95ba-72d7f9a884d5",
                        "originalId" : "3bac510e-aa33-4f76-95ba-72d7f9a884d5",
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
                        "id" : "5105d091-edd1-46c0-9991-ba8669d4ddef",
                        "originalId" : "5105d091-edd1-46c0-9991-ba8669d4ddef",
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
                        "id" : "f18f9bcd-b8b5-4882-9ac7-af3772399382",
                        "originalId" : "f18f9bcd-b8b5-4882-9ac7-af3772399382",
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
                    "id" : "8f31646d-c515-4a20-8dad-f2758ec026b5",
                    "originalId" : "8f31646d-c515-4a20-8dad-f2758ec026b5",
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
                    "id" : "224fbebc-1e68-462c-a4a3-e29423622302",
                    "originalId" : "224fbebc-1e68-462c-a4a3-e29423622302",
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
                    "id" : "0600a513-5f6c-4a36-b397-f1ef2c86336d",
                    "originalId" : "0600a513-5f6c-4a36-b397-f1ef2c86336d",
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
                    "id" : "1ea25d36-05d3-4672-9bec-fe2f20972783",
                    "originalId" : "1ea25d36-05d3-4672-9bec-fe2f20972783",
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
                    "id" : "af568b65-962d-4e6d-b829-ce7524ce0f33",
                    "originalId" : "af568b65-962d-4e6d-b829-ce7524ce0f33",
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
                        "id" : "d980ea9f-cbd0-415b-b9b5-2dd85c02e3d8",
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
                        "id" : "d980ea9f-1961-459e-8e08-c613ea144d1c",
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
                        "id" : "d980ea9f-db7d-4441-a911-2d11ca7e8a44",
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
                        "id" : "d980ea9f-495b-4f29-a8fa-30644dd72fe6",
                        "originalId" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6",
                        "label" : "lastChangedOn",
                        "code" : "LastChangedOn",
                        "bindingField" : "momCreateEdit_LastChangedOn",
                        "bindingPath" : "momCreateEdit.lastChangedOn",
                        "name" : "最后修改时间"
                      } ],
                      "name" : "AdministrativeInfoD980",
                      "displayName" : "更新信息"
                    },
                    "path" : "MomCreateEdit",
                    "id" : "d980ea9f-599e-46c5-8e9f-a8bcee44bc5b",
                    "originalId" : "d980ea9f-599e-46c5-8e9f-a8bcee44bc5b",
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
                    "id" : "095b4a30-8191-4e29-b6c5-ad138abf9c16",
                    "originalId" : "095b4a30-8191-4e29-b6c5-ad138abf9c16",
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
                    "id" : "daab8888-f863-4076-b584-127f4be7da16",
                    "originalId" : "daab8888-f863-4076-b584-127f4be7da16",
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
                    "id" : "d85508fb-384c-4165-812d-efe3a6330e62",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomFlag",
                    "label" : "momFlag",
                    "originalId" : "d85508fb-384c-4165-812d-efe3a6330e62",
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
                    "id" : "0c23b861-71cf-47bb-9d00-701362d60da9",
                    "originalId" : "0c23b861-71cf-47bb-9d00-701362d60da9",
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
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "name" : "可退库数量",
                    "id" : "6b8e975d-bf93-4835-9943-ad34dddcc562",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 18,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 2
                    },
                    "path" : "ReturnableInventoryQuantity",
                    "label" : "returnableInventoryQuantity",
                    "bindingField" : "returnableInventoryQuantity",
                    "bindingPath" : "returnableInventoryQuantity",
                    "originalId" : "6b8e975d-bf93-4835-9943-ad34dddcc562",
                    "code" : "ReturnableInventoryQuantity"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "物料编码",
                    "id" : "c4091898-6259-4c5f-a9f9-59ca1f7fe25f",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 100,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomMaterialCode",
                    "label" : "momMaterialCode",
                    "bindingField" : "momMaterialCode",
                    "bindingPath" : "momMaterialCode",
                    "originalId" : "c4091898-6259-4c5f-a9f9-59ca1f7fe25f",
                    "code" : "MomMaterialCode"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "EnumField"
                    },
                    "require" : false,
                    "readonly" : false,
                    "multiLanguage" : false,
                    "name" : "发放状态",
                    "id" : "678d52d1-9d88-42ed-84b9-6fedbcc59e6a",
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
                      } ]
                    },
                    "path" : "MomDistributionStatus",
                    "label" : "momDistributionStatus",
                    "code" : "MomDistributionStatus",
                    "originalId" : "678d52d1-9d88-42ed-84b9-6fedbcc59e6a",
                    "bindingPath" : "momDistributionStatus",
                    "bindingField" : "momDistributionStatus"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "require" : false,
                    "readonly" : false,
                    "multiLanguage" : false,
                    "name" : "申请数量",
                    "id" : "7e8ad619-3fe2-4c5b-9b46-e6f7e06604ad",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 18,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 2
                    },
                    "path" : "MomApplyNumber",
                    "label" : "momApplyNumber",
                    "code" : "MomApplyNumber",
                    "originalId" : "7e8ad619-3fe2-4c5b-9b46-e6f7e06604ad",
                    "bindingPath" : "momApplyNumber",
                    "bindingField" : "momApplyNumber"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "readonly" : false,
                    "multiLanguage" : false,
                    "name" : "报表ID",
                    "id" : "9731d49a-aef3-4fae-a2e9-699e88827c9e",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBBID",
                    "label" : "momBBID",
                    "code" : "MomBBID",
                    "originalId" : "9731d49a-aef3-4fae-a2e9-699e88827c9e",
                    "bindingPath" : "momBBID",
                    "bindingField" : "momBBID"
                  } ],
                  "primary" : "id",
                  "entities" : [ ],
                  "displayName" : "零件出入库明细",
                  "name" : "DGMOMLJCRKMXSYM"
                },
                "id" : "747cde81-86b2-42ca-bb46-98f005e6938a",
                "label" : "dgmomljcrkmxsyms",
                "code" : "DGMOMLJCRKMXSYM",
                "name" : "零件出入库明细"
              } ],
              "displayName" : "零件出入库",
              "name" : "DGMOMLJCRKSYM"
            },
            "id" : "7dc5a896-ebb8-47fb-9bab-031147e2055b",
            "label" : "dgmomljcrksyms",
            "code" : "DGMOMLJCRKSYM",
            "name" : "零件出入库"
          } ],
          "code" : "LJRK_frm",
          "name" : "零件入库sym_frm"
        } ],
        "states" : [ ],
        "contents" : [ ],
        "stateMachines" : [ {
          "id" : "LJRK_state_machine",
          "name" : "零件入库sym_frm",
          "uri" : "45ab594d-39fa-4e88-b211-67795194f115",
          "code" : "LJRK_frm",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMLJEJKLJCRK.DGMOMGLFGMLJEJKLJCRK.Front"
        } ],
        "viewmodels" : [ {
          "id" : "root-viewmodel",
          "code" : "root-viewmodel",
          "name" : "零件出入库",
          "fields" : [ ],
          "stateMachine" : "LJRK_state_machine",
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
          "name" : "零件出入库",
          "fields" : [ {
            "type" : "Form",
            "id" : "538b7729-6517-4da9-b6c3-3816560a3417",
            "fieldName" : "momCode",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "1cd68707-6162-4c2d-84c2-5ea6fd1542dd",
            "fieldName" : "momManufacturers",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "b0407ec2-fee4-4c26-adea-0ca0bf0654d0",
            "fieldName" : "momWarehouseId_MomWarehouseId_MomWarehouseName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "8ca169fa-3c60-435c-b722-d9ce3a9c9adf",
            "fieldName" : "momDocumentType",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "change"
          }, {
            "type" : "Form",
            "id" : "03539172-0dd2-49d4-88d9-83b7faf1ce12",
            "fieldName" : "momDocumentTime",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "0c3a1afa-e396-4029-b742-1404234d39bc",
            "fieldName" : "momDocumentState",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "change"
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
              "id" : "page-main",
              "type" : "ContentContainer",
              "appearance" : {
                "class" : "f-page-main"
              },
              "size" : null,
              "contents" : [ {
                "id" : "container_9195",
                "type" : "ContentContainer",
                "appearance" : {
                  "class" : "f-struct-wrapper"
                },
                "visible" : true,
                "contents" : [ {
                  "id" : "section_9195",
                  "type" : "Section",
                  "appearance" : {
                    "class" : "f-section-tabs f-section-in-mainsubcard"
                  },
                  "visible" : true,
                  "mainTitle" : "主标题",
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
                  "enableAccordion" : true,
                  "accordionMode" : "default",
                  "showHeader" : false,
                  "headerTemplate" : "",
                  "titleTemplate" : "",
                  "extendedHeaderAreaTemplate" : "",
                  "toolbarTemplate" : "",
                  "extendedAreaTemplate" : "",
                  "contents" : [ {
                    "id" : "tab_9195",
                    "type" : "Tab",
                    "controlSource" : "Farris",
                    "appearance" : {
                      "class" : "f-component-tabs f-tabs-has-grid",
                      "style" : null
                    },
                    "selected" : "tabpage_9195",
                    "size" : null,
                    "position" : "top",
                    "contentFill" : false,
                    "autoTitleWidth" : false,
                    "titleLength" : 7,
                    "contents" : [ {
                      "id" : "tabpage_9195",
                      "type" : "TabPage",
                      "controlSource" : "Farris",
                      "title" : "零件入库",
                      "appearance" : {
                        "class" : "",
                        "style" : "flex:1"
                      },
                      "size" : {
                        "width" : null
                      },
                      "removeable" : false,
                      "headerTemplate" : null,
                      "contents" : [ {
                        "id" : "externalcontainer_3045",
                        "type" : "ExternalContainer",
                        "appearance" : {
                          "class" : "position-relative",
                          "style" : "height:85vh"
                        },
                        "visible" : true,
                        "useIsolateJs" : true,
                        "externalCmp" : "LJRKTAB-o2ke-component",
                        "component" : "LJRKTAB-o2ke-component-LJRKTAB-root-component"
                      } ],
                      "toolbar" : {
                        "id" : "tab_toolbar_9195",
                        "type" : "TabToolbar",
                        "position" : "inHead",
                        "contents" : [ ]
                      },
                      "enableExtend" : false,
                      "extendTemplate" : "",
                      "visible" : true
                    }, {
                      "id" : "tab-page-z807",
                      "type" : "TabPage",
                      "controlSource" : "Farris",
                      "title" : "零件出库",
                      "appearance" : {
                        "style" : "flex:1",
                        "class" : ""
                      },
                      "size" : null,
                      "removeable" : false,
                      "headerTemplate" : null,
                      "contents" : [ {
                        "id" : "externalcontainer_1837",
                        "type" : "ExternalContainer",
                        "appearance" : {
                          "class" : "position-relative",
                          "style" : "height:85vh"
                        },
                        "visible" : true,
                        "useIsolateJs" : true,
                        "externalCmp" : "LJCKTAB-hi04-component",
                        "component" : "LJCKTAB-hi04-component-LJCKTAB-root-component"
                      } ],
                      "toolbar" : {
                        "id" : "tab-toolbar-z807",
                        "type" : "TabToolbar",
                        "position" : "inHead",
                        "contents" : [ ]
                      },
                      "enableExtend" : false,
                      "extendTemplate" : "",
                      "visible" : true
                    } ],
                    "tabChange" : null,
                    "tabRemove" : null,
                    "visible" : true,
                    "beforeSelect" : null,
                    "currentTabPageInDesignerView" : "tabpage_9195",
                    "titleWidth" : 50
                  } ],
                  "isScrollSpyItem" : false,
                  "toolbar" : {
                    "type" : "SectionToolbar",
                    "position" : "inHead",
                    "contents" : [ ]
                  }
                } ],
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
                "id" : "momCode_538b7729_h7bu",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "单据编号",
                "captionTemplate" : null,
                "dataField" : "momCode",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momCode",
                  "field" : "538b7729-6517-4da9-b6c3-3816560a3417",
                  "fullPath" : "MomCode"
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
                "id" : "momManufacturers_1cd68707_dmz1",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "厂商",
                "captionTemplate" : null,
                "dataField" : "momManufacturers",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momManufacturers",
                  "field" : "1cd68707-6162-4c2d-84c2-5ea6fd1542dd",
                  "fullPath" : "MomManufacturers"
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
                "id" : "momWarehouseId_MomWarehouseId_MomWarehouseName_b0407ec2_8c4n",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "仓库名称",
                "captionTemplate" : null,
                "dataField" : "momWarehouseId.momWarehouseId_MomWarehouseName",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momWarehouseId_MomWarehouseId_MomWarehouseName",
                  "field" : "b0407ec2-fee4-4c26-adea-0ca0bf0654d0",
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
                "id" : "momDocumentType_8ca169fa_f64a",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "单据类型",
                "captionTemplate" : null,
                "dataField" : "momDocumentType",
                "dataType" : "enum",
                "binding" : {
                  "type" : "Form",
                  "path" : "momDocumentType",
                  "field" : "8ca169fa-3c60-435c-b722-d9ce3a9c9adf",
                  "fullPath" : "MomDocumentType"
                },
                "enumData" : [ {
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
                "captionTipStyler" : ""
              }, {
                "id" : "momDocumentTime_03539172_2dr2",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "单据时间",
                "captionTemplate" : null,
                "dataField" : "momDocumentTime",
                "dataType" : "datetime",
                "binding" : {
                  "type" : "Form",
                  "path" : "momDocumentTime",
                  "field" : "03539172-0dd2-49d4-88d9-83b7faf1ce12",
                  "fullPath" : "MomDocumentTime"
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
                "id" : "momDocumentState_0c3a1afa_z2ik",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "单据状态",
                "captionTemplate" : null,
                "dataField" : "momDocumentState",
                "dataType" : "enum",
                "binding" : {
                  "type" : "Form",
                  "path" : "momDocumentState",
                  "field" : "0c3a1afa-e396-4029-b742-1404234d39bc",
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
        "metadataId" : "9f3bcc84-44a2-40c9-9e6c-f7106225c4e6",
        "actions" : [ {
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
        } ],
        "externalComponents" : [ {
          "id" : "LJCKTAB-hi04-component",
          "uri" : "b8763457-39ee-4aaa-8cf5-56a3b65f2b33",
          "name" : "零件出库",
          "code" : "LJCKTAB",
          "fileName" : "LJCKTAB.frm",
          "filePath" : "DGMOMPT/DGMOMGL/DGMOMGLFGMLJEJKLJCRK/bo-dgmomglfgmljejkljcrk-front/metadata/components",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMLJEJKLJCRK.DGMOMGLFGMLJEJKLJCRK.Front",
          "declarations" : {
            "events" : [ ],
            "commands" : [ {
              "code" : "load1",
              "name" : "加载1",
              "command" : "Load1",
              "path" : "root-viewmodel.Load1",
              "componentId" : "root-component"
            } ],
            "states" : [ ]
          },
          "type" : "ExternalContainer",
          "containerId" : "externalcontainer_1837",
          "useIsolateJs" : true,
          "projectName" : "bo-dgmomglfgmljejkljcrk-front",
          "serviceUnitPath" : "DGMOMPT/DGMOMGL"
        }, {
          "id" : "LJRKTAB-o2ke-component",
          "uri" : "69237e45-25c3-4ce3-b56b-c339997da292",
          "name" : "零件入库tab",
          "code" : "LJRKTAB",
          "fileName" : "LJRKTAB.frm",
          "filePath" : "DGMOMPT/DGMOMGL/DGMOMGLFGMLJEJKLJCRK/bo-dgmomglfgmljejkljcrk-front/metadata/components",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMLJEJKLJCRK.DGMOMGLFGMLJEJKLJCRK.Front",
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
          "type" : "ExternalContainer",
          "containerId" : "externalcontainer_3045",
          "useIsolateJs" : true,
          "projectName" : "bo-dgmomglfgmljejkljcrk-front",
          "serviceUnitPath" : "DGMOMPT/DGMOMGL"
        } ],
        "isComposedFrm" : true,
        "customClass" : {
          "root-component" : ".nav-item{\r\n    width: 50%\r\n}"
        }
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
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLFGMLJEJKLJCRK/bo-dgmomglfgmljejkljcrk-front/metadata/components",
  "ExtendProperty" : "",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}