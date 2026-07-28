{
  "Header" : {
    "Code" : "LJCKWH",
    "Type" : "Form",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMLJEJKLJCRK.DGMOMGLFGMLJEJKLJCRK.Front",
    "CertId" : null,
    "Name" : "零件出库维护",
    "FileName" : "LJCKWH.frm",
    "BizobjectID" : "e4ca6269-6433-35bc-95bc-65eabfc962d4",
    "Language" : null,
    "Extendable" : false,
    "NameLanguage" : null,
    "ID" : "d340debb-4291-4581-86f1-a244a359fe74",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "c11f944d-a1ce-46d5-8bb5-5c4775eaa99a",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMLJEJKLJCRK.DGMOMGLFGMLJEJKLJCRK.Front",
      "Code" : "LJCKWH.frm",
      "Name" : "LJCKWH.frm",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "e4ca6269-6433-35bc-95bc-65eabfc962d4"
    }
  } ],
  "Content" : {
    "code" : null,
    "name" : null,
    "Contents" : {
      "module" : {
        "id" : "LJCKWH",
        "code" : "LJCKWH",
        "name" : "零件出库维护",
        "caption" : "零件出库维护",
        "type" : "Module",
        "creator" : "hqy",
        "creationDate" : "2023-10-11T05:16:11.460Z",
        "updateVersion" : "191104",
        "showTitle" : true,
        "bootstrap" : "card-template",
        "templateId" : "card-template",
        "schemas" : [ {
          "eapiId" : "1db828d2-fe3a-4573-9ffc-38ff854f65e5",
          "eapiCode" : "LJCKWH_frm",
          "eapiName" : "零件出库维护_frm",
          "eapiNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMLJEJKLJCRK.DGMOMGLFGMLJEJKLJCRK.Front",
          "voPath" : "DGMOMPT/DGMOMGL/DGMOMGLFGMLJEJKLJCRK/bo-dgmomglfgmljejkljcrk-front/metadata/components",
          "voNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMLJEJKLJCRK.DGMOMGLFGMLJEJKLJCRK.Front",
          "name" : "零件出库维护_frm",
          "id" : "0cc87050-44d7-47eb-ab4a-a030d39995f8",
          "sourceUri" : "api/dgmompt/dgmomgl/v1.0/LJCKWH_frm",
          "sourceType" : "vo",
          "entities" : [ {
            "name" : "零件出入库",
            "id" : "dd4085f0-a853-481f-9ff4-e30d6e87af72",
            "type" : {
              "$type" : "EntityType",
              "fields" : [ {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "require" : true,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "主键",
                "id" : "336d7b23-d579-4952-812d-bd38a393eda3",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "ID",
                "label" : "id",
                "code" : "ID",
                "originalId" : "336d7b23-d579-4952-812d-bd38a393eda3",
                "bindingField" : "id",
                "bindingPath" : "id"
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
                "name" : "版本",
                "id" : "6566efcf-d80f-4936-ae90-eaf0f7dbc1a4",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                },
                "path" : "Version",
                "label" : "version",
                "code" : "Version",
                "originalId" : "6566efcf-d80f-4936-ae90-eaf0f7dbc1a4",
                "bindingField" : "version",
                "bindingPath" : "version"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "单据编号",
                "id" : "261afc07-fdc2-4c42-8e6d-9826d2631464",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomCode",
                "label" : "momCode",
                "code" : "MomCode",
                "originalId" : "261afc07-fdc2-4c42-8e6d-9826d2631464",
                "bindingField" : "momCode",
                "bindingPath" : "momCode"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "厂商",
                "id" : "7d56b714-7c5e-46e6-9578-d390953c673f",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomManufacturers",
                "label" : "momManufacturers",
                "code" : "MomManufacturers",
                "originalId" : "7d56b714-7c5e-46e6-9578-d390953c673f",
                "bindingField" : "momManufacturers",
                "bindingPath" : "momManufacturers"
              }, {
                "$type" : "ComplexField",
                "name" : "入库仓库id",
                "id" : "c2b86b70-fc9a-46af-8a5c-37b2cbc2c7dd",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "入库仓库id",
                    "id" : "2b0741a6-00f4-4bd3-8aa7-272beaeff73d",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWarehouseId.MomWarehouseId",
                    "label" : "momWarehouseId",
                    "code" : "MomWarehouseId",
                    "originalId" : "2b0741a6-00f4-4bd3-8aa7-272beaeff73d",
                    "bindingField" : "momWarehouseId",
                    "bindingPath" : "momWarehouseId.momWarehouseId"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "主键",
                    "id" : "d00a7b6f-931e-42b1-9c5b-e8bf3d482b86",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWarehouseId.MomWarehouseId_ID",
                    "label" : "momWarehouseId_ID",
                    "code" : "ID",
                    "originalId" : "d00a7b6f-931e-42b1-9c5b-e8bf3d482b86",
                    "bindingField" : "momWarehouseId_MomWarehouseId_ID",
                    "bindingPath" : "momWarehouseId.momWarehouseId_ID"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "仓库名称",
                    "id" : "b031b221-0008-4686-8435-9a3dd01d5778",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 100,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWarehouseId.MomWarehouseId_MomWarehouseName",
                    "label" : "momWarehouseId_MomWarehouseName",
                    "code" : "MomWarehouseName",
                    "originalId" : "b031b221-0008-4686-8435-9a3dd01d5778",
                    "bindingField" : "momWarehouseId_MomWarehouseId_MomWarehouseName",
                    "bindingPath" : "momWarehouseId.momWarehouseId_MomWarehouseName"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "仓库编码",
                    "id" : "74151a7a-457a-43a2-ad2b-665805d9d6fc",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 30,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWarehouseId.MomWarehouseId_MomWarehouseCode",
                    "label" : "momWarehouseId_MomWarehouseCode",
                    "code" : "MomWarehouseCode",
                    "originalId" : "74151a7a-457a-43a2-ad2b-665805d9d6fc",
                    "bindingField" : "momWarehouseId_MomWarehouseId_MomWarehouseCode",
                    "bindingPath" : "momWarehouseId.momWarehouseId_MomWarehouseCode"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "仓库负责人",
                    "id" : "0c1fd306-0019-491e-ba7c-1dd258bbf0d6",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 100,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWarehouseId.MomWarehouseId_MomWarehouseHead",
                    "label" : "momWarehouseId_MomWarehouseHead",
                    "code" : "MomWarehouseHead",
                    "originalId" : "0c1fd306-0019-491e-ba7c-1dd258bbf0d6",
                    "bindingField" : "momWarehouseId_MomWarehouseId_MomWarehouseHead",
                    "bindingPath" : "momWarehouseId.momWarehouseId_MomWarehouseHead"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "所属工厂",
                    "id" : "9eeca26f-fb06-40bb-bcff-f5fcdb3799bc",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 100,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWarehouseId.MomWarehouseId_MomAffiliatedFactory",
                    "label" : "momWarehouseId_MomAffiliatedFactory",
                    "code" : "MomAffiliatedFactory",
                    "originalId" : "9eeca26f-fb06-40bb-bcff-f5fcdb3799bc",
                    "bindingField" : "momWarehouseId_MomWarehouseId_MomAffiliatedFactory",
                    "bindingPath" : "momWarehouseId.momWarehouseId_MomAffiliatedFactory"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "ID",
                    "id" : "c1b66689-6791-44aa-ae2d-90f63c50e9da",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWarehouseId.MomWarehouseId_MomWarehouseHead_ID",
                    "label" : "momWarehouseId_MomWarehouseHead_ID",
                    "code" : "ID(MomWarehouseHead)",
                    "originalId" : "c1b66689-6791-44aa-ae2d-90f63c50e9da",
                    "bindingField" : "momWarehouseId_MomWarehouseId_MomWarehouseHead_ID",
                    "bindingPath" : "momWarehouseId.momWarehouseId_MomWarehouseHead_ID"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "名称",
                    "id" : "8295a080-1513-48f3-9895-f31601b663ae",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWarehouseId.MomWarehouseId_MomWarehouseHead_Name",
                    "label" : "momWarehouseId_MomWarehouseHead_Name",
                    "code" : "Name(MomWarehouseHead)",
                    "originalId" : "8295a080-1513-48f3-9895-f31601b663ae",
                    "bindingField" : "momWarehouseId_MomWarehouseId_MomWarehouseHead_Name",
                    "bindingPath" : "momWarehouseId.momWarehouseId_MomWarehouseHead_Name"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "主键",
                    "id" : "89c33a15-5b5c-459f-b4ad-943c7c47eda4",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWarehouseId.MomWarehouseId_MomAffiliatedFactory_ID",
                    "label" : "momWarehouseId_MomAffiliatedFactory_ID",
                    "code" : "ID(MomAffiliatedFactory)",
                    "originalId" : "89c33a15-5b5c-459f-b4ad-943c7c47eda4",
                    "bindingField" : "momWarehouseId_MomWarehouseId_MomAffiliatedFactory_ID",
                    "bindingPath" : "momWarehouseId.momWarehouseId_MomAffiliatedFactory_ID"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "工厂名称",
                    "id" : "b5dfd0b5-a269-4922-9e20-9b844d580c12",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWarehouseId.MomWarehouseId_MomAffiliatedFactory_MomFactoryName",
                    "label" : "momWarehouseId_MomAffiliatedFactory_MomFactoryName",
                    "code" : "MomFactoryName(MomAffiliatedFactory)",
                    "originalId" : "b5dfd0b5-a269-4922-9e20-9b844d580c12",
                    "bindingField" : "momWarehouseId_MomWarehouseId_MomAffiliatedFactory_MomFactoryName",
                    "bindingPath" : "momWarehouseId.momWarehouseId_MomAffiliatedFactory_MomFactoryName"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "数据所属车间",
                    "id" : "7ce274dc-caf8-4647-a662-3e234d721100",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWarehouseId.MomWarehouseId_Workshopld",
                    "label" : "momWarehouseId_Workshopld",
                    "code" : "Workshopld",
                    "originalId" : "7ce274dc-caf8-4647-a662-3e234d721100",
                    "bindingField" : "momWarehouseId_MomWarehouseId_Workshopld",
                    "bindingPath" : "momWarehouseId.momWarehouseId_Workshopld"
                  } ],
                  "entities" : [ ],
                  "primary" : "momWarehouseId",
                  "name" : "DGMOMGLLJJCKGLCKXX2b07",
                  "displayName" : "仓库信息"
                },
                "path" : "MomWarehouseId",
                "label" : "momWarehouseId",
                "code" : "MomWarehouseId",
                "originalId" : "c2b86b70-fc9a-46af-8a5c-37b2cbc2c7dd",
                "bindingField" : "momWarehouseId",
                "bindingPath" : "momWarehouseId"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "EnumField"
                },
                "name" : "单据类型",
                "id" : "42b3c8fb-2472-4926-858b-a6acbe6b83d5",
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
                  } ]
                },
                "path" : "MomDocumentType",
                "label" : "momDocumentType",
                "code" : "MomDocumentType",
                "originalId" : "42b3c8fb-2472-4926-858b-a6acbe6b83d5",
                "bindingField" : "momDocumentType",
                "bindingPath" : "momDocumentType"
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
                "name" : "单据时间",
                "id" : "db28df15-b5aa-4ab0-872f-24fd64f8ac62",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                },
                "path" : "MomDocumentTime",
                "label" : "momDocumentTime",
                "code" : "MomDocumentTime",
                "originalId" : "db28df15-b5aa-4ab0-872f-24fd64f8ac62",
                "bindingField" : "momDocumentTime",
                "bindingPath" : "momDocumentTime"
              }, {
                "$type" : "ComplexField",
                "name" : "经手人",
                "id" : "fd427415-054d-4867-861e-aa67aacd82fd",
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
                    "id" : "1390a1a5-848a-46d0-be96-ce18492f5ad6",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomHandledBy.MomHandledBy_ID",
                    "label" : "momHandledBy_ID",
                    "originalId" : "1390a1a5-848a-46d0-be96-ce18492f5ad6",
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
                    "id" : "468e1143-6008-4247-b54d-ab11de154a1e",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomHandledBy.MomHandledBy_Code",
                    "label" : "momHandledBy_Code",
                    "originalId" : "468e1143-6008-4247-b54d-ab11de154a1e",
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
                    "id" : "c1219947-cbd5-434e-aea8-8f4ed15ec06f",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomHandledBy.MomHandledBy_Name",
                    "label" : "momHandledBy_Name",
                    "originalId" : "c1219947-cbd5-434e-aea8-8f4ed15ec06f",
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
                "label" : "momHandledBy",
                "code" : "MomHandledBy",
                "originalId" : "fd427415-054d-4867-861e-aa67aacd82fd",
                "bindingField" : "momHandledBy",
                "bindingPath" : "momHandledBy"
              }, {
                "$type" : "ComplexField",
                "name" : "生产计划id",
                "id" : "cd47c732-8217-4767-b662-e8ff1958975a",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "生产计划id",
                    "id" : "f8af019b-e9b6-4c2e-b590-82ffb01766ac",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomProductionPlan.MomProductionPlan",
                    "label" : "momProductionPlan",
                    "code" : "MomProductionPlan",
                    "originalId" : "f8af019b-e9b6-4c2e-b590-82ffb01766ac",
                    "bindingField" : "momProductionPlan",
                    "bindingPath" : "momProductionPlan.momProductionPlan"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "工号",
                    "id" : "1a70566c-8e92-40fb-b703-5020966cdf88",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomProductionPlan.MomProductionPlan_momJobNumber",
                    "label" : "momProductionPlan_momJobNumber",
                    "code" : "momJobNumber",
                    "originalId" : "1a70566c-8e92-40fb-b703-5020966cdf88",
                    "bindingField" : "momProductionPlan_MomProductionPlan_momJobNumber",
                    "bindingPath" : "momProductionPlan.momProductionPlan_momJobNumber"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "部件图号",
                    "id" : "3e37d7e6-4b8c-4602-a7d0-841ebcc06e93",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomProductionPlan.MomProductionPlan_momPartsDrawingNumber",
                    "label" : "momProductionPlan_momPartsDrawingNumber",
                    "code" : "momPartsDrawingNumber",
                    "originalId" : "3e37d7e6-4b8c-4602-a7d0-841ebcc06e93",
                    "bindingField" : "momProductionPlan_MomProductionPlan_momPartsDrawingNumber",
                    "bindingPath" : "momProductionPlan.momProductionPlan_momPartsDrawingNumber"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "部件名称",
                    "id" : "de81687e-7788-4386-97d5-61a1a420b51b",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomProductionPlan.MomProductionPlan_momPartsDrawingName",
                    "label" : "momProductionPlan_momPartsDrawingName",
                    "code" : "momPartsDrawingName",
                    "originalId" : "de81687e-7788-4386-97d5-61a1a420b51b",
                    "bindingField" : "momProductionPlan_MomProductionPlan_momPartsDrawingName",
                    "bindingPath" : "momProductionPlan.momProductionPlan_momPartsDrawingName"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "主键",
                    "id" : "0c0ae994-ffd5-4822-b4c1-ba682e40f12d",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomProductionPlan.MomProductionPlan_ID",
                    "label" : "momProductionPlan_ID",
                    "code" : "ID",
                    "originalId" : "0c0ae994-ffd5-4822-b4c1-ba682e40f12d",
                    "bindingField" : "momProductionPlan_MomProductionPlan_ID",
                    "bindingPath" : "momProductionPlan.momProductionPlan_ID"
                  } ],
                  "entities" : [ ],
                  "primary" : "momProductionPlan",
                  "name" : "DGMOMGLCLFSCGLF8aF",
                  "displayName" : "生产管理"
                },
                "path" : "MomProductionPlan",
                "label" : "momProductionPlan",
                "code" : "MomProductionPlan",
                "originalId" : "cd47c732-8217-4767-b662-e8ff1958975a",
                "bindingField" : "momProductionPlan",
                "bindingPath" : "momProductionPlan"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "CheckBox"
                },
                "name" : "数据状态(0:有效，1:无效)",
                "id" : "0f77d237-4b26-4c56-b441-d41d4028f59b",
                "type" : {
                  "$type" : "BooleanType",
                  "name" : "Boolean",
                  "displayName" : "布尔"
                },
                "path" : "MomDataState",
                "label" : "momDataState",
                "code" : "MomDataState",
                "originalId" : "0f77d237-4b26-4c56-b441-d41d4028f59b",
                "bindingField" : "momDataState",
                "bindingPath" : "momDataState"
              }, {
                "$type" : "ComplexField",
                "name" : "新增和更新的人和时间",
                "id" : "a0d49fc8-3fa2-44a1-916a-5dbb6780379e",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "AdministrativeInfoA0d4",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "创建人",
                    "id" : "a0d49fc8-cbd0-415b-b9b5-2dd85c02e3d8",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 256,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCreateEdit.CreatedBy",
                    "label" : "createdBy",
                    "code" : "CreatedBy",
                    "originalId" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8",
                    "bindingField" : "momCreateEdit_CreatedBy",
                    "bindingPath" : "momCreateEdit.createdBy"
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
                    "name" : "创建时间",
                    "id" : "a0d49fc8-1961-459e-8e08-c613ea144d1c",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomCreateEdit.CreatedOn",
                    "label" : "createdOn",
                    "code" : "CreatedOn",
                    "originalId" : "c4b07f76-1961-459e-8e08-c613ea144d1c",
                    "bindingField" : "momCreateEdit_CreatedOn",
                    "bindingPath" : "momCreateEdit.createdOn"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "最后修改人",
                    "id" : "a0d49fc8-db7d-4441-a911-2d11ca7e8a44",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 256,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCreateEdit.LastChangedBy",
                    "label" : "lastChangedBy",
                    "code" : "LastChangedBy",
                    "originalId" : "980fa808-db7d-4441-a911-2d11ca7e8a44",
                    "bindingField" : "momCreateEdit_LastChangedBy",
                    "bindingPath" : "momCreateEdit.lastChangedBy"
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
                    "name" : "最后修改时间",
                    "id" : "a0d49fc8-495b-4f29-a8fa-30644dd72fe6",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomCreateEdit.LastChangedOn",
                    "label" : "lastChangedOn",
                    "code" : "LastChangedOn",
                    "originalId" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6",
                    "bindingField" : "momCreateEdit_LastChangedOn",
                    "bindingPath" : "momCreateEdit.lastChangedOn"
                  } ],
                  "displayName" : "更新信息"
                },
                "path" : "MomCreateEdit",
                "label" : "momCreateEdit",
                "code" : "MomCreateEdit",
                "originalId" : "a0d49fc8-3fa2-44a1-916a-5dbb6780379e",
                "bindingField" : "momCreateEdit",
                "bindingPath" : "momCreateEdit"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "MultiTextBox"
                },
                "name" : "备注",
                "id" : "eb102186-97bc-48a2-8c26-56d62dbf9ba0",
                "type" : {
                  "$type" : "TextType",
                  "length" : 0,
                  "name" : "Text",
                  "displayName" : "文本"
                },
                "path" : "MomNotes",
                "label" : "momNotes",
                "code" : "MomNotes",
                "originalId" : "eb102186-97bc-48a2-8c26-56d62dbf9ba0",
                "bindingField" : "momNotes",
                "bindingPath" : "momNotes"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "EnumField"
                },
                "name" : "单据状态",
                "id" : "2ee96c2a-da7a-4a3b-b7f2-fc73b3d7f024",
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
                  } ]
                },
                "path" : "MomDocumentState",
                "label" : "momDocumentState",
                "code" : "MomDocumentState",
                "originalId" : "2ee96c2a-da7a-4a3b-b7f2-fc73b3d7f024",
                "bindingField" : "momDocumentState",
                "bindingPath" : "momDocumentState"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "NumericBox"
                },
                "name" : "库存总数",
                "id" : "8585f94f-1297-4b02-a549-99ea21267e2c",
                "type" : {
                  "$type" : "NumericType",
                  "length" : 18,
                  "name" : "Number",
                  "displayName" : "数字",
                  "precision" : 2
                },
                "path" : "MomTotalNumber",
                "label" : "momTotalNumber",
                "code" : "MomTotalNumber",
                "originalId" : "8585f94f-1297-4b02-a549-99ea21267e2c",
                "bindingField" : "momTotalNumber",
                "bindingPath" : "momTotalNumber"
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
                "id" : "f2eb51de-7b1f-4c27-89fe-7fae4bbb588b",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomOutCode",
                "label" : "momOutCode",
                "code" : "MomOutCode",
                "originalId" : "f2eb51de-7b1f-4c27-89fe-7fae4bbb588b",
                "bindingField" : "momOutCode",
                "bindingPath" : "momOutCode"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "name" : "退库单据编号",
                "id" : "f7879a6c-881d-43e6-a1b9-56a4f57b13b1",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomReturnNumber",
                "label" : "momReturnNumber",
                "bindingPath" : "momReturnNumber",
                "bindingField" : "momReturnNumber",
                "code" : "MomReturnNumber",
                "originalId" : "f7879a6c-881d-43e6-a1b9-56a4f57b13b1"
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
                "originalId" : "8ad1115e-90c5-4ac3-a145-ee37adae65e9",
                "bindingPath" : "momReportLossesCode",
                "bindingField" : "momReportLossesCode",
                "label" : "momReportLossesCode",
                "name" : "报损编号",
                "id" : "8ad1115e-90c5-4ac3-a145-ee37adae65e9",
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
                "originalId" : "35f2f7a6-9ac0-42d9-86db-dc9b0bf330bd",
                "bindingPath" : "momReportOverflowCode",
                "bindingField" : "momReportOverflowCode",
                "label" : "momReportOverflowCode",
                "name" : "报溢编号",
                "id" : "35f2f7a6-9ac0-42d9-86db-dc9b0bf330bd",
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
                "originalId" : "2d69b8f8-4664-467f-a07e-9dcb90cb9e12",
                "bindingPath" : "momTeamId",
                "bindingField" : "momTeamId",
                "label" : "momTeamId",
                "name" : "班组id",
                "id" : "2d69b8f8-4664-467f-a07e-9dcb90cb9e12",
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
                    "originalId" : "03141cf6-3e2b-4390-9a95-b0f2fdd2eb6e",
                    "bindingPath" : "momTeamId.momTeamId_ID",
                    "bindingField" : "momTeamId_MomTeamId_ID",
                    "label" : "momTeamId_ID",
                    "name" : "主键",
                    "id" : "03141cf6-3e2b-4390-9a95-b0f2fdd2eb6e",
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
                    "originalId" : "fc75e30c-e9a1-46ac-8a3c-6f3bdd6b4b18",
                    "bindingPath" : "momTeamId.momTeamId_MomTeamName",
                    "bindingField" : "momTeamId_MomTeamId_MomTeamName",
                    "label" : "momTeamId_MomTeamName",
                    "name" : "班组名称",
                    "id" : "fc75e30c-e9a1-46ac-8a3c-6f3bdd6b4b18",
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
                "defaultValue" : "",
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "工号",
                "id" : "06358768-5ed4-4303-9ea5-6d0ae8e691c7",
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
                "originalId" : "06358768-5ed4-4303-9ea5-6d0ae8e691c7",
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
                "id" : "6dfa90c6-5321-44b4-b355-ebaeb69ef38d",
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
                "originalId" : "6dfa90c6-5321-44b4-b355-ebaeb69ef38d",
                "code" : "MomPartDrawingNo"
              }, {
                "$type" : "ComplexField",
                "name" : "申请人",
                "id" : "41d4e076-2cdd-4cbc-a2d4-f5853ba58465",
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
                    "id" : "faa8f8b6-7076-419e-a0bf-8d24e9a32efd",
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
                    "originalId" : "faa8f8b6-7076-419e-a0bf-8d24e9a32efd",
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
                    "id" : "a0dd8900-e762-4faf-bc41-b178f0172ce8",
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
                    "originalId" : "a0dd8900-e762-4faf-bc41-b178f0172ce8",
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
                    "id" : "2af7a210-bd88-4801-945c-ae70944d98dd",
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
                    "originalId" : "2af7a210-bd88-4801-945c-ae70944d98dd",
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
                "originalId" : "41d4e076-2cdd-4cbc-a2d4-f5853ba58465",
                "code" : "MomApplicant"
              } ],
              "entities" : [ {
                "name" : "零件出入库明细",
                "id" : "b3fd721e-690f-48eb-a7a6-668c7a8427b5",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : true,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "主键",
                    "id" : "83541b0a-0942-4fb9-ab25-fb1ad67b3fa7",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "ID",
                    "label" : "id",
                    "code" : "ID",
                    "originalId" : "83541b0a-0942-4fb9-ab25-fb1ad67b3fa7",
                    "bindingField" : "id",
                    "bindingPath" : "id"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : true,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "上级对象主键",
                    "id" : "b30b9908-cbf9-4410-9905-7bf17d66df80",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "ParentID",
                    "label" : "parentID",
                    "code" : "ParentID",
                    "originalId" : "b30b9908-cbf9-4410-9905-7bf17d66df80",
                    "bindingField" : "parentID",
                    "bindingPath" : "parentID"
                  }, {
                    "$type" : "ComplexField",
                    "name" : "零件清单id",
                    "id" : "020794ae-5af6-4d0d-b855-bd6adb01abbb",
                    "type" : {
                      "$type" : "EntityType",
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "require" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "name" : "零件清单id",
                        "id" : "6bc38100-b755-4607-be35-d4d68550c5ca",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomPartList.MomPartList",
                        "label" : "momPartList",
                        "code" : "MomPartList",
                        "originalId" : "6bc38100-b755-4607-be35-d4d68550c5ca",
                        "bindingField" : "momPartList",
                        "bindingPath" : "momPartList.momPartList"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "require" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "name" : "主键",
                        "id" : "ee77049e-4e49-4254-964c-907f6892ae96",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomPartList.MomPartList_ID",
                        "label" : "momPartList_ID",
                        "code" : "ID",
                        "originalId" : "ee77049e-4e49-4254-964c-907f6892ae96",
                        "bindingField" : "momPartList_MomPartList_ID",
                        "bindingPath" : "momPartList.momPartList_ID"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "require" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "name" : "图号(零件图)",
                        "id" : "b97882fa-dcc6-4a83-97b2-9505e4999bbe",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 255,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomPartList.MomPartList_Drawing",
                        "label" : "momPartList_Drawing",
                        "code" : "Drawing",
                        "originalId" : "b97882fa-dcc6-4a83-97b2-9505e4999bbe",
                        "bindingField" : "momPartList_MomPartList_Drawing",
                        "bindingPath" : "momPartList.momPartList_Drawing"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "require" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "name" : "零件编码",
                        "id" : "152aa73b-ed9e-4808-b25c-188ef7a97977",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 255,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomPartList.MomPartList_CompCode",
                        "label" : "momPartList_CompCode",
                        "code" : "CompCode",
                        "originalId" : "152aa73b-ed9e-4808-b25c-188ef7a97977",
                        "bindingField" : "momPartList_MomPartList_CompCode",
                        "bindingPath" : "momPartList.momPartList_CompCode"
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
                        "id" : "486c60de-ac21-42ac-8554-365ec545e069",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 255,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomPartList.MomPartList_CompName",
                        "label" : "momPartList_CompName",
                        "code" : "CompName",
                        "originalId" : "486c60de-ac21-42ac-8554-365ec545e069",
                        "bindingField" : "momPartList_MomPartList_CompName",
                        "bindingPath" : "momPartList.momPartList_CompName"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "require" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "name" : "材料",
                        "id" : "1b1f8f26-42c5-40a6-b1a8-a8e7ff999996",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 255,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomPartList.MomPartList_Mrl",
                        "label" : "momPartList_Mrl",
                        "code" : "Mrl",
                        "originalId" : "1b1f8f26-42c5-40a6-b1a8-a8e7ff999996",
                        "bindingField" : "momPartList_MomPartList_Mrl",
                        "bindingPath" : "momPartList.momPartList_Mrl"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "require" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "name" : "单重",
                        "id" : "01aa6e84-80d3-4ad1-97fe-67356f016c6d",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 255,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomPartList.MomPartList_SingleWeight",
                        "label" : "momPartList_SingleWeight",
                        "code" : "SingleWeight",
                        "originalId" : "01aa6e84-80d3-4ad1-97fe-67356f016c6d",
                        "bindingField" : "momPartList_MomPartList_SingleWeight",
                        "bindingPath" : "momPartList.momPartList_SingleWeight"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "require" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "name" : "PLM零件规格",
                        "id" : "13ffe5f4-dad7-4a83-88c3-e16c848d5c0f",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 255,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomPartList.MomPartList_PlmGuige",
                        "label" : "momPartList_PlmGuige",
                        "code" : "PlmGuige",
                        "originalId" : "13ffe5f4-dad7-4a83-88c3-e16c848d5c0f",
                        "bindingField" : "momPartList_MomPartList_PlmGuige",
                        "bindingPath" : "momPartList.momPartList_PlmGuige"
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
                        "id" : "1ac5756d-f13b-408c-a98f-a3479a4942d4",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 255,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomPartList.MomPartList_RouteLine",
                        "label" : "momPartList_RouteLine",
                        "code" : "RouteLine",
                        "originalId" : "1ac5756d-f13b-408c-a98f-a3479a4942d4",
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
                        "id" : "5cd42945-8a79-4669-8073-7afe28fcc731",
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
                        "originalId" : "5cd42945-8a79-4669-8073-7afe28fcc731",
                        "code" : "SsbjGuid"
                      } ],
                      "entities" : [ ],
                      "primary" : "momPartList",
                      "name" : "DgFgmComponent6bc3",
                      "displayName" : "零件清单实体"
                    },
                    "path" : "MomPartList",
                    "label" : "momPartList",
                    "code" : "MomPartList",
                    "originalId" : "020794ae-5af6-4d0d-b855-bd6adb01abbb",
                    "bindingField" : "momPartList",
                    "bindingPath" : "momPartList"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "name" : "当前库存",
                    "id" : "88224c75-1aa4-4b15-b2ec-c61cdd2974e9",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 18,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 2
                    },
                    "path" : "MomCurrentInventory",
                    "label" : "momCurrentInventory",
                    "code" : "MomCurrentInventory",
                    "originalId" : "88224c75-1aa4-4b15-b2ec-c61cdd2974e9",
                    "bindingField" : "momCurrentInventory",
                    "bindingPath" : "momCurrentInventory"
                  }, {
                    "$type" : "ComplexField",
                    "name" : "入库货位",
                    "id" : "aa004693-bde2-46b1-861b-8bc38f9e3ec2",
                    "type" : {
                      "$type" : "EntityType",
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "require" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "name" : "入库货位",
                        "id" : "a56e9294-f404-4793-8666-6e6df109d033",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomGoodsAllocation.MomGoodsAllocation",
                        "label" : "momGoodsAllocation",
                        "code" : "MomGoodsAllocation",
                        "originalId" : "a56e9294-f404-4793-8666-6e6df109d033",
                        "bindingField" : "momGoodsAllocation",
                        "bindingPath" : "momGoodsAllocation.momGoodsAllocation"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "require" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "name" : "主键",
                        "id" : "48489498-61fe-4c79-851c-ae9aaa1f8030",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomGoodsAllocation.MomGoodsAllocation_ID",
                        "label" : "momGoodsAllocation_ID",
                        "code" : "ID",
                        "originalId" : "48489498-61fe-4c79-851c-ae9aaa1f8030",
                        "bindingField" : "momGoodsAllocation_MomGoodsAllocation_ID",
                        "bindingPath" : "momGoodsAllocation.momGoodsAllocation_ID"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "require" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "name" : "仓库名称",
                        "id" : "acfc0807-f4f0-4984-a8cd-e7caeeaf744b",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomGoodsAllocation.MomGoodsAllocation_MomWarehouseName",
                        "label" : "momGoodsAllocation_MomWarehouseName",
                        "code" : "MomWarehouseName",
                        "originalId" : "acfc0807-f4f0-4984-a8cd-e7caeeaf744b",
                        "bindingField" : "momGoodsAllocation_MomGoodsAllocation_MomWarehouseName",
                        "bindingPath" : "momGoodsAllocation.momGoodsAllocation_MomWarehouseName"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "require" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "name" : "库区信息",
                        "id" : "cd7bef85-4673-45eb-937b-7c2fc4239305",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomGoodsAllocation.MomGoodsAllocation_MomReservoirAreaMessage",
                        "label" : "momGoodsAllocation_MomReservoirAreaMessage",
                        "code" : "MomReservoirAreaMessage",
                        "originalId" : "cd7bef85-4673-45eb-937b-7c2fc4239305",
                        "bindingField" : "momGoodsAllocation_MomGoodsAllocation_MomReservoirAreaMessage",
                        "bindingPath" : "momGoodsAllocation.momGoodsAllocation_MomReservoirAreaMessage"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "require" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "name" : "货位",
                        "id" : "d3af67af-412c-4869-93f2-19a2ad7e9c66",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 99,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomGoodsAllocation.MomGoodsAllocation_MomGoodsAllocation",
                        "label" : "momGoodsAllocation_MomGoodsAllocation",
                        "code" : "MomGoodsAllocation",
                        "originalId" : "d3af67af-412c-4869-93f2-19a2ad7e9c66",
                        "bindingField" : "momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation",
                        "bindingPath" : "momGoodsAllocation.momGoodsAllocation_MomGoodsAllocation"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "require" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "name" : "主键",
                        "id" : "8f6ea718-190c-4611-a70a-b404c535938b",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomGoodsAllocation.MomGoodsAllocation_MomWarehouseName_ID",
                        "label" : "momGoodsAllocation_MomWarehouseName_ID",
                        "code" : "ID(MomWarehouseName)",
                        "originalId" : "8f6ea718-190c-4611-a70a-b404c535938b",
                        "bindingField" : "momGoodsAllocation_MomGoodsAllocation_MomWarehouseName_ID",
                        "bindingPath" : "momGoodsAllocation.momGoodsAllocation_MomWarehouseName_ID"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "require" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "name" : "仓库名称",
                        "id" : "5957650f-3be5-4c8d-8100-53cfa6b3d9a8",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 99,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomGoodsAllocation.MomGoodsAllocation_MomWarehouseName_MomWarehouseName",
                        "label" : "momGoodsAllocation_MomWarehouseName_MomWarehouseName",
                        "code" : "MomWarehouseName(MomWarehouseName)",
                        "originalId" : "5957650f-3be5-4c8d-8100-53cfa6b3d9a8",
                        "bindingField" : "momGoodsAllocation_MomGoodsAllocation_MomWarehouseName_MomWarehouseName",
                        "bindingPath" : "momGoodsAllocation.momGoodsAllocation_MomWarehouseName_MomWarehouseName"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "require" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "name" : "主键",
                        "id" : "064b6a98-c04b-42c2-9bfb-c1a86a458a59",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomGoodsAllocation.MomGoodsAllocation_MomReservoirAreaName_ID",
                        "label" : "momGoodsAllocation_MomReservoirAreaName_ID",
                        "code" : "ID(MomReservoirAreaMessage)",
                        "originalId" : "064b6a98-c04b-42c2-9bfb-c1a86a458a59",
                        "bindingField" : "momGoodsAllocation_MomGoodsAllocation_MomReservoirAreaName_ID",
                        "bindingPath" : "momGoodsAllocation.momGoodsAllocation_MomReservoirAreaName_ID"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "require" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "name" : "库区名称",
                        "id" : "2441a4ab-cb2e-47ba-a14b-8e4a9521c2b2",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 99,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomGoodsAllocation.MomGoodsAllocation_MomReservoirAreaName_MomReservoirAreaName",
                        "label" : "momGoodsAllocation_MomReservoirAreaName_MomReservoirAreaName",
                        "code" : "MomReservoirAreaName(MomReservoirAreaMessage)",
                        "originalId" : "2441a4ab-cb2e-47ba-a14b-8e4a9521c2b2",
                        "bindingField" : "momGoodsAllocation_MomGoodsAllocation_MomReservoirAreaName_MomReservoirAreaName",
                        "bindingPath" : "momGoodsAllocation.momGoodsAllocation_MomReservoirAreaName_MomReservoirAreaName"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "require" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "EnumField"
                        },
                        "name" : "库区类型",
                        "id" : "440cb836-35e5-491d-9be5-2fb68eb2175c",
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
                          } ]
                        },
                        "path" : "MomGoodsAllocation.MomGoodsAllocation_MomReservoirAreaName_MomReservoirAreaType",
                        "label" : "momGoodsAllocation_MomReservoirAreaName_MomReservoirAreaType",
                        "code" : "MomReservoirAreaType(MomReservoirAreaMessage)",
                        "originalId" : "440cb836-35e5-491d-9be5-2fb68eb2175c",
                        "bindingField" : "momGoodsAllocation_MomGoodsAllocation_MomReservoirAreaName_MomReservoirAreaType",
                        "bindingPath" : "momGoodsAllocation.momGoodsAllocation_MomReservoirAreaName_MomReservoirAreaType"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "require" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "name" : "库区编码",
                        "id" : "02fab3d3-065e-413f-912b-14a5b5a13676",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 30,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomGoodsAllocation.MomGoodsAllocation_MomReservoirAreaName_MomReservoirAreaCode",
                        "label" : "momGoodsAllocation_MomReservoirAreaName_MomReservoirAreaCode",
                        "code" : "MomReservoirAreaCode(MomReservoirAreaMessage)",
                        "originalId" : "02fab3d3-065e-413f-912b-14a5b5a13676",
                        "bindingField" : "momGoodsAllocation_MomGoodsAllocation_MomReservoirAreaName_MomReservoirAreaCode",
                        "bindingPath" : "momGoodsAllocation.momGoodsAllocation_MomReservoirAreaName_MomReservoirAreaCode"
                      } ],
                      "entities" : [ ],
                      "primary" : "momGoodsAllocation",
                      "name" : "DGMOMGLLJJCKGLHWXXA56e",
                      "displayName" : "货位信息"
                    },
                    "path" : "MomGoodsAllocation",
                    "label" : "momGoodsAllocation",
                    "code" : "MomGoodsAllocation",
                    "originalId" : "aa004693-bde2-46b1-861b-8bc38f9e3ec2",
                    "bindingField" : "momGoodsAllocation",
                    "bindingPath" : "momGoodsAllocation"
                  }, {
                    "$type" : "ComplexField",
                    "name" : "入库库区",
                    "id" : "2e6faa55-4488-4c37-a6c6-20f86c12448d",
                    "type" : {
                      "$type" : "EntityType",
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "require" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "name" : "入库库区",
                        "id" : "433339e7-a2cc-4755-a22e-4712496a7892",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomReservoirArea.MomReservoirArea",
                        "label" : "momReservoirArea",
                        "code" : "MomReservoirArea",
                        "originalId" : "433339e7-a2cc-4755-a22e-4712496a7892",
                        "bindingField" : "momReservoirArea",
                        "bindingPath" : "momReservoirArea.momReservoirArea"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "require" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "name" : "主键",
                        "id" : "57b381d1-739c-4727-ac9b-163067866ab1",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomReservoirArea.MomReservoirArea_ID",
                        "label" : "momReservoirArea_ID",
                        "code" : "ID",
                        "originalId" : "57b381d1-739c-4727-ac9b-163067866ab1",
                        "bindingField" : "momReservoirArea_MomReservoirArea_ID",
                        "bindingPath" : "momReservoirArea.momReservoirArea_ID"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "require" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "name" : "仓库名称",
                        "id" : "d111ce2f-3f99-476b-be92-131bf310e7e9",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomReservoirArea.MomReservoirArea_MomWarehouseName",
                        "label" : "momReservoirArea_MomWarehouseName",
                        "code" : "MomWarehouseName",
                        "originalId" : "d111ce2f-3f99-476b-be92-131bf310e7e9",
                        "bindingField" : "momReservoirArea_MomReservoirArea_MomWarehouseName",
                        "bindingPath" : "momReservoirArea.momReservoirArea_MomWarehouseName"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "require" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "name" : "库区编码",
                        "id" : "ed7bce61-f295-4cd6-804f-7814fd2394b5",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 30,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomReservoirArea.MomReservoirArea_MomReservoirAreaCode",
                        "label" : "momReservoirArea_MomReservoirAreaCode",
                        "code" : "MomReservoirAreaCode",
                        "originalId" : "ed7bce61-f295-4cd6-804f-7814fd2394b5",
                        "bindingField" : "momReservoirArea_MomReservoirArea_MomReservoirAreaCode",
                        "bindingPath" : "momReservoirArea.momReservoirArea_MomReservoirAreaCode"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "require" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "name" : "库区名称",
                        "id" : "2287302a-b93a-4f99-971b-ad95206fb97b",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 99,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomReservoirArea.MomReservoirArea_MomReservoirAreaName",
                        "label" : "momReservoirArea_MomReservoirAreaName",
                        "code" : "MomReservoirAreaName",
                        "originalId" : "2287302a-b93a-4f99-971b-ad95206fb97b",
                        "bindingField" : "momReservoirArea_MomReservoirArea_MomReservoirAreaName",
                        "bindingPath" : "momReservoirArea.momReservoirArea_MomReservoirAreaName"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "require" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "EnumField"
                        },
                        "name" : "库区类型",
                        "id" : "6c500115-136e-4ced-a960-78283b934be6",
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
                          } ]
                        },
                        "path" : "MomReservoirArea.MomReservoirArea_MomReservoirAreaType",
                        "label" : "momReservoirArea_MomReservoirAreaType",
                        "code" : "MomReservoirAreaType",
                        "originalId" : "6c500115-136e-4ced-a960-78283b934be6",
                        "bindingField" : "momReservoirArea_MomReservoirArea_MomReservoirAreaType",
                        "bindingPath" : "momReservoirArea.momReservoirArea_MomReservoirAreaType"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "require" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "name" : "所属作业组",
                        "id" : "abb54bf4-93d9-42df-b5a8-e6e125beb72c",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomReservoirArea.MomReservoirArea_MomAssignmentGroup",
                        "label" : "momReservoirArea_MomAssignmentGroup",
                        "code" : "MomAssignmentGroup",
                        "originalId" : "abb54bf4-93d9-42df-b5a8-e6e125beb72c",
                        "bindingField" : "momReservoirArea_MomReservoirArea_MomAssignmentGroup",
                        "bindingPath" : "momReservoirArea.momReservoirArea_MomAssignmentGroup"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "require" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "name" : "主键",
                        "id" : "56afb732-9e50-47a4-8c08-5ab26d95c13f",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomReservoirArea.MomReservoirArea_MomWarehouseName_ID",
                        "label" : "momReservoirArea_MomWarehouseName_ID",
                        "code" : "ID(MomWarehouseName)",
                        "originalId" : "56afb732-9e50-47a4-8c08-5ab26d95c13f",
                        "bindingField" : "momReservoirArea_MomReservoirArea_MomWarehouseName_ID",
                        "bindingPath" : "momReservoirArea.momReservoirArea_MomWarehouseName_ID"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "require" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "name" : "仓库名称",
                        "id" : "ae33b55e-62a7-420f-8f8d-006063ecfddd",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 99,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomReservoirArea.MomReservoirArea_MomWarehouseName_MomWarehouseName",
                        "label" : "momReservoirArea_MomWarehouseName_MomWarehouseName",
                        "code" : "MomWarehouseName(MomWarehouseName)",
                        "originalId" : "ae33b55e-62a7-420f-8f8d-006063ecfddd",
                        "bindingField" : "momReservoirArea_MomReservoirArea_MomWarehouseName_MomWarehouseName",
                        "bindingPath" : "momReservoirArea.momReservoirArea_MomWarehouseName_MomWarehouseName"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "require" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "name" : "主键",
                        "id" : "c9d681ff-22e1-4182-8e30-890ea7c038fc",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomReservoirArea.MomReservoirArea_MomAssignmentGroup_ID",
                        "label" : "momReservoirArea_MomAssignmentGroup_ID",
                        "code" : "ID(MomAssignmentGroup)",
                        "originalId" : "c9d681ff-22e1-4182-8e30-890ea7c038fc",
                        "bindingField" : "momReservoirArea_MomReservoirArea_MomAssignmentGroup_ID",
                        "bindingPath" : "momReservoirArea.momReservoirArea_MomAssignmentGroup_ID"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "require" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "name" : "班组名称",
                        "id" : "8ffd7fb9-90a5-441f-b292-046b2355922f",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomReservoirArea.MomReservoirArea_MomAssignmentGroup_MomTeamName",
                        "label" : "momReservoirArea_MomAssignmentGroup_MomTeamName",
                        "code" : "MomTeamName(MomAssignmentGroup)",
                        "originalId" : "8ffd7fb9-90a5-441f-b292-046b2355922f",
                        "bindingField" : "momReservoirArea_MomReservoirArea_MomAssignmentGroup_MomTeamName",
                        "bindingPath" : "momReservoirArea.momReservoirArea_MomAssignmentGroup_MomTeamName"
                      } ],
                      "entities" : [ ],
                      "primary" : "momReservoirArea",
                      "name" : "DGMOMGLLJJCKGLKQXX4333",
                      "displayName" : "库区信息"
                    },
                    "path" : "MomReservoirArea",
                    "label" : "momReservoirArea",
                    "code" : "MomReservoirArea",
                    "originalId" : "2e6faa55-4488-4c37-a6c6-20f86c12448d",
                    "bindingField" : "momReservoirArea",
                    "bindingPath" : "momReservoirArea"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "name" : "入库数量",
                    "id" : "19616e9c-4a44-4811-9b34-666eb2751226",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 18,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 2
                    },
                    "path" : "MomNumber",
                    "label" : "momNumber",
                    "code" : "MomNumber",
                    "originalId" : "19616e9c-4a44-4811-9b34-666eb2751226",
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
                    "id" : "2e46baba-5d23-4221-8d3e-31e7fff2b786",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBoxNo",
                    "label" : "momBoxNo",
                    "code" : "MomBoxNo",
                    "originalId" : "2e46baba-5d23-4221-8d3e-31e7fff2b786",
                    "bindingField" : "momBoxNo",
                    "bindingPath" : "momBoxNo"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "MultiTextBox"
                    },
                    "name" : "备注",
                    "id" : "25fca408-6d7c-4edf-be76-e1923bbaabec",
                    "type" : {
                      "$type" : "TextType",
                      "length" : 0,
                      "name" : "Text",
                      "displayName" : "文本"
                    },
                    "path" : "MomNotes",
                    "label" : "momNotes",
                    "code" : "MomNotes",
                    "originalId" : "25fca408-6d7c-4edf-be76-e1923bbaabec",
                    "bindingField" : "momNotes",
                    "bindingPath" : "momNotes"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "CheckBox"
                    },
                    "name" : "数据状态(0:有效，1:无效)",
                    "id" : "3a2de3b0-3d47-4bdf-affb-ad628f8c25bc",
                    "type" : {
                      "$type" : "BooleanType",
                      "name" : "Boolean",
                      "displayName" : "布尔"
                    },
                    "path" : "MomDataState",
                    "label" : "momDataState",
                    "code" : "MomDataState",
                    "originalId" : "3a2de3b0-3d47-4bdf-affb-ad628f8c25bc",
                    "bindingField" : "momDataState",
                    "bindingPath" : "momDataState"
                  }, {
                    "$type" : "ComplexField",
                    "name" : "新增和更新的人和时间",
                    "id" : "25dff115-0809-489e-93a1-0405168aa198",
                    "type" : {
                      "$type" : "ObjectType",
                      "name" : "AdministrativeInfo25df",
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "require" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "name" : "创建人",
                        "id" : "25dff115-cbd0-415b-b9b5-2dd85c02e3d8",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 256,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomCreateEdit.CreatedBy",
                        "label" : "createdBy",
                        "code" : "CreatedBy",
                        "originalId" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8",
                        "bindingField" : "momCreateEdit_CreatedBy",
                        "bindingPath" : "momCreateEdit.createdBy"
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
                        "name" : "创建时间",
                        "id" : "25dff115-1961-459e-8e08-c613ea144d1c",
                        "type" : {
                          "$type" : "DateTimeType",
                          "name" : "DateTime",
                          "displayName" : "日期时间"
                        },
                        "path" : "MomCreateEdit.CreatedOn",
                        "label" : "createdOn",
                        "code" : "CreatedOn",
                        "originalId" : "c4b07f76-1961-459e-8e08-c613ea144d1c",
                        "bindingField" : "momCreateEdit_CreatedOn",
                        "bindingPath" : "momCreateEdit.createdOn"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "require" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "name" : "最后修改人",
                        "id" : "25dff115-db7d-4441-a911-2d11ca7e8a44",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 256,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomCreateEdit.LastChangedBy",
                        "label" : "lastChangedBy",
                        "code" : "LastChangedBy",
                        "originalId" : "980fa808-db7d-4441-a911-2d11ca7e8a44",
                        "bindingField" : "momCreateEdit_LastChangedBy",
                        "bindingPath" : "momCreateEdit.lastChangedBy"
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
                        "name" : "最后修改时间",
                        "id" : "25dff115-495b-4f29-a8fa-30644dd72fe6",
                        "type" : {
                          "$type" : "DateTimeType",
                          "name" : "DateTime",
                          "displayName" : "日期时间"
                        },
                        "path" : "MomCreateEdit.LastChangedOn",
                        "label" : "lastChangedOn",
                        "code" : "LastChangedOn",
                        "originalId" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6",
                        "bindingField" : "momCreateEdit_LastChangedOn",
                        "bindingPath" : "momCreateEdit.lastChangedOn"
                      } ],
                      "displayName" : "更新信息"
                    },
                    "path" : "MomCreateEdit",
                    "label" : "momCreateEdit",
                    "code" : "MomCreateEdit",
                    "originalId" : "25dff115-0809-489e-93a1-0405168aa198",
                    "bindingField" : "momCreateEdit",
                    "bindingPath" : "momCreateEdit"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "EnumField"
                    },
                    "name" : "是否红冲",
                    "id" : "b1d6ecb6-a566-4641-ab44-5d9a01007283",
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
                        "name" : "已红冲",
                        "value" : "1"
                      } ]
                    },
                    "path" : "MomRedRush",
                    "label" : "momRedRush",
                    "code" : "MomRedRush",
                    "originalId" : "b1d6ecb6-a566-4641-ab44-5d9a01007283",
                    "bindingField" : "momRedRush",
                    "bindingPath" : "momRedRush"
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
                    "name" : "出入库时间",
                    "id" : "728e48d6-c758-4fda-824f-686db74c8c14",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomlnOrOutBoundTime",
                    "label" : "momlnOrOutBoundTime",
                    "code" : "MomlnOrOutBoundTime",
                    "originalId" : "728e48d6-c758-4fda-824f-686db74c8c14",
                    "bindingField" : "momlnOrOutBoundTime",
                    "bindingPath" : "momlnOrOutBoundTime"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "红冲后新数据的id",
                    "id" : "7e43dfc0-1f99-4ad7-a0e1-005391b690ac",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomFlag",
                    "label" : "momFlag",
                    "bindingPath" : "momFlag",
                    "bindingField" : "momFlag",
                    "code" : "MomFlag",
                    "originalId" : "7e43dfc0-1f99-4ad7-a0e1-005391b690ac"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "id" : "3faab3ab-f177-4307-baa6-199354145661",
                    "originalId" : "3faab3ab-f177-4307-baa6-199354145661",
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
                    "id" : "f20b9c1b-c565-4530-8539-0d1fc21b4228",
                    "code" : "ReturnableInventoryQuantity",
                    "originalId" : "f20b9c1b-c565-4530-8539-0d1fc21b4228",
                    "bindingPath" : "returnableInventoryQuantity",
                    "bindingField" : "returnableInventoryQuantity",
                    "name" : "可退库数量"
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
                    "id" : "c06e8348-31c6-4439-92a6-0f15767842aa",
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
                    "originalId" : "c06e8348-31c6-4439-92a6-0f15767842aa",
                    "code" : "MomMaterialCode"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "originalId" : "27ef0df5-2daa-455d-bdcb-0f26e09413c8",
                    "code" : "MomMaterialId",
                    "name" : "物料ID",
                    "id" : "27ef0df5-2daa-455d-bdcb-0f26e09413c8",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 100,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomMaterialId",
                    "label" : "momMaterialId",
                    "bindingPath" : "momMaterialId",
                    "bindingField" : "momMaterialId"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "originalId" : "b05f74c4-9f98-4a32-bae2-751b0bd00a1d",
                    "code" : "MomBJGUID",
                    "name" : "部件guid",
                    "id" : "b05f74c4-9f98-4a32-bae2-751b0bd00a1d",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 100,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBJGUID",
                    "label" : "momBJGUID",
                    "bindingPath" : "momBJGUID",
                    "bindingField" : "momBJGUID"
                  } ],
                  "entities" : [ ],
                  "primary" : "id",
                  "name" : "DGMOMLJCRKMXSYM",
                  "displayName" : "零件出入库明细"
                },
                "label" : "dgmomljcrkmxsyms",
                "code" : "DGMOMLJCRKMXSYM"
              } ],
              "primary" : "id",
              "name" : "DGMOMLJCRKSYM",
              "displayName" : "零件出入库"
            },
            "label" : "dgmomljcrksyms",
            "code" : "DGMOMLJCRKSYM"
          } ],
          "extendProperties" : {
            "enableStdTimeFormat" : true
          },
          "code" : "LJCKWH_frm",
          "variables" : [ ]
        } ],
        "states" : [ ],
        "contents" : [ ],
        "stateMachines" : [ {
          "id" : "LJCKWH_state_machine",
          "name" : "零件出库维护_frm",
          "uri" : "d49923ad-22db-4114-91dc-2b5e6e290604",
          "code" : "LJCKWH_frm",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMLJEJKLJCRK.DGMOMGLFGMLJEJKLJCRK.Front"
        } ],
        "viewmodels" : [ {
          "id" : "root-viewmodel",
          "code" : "root-viewmodel",
          "name" : "零件出入库",
          "fields" : [ {
            "type" : "Form",
            "id" : "336d7b23-d579-4952-812d-bd38a393eda3",
            "fieldName" : "id",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "TextBox",
                "dataSource" : null,
                "valueField" : "",
                "textField" : "",
                "displayType" : "",
                "mapFields" : "",
                "helpId" : ""
              }
            }
          } ],
          "stateMachine" : "LJCKWH_state_machine",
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
            "id" : "6de583ba-ba95-4439-a2b4-5750dd8b8ad0",
            "code" : "toolBarItemClick",
            "name" : "存草稿点击事件",
            "params" : [ ],
            "handlerName" : "toolBarItemClick",
            "cmpId" : "dd3d4873-6ee9-4289-b5a4-98ef79190897",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "417c4249-2ffe-4ab1-89a9-7ebefc11dcf7",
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
            "id" : "a9c28c85-fc90-45ff-8799-533cfdfc679c",
            "code" : "rootviewmodelcopyck1",
            "name" : "新增复制",
            "params" : [ {
              "name" : "action",
              "shownName" : "迁移动作",
              "value" : "Create",
              "defaultValue" : null
            } ],
            "handlerName" : "copyck",
            "cmpId" : "dd3d4873-6ee9-4289-b5a4-98ef79190897",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "8e29afa4-d952-41a1-a3f4-5a19331aa9ce",
            "code" : "rootviewmodelinitadd1",
            "name" : "新增单据类型默认值1",
            "params" : [ {
              "name" : "action",
              "shownName" : "迁移动作",
              "value" : "Create",
              "defaultValue" : null
            } ],
            "handlerName" : "initadd",
            "cmpId" : "dd3d4873-6ee9-4289-b5a4-98ef79190897",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "9a0feb11-ccb9-484b-851a-dd81e61eb64d",
            "code" : "rootviewmodelClose1",
            "name" : "关闭1",
            "params" : [ ],
            "handlerName" : "Close",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "12346e4c-1a97-415a-8fbd-43e65b5854b4",
            "code" : "rootviewmodelmysave1",
            "name" : "自定义保存关闭1",
            "params" : [ {
              "name" : "mainId",
              "shownName" : "mainId",
              "value" : "{DATA~/#{root-component}/id}"
            } ],
            "handlerName" : "mysave",
            "cmpId" : "dd3d4873-6ee9-4289-b5a4-98ef79190897",
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "31d3f762-8f91-4717-8fe5-97da66aec72c",
            "code" : "rootviewmodelmyload11",
            "name" : "初始化默认仓库1",
            "params" : [ ],
            "handlerName" : "myload1",
            "cmpId" : "dd3d4873-6ee9-4289-b5a4-98ef79190897",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "root-component"
          }, {
            "id" : "ab66d13c-788b-4353-a0d4-9a9610eec9f9",
            "code" : "tabToolbarItemClick",
            "name" : "按钮点击事件",
            "params" : [ ],
            "handlerName" : "tabToolbarItemClick",
            "cmpId" : "dd3d4873-6ee9-4289-b5a4-98ef79190897",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          } ],
          "states" : [ {
            "id" : "5dbaca5d-965c-4892-9659-01ec615e19fd",
            "code" : "momjobnumberplanidck",
            "name" : "出库生产计划id",
            "defaultValue" : "",
            "type" : "String",
            "category" : "remote"
          }, {
            "id" : "b006d702-0e76-4c1b-af2f-cac0c5059b03",
            "code" : "momstoreidck",
            "name" : "仓库id",
            "defaultValue" : "",
            "type" : "String",
            "category" : "remote"
          }, {
            "id" : "9607a2c5-c1b1-49d5-aabb-4a244d9ac1c2",
            "code" : "reservoirareaidck",
            "name" : "库区id",
            "defaultValue" : "",
            "type" : "String",
            "category" : "remote"
          } ],
          "bindTo" : "/",
          "enableUnifiedSession" : false,
          "enableValidation" : false
        }, {
          "id" : "basic-form-viewmodel",
          "code" : "basic-form-viewmodel",
          "name" : "零件出入库",
          "fields" : [ {
            "type" : "Form",
            "id" : "db28df15-b5aa-4ab0-872f-24fd64f8ac62",
            "fieldName" : "momDocumentTime",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "require" : true,
              "editor" : {
                "format" : "yyyy-MM-dd"
              }
            }
          }, {
            "type" : "Form",
            "id" : "3e37d7e6-4b8c-4602-a7d0-841ebcc06e93",
            "fieldName" : "momProductionPlan_MomProductionPlan_momPartsDrawingNumber",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "de81687e-7788-4386-97d5-61a1a420b51b",
            "fieldName" : "momProductionPlan_MomProductionPlan_momPartsDrawingName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "f2eb51de-7b1f-4c27-89fe-7fae4bbb588b",
            "fieldName" : "momOutCode",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "TextBox"
              },
              "name" : "单据编号",
              "require" : false,
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "b031b221-0008-4686-8435-9a3dd01d5778",
            "fieldName" : "momWarehouseId_MomWarehouseId_MomWarehouseName",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : null,
            "valueChanged" : "basicformviewmodelmomWarehouseIdMomWarehouseIdMomWarehouseNameClear1",
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "LookupEdit",
                "dataSource" : {
                  "uri" : "DGMOMLJCRKSYM.momWarehouseId_MomWarehouseId_MomWarehouseName",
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
              "name" : "出库仓库",
              "require" : true,
              "readonly" : false
            }
          }, {
            "type" : "Form",
            "id" : "eb102186-97bc-48a2-8c26-56d62dbf9ba0",
            "fieldName" : "momNotes",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "c1219947-cbd5-434e-aea8-8f4ed15ec06f",
            "fieldName" : "momHandledBy_MomHandledBy_Name",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "LookupEdit",
                "dataSource" : {
                  "uri" : "DGMOMLJCRKSYM.momHandledBy_MomHandledBy_Name",
                  "displayName" : "系统用户帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "valueField" : "id",
                "textField" : "name",
                "displayType" : "List",
                "mapFields" : "{'id':'momHandledBy.momHandledBy,momHandledBy.momHandledBy_ID','code':'momHandledBy.momHandledBy_Code','name':'momHandledBy.momHandledBy_Name'}",
                "helpId" : "915a0b20-975a-4df1-8cfd-888c3dda0009"
              },
              "name" : "申请人",
              "require" : true,
              "readonly" : false
            }
          }, {
            "type" : "Form",
            "id" : "42b3c8fb-2472-4926-858b-a6acbe6b83d5",
            "fieldName" : "momDocumentType",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "change",
            "fieldSchema" : {
              "require" : true,
              "type" : {
                "enumValues" : [ {
                  "name" : "正常出库",
                  "value" : "2"
                } ]
              }
            }
          }, {
            "type" : "Variable",
            "id" : "9607a2c5-c1b1-49d5-aabb-4a244d9ac1c2",
            "fieldName" : "reservoirareaidck",
            "groupId" : "",
            "groupName" : ""
          }, {
            "type" : "Form",
            "id" : "1a70566c-8e92-40fb-b703-5020966cdf88",
            "fieldName" : "momProductionPlan_MomProductionPlan_momJobNumber",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : null,
            "valueChanged" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "LookupEdit",
                "dataSource" : {
                  "uri" : "DGMOMLJCRKSYM.momProductionPlan_MomProductionPlan_momJobNumber",
                  "displayName" : "零件报表出库用",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "valueField" : "momProductionPlan.momProductionPlan",
                "textField" : "momProductionPlan.momProductionPlan_momJobNumber",
                "displayType" : "List",
                "mapFields" : "{'momProductionPlan.momProductionPlan':'momProductionPlan.momProductionPlan,momProductionPlan.momProductionPlan_ID','momProductionPlan.momProductionPlan_momJobNumber':'momProductionPlan.momProductionPlan_momJobNumber,momJobNumber','momProductionPlan.momProductionPlan_momPartsDrawingNumber':'momProductionPlan.momProductionPlan_momPartsDrawingNumber','momProductionPlan.momProductionPlan_momPartsDrawingName':'momProductionPlan.momProductionPlan_momPartsDrawingName'}",
                "helpId" : "a002391b-d723-4d90-8ce0-647a33d267cc"
              },
              "name" : "工号",
              "require" : true,
              "readonly" : false
            }
          } ],
          "serviceRefs" : [ ],
          "commands" : [ {
            "id" : "be22d924-cfd7-4625-93c1-6c17885a6fd6",
            "code" : "momWarehouseIdMomWarehouseIdMomWarehouseNameClear",
            "name" : "出库仓库清除事件",
            "params" : [ ],
            "handlerName" : "momWarehouseIdMomWarehouseIdMomWarehouseNameClear",
            "cmpId" : "dd3d4873-6ee9-4289-b5a4-98ef79190897",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "basic-form-component"
          }, {
            "id" : "8ecc7d18-cbce-4b64-82e3-c8a3473cc247",
            "code" : "momProductionPlanMomProductionPlanmomJobNumberBeforeShow",
            "name" : "工号面板显示前事件",
            "params" : [ {
              "name" : "momstoreidck",
              "shownName" : "momstoreidck",
              "value" : "{DATA~/#{basic-form-component}/momWarehouseId/momWarehouseId}"
            } ],
            "handlerName" : "momProductionPlanMomProductionPlanmomJobNumberBeforeShow",
            "cmpId" : "dd3d4873-6ee9-4289-b5a4-98ef79190897",
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "basic-form-component"
          }, {
            "id" : "7ddafcba-275a-4a48-9e33-d0dca3ac3f8a",
            "code" : "basicformviewmodelmomWarehouseIdMomWarehouseIdMomWarehouseNameClear1",
            "name" : "出库仓库清除值变化事件1",
            "params" : [ ],
            "handlerName" : "momWarehouseIdMomWarehouseIdMomWarehouseNameClear",
            "cmpId" : "dd3d4873-6ee9-4289-b5a4-98ef79190897",
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "basic-form-component"
          }, {
            "id" : "b1371dd1-98f8-490a-8f94-8e96ba52e0c9",
            "code" : "basicformviewmodelmomProductionPlanMomProductionPlanmomJobNumberBeforeShow1",
            "name" : "工号面板显示前事件1",
            "params" : [ {
              "name" : "momstoreidck",
              "shownName" : "momstoreidck",
              "value" : "{DATA~/#{basic-form-component}/momWarehouseId/momWarehouseId}"
            } ],
            "handlerName" : "momProductionPlanMomProductionPlanmomJobNumberBeforeShow",
            "cmpId" : "dd3d4873-6ee9-4289-b5a4-98ef79190897",
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "basic-form-component"
          }, {
            "id" : "fe44c797-c71a-4c08-8ae2-d8c296ae177b",
            "code" : "basicformviewmodelmomProductionPlanMomProductionPlanmomJobNumberBeforeShow2",
            "name" : "工号面板显示前事件2",
            "params" : [ {
              "name" : "momstoreidck",
              "shownName" : "momstoreidck",
              "value" : "{DATA~/#{basic-form-component}/momWarehouseId/momWarehouseId}"
            } ],
            "handlerName" : "momProductionPlanMomProductionPlanmomJobNumberBeforeShow",
            "cmpId" : "dd3d4873-6ee9-4289-b5a4-98ef79190897",
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "basic-form-component"
          } ],
          "states" : [ ],
          "bindTo" : "/",
          "parent" : "root-viewmodel",
          "enableValidation" : true
        }, {
          "id" : "dgmomljcrkmxsym-component-viewmodel",
          "code" : "dgmomljcrkmxsym-component-viewmodel",
          "name" : "零件出入库明细",
          "fields" : [ {
            "type" : "Form",
            "id" : "b97882fa-dcc6-4a83-97b2-9505e4999bbe",
            "fieldName" : "momPartList_MomPartList_Drawing",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "零件图号",
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "152aa73b-ed9e-4808-b25c-188ef7a97977",
            "fieldName" : "momPartList_MomPartList_CompCode",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "486c60de-ac21-42ac-8554-365ec545e069",
            "fieldName" : "momPartList_MomPartList_CompName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "LookupEdit",
                "dataSource" : {
                  "uri" : "DGMOMLJCRKMXSYM.momPartList_MomPartList_CompName",
                  "displayName" : "零件报表帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "valueField" : "id",
                "textField" : "momPartList.momPartList_CompName",
                "displayType" : "List",
                "mapFields" : "{'momPartList.momPartList':'momPartList.momPartList','momPartList.momPartList_Drawing':'momPartList.momPartList_Drawing','momPartList.momPartList_CompCode':'momPartList.momPartList_CompCode','momPartList.momPartList_CompName':'momPartList.momPartList_CompName','momPartList.momPartList_Mrl':'momPartList.momPartList_Mrl','momPartList.momPartList_SingleWeight':'momPartList.momPartList_SingleWeight','momPartList.momPartList_PlmGuige':'momPartList.momPartList_PlmGuige','momPartList.momPartList_RouteLine':'momPartList.momPartList_RouteLine','currentInventory':'momCurrentInventory','momReservoirArea.momReservoirArea':'momReservoirArea.momReservoirArea','momReservoirArea.momReservoirArea_MomReservoirAreaName':'momReservoirArea.momReservoirArea_MomReservoirAreaName','momGoodsAllocation.momGoodsAllocation':'momGoodsAllocation.momGoodsAllocation','momGoodsAllocation.momGoodsAllocation_MomGoodsAllocation':'momGoodsAllocation.momGoodsAllocation_MomGoodsAllocation','momBoxNo':'momBoxNo','id':'momCopyId','momPartList.momPartList_Qty':'momNumber'}",
                "helpId" : "25ec1178-75ba-461e-8ea5-33f427e21f49"
              },
              "name" : "零件名称",
              "require" : true,
              "readonly" : false
            },
            "valueChanging" : null,
            "valueChanged" : null
          }, {
            "type" : "Form",
            "id" : "1b1f8f26-42c5-40a6-b1a8-a8e7ff999996",
            "fieldName" : "momPartList_MomPartList_Mrl",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "01aa6e84-80d3-4ad1-97fe-67356f016c6d",
            "fieldName" : "momPartList_MomPartList_SingleWeight",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "重量/kg",
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "13ffe5f4-dad7-4a83-88c3-e16c848d5c0f",
            "fieldName" : "momPartList_MomPartList_PlmGuige",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "1ac5756d-f13b-408c-a98f-a3479a4942d4",
            "fieldName" : "momPartList_MomPartList_RouteLine",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "19616e9c-4a44-4811-9b34-666eb2751226",
            "fieldName" : "momNumber",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "出库数量",
              "editor" : {
                "minValue" : 0
              }
            }
          }, {
            "type" : "Form",
            "id" : "d3af67af-412c-4869-93f2-19a2ad7e9c66",
            "fieldName" : "momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : null,
            "valueChanged" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "LookupEdit",
                "dataSource" : {
                  "uri" : "DGMOMLJCRKMXSYM.momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation",
                  "displayName" : "货位帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "valueField" : "id",
                "textField" : "momGoodsAllocation",
                "displayType" : "List",
                "mapFields" : "{'id':'momGoodsAllocation.momGoodsAllocation','momGoodsAllocation':'momGoodsAllocation.momGoodsAllocation_MomGoodsAllocation','momReservoirAreaMessage.momReservoirAreaMessage':'momReservoirArea.momReservoirArea','momReservoirAreaMessage.momReservoirAreaName_MomReservoirAreaName':'momReservoirArea.momReservoirArea_MomReservoirAreaName'}",
                "helpId" : "1c19c50b-0560-4fd1-939b-3ed3025cf424"
              },
              "name" : "出库货位",
              "require" : true,
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "2287302a-b93a-4f99-971b-ad95206fb97b",
            "fieldName" : "momReservoirArea_MomReservoirArea_MomReservoirAreaName",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : null,
            "valueChanged" : "momReservoirAreaMomReservoirAreaMomReservoirAreaNameFieldValueChanged",
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "LookupEdit",
                "dataSource" : {
                  "uri" : "DGMOMLJCRKMXSYM.momReservoirArea_MomReservoirArea_MomReservoirAreaName",
                  "displayName" : "库区帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "valueField" : "id",
                "textField" : "momReservoirAreaName",
                "displayType" : "List",
                "mapFields" : "{'id':'momReservoirArea.momReservoirArea','momReservoirAreaName':'momReservoirArea.momReservoirArea_MomReservoirAreaName'}",
                "helpId" : "ab6ed14a-6b49-4621-97d1-a13cffe24132"
              },
              "name" : "出库库区",
              "require" : true,
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "2e46baba-5d23-4221-8d3e-31e7fff2b786",
            "fieldName" : "momBoxNo",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "require" : false,
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "25fca408-6d7c-4edf-be76-e1923bbaabec",
            "fieldName" : "momNotes",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "88224c75-1aa4-4b15-b2ec-c61cdd2974e9",
            "fieldName" : "momCurrentInventory",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "可用库存",
              "readonly" : true
            }
          } ],
          "states" : [ ],
          "bindTo" : "/dgmomljcrkmxsyms",
          "parent" : "root-viewmodel",
          "commands" : [ {
            "id" : "091f38cf-d0fa-4943-abb3-5e817bd8bce0",
            "code" : "dgmomljcrkmxsymAddItem1",
            "name" : "增加一条子表数据",
            "params" : [ ],
            "handlerName" : "AddItem",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "168a9545-c3a3-41fe-951f-03b74087a590",
            "code" : "dgmomljcrkmxsymRemoveItem1",
            "name" : "删除一条子表数据",
            "params" : [ {
              "name" : "id",
              "shownName" : "待删除子表数据的标识",
              "value" : "{DATA~/#{dgmomljcrkmxsym-component}/dgmomljcrkmxsyms/id}",
              "defaultValue" : null
            }, {
              "name" : "successMsg",
              "shownName" : "删除成功提示信息",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "RemoveItem",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "f6b0a9dd-a28b-4db9-9caf-39e4ae6038c8",
            "code" : "dgmomljcrkmxsymcomponentviewmodelbatchDelete1",
            "name" : "批量删除子表数据1",
            "params" : [ {
              "name" : "ids",
              "shownName" : "待删除子表数据的标识集合",
              "value" : "{UISTATE~/#{dgmomljcrkmxsym-component}/ids}",
              "defaultValue" : null
            }, {
              "name" : "successMsg",
              "shownName" : "删除成功提示信息",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "batchDelete",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "dgmomljcrkmxsym-component"
          }, {
            "id" : "a9cf40d7-74fd-479a-8145-9aa971747898",
            "code" : "momPartListMomPartListCompNameBeforeShow",
            "name" : "零件名称面板显示前事件",
            "params" : [ {
              "name" : "val",
              "shownName" : "val",
              "value" : "{DATA~/#{basic-form-component}/momProductionPlan/momProductionPlan}"
            }, {
              "name" : "momstoreidck",
              "shownName" : "momstoreidck",
              "value" : "{DATA~/#{basic-form-component}/momWarehouseId/momWarehouseId}"
            } ],
            "handlerName" : "momPartListMomPartListCompNameBeforeShow",
            "cmpId" : "dd3d4873-6ee9-4289-b5a4-98ef79190897",
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "dgmomljcrkmxsym-component"
          }, {
            "id" : "c7922655-3213-42c5-93b7-b53e2f2a8d09",
            "code" : "momGoodsAllocationMomGoodsAllocationMomGoodsAllocationBeforeShow",
            "name" : "出库货位面板显示前事件",
            "params" : [ {
              "name" : "val",
              "shownName" : "val",
              "value" : "{DATA~/#{basic-form-component}/momWarehouseId/momWarehouseId}",
              "defaultValue" : null
            }, {
              "name" : "reservoirareaidck",
              "shownName" : "reservoirareaidck",
              "value" : "{DATA~/#{dgmomljcrkmxsym-component}/dgmomljcrkmxsyms/momReservoirArea/momReservoirArea}",
              "defaultValue" : null
            } ],
            "handlerName" : "momGoodsAllocationMomGoodsAllocationMomGoodsAllocationBeforeShow",
            "cmpId" : "dd3d4873-6ee9-4289-b5a4-98ef79190897",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "dgmomljcrkmxsym-component"
          }, {
            "id" : "5d8e8282-f42b-46e1-b4ba-4e5d9c3e780c",
            "code" : "momReservoirAreaMomReservoirAreaMomReservoirAreaNameBeforeShow",
            "name" : "出库库区面板显示前事件",
            "params" : [ {
              "name" : "val",
              "shownName" : "val",
              "value" : "{DATA~/#{basic-form-component}/momWarehouseId/momWarehouseId}",
              "defaultValue" : null
            } ],
            "handlerName" : "momReservoirAreaMomReservoirAreaMomReservoirAreaNameBeforeShow",
            "cmpId" : "dd3d4873-6ee9-4289-b5a4-98ef79190897",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "dgmomljcrkmxsym-component"
          }, {
            "id" : "97f434cc-ad53-4548-8249-448b95d4428b",
            "code" : "dgmomljcrkmxsymcomponentviewmodelopenBatchEditDialog1",
            "name" : "批量编辑列表数据1",
            "params" : [ {
              "name" : "frameId",
              "shownName" : "目标组件",
              "value" : "#{dgmomljcrkmxsym-component}",
              "defaultValue" : null
            }, {
              "name" : "transitionAction",
              "shownName" : "状态机动作",
              "value" : "Edit",
              "defaultValue" : null
            } ],
            "handlerName" : "openBatchEditDialog",
            "cmpId" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "dgmomljcrkmxsym-component"
          }, {
            "id" : "7ea864e7-ccc2-4532-9ac0-e3caede2b1df",
            "code" : "dgmomljcrkmxsymcomponentviewmodelOpenHiddenHelp1",
            "name" : "参照帮助批量新增数据1",
            "params" : [ {
              "name" : "helpId",
              "shownName" : "帮助元数据标识",
              "value" : "helpId",
              "defaultValue" : null
            } ],
            "handlerName" : "OpenHiddenHelp",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "dgmomljcrkmxsym-component"
          }, {
            "id" : "b38ad887-6e8f-4a0e-8a16-0c82c900e3e9",
            "code" : "dgmomljcrkmxsymcomponentviewmodelbatchAppendByPathBasedOnHelpSelections1",
            "name" : "批量新增从表/从从表1",
            "params" : [ {
              "name" : "frameId",
              "shownName" : "目标组件",
              "value" : "#{dgmomljcrkmxsym-component}"
            }, {
              "name" : "mapFields",
              "shownName" : "字段映射",
              "value" : "{\"id\":\"momCopyId\",\"momBoxNo\":\"momBoxNo\",\"currentInventory\":\"momCurrentInventory,momNumber\",\"momGoodsAllocation.momGoodsAllocation\":\"momGoodsAllocation.momGoodsAllocation\",\"momGoodsAllocation.momGoodsAllocation_MomGoodsAllocation\":\"momGoodsAllocation.momGoodsAllocation_MomGoodsAllocation\",\"momReservoirArea.momReservoirArea\":\"momReservoirArea.momReservoirArea\",\"momReservoirArea.momReservoirArea_MomReservoirAreaName\":\"momReservoirArea.momReservoirArea_MomReservoirAreaName\",\"momPartList.momPartList\":\"momPartList.momPartList\",\"momPartList.momPartList_Drawing\":\"momPartList.momPartList_Drawing\",\"momPartList.momPartList_CompName\":\"momPartList.momPartList_CompName\",\"momPartList.momPartList_CompCode\":\"momPartList.momPartList_CompCode,momMaterialCode\",\"momPartList.momPartList_Mrl\":\"momPartList.momPartList_Mrl\",\"momPartList.momPartList_SingleWeight\":\"momPartList.momPartList_SingleWeight\",\"momPartList.momPartList_PlmGuige\":\"momPartList.momPartList_PlmGuige\",\"momPartList.momPartList_RouteLine\":\"momPartList.momPartList_RouteLine\",\"momPartList.momPartList_SsbjGuid\":\"momBJGUID\"}"
            } ],
            "handlerName" : "batchAppendByPathBasedOnHelpSelections",
            "cmpId" : "43f68561-eae4-4495-b318-d629615523f8",
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "dgmomljcrkmxsym-component"
          }, {
            "id" : "023aaa5a-ac56-4584-afdf-0c6bdcf6d948",
            "code" : "dgmomljcrkmxsymcomponentviewmodelSave1",
            "name" : "保存变更1",
            "params" : [ {
              "name" : "transitionAction",
              "shownName" : "状态机动作",
              "value" : "",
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
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "dgmomljcrkmxsym-component"
          }, {
            "id" : "82792021-119a-4c10-993e-0f88f3d3adca",
            "code" : "momReservoirAreaMomReservoirAreaMomReservoirAreaNameFieldValueChanged",
            "name" : "出库库区绑定字段值变化后事件",
            "params" : [ ],
            "handlerName" : "momReservoirAreaMomReservoirAreaMomReservoirAreaNameFieldValueChanged",
            "cmpId" : "dd3d4873-6ee9-4289-b5a4-98ef79190897",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "db375fa8-c57e-4238-8fbe-bbbd87974378",
            "code" : "momPartListMomPartListCompNameFieldValueChanged",
            "name" : "零件名称绑定字段值变化后事件",
            "params" : [ ],
            "handlerName" : "momPartListMomPartListCompNameFieldValueChanged",
            "cmpId" : "dd3d4873-6ee9-4289-b5a4-98ef79190897",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          } ],
          "serviceRefs" : [ ],
          "enableValidation" : true,
          "allowEmpty" : true,
          "pagination" : {
            "enable" : false
          }
        } ],
        "components" : [ {
          "id" : "root-component",
          "type" : "Component",
          "viewModel" : "root-viewmodel",
          "componentType" : "Frame",
          "onInit" : "rootviewmodelmyload11",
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
                    "html" : "<span class=\"f-title-icon f-text-orna-bill\"><i class=\"f-icon f-icon-page-title-record\"></i></span><h4 class=\"f-title-text\">{{'title'|lang:lang:'零件出库维护'}}</h4>"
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
                    "id" : "button-save",
                    "type" : "ToolBarItem",
                    "text" : "保存",
                    "appearance" : null,
                    "disable" : "!viewModel.stateMachine['canSave']",
                    "visible" : true,
                    "click" : "rootviewmodelmysave1",
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null,
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true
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
                    "modalConfig" : null,
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true
                  }, {
                    "id" : "toolBarItem-n8ru",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : false,
                    "text" : "存草稿",
                    "items" : [ ],
                    "visible" : true,
                    "click" : "toolBarItemClick",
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
                }, {
                  "id" : "detail-container",
                  "type" : "ContentContainer",
                  "appearance" : {
                    "class" : "f-struct-wrapper"
                  },
                  "size" : null,
                  "contents" : [ {
                    "id" : "detail-section",
                    "type" : "Section",
                    "appearance" : {
                      "class" : "f-section-tabs f-section-in-mainsubcard"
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
                    "enableAccordion" : true,
                    "accordionMode" : "default",
                    "showHeader" : false,
                    "headerTemplate" : "",
                    "titleTemplate" : "",
                    "extendedHeaderAreaTemplate" : "",
                    "toolbarTemplate" : "",
                    "extendedAreaTemplate" : "",
                    "contents" : [ {
                      "id" : "detail-tab",
                      "type" : "Tab",
                      "controlSource" : "Farris",
                      "appearance" : {
                        "class" : "f-component-tabs f-tabs-has-grid"
                      },
                      "selected" : "dgmomljcrkmxsym-tab-page",
                      "size" : null,
                      "position" : "top",
                      "contents" : [ {
                        "id" : "dgmomljcrkmxsym-tab-page",
                        "type" : "TabPage",
                        "controlSource" : "Farris",
                        "title" : "零件出库明细",
                        "appearance" : null,
                        "size" : null,
                        "removeable" : false,
                        "headerTemplate" : null,
                        "contents" : [ {
                          "id" : "dgmomljcrkmxsym-component-ref",
                          "type" : "ComponentRef",
                          "component" : "dgmomljcrkmxsym-component",
                          "visible" : true
                        } ],
                        "toolbar" : {
                          "id" : "dgmomljcrkmxsym-tab-toolbar",
                          "type" : "TabToolbar",
                          "position" : "inHead",
                          "contents" : [ {
                            "id" : "tabToolbarItem-tnm4",
                            "type" : "TabToolbarItem",
                            "title" : "新增",
                            "disable" : false,
                            "appearance" : {
                              "class" : "btn btn-secondary f-btn-ml"
                            },
                            "visible" : true,
                            "click" : "root-viewmodel.dgmomljcrkmxsym-component-viewmodel.dgmomljcrkmxsymcomponentviewmodelOpenHiddenHelp1",
                            "visibleControlledByRules" : true,
                            "disableControlledByRules" : true,
                            "items" : [ ],
                            "split" : false
                          }, {
                            "id" : "tabToolbarItem-e7fy",
                            "type" : "TabToolbarItem",
                            "title" : "删除",
                            "disable" : false,
                            "appearance" : {
                              "class" : "btn btn-secondary f-btn-ml"
                            },
                            "visible" : true,
                            "click" : "root-viewmodel.dgmomljcrkmxsym-component-viewmodel.dgmomljcrkmxsymcomponentviewmodelbatchDelete1",
                            "visibleControlledByRules" : true,
                            "disableControlledByRules" : true,
                            "items" : [ ],
                            "split" : false
                          }, {
                            "id" : "tabToolbarItem-75js",
                            "type" : "TabToolbarItem",
                            "title" : "批量编辑",
                            "disable" : false,
                            "appearance" : {
                              "class" : "btn btn-secondary f-btn-ml"
                            },
                            "visible" : false,
                            "click" : "root-viewmodel.dgmomljcrkmxsym-component-viewmodel.dgmomljcrkmxsymcomponentviewmodelopenBatchEditDialog1",
                            "visibleControlledByRules" : true,
                            "disableControlledByRules" : true,
                            "items" : [ ],
                            "split" : false
                          }, {
                            "id" : "dgmomljcrkmxsymAddButton",
                            "type" : "TabToolbarItem",
                            "title" : "新增",
                            "disable" : "!viewModel.stateMachine['canAddDetail']",
                            "appearance" : {
                              "class" : "btn btn-secondary f-btn-ml"
                            },
                            "visible" : false,
                            "click" : "root-viewmodel.dgmomljcrkmxsym-component-viewmodel.dgmomljcrkmxsymAddItem1",
                            "visibleControlledByRules" : true,
                            "disableControlledByRules" : true,
                            "items" : [ ],
                            "split" : false
                          }, {
                            "id" : "tabToolbarItem-subs",
                            "type" : "TabToolbarItem",
                            "title" : "按钮",
                            "disable" : false,
                            "appearance" : {
                              "class" : "btn btn-secondary f-btn-ml"
                            },
                            "visible" : false,
                            "click" : "tabToolbarItemClick",
                            "visibleControlledByRules" : true,
                            "disableControlledByRules" : true,
                            "items" : [ ],
                            "split" : false
                          } ]
                        },
                        "visible" : true
                      } ],
                      "tabChange" : null,
                      "tabRemove" : null,
                      "contentFill" : false,
                      "autoTitleWidth" : false,
                      "titleWidth" : 0,
                      "titleLength" : 7,
                      "visible" : true,
                      "beforeSelect" : null,
                      "currentTabPageInDesignerView" : "dgmomljcrkmxsym-tab-page"
                    } ],
                    "isScrollSpyItem" : false,
                    "toolbar" : {
                      "id" : "detail-section-toolbar",
                      "type" : "SectionToolbar",
                      "position" : "inHead",
                      "contents" : [ ]
                    }
                  } ],
                  "visible" : true,
                  "isScrollspyContainer" : false,
                  "isLikeCardContainer" : false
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
            "enableAccordion" : true,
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
                "id" : "momOutCode_f2eb51de_fiyp",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "单据编号",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momOutCode",
                  "field" : "f2eb51de-7b1f-4c27-89fe-7fae4bbb588b",
                  "fullPath" : "MomOutCode"
                },
                "readonly" : true,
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
                "path" : "momOutCode",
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
                "isRTControl" : false,
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true,
                "requireControlledByRules" : true
              }, {
                "id" : "momWarehouseId_MomWarehouseId_MomWarehouseName_b031b221_8nqu",
                "type" : "LookupEdit",
                "titleSourceType" : "static",
                "title" : "出库仓库",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momWarehouseId_MomWarehouseId_MomWarehouseName",
                  "field" : "b031b221-0008-4686-8435-9a3dd01d5778",
                  "fullPath" : "MomWarehouseId.MomWarehouseId_MomWarehouseName"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : true,
                "disable" : false,
                "placeHolder" : "",
                "dataSource" : {
                  "uri" : "DGMOMLJCRKSYM.momWarehouseId_MomWarehouseId_MomWarehouseName",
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
                "fieldValueChanging" : null,
                "fieldValueChanged" : "basicformviewmodelmomWarehouseIdMomWarehouseIdMomWarehouseNameClear1",
                "helpId" : "4a786305-4f06-4aa5-a02a-ec5306445d33",
                "showSelected" : false,
                "useNewLayout" : false,
                "enableMultiFieldSearch" : false,
                "separator" : ",",
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true,
                "requireControlledByRules" : true
              }, {
                "id" : "momDocumentType_42b3c8fb_0kk1",
                "type" : "EnumField",
                "titleSourceType" : "static",
                "title" : "单据类型",
                "controlSource" : "Farris",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momDocumentType",
                  "field" : "42b3c8fb-2472-4926-858b-a6acbe6b83d5",
                  "fullPath" : "MomDocumentType"
                },
                "placeHolder" : "",
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : true,
                "disable" : false,
                "enumData" : [ {
                  "name" : "正常出库",
                  "value" : "2"
                } ],
                "idField" : "value",
                "textField" : "name",
                "holdPlace" : false,
                "isTextArea" : true,
                "linkedLabelEnabled" : false,
                "linkedLabelClick" : null,
                "visible" : true,
                "tabindex" : -1,
                "hasDefaultFocus" : false,
                "focusState" : null,
                "titleWidth" : null,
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
                "viewType" : "text",
                "noSearch" : false,
                "maxSearchLength" : null,
                "enableAppend" : false,
                "inputAppendType" : "button",
                "inputAppendDisabled" : false,
                "autoHeight" : false,
                "maxHeight" : 500,
                "path" : "momDocumentType",
                "labelAutoOverflow" : false,
                "updateOn" : "change",
                "fieldValueChanging" : "",
                "fieldValueChanged" : "",
                "showDisabledItem" : true,
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true,
                "requireControlledByRules" : true
              }, {
                "id" : "momHandledBy_MomHandledBy_Name_c1219947_5ohh",
                "type" : "LookupEdit",
                "titleSourceType" : "static",
                "title" : "申请人",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momHandledBy_MomHandledBy_Name",
                  "field" : "c1219947-cbd5-434e-aea8-8f4ed15ec06f",
                  "fullPath" : "MomHandledBy.MomHandledBy_Name"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : true,
                "disable" : false,
                "placeHolder" : "",
                "dataSource" : {
                  "uri" : "DGMOMLJCRKSYM.momHandledBy_MomHandledBy_Name",
                  "displayName" : "系统用户帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "textField" : "name",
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
                "mapFields" : "{'id':'momHandledBy.momHandledBy,momHandledBy.momHandledBy_ID','code':'momHandledBy.momHandledBy_Code','name':'momHandledBy.momHandledBy_Name'}",
                "lookupStyle" : "combolist",
                "holdPlace" : false,
                "isTextArea" : true,
                "useTip" : false,
                "useFavorite" : true,
                "noSearch" : false,
                "maxSearchLength" : 36,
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
                "path" : "momHandledBy.momHandledBy_Name",
                "isRTControl" : false,
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "fieldValueChanging" : "",
                "fieldValueChanged" : "",
                "helpId" : "915a0b20-975a-4df1-8cfd-888c3dda0009",
                "showSelected" : false,
                "useNewLayout" : false,
                "enableMultiFieldSearch" : false,
                "separator" : ",",
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true,
                "requireControlledByRules" : true
              }, {
                "id" : "momProductionPlan_MomProductionPlan_momJobNumber_1a70566c_4udm",
                "type" : "LookupEdit",
                "titleSourceType" : "static",
                "title" : "工号",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momProductionPlan_MomProductionPlan_momJobNumber",
                  "field" : "1a70566c-8e92-40fb-b703-5020966cdf88",
                  "fullPath" : "MomProductionPlan.MomProductionPlan_momJobNumber"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : true,
                "disable" : false,
                "placeHolder" : "",
                "dataSource" : {
                  "uri" : "DGMOMLJCRKSYM.momProductionPlan_MomProductionPlan_momJobNumber",
                  "displayName" : "零件报表出库用",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "textField" : "momProductionPlan.momProductionPlan_momJobNumber",
                "valueField" : "momProductionPlan.momProductionPlan",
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
                "mapFields" : "{'momProductionPlan.momProductionPlan':'momProductionPlan.momProductionPlan,momProductionPlan.momProductionPlan_ID','momProductionPlan.momProductionPlan_momJobNumber':'momProductionPlan.momProductionPlan_momJobNumber,momJobNumber','momProductionPlan.momProductionPlan_momPartsDrawingNumber':'momProductionPlan.momProductionPlan_momPartsDrawingNumber','momProductionPlan.momProductionPlan_momPartsDrawingName':'momProductionPlan.momProductionPlan_momPartsDrawingName'}",
                "lookupStyle" : "popup",
                "holdPlace" : false,
                "isTextArea" : true,
                "useTip" : false,
                "useFavorite" : true,
                "noSearch" : false,
                "maxSearchLength" : 255,
                "enableToSelect" : true,
                "isRecordSize" : false,
                "lookupPicking" : "basicformviewmodelmomProductionPlanMomProductionPlanmomJobNumberBeforeShow2",
                "lookupPicked" : null,
                "linkedLabelEnabled" : false,
                "linkedLabelClick" : null,
                "visible" : true,
                "enableExtendLoadMethod" : true,
                "editable" : false,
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
                "path" : "momProductionPlan.momProductionPlan_momJobNumber",
                "isRTControl" : false,
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "fieldValueChanging" : null,
                "fieldValueChanged" : null,
                "helpId" : "a002391b-d723-4d90-8ce0-647a33d267cc",
                "showSelected" : false,
                "useNewLayout" : false,
                "enableMultiFieldSearch" : false,
                "separator" : ",",
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true,
                "requireControlledByRules" : true
              }, {
                "id" : "momProductionPlan_MomProductionPlan_momPartsDrawingNumber_3e37d7e6_cc09",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "部件图号",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momProductionPlan_MomProductionPlan_momPartsDrawingNumber",
                  "field" : "3e37d7e6-4b8c-4602-a7d0-841ebcc06e93",
                  "fullPath" : "MomProductionPlan.MomProductionPlan_momPartsDrawingNumber"
                },
                "readonly" : true,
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
                "path" : "momProductionPlan.momProductionPlan_momPartsDrawingNumber",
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
                "updateOn" : "blur",
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true,
                "requireControlledByRules" : true
              }, {
                "id" : "momProductionPlan_MomProductionPlan_momPartsDrawingName_de81687e_wero",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "部件名称",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momProductionPlan_MomProductionPlan_momPartsDrawingName",
                  "field" : "de81687e-7788-4386-97d5-61a1a420b51b",
                  "fullPath" : "MomProductionPlan.MomProductionPlan_momPartsDrawingName"
                },
                "readonly" : true,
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
                "path" : "momProductionPlan.momProductionPlan_momPartsDrawingName",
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
                "updateOn" : "blur",
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true,
                "requireControlledByRules" : true
              }, {
                "id" : "momDocumentTime_db28df15_fguk",
                "type" : "DateBox",
                "titleSourceType" : "static",
                "title" : "单据时间",
                "controlSource" : "Farris",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momDocumentTime",
                  "field" : "db28df15-b5aa-4ab0-872f-24fd64f8ac62",
                  "fullPath" : "MomDocumentTime"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : true,
                "disable" : false,
                "placeHolder" : "",
                "validation" : null,
                "value" : null,
                "editable" : true,
                "dateRange" : false,
                "showTime" : true,
                "showType" : 1,
                "dateFormat" : "yyyy-MM-dd",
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
                "path" : "momDocumentTime",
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
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true,
                "requireControlledByRules" : true
              }, {
                "id" : "momNotes_eb102186_axar",
                "type" : "MultiTextBox",
                "titleSourceType" : "static",
                "title" : "备注",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momNotes",
                  "field" : "eb102186-97bc-48a2-8c26-56d62dbf9ba0",
                  "fullPath" : "MomNotes"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : false,
                "disable" : false,
                "placeHolder" : "",
                "maxLength" : 0,
                "holdPlace" : false,
                "linkedLabelEnabled" : false,
                "linkedLabelClick" : null,
                "visible" : true,
                "isTextArea" : true,
                "tabindex" : -1,
                "hasDefaultFocus" : false,
                "focusState" : null,
                "titleWidth" : null,
                "editType" : "default",
                "dialogWidth" : 500,
                "dialogHeight" : 400,
                "autoHeight" : false,
                "maxHeight" : 500,
                "enableWordCount" : false,
                "countType" : "surplus",
                "onlyShowInDialog" : false,
                "enableAppend" : false,
                "inputAppendType" : "button",
                "inputAppendDisabled" : false,
                "useComments" : false,
                "path" : "momNotes",
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "fieldValueChanging" : "",
                "fieldValueChanged" : "",
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true,
                "requireControlledByRules" : true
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
        }, {
          "id" : "dgmomljcrkmxsym-component",
          "type" : "Component",
          "viewModel" : "dgmomljcrkmxsym-component-viewmodel",
          "appearance" : {
            "class" : "f-struct-is-subgrid"
          },
          "contents" : [ {
            "id" : "dgmomljcrkmxsym-component-layout",
            "type" : "ContentContainer",
            "appearance" : {
              "class" : "f-grid-is-sub f-utils-flex-column"
            },
            "size" : null,
            "contents" : [ {
              "id" : "dataGrid_dgmomljcrkmxsym",
              "type" : "DataGrid",
              "controlSource" : "Farris",
              "dataSource" : "dgmomljcrkmxsyms",
              "fields" : [ {
                "id" : "momPartList_MomPartList_CompName_486c60de_u102",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "零件名称",
                "captionTemplate" : null,
                "dataField" : "momPartList.momPartList_CompName",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momPartList_MomPartList_CompName",
                  "field" : "486c60de-ac21-42ac-8554-365ec545e069",
                  "fullPath" : "MomPartList.MomPartList_CompName"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 200
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momPartList_MomPartList_CompName_486c60de_66m8",
                  "type" : "LookupEdit",
                  "titleSourceType" : "static",
                  "title" : "零件名称",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momPartList_MomPartList_CompName",
                    "field" : "486c60de-ac21-42ac-8554-365ec545e069",
                    "fullPath" : "MomPartList.MomPartList_CompName"
                  },
                  "require" : true,
                  "disable" : false,
                  "placeHolder" : "",
                  "dataSource" : {
                    "uri" : "DGMOMLJCRKMXSYM.momPartList_MomPartList_CompName",
                    "displayName" : "零件报表帮助",
                    "idField" : "id",
                    "type" : "ViewObject"
                  },
                  "textField" : "momPartList.momPartList_CompName",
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
                  "mapFields" : "{'momPartList.momPartList':'momPartList.momPartList','momPartList.momPartList_Drawing':'momPartList.momPartList_Drawing','momPartList.momPartList_CompCode':'momPartList.momPartList_CompCode','momPartList.momPartList_CompName':'momPartList.momPartList_CompName','momPartList.momPartList_Mrl':'momPartList.momPartList_Mrl','momPartList.momPartList_SingleWeight':'momPartList.momPartList_SingleWeight','momPartList.momPartList_PlmGuige':'momPartList.momPartList_PlmGuige','momPartList.momPartList_RouteLine':'momPartList.momPartList_RouteLine','currentInventory':'momCurrentInventory','momReservoirArea.momReservoirArea':'momReservoirArea.momReservoirArea','momReservoirArea.momReservoirArea_MomReservoirAreaName':'momReservoirArea.momReservoirArea_MomReservoirAreaName','momGoodsAllocation.momGoodsAllocation':'momGoodsAllocation.momGoodsAllocation','momGoodsAllocation.momGoodsAllocation_MomGoodsAllocation':'momGoodsAllocation.momGoodsAllocation_MomGoodsAllocation','momBoxNo':'momBoxNo','id':'momCopyId','momPartList.momPartList_Qty':'momNumber'}",
                  "lookupStyle" : "combolist",
                  "holdPlace" : false,
                  "isTextArea" : true,
                  "useTip" : false,
                  "useFavorite" : true,
                  "noSearch" : false,
                  "maxSearchLength" : 255,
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
                  "beforeShow" : "momPartListMomPartListCompNameBeforeShow",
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
                  "path" : "momPartList.momPartList_CompName",
                  "isRTControl" : false,
                  "updateOn" : "blur",
                  "helpId" : "25ec1178-75ba-461e-8ea5-33f427e21f49",
                  "fieldValueChanging" : null,
                  "fieldValueChanged" : null,
                  "showSelected" : false,
                  "useNewLayout" : false,
                  "enableMultiFieldSearch" : false,
                  "separator" : ",",
                  "requireControlledByRules" : true
                },
                "draggable" : false,
                "frozen" : "left",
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
                "enableBatchEdit" : true,
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true
              }, {
                "id" : "momPartList_MomPartList_Drawing_b97882fa_id9z",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "零件图号",
                "captionTemplate" : null,
                "dataField" : "momPartList.momPartList_Drawing",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momPartList_MomPartList_Drawing",
                  "field" : "b97882fa-dcc6-4a83-97b2-9505e4999bbe",
                  "fullPath" : "MomPartList.MomPartList_Drawing"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momPartList_MomPartList_Drawing_b97882fa_6xou",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "零件图号",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momPartList_MomPartList_Drawing",
                    "field" : "b97882fa-dcc6-4a83-97b2-9505e4999bbe"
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
                  "path" : "momPartList.momPartList_Drawing",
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
                  "updateOn" : "blur",
                  "requireControlledByRules" : true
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
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true
              }, {
                "id" : "momPartList_MomPartList_CompCode_152aa73b_p4vq",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "零件编码",
                "captionTemplate" : null,
                "dataField" : "momPartList.momPartList_CompCode",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momPartList_MomPartList_CompCode",
                  "field" : "152aa73b-ed9e-4808-b25c-188ef7a97977",
                  "fullPath" : "MomPartList.MomPartList_CompCode"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momPartList_MomPartList_CompCode_152aa73b_mmlv",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "零件编码",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momPartList_MomPartList_CompCode",
                    "field" : "152aa73b-ed9e-4808-b25c-188ef7a97977"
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
                  "path" : "momPartList.momPartList_CompCode",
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
                  "updateOn" : "blur",
                  "requireControlledByRules" : true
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
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true
              }, {
                "id" : "momPartList_MomPartList_Mrl_1b1f8f26_pc29",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "材料",
                "captionTemplate" : null,
                "dataField" : "momPartList.momPartList_Mrl",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momPartList_MomPartList_Mrl",
                  "field" : "1b1f8f26-42c5-40a6-b1a8-a8e7ff999996",
                  "fullPath" : "MomPartList.MomPartList_Mrl"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momPartList_MomPartList_Mrl_1b1f8f26_mw5a",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "材料",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momPartList_MomPartList_Mrl",
                    "field" : "1b1f8f26-42c5-40a6-b1a8-a8e7ff999996"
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
                  "path" : "momPartList.momPartList_Mrl",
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
                  "updateOn" : "blur",
                  "requireControlledByRules" : true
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
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true
              }, {
                "id" : "momPartList_MomPartList_PlmGuige_13ffe5f4_tpbu",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "PLM零件规格",
                "captionTemplate" : null,
                "dataField" : "momPartList.momPartList_PlmGuige",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momPartList_MomPartList_PlmGuige",
                  "field" : "13ffe5f4-dad7-4a83-88c3-e16c848d5c0f",
                  "fullPath" : "MomPartList.MomPartList_PlmGuige"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momPartList_MomPartList_PlmGuige_13ffe5f4_5juk",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "PLM零件规格",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momPartList_MomPartList_PlmGuige",
                    "field" : "13ffe5f4-dad7-4a83-88c3-e16c848d5c0f"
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
                  "path" : "momPartList.momPartList_PlmGuige",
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
                  "updateOn" : "blur",
                  "requireControlledByRules" : true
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
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true
              }, {
                "id" : "momPartList_MomPartList_SingleWeight_01aa6e84_jg09",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "重量/kg",
                "captionTemplate" : null,
                "dataField" : "momPartList.momPartList_SingleWeight",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momPartList_MomPartList_SingleWeight",
                  "field" : "01aa6e84-80d3-4ad1-97fe-67356f016c6d",
                  "fullPath" : "MomPartList.MomPartList_SingleWeight"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momPartList_MomPartList_SingleWeight_01aa6e84_ore9",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "重量/kg",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momPartList_MomPartList_SingleWeight",
                    "field" : "01aa6e84-80d3-4ad1-97fe-67356f016c6d"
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
                  "path" : "momPartList.momPartList_SingleWeight",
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
                  "updateOn" : "blur",
                  "requireControlledByRules" : true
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
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true
              }, {
                "id" : "momPartList_MomPartList_RouteLine_1ac5756d_uje3",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "工艺路线",
                "captionTemplate" : null,
                "dataField" : "momPartList.momPartList_RouteLine",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momPartList_MomPartList_RouteLine",
                  "field" : "1ac5756d-f13b-408c-a98f-a3479a4942d4",
                  "fullPath" : "MomPartList.MomPartList_RouteLine"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momPartList_MomPartList_RouteLine_1ac5756d_aym3",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "工艺路线",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momPartList_MomPartList_RouteLine",
                    "field" : "1ac5756d-f13b-408c-a98f-a3479a4942d4"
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
                  "path" : "momPartList.momPartList_RouteLine",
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
                  "updateOn" : "blur",
                  "requireControlledByRules" : true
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
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true
              }, {
                "id" : "momCurrentInventory_88224c75_kixy",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "可用库存",
                "binding" : {
                  "type" : "Form",
                  "path" : "momCurrentInventory",
                  "field" : "88224c75-1aa4-4b15-b2ec-c61cdd2974e9",
                  "fullPath" : "MomCurrentInventory"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : true,
                "dataField" : "momCurrentInventory",
                "dataType" : "number",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momCurrentInventory_88224c75_jc8n",
                  "type" : "NumericBox",
                  "titleSourceType" : "static",
                  "title" : "可用库存",
                  "controlSource" : "Farris",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momCurrentInventory",
                    "field" : "88224c75-1aa4-4b15-b2ec-c61cdd2974e9",
                    "fullPath" : "MomCurrentInventory"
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
                  "localization" : false,
                  "showZero" : true,
                  "showButton" : true,
                  "enableAppend" : false,
                  "inputAppendType" : "button",
                  "inputAppendDisabled" : false,
                  "autoHeight" : false,
                  "maxHeight" : 500,
                  "path" : "momCurrentInventory",
                  "updateOn" : "blur",
                  "fieldValueChanging" : "",
                  "fieldValueChanged" : "",
                  "requireControlledByRules" : true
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
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "bigNumber" : false,
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true
              }, {
                "id" : "momNumber_19616e9c_lghu",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "出库数量",
                "binding" : {
                  "type" : "Form",
                  "path" : "momNumber",
                  "field" : "19616e9c-4a44-4811-9b34-666eb2751226",
                  "fullPath" : "MomNumber"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momNumber",
                "dataType" : "number",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momNumber_19616e9c_pr63",
                  "type" : "NumericBox",
                  "titleSourceType" : "static",
                  "title" : "出库数量",
                  "controlSource" : "Farris",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momNumber",
                    "field" : "19616e9c-4a44-4811-9b34-666eb2751226",
                    "fullPath" : "MomNumber"
                  },
                  "require" : false,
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
                  "localization" : false,
                  "showZero" : true,
                  "showButton" : true,
                  "enableAppend" : false,
                  "inputAppendType" : "button",
                  "inputAppendDisabled" : false,
                  "autoHeight" : false,
                  "maxHeight" : 500,
                  "path" : "momNumber",
                  "updateOn" : "blur",
                  "fieldValueChanging" : "",
                  "fieldValueChanged" : "",
                  "requireControlledByRules" : true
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
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "bigNumber" : false,
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true
              }, {
                "id" : "momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_d3af67af_m1lc",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "出库货位",
                "binding" : {
                  "type" : "Form",
                  "path" : "momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation",
                  "field" : "d3af67af-412c-4869-93f2-19a2ad7e9c66",
                  "fullPath" : "MomGoodsAllocation.MomGoodsAllocation_MomGoodsAllocation"
                },
                "appearance" : null,
                "size" : {
                  "width" : 200
                },
                "readonly" : true,
                "dataField" : "momGoodsAllocation.momGoodsAllocation_MomGoodsAllocation",
                "dataType" : "string",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_d3af67af_pgtw",
                  "type" : "LookupEdit",
                  "titleSourceType" : "static",
                  "title" : "出库货位",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation",
                    "field" : "d3af67af-412c-4869-93f2-19a2ad7e9c66",
                    "fullPath" : "MomGoodsAllocation.MomGoodsAllocation_MomGoodsAllocation"
                  },
                  "require" : true,
                  "disable" : false,
                  "placeHolder" : "",
                  "dataSource" : {
                    "uri" : "DGMOMLJCRKMXSYM.momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation",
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
                  "mapFields" : "{'id':'momGoodsAllocation.momGoodsAllocation','momGoodsAllocation':'momGoodsAllocation.momGoodsAllocation_MomGoodsAllocation','momReservoirAreaMessage.momReservoirAreaMessage':'momReservoirArea.momReservoirArea','momReservoirAreaMessage.momReservoirAreaName_MomReservoirAreaName':'momReservoirArea.momReservoirArea_MomReservoirAreaName'}",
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
                  "beforeShow" : "momGoodsAllocationMomGoodsAllocationMomGoodsAllocationBeforeShow",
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
                  "path" : "momGoodsAllocation.momGoodsAllocation_MomGoodsAllocation",
                  "isRTControl" : false,
                  "updateOn" : "blur",
                  "fieldValueChanging" : null,
                  "fieldValueChanged" : null,
                  "helpId" : "1c19c50b-0560-4fd1-939b-3ed3025cf424",
                  "showSelected" : false,
                  "useNewLayout" : false,
                  "enableMultiFieldSearch" : false,
                  "separator" : ",",
                  "requireControlledByRules" : true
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
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true
              }, {
                "id" : "momReservoirArea_MomReservoirArea_MomReservoirAreaName_2287302a_6iux",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "出库库区",
                "binding" : {
                  "type" : "Form",
                  "path" : "momReservoirArea_MomReservoirArea_MomReservoirAreaName",
                  "field" : "2287302a-b93a-4f99-971b-ad95206fb97b",
                  "fullPath" : "MomReservoirArea.MomReservoirArea_MomReservoirAreaName"
                },
                "appearance" : null,
                "size" : {
                  "width" : 200
                },
                "readonly" : true,
                "dataField" : "momReservoirArea.momReservoirArea_MomReservoirAreaName",
                "dataType" : "string",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momReservoirArea_MomReservoirArea_MomReservoirAreaName_2287302a_mykg",
                  "type" : "LookupEdit",
                  "titleSourceType" : "static",
                  "title" : "出库库区",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momReservoirArea_MomReservoirArea_MomReservoirAreaName",
                    "field" : "2287302a-b93a-4f99-971b-ad95206fb97b",
                    "fullPath" : "MomReservoirArea.MomReservoirArea_MomReservoirAreaName"
                  },
                  "require" : true,
                  "disable" : false,
                  "placeHolder" : "",
                  "dataSource" : {
                    "uri" : "DGMOMLJCRKMXSYM.momReservoirArea_MomReservoirArea_MomReservoirAreaName",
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
                  "mapFields" : "{'id':'momReservoirArea.momReservoirArea','momReservoirAreaName':'momReservoirArea.momReservoirArea_MomReservoirAreaName'}",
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
                  "beforeShow" : "momReservoirAreaMomReservoirAreaMomReservoirAreaNameBeforeShow",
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
                  "path" : "momReservoirArea.momReservoirArea_MomReservoirAreaName",
                  "isRTControl" : false,
                  "updateOn" : "blur",
                  "fieldValueChanging" : null,
                  "fieldValueChanged" : "momReservoirAreaMomReservoirAreaMomReservoirAreaNameFieldValueChanged",
                  "helpId" : "ab6ed14a-6b49-4621-97d1-a13cffe24132",
                  "showSelected" : false,
                  "useNewLayout" : false,
                  "enableMultiFieldSearch" : false,
                  "separator" : ",",
                  "requireControlledByRules" : true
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
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true
              }, {
                "id" : "momBoxNo_2e46baba_dhz0",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "箱号",
                "binding" : {
                  "type" : "Form",
                  "path" : "momBoxNo",
                  "field" : "2e46baba-5d23-4221-8d3e-31e7fff2b786",
                  "fullPath" : "MomBoxNo"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : true,
                "dataField" : "momBoxNo",
                "dataType" : "string",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momBoxNo_2e46baba_yq3q",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "箱号",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momBoxNo",
                    "field" : "2e46baba-5d23-4221-8d3e-31e7fff2b786",
                    "fullPath" : "MomBoxNo"
                  },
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
                  "path" : "momBoxNo",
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
                  "updateOn" : "blur",
                  "fieldValueChanging" : "",
                  "fieldValueChanged" : "",
                  "requireControlledByRules" : true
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
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true
              }, {
                "id" : "momNotes_25fca408_u1ro",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "备注",
                "binding" : {
                  "type" : "Form",
                  "path" : "momNotes",
                  "field" : "25fca408-6d7c-4edf-be76-e1923bbaabec",
                  "fullPath" : "MomNotes"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momNotes",
                "dataType" : "string",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momNotes_25fca408_vxf5",
                  "type" : "MultiTextBox",
                  "titleSourceType" : "static",
                  "title" : "备注",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momNotes",
                    "field" : "25fca408-6d7c-4edf-be76-e1923bbaabec",
                    "fullPath" : "MomNotes"
                  },
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "maxLength" : 0,
                  "holdPlace" : false,
                  "linkedLabelEnabled" : false,
                  "linkedLabelClick" : null,
                  "visible" : true,
                  "isTextArea" : true,
                  "tabindex" : -1,
                  "hasDefaultFocus" : false,
                  "focusState" : null,
                  "titleWidth" : null,
                  "editType" : "default",
                  "dialogWidth" : 500,
                  "dialogHeight" : 400,
                  "autoHeight" : false,
                  "maxHeight" : 500,
                  "enableWordCount" : false,
                  "countType" : "surplus",
                  "onlyShowInDialog" : false,
                  "enableAppend" : false,
                  "inputAppendType" : "button",
                  "inputAppendDisabled" : false,
                  "useComments" : false,
                  "path" : "momNotes",
                  "updateOn" : "blur",
                  "fieldValueChanging" : "",
                  "fieldValueChanged" : "",
                  "requireControlledByRules" : true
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
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true
              } ],
              "appearance" : {
                "class" : "f-component-grid f-utils-fill"
              },
              "size" : null,
              "disable" : false,
              "focusedItem" : null,
              "focusedIndex" : null,
              "pagination" : false,
              "lockPagination" : "viewModel.stateMachine&&viewModel.stateMachine['editable']",
              "showPageList" : false,
              "identifyField" : null,
              "multiSelect" : true,
              "showCheckbox" : true,
              "showAllCheckbox" : true,
              "checkOnSelect" : false,
              "selectOnCheck" : false,
              "selectable" : null,
              "itemTemplate" : null,
              "toolBar" : null,
              "summary" : null,
              "groupable" : false,
              "group" : null,
              "showGroupColumn" : true,
              "groupFormatter" : null,
              "groupStyler" : null,
              "groupFooter" : false,
              "editable" : "viewModel.stateMachine['editable']",
              "fieldEditable" : true,
              "fitColumns" : false,
              "autoFitColumns" : false,
              "multiSort" : false,
              "showBorder" : true,
              "striped" : true,
              "onSelectionChange" : "",
              "styler" : "",
              "showLineNumber" : false,
              "appendRow" : "dgmomljcrkmxsymAddItem1",
              "pageChange" : null,
              "disableRow" : null,
              "beforeSelect" : null,
              "beforeUnSelect" : null,
              "beforeCheck" : null,
              "beforeUnCheck" : null,
              "dblClickRow" : null,
              "virtualized" : false,
              "showFooter" : false,
              "footerTemplate" : "",
              "footerDataFrom" : "client",
              "footerDataCommand" : null,
              "footerHeight" : 29,
              "enableFilterRow" : false,
              "remoteFilter" : false,
              "showFilterBar" : false,
              "useControlPanel" : false,
              "autoHeight" : false,
              "rowClick" : null,
              "showSelectedList" : false,
              "selectedItemFormatter" : null,
              "lineNumberWidth" : 36,
              "enableMorePageSelect" : false,
              "headerWrap" : false,
              "emptyTemplate" : null,
              "emptyDataHeight" : 240,
              "rowHeight" : 30,
              "showPageSize" : false,
              "fixedColumns" : [ ],
              "enableCommandColumn" : false,
              "onEditClicked" : "",
              "onDeleteClicked" : "",
              "commandColumnWidth" : 120,
              "showCommandColumn" : true,
              "checkedChange" : null,
              "filterType" : "none",
              "enableSmartFilter" : false,
              "lineNumberTitle" : "",
              "maxHeight" : 300,
              "enableHighlightCell" : false,
              "enableEditCellStyle" : false,
              "showRowGroupPanel" : false,
              "enableDragColumn" : false,
              "groupSummaryPosition" : "groupFooterRow",
              "clearSelectionsWhenDataIsEmpty" : true,
              "keepSelect" : true,
              "enableEditByCard" : "none",
              "pageSizeChanged" : null,
              "visible" : true,
              "showGotoInput" : false,
              "scrollBarShowMode" : "allways",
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
              "customCommandColumnTempl" : "<div class=\"f-btn-group \">\r\n    <div class=\"btn-group-sm btn-group f-btn-group-links\"><button (click)=\"this.viewModel.dgmomljcrkmxsymcomponentviewmodelhongchongCK1()\" class=\"btn-link btn ng-star-inserted\">查看</button></div>\r\n</div>",
              "enableEditStateFilterSorting" : false,
              "showConfirmWhenSchemeChanged" : false,
              "enableSetMultiHeaders" : false
            } ],
            "visible" : true,
            "isScrollspyContainer" : false,
            "isLikeCardContainer" : false
          }, {
            "id" : "HiddenContainer-form",
            "type" : "HiddenContainer",
            "appearance" : {
              "class" : "d-flex flex-wrap  flex-fill"
            },
            "border" : null,
            "font" : null,
            "margin" : null,
            "padding" : null,
            "size" : null,
            "contents" : [ {
              "id" : "helpId",
              "type" : "LookupEdit",
              "title" : "jkdHelp",
              "appearance" : {
                "class" : "col-12"
              },
              "border" : null,
              "font" : null,
              "margin" : null,
              "padding" : null,
              "size" : null,
              "binding" : { },
              "readonly" : false,
              "require" : false,
              "disable" : false,
              "placeHolder" : "",
              "format" : null,
              "validation" : null,
              "value" : null,
              "dataSource" : {
                "uri" : "DGMOMLJCRKMXSYM.momPartList",
                "displayName" : "零件报表帮助",
                "idField" : "id",
                "type" : "ViewObject"
              },
              "textField" : "currentInventory",
              "valueField" : "id",
              "displayType" : "List",
              "multiSelect" : true,
              "pageSize" : 50,
              "pageIndex" : null,
              "pagination" : null,
              "dialogTitle" : "",
              "showMaxButton" : null,
              "showCloseButton" : null,
              "resizable" : null,
              "buttonAlign" : null,
              "mapFields" : "",
              "lookupPicking" : "momPartListMomPartListCompNameBeforeShow",
              "lookupPicked" : "dgmomljcrkmxsymcomponentviewmodelbatchAppendByPathBasedOnHelpSelections1",
              "linkedLabelEnabled" : false,
              "linkedLabelClick" : null,
              "visible" : true,
              "enableExtendLoadMethod" : true,
              "editable" : false,
              "clear" : null,
              "helpId" : "25ec1178-75ba-461e-8ea5-33f427e21f49",
              "expandLevel" : -1,
              "isRecordSize" : false,
              "lookupStyle" : "popup",
              "enableFullTree" : false,
              "loadTreeDataType" : "default",
              "isTextArea" : null,
              "holdPlace" : false,
              "beforeShow" : null,
              "beforeHide" : null,
              "onShown" : null,
              "onHidden" : null,
              "hasDefaultFocus" : false,
              "focusState" : null,
              "titleWidth" : null,
              "titleSourceType" : "static",
              "enableClear" : true,
              "enableCascade" : false,
              "cascadeStatus" : "enable",
              "useExtendInfo" : false,
              "textAlign" : "left",
              "selectFirstInNav" : false,
              "loadDataWhenOpen" : true,
              "noSearch" : false,
              "maxSearchLength" : null,
              "onlySelectLeaf" : "default",
              "pageList" : "50,100,200,500,2000",
              "viewType" : "text",
              "autoHeight" : false,
              "showHeader" : true,
              "useTip" : false,
              "useFavorite" : true,
              "enableToSelect" : true,
              "tabindex" : -1,
              "extInfoFields" : null,
              "extInfoFormatter" : null,
              "customFormatter" : null,
              "customNavFormatter" : null,
              "maxHeight" : 500,
              "autoWidth" : true,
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
              "labelAutoOverflow" : false,
              "lookupPickingExpression" : null,
              "path" : "momPartList.momPartList",
              "updateOn" : "blur",
              "fieldValueChanging" : "",
              "fieldValueChanged" : "",
              "showSelected" : false,
              "useNewLayout" : false,
              "enableMultiFieldSearch" : false,
              "separator" : ","
            } ],
            "controlsInline" : false,
            "visible" : true,
            "formAutoIntl" : true,
            "draggable" : false
          } ],
          "componentType" : "dataGrid",
          "visible" : true,
          "onInit" : null,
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
            "host" : "091f38cf-d0fa-4943-abb3-5e817bd8bce0",
            "handler" : "AddItem"
          }, {
            "host" : "168a9545-c3a3-41fe-951f-03b74087a590",
            "handler" : "RemoveItem"
          }, {
            "host" : "417c4249-2ffe-4ab1-89a9-7ebefc11dcf7",
            "handler" : "SaveAndClose"
          }, {
            "host" : "f6b0a9dd-a28b-4db9-9caf-39e4ae6038c8",
            "handler" : "batchDelete"
          }, {
            "host" : "9a0feb11-ccb9-484b-851a-dd81e61eb64d",
            "handler" : "Close"
          }, {
            "host" : "7ea864e7-ccc2-4532-9ac0-e3caede2b1df",
            "handler" : "OpenHiddenHelp"
          }, {
            "host" : "1b8f73c2-fdb8-4b93-b3a9-ab5c3011006c",
            "handler" : "LoadAndView"
          }, {
            "host" : "8404153e-0e99-4384-b473-266e210eed46",
            "handler" : "LoadAndEdit"
          }, {
            "host" : "3a41d7ed-d3f4-40b9-bd16-c585cc278918",
            "handler" : "LoadAndEdit"
          }, {
            "host" : "927bf990-c0eb-4625-aac9-41e7d64f5c2f",
            "handler" : "LoadAndAdd"
          }, {
            "host" : "023aaa5a-ac56-4584-afdf-0c6bdcf6d948",
            "handler" : "Save"
          } ],
          "code" : "CardController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        }, {
          "id" : "dd3d4873-6ee9-4289-b5a4-98ef79190897",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLFGMLJEJKLJCRK/bo-dgmomglfgmljejkljcrk-front/metadata/components",
          "name" : "LJCKWH_frm_Controller.webcmd",
          "refedHandlers" : [ {
            "host" : "6de583ba-ba95-4439-a2b4-5750dd8b8ad0",
            "handler" : "toolBarItemClick"
          }, {
            "host" : "a9cf40d7-74fd-479a-8145-9aa971747898",
            "handler" : "momPartListMomPartListCompNameBeforeShow"
          }, {
            "host" : "c7922655-3213-42c5-93b7-b53e2f2a8d09",
            "handler" : "momGoodsAllocationMomGoodsAllocationMomGoodsAllocationBeforeShow"
          }, {
            "host" : "5d8e8282-f42b-46e1-b4ba-4e5d9c3e780c",
            "handler" : "momReservoirAreaMomReservoirAreaMomReservoirAreaNameBeforeShow"
          }, {
            "host" : "a9c28c85-fc90-45ff-8799-533cfdfc679c",
            "handler" : "copyck"
          }, {
            "host" : "8e29afa4-d952-41a1-a3f4-5a19331aa9ce",
            "handler" : "initadd"
          }, {
            "host" : "be22d924-cfd7-4625-93c1-6c17885a6fd6",
            "handler" : "momWarehouseIdMomWarehouseIdMomWarehouseNameClear"
          }, {
            "host" : "12346e4c-1a97-415a-8fbd-43e65b5854b4",
            "handler" : "mysave"
          }, {
            "host" : "8ecc7d18-cbce-4b64-82e3-c8a3473cc247",
            "handler" : "momProductionPlanMomProductionPlanmomJobNumberBeforeShow"
          }, {
            "host" : "ea20bfda-fa97-43fd-8953-8487ba3da583",
            "handler" : "momPartListMomPartListCompNameBeforeShow"
          }, {
            "host" : "7ddafcba-275a-4a48-9e33-d0dca3ac3f8a",
            "handler" : "momWarehouseIdMomWarehouseIdMomWarehouseNameClear"
          }, {
            "host" : "82792021-119a-4c10-993e-0f88f3d3adca",
            "handler" : "momReservoirAreaMomReservoirAreaMomReservoirAreaNameFieldValueChanged"
          }, {
            "host" : "31d3f762-8f91-4717-8fe5-97da66aec72c",
            "handler" : "myload1"
          }, {
            "host" : "ab66d13c-788b-4353-a0d4-9a9610eec9f9",
            "handler" : "tabToolbarItemClick"
          }, {
            "host" : "b1371dd1-98f8-490a-8f94-8e96ba52e0c9",
            "handler" : "momProductionPlanMomProductionPlanmomJobNumberBeforeShow"
          }, {
            "host" : "fe44c797-c71a-4c08-8ae2-d8c296ae177b",
            "handler" : "momProductionPlanMomProductionPlanmomJobNumberBeforeShow"
          }, {
            "host" : "db375fa8-c57e-4238-8fbe-bbbd87974378",
            "handler" : "momPartListMomPartListCompNameFieldValueChanged"
          } ],
          "code" : "LJCKWH_frm_Controller",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMLJEJKLJCRK.DGMOMGLFGMLJEJKLJCRK.Front"
        }, {
          "id" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
          "path" : "Gsp/Web/WebCmp/bo-webcmp/metadata/webcmd",
          "name" : "EditableListController.webcmd",
          "code" : "EditableListController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp",
          "refedHandlers" : [ {
            "host" : "97f434cc-ad53-4548-8249-448b95d4428b",
            "handler" : "openBatchEditDialog"
          } ]
        }, {
          "id" : "43f68561-eae4-4495-b318-d629615523f8",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLFGMLJEJKLJCRK/bo-dgmomglfgmljejkljcrk-front/metadata/components",
          "name" : "BatchEditCommands.webcmd",
          "refedHandlers" : [ {
            "host" : "b38ad887-6e8f-4a0e-8a16-0c82c900e3e9",
            "handler" : "batchAppendByPathBasedOnHelpSelections"
          } ],
          "code" : "BatchEditCommands",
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
          "fieldId" : "19616e9c-4a44-4811-9b34-666eb2751226",
          "expression" : [ {
            "id" : "19616e9c-4a44-4811-9b34-666eb2751226_validate",
            "type" : "validate",
            "value" : "{\"expr\":\"DGMOMLJCRKSYM.dgmomljcrkmxsyms[0].momNumber!==0\",\"sexpr\":\"\"}",
            "message" : "出库数量不能小于0!"
          } ]
        }, {
          "fieldId" : "88224c75-1aa4-4b15-b2ec-c61cdd2974e9",
          "expression" : [ {
            "id" : "88224c75-1aa4-4b15-b2ec-c61cdd2974e9_validate",
            "type" : "validate",
            "value" : "{\"expr\":\"DGMOMLJCRKSYM.dgmomljcrkmxsyms[0].momCurrentInventory>=DGMOMLJCRKSYM.dgmomljcrkmxsyms[0].momNumber\",\"sexpr\":\"\"}",
            "message" : "出库数量不能大于可用库存!"
          } ]
        } ],
        "metadataId" : "d340debb-4291-4581-86f1-a244a359fe74",
        "actions" : [ {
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
                "id" : "12346e4c-1a97-415a-8fbd-43e65b5854b4",
                "label" : "rootviewmodelmysave1",
                "name" : "自定义保存关闭1",
                "handlerName" : "mysave",
                "params" : [ {
                  "name" : "mainId",
                  "shownName" : "mainId",
                  "value" : "{DATA~/#{root-component}/id}"
                } ],
                "cmpId" : "dd3d4873-6ee9-4289-b5a4-98ef79190897",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "dd3d4873-6ee9-4289-b5a4-98ef79190897",
                "label" : "LJCKWH_frm_Controller",
                "name" : "零件出库维护_frm_Controller"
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
            "id" : "toolBarItem-n8ru",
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
                "id" : "6de583ba-ba95-4439-a2b4-5750dd8b8ad0",
                "label" : "toolBarItemClick",
                "name" : "存草稿点击事件",
                "handlerName" : "toolBarItemClick",
                "params" : [ ],
                "cmpId" : "dd3d4873-6ee9-4289-b5a4-98ef79190897",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "dd3d4873-6ee9-4289-b5a4-98ef79190897",
                "label" : "LJCKWH_frm_Controller",
                "name" : "零件出库维护_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "tabToolbarItem-tnm4",
            "viewModelId" : "dgmomljcrkmxsym-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "click",
                "name" : "点击事件"
              },
              "targetComponent" : {
                "id" : "dgmomljcrkmxsym-component",
                "viewModelId" : "dgmomljcrkmxsym-component-viewmodel"
              },
              "command" : {
                "id" : "7ea864e7-ccc2-4532-9ac0-e3caede2b1df",
                "label" : "dgmomljcrkmxsymcomponentviewmodelOpenHiddenHelp1",
                "name" : "参照帮助批量新增数据1",
                "handlerName" : "OpenHiddenHelp",
                "params" : [ {
                  "name" : "helpId",
                  "shownName" : "帮助元数据标识",
                  "value" : "helpId",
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
            "id" : "tabToolbarItem-e7fy",
            "viewModelId" : "dgmomljcrkmxsym-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "click",
                "name" : "点击事件"
              },
              "targetComponent" : {
                "id" : "dgmomljcrkmxsym-component",
                "viewModelId" : "dgmomljcrkmxsym-component-viewmodel"
              },
              "command" : {
                "id" : "f6b0a9dd-a28b-4db9-9caf-39e4ae6038c8",
                "label" : "dgmomljcrkmxsymcomponentviewmodelbatchDelete1",
                "name" : "批量删除子表数据1",
                "handlerName" : "batchDelete",
                "params" : [ {
                  "name" : "ids",
                  "shownName" : "待删除子表数据的标识集合",
                  "value" : "{UISTATE~/#{dgmomljcrkmxsym-component}/ids}",
                  "defaultValue" : null
                }, {
                  "name" : "successMsg",
                  "shownName" : "删除成功提示信息",
                  "value" : "",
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
            "id" : "tabToolbarItem-75js",
            "viewModelId" : "dgmomljcrkmxsym-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "click",
                "name" : "点击事件"
              },
              "targetComponent" : {
                "id" : "dgmomljcrkmxsym-component",
                "viewModelId" : "dgmomljcrkmxsym-component-viewmodel"
              },
              "command" : {
                "id" : "97f434cc-ad53-4548-8249-448b95d4428b",
                "label" : "dgmomljcrkmxsymcomponentviewmodelopenBatchEditDialog1",
                "name" : "批量编辑列表数据1",
                "handlerName" : "openBatchEditDialog",
                "params" : [ {
                  "name" : "frameId",
                  "shownName" : "目标组件",
                  "value" : "#{dgmomljcrkmxsym-component}",
                  "defaultValue" : null
                }, {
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
            "id" : "dgmomljcrkmxsymAddButton",
            "viewModelId" : "dgmomljcrkmxsym-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "click",
                "name" : "点击事件"
              },
              "targetComponent" : {
                "id" : "dgmomljcrkmxsym-component",
                "viewModelId" : "dgmomljcrkmxsym-component-viewmodel"
              },
              "command" : {
                "id" : "091f38cf-d0fa-4943-abb3-5e817bd8bce0",
                "label" : "dgmomljcrkmxsymAddItem1",
                "name" : "增加一条子表数据",
                "handlerName" : "AddItem",
                "params" : [ ],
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
            "id" : "tabToolbarItem-subs",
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
                "id" : "ab66d13c-788b-4353-a0d4-9a9610eec9f9",
                "label" : "tabToolbarItemClick",
                "name" : "按钮点击事件",
                "handlerName" : "tabToolbarItemClick",
                "params" : [ ],
                "cmpId" : "dd3d4873-6ee9-4289-b5a4-98ef79190897",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "dd3d4873-6ee9-4289-b5a4-98ef79190897",
                "label" : "LJCKWH_frm_Controller",
                "name" : "零件出库维护_frm_Controller"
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
                "id" : "31d3f762-8f91-4717-8fe5-97da66aec72c",
                "label" : "rootviewmodelmyload11",
                "name" : "初始化默认仓库1",
                "handlerName" : "myload1",
                "params" : [ ],
                "cmpId" : "dd3d4873-6ee9-4289-b5a4-98ef79190897",
                "isNewGenerated" : true,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "dd3d4873-6ee9-4289-b5a4-98ef79190897",
                "label" : "LJCKWH_frm_Controller",
                "name" : "零件出库维护_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "momWarehouseId_MomWarehouseId_MomWarehouseName_b031b221_8nqu",
            "viewModelId" : "basic-form-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "fieldValueChanged",
                "name" : "绑定字段值变化后事件"
              },
              "targetComponent" : {
                "id" : "basic-form-component",
                "viewModelId" : "basic-form-viewmodel"
              },
              "command" : {
                "id" : "7ddafcba-275a-4a48-9e33-d0dca3ac3f8a",
                "label" : "basicformviewmodelmomWarehouseIdMomWarehouseIdMomWarehouseNameClear1",
                "name" : "出库仓库清除值变化事件1",
                "handlerName" : "momWarehouseIdMomWarehouseIdMomWarehouseNameClear",
                "params" : [ ],
                "cmpId" : "dd3d4873-6ee9-4289-b5a4-98ef79190897",
                "isNewGenerated" : true,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "dd3d4873-6ee9-4289-b5a4-98ef79190897",
                "label" : "LJCKWH_frm_Controller",
                "name" : "零件出库维护_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "momProductionPlan_MomProductionPlan_momJobNumber_1a70566c_4udm",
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
                "id" : "fe44c797-c71a-4c08-8ae2-d8c296ae177b",
                "label" : "basicformviewmodelmomProductionPlanMomProductionPlanmomJobNumberBeforeShow2",
                "name" : "工号面板显示前事件2",
                "handlerName" : "momProductionPlanMomProductionPlanmomJobNumberBeforeShow",
                "params" : [ {
                  "name" : "momstoreidck",
                  "shownName" : "momstoreidck",
                  "value" : "{DATA~/#{basic-form-component}/momWarehouseId/momWarehouseId}"
                } ],
                "cmpId" : "dd3d4873-6ee9-4289-b5a4-98ef79190897",
                "isNewGenerated" : true,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "dd3d4873-6ee9-4289-b5a4-98ef79190897",
                "label" : "LJCKWH_frm_Controller",
                "name" : "零件出库维护_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "momPartList_MomPartList_CompName_486c60de_66m8",
            "viewModelId" : "dgmomljcrkmxsym-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "beforeShow",
                "name" : "面板显示前事件"
              },
              "targetComponent" : {
                "id" : "dgmomljcrkmxsym-component",
                "viewModelId" : "dgmomljcrkmxsym-component-viewmodel"
              },
              "command" : {
                "id" : "a9cf40d7-74fd-479a-8145-9aa971747898",
                "label" : "momPartListMomPartListCompNameBeforeShow",
                "name" : "零件名称面板显示前事件",
                "handlerName" : "momPartListMomPartListCompNameBeforeShow",
                "params" : [ {
                  "id" : "37868b4b-b3be-4e50-adbc-98f77a1d769c",
                  "name" : "val",
                  "value" : "{DATA~/#{basic-form-component}/momProductionPlan/momProductionPlan}",
                  "shownName" : "val",
                  "description" : "",
                  "editorType" : "",
                  "isRetVal" : false,
                  "origin" : {
                    "dict" : null,
                    "required" : null,
                    "defaultValue" : null,
                    "constraint" : null,
                    "kind" : "DefaultParameter",
                    "controlType" : null,
                    "helpInfo" : null,
                    "paramConstraint" : null,
                    "enumCollection" : [ ],
                    "extensionKeys" : null,
                    "Code" : "val",
                    "Name" : "val",
                    "Description" : "",
                    "ParameterType" : "any",
                    "controlSource" : null,
                    "Id" : "37868b4b-b3be-4e50-adbc-98f77a1d769c",
                    "IsRetVal" : false,
                    "EditorType" : ""
                  }
                }, {
                  "id" : "d2eb6f22-9e21-4130-b498-9df4814bfd1e",
                  "name" : "momstoreidck",
                  "value" : "{DATA~/#{basic-form-component}/momWarehouseId/momWarehouseId}",
                  "shownName" : "momstoreidck",
                  "description" : "",
                  "editorType" : "",
                  "isRetVal" : false,
                  "origin" : {
                    "dict" : null,
                    "required" : null,
                    "defaultValue" : null,
                    "constraint" : null,
                    "kind" : "DefaultParameter",
                    "controlType" : null,
                    "helpInfo" : null,
                    "paramConstraint" : null,
                    "enumCollection" : [ ],
                    "extensionKeys" : null,
                    "Code" : "momstoreidck",
                    "Name" : "momstoreidck",
                    "Description" : "",
                    "ParameterType" : "any",
                    "controlSource" : null,
                    "Id" : "d2eb6f22-9e21-4130-b498-9df4814bfd1e",
                    "IsRetVal" : false,
                    "EditorType" : ""
                  }
                } ],
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "dd3d4873-6ee9-4289-b5a4-98ef79190897",
                "label" : "LJCKWH_frm_Controller",
                "name" : "零件出库维护_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_d3af67af_pgtw",
            "viewModelId" : "dgmomljcrkmxsym-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "beforeShow",
                "name" : "面板显示前事件"
              },
              "targetComponent" : {
                "id" : "dgmomljcrkmxsym-component",
                "viewModelId" : "dgmomljcrkmxsym-component-viewmodel"
              },
              "command" : {
                "id" : "c7922655-3213-42c5-93b7-b53e2f2a8d09",
                "label" : "momGoodsAllocationMomGoodsAllocationMomGoodsAllocationBeforeShow",
                "name" : "出库货位面板显示前事件",
                "handlerName" : "momGoodsAllocationMomGoodsAllocationMomGoodsAllocationBeforeShow",
                "params" : [ {
                  "name" : "val",
                  "shownName" : "val",
                  "value" : "{DATA~/#{basic-form-component}/momWarehouseId/momWarehouseId}",
                  "defaultValue" : null
                }, {
                  "name" : "reservoirareaidck",
                  "shownName" : "reservoirareaidck",
                  "value" : "{DATA~/#{dgmomljcrkmxsym-component}/dgmomljcrkmxsyms/momReservoirArea/momReservoirArea}",
                  "defaultValue" : null
                } ],
                "cmpId" : "dd3d4873-6ee9-4289-b5a4-98ef79190897",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "dd3d4873-6ee9-4289-b5a4-98ef79190897",
                "label" : "LJCKWH_frm_Controller",
                "name" : "零件出库维护_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "momReservoirArea_MomReservoirArea_MomReservoirAreaName_2287302a_mykg",
            "viewModelId" : "dgmomljcrkmxsym-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "beforeShow",
                "name" : "面板显示前事件"
              },
              "targetComponent" : {
                "id" : "dgmomljcrkmxsym-component",
                "viewModelId" : "dgmomljcrkmxsym-component-viewmodel"
              },
              "command" : {
                "id" : "5d8e8282-f42b-46e1-b4ba-4e5d9c3e780c",
                "label" : "momReservoirAreaMomReservoirAreaMomReservoirAreaNameBeforeShow",
                "name" : "出库库区面板显示前事件",
                "handlerName" : "momReservoirAreaMomReservoirAreaMomReservoirAreaNameBeforeShow",
                "params" : [ {
                  "name" : "val",
                  "shownName" : "val",
                  "value" : "{DATA~/#{basic-form-component}/momWarehouseId/momWarehouseId}",
                  "defaultValue" : null
                } ],
                "cmpId" : "dd3d4873-6ee9-4289-b5a4-98ef79190897",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "dd3d4873-6ee9-4289-b5a4-98ef79190897",
                "label" : "LJCKWH_frm_Controller",
                "name" : "零件出库维护_frm_Controller"
              }
            }, {
              "event" : {
                "label" : "fieldValueChanged",
                "name" : "绑定字段值变化后事件"
              },
              "targetComponent" : {
                "id" : "dgmomljcrkmxsym-component",
                "viewModelId" : "dgmomljcrkmxsym-component-viewmodel"
              },
              "command" : {
                "id" : "82792021-119a-4c10-993e-0f88f3d3adca",
                "label" : "momReservoirAreaMomReservoirAreaMomReservoirAreaNameFieldValueChanged",
                "name" : "出库库区绑定字段值变化后事件",
                "handlerName" : "momReservoirAreaMomReservoirAreaMomReservoirAreaNameFieldValueChanged",
                "params" : [ ],
                "cmpId" : "dd3d4873-6ee9-4289-b5a4-98ef79190897",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "dd3d4873-6ee9-4289-b5a4-98ef79190897",
                "label" : "LJCKWH_frm_Controller",
                "name" : "零件出库维护_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "dataGrid_dgmomljcrkmxsym",
            "viewModelId" : "dgmomljcrkmxsym-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "appendRow",
                "name" : "回车新增行事件"
              },
              "targetComponent" : {
                "id" : "dgmomljcrkmxsym-component",
                "viewModelId" : "dgmomljcrkmxsym-component-viewmodel"
              },
              "command" : {
                "id" : "091f38cf-d0fa-4943-abb3-5e817bd8bce0",
                "label" : "dgmomljcrkmxsymAddItem1",
                "name" : "增加一条子表数据",
                "handlerName" : "AddItem",
                "params" : [ ],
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
            "id" : "helpId",
            "viewModelId" : "dgmomljcrkmxsym-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "lookupPicking",
                "name" : "帮助前事件"
              },
              "targetComponent" : {
                "id" : "dgmomljcrkmxsym-component",
                "viewModelId" : "dgmomljcrkmxsym-component-viewmodel"
              },
              "command" : {
                "id" : "a9cf40d7-74fd-479a-8145-9aa971747898",
                "label" : "momPartListMomPartListCompNameBeforeShow",
                "name" : "零件名称面板显示前事件",
                "handlerName" : "momPartListMomPartListCompNameBeforeShow",
                "params" : [ {
                  "name" : "val",
                  "shownName" : "val",
                  "value" : "{DATA~/#{basic-form-component}/momProductionPlan/momProductionPlan}"
                }, {
                  "name" : "momstoreidck",
                  "shownName" : "momstoreidck",
                  "value" : "{DATA~/#{basic-form-component}/momWarehouseId/momWarehouseId}"
                } ],
                "cmpId" : "dd3d4873-6ee9-4289-b5a4-98ef79190897",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "dd3d4873-6ee9-4289-b5a4-98ef79190897",
                "label" : "LJCKWH_frm_Controller",
                "name" : "零件出库维护_frm_Controller"
              }
            }, {
              "event" : {
                "label" : "lookupPicked",
                "name" : "帮助后事件"
              },
              "targetComponent" : {
                "id" : "dgmomljcrkmxsym-component",
                "viewModelId" : "dgmomljcrkmxsym-component-viewmodel"
              },
              "command" : {
                "id" : "b38ad887-6e8f-4a0e-8a16-0c82c900e3e9",
                "label" : "dgmomljcrkmxsymcomponentviewmodelbatchAppendByPathBasedOnHelpSelections1",
                "name" : "批量新增从表/从从表1",
                "handlerName" : "batchAppendByPathBasedOnHelpSelections",
                "params" : [ {
                  "name" : "frameId",
                  "shownName" : "目标组件",
                  "value" : "#{dgmomljcrkmxsym-component}"
                }, {
                  "name" : "mapFields",
                  "shownName" : "字段映射",
                  "value" : "{\"id\":\"momCopyId\",\"momBoxNo\":\"momBoxNo\",\"currentInventory\":\"momCurrentInventory,momNumber\",\"momGoodsAllocation.momGoodsAllocation\":\"momGoodsAllocation.momGoodsAllocation\",\"momGoodsAllocation.momGoodsAllocation_MomGoodsAllocation\":\"momGoodsAllocation.momGoodsAllocation_MomGoodsAllocation\",\"momReservoirArea.momReservoirArea\":\"momReservoirArea.momReservoirArea\",\"momReservoirArea.momReservoirArea_MomReservoirAreaName\":\"momReservoirArea.momReservoirArea_MomReservoirAreaName\",\"momPartList.momPartList\":\"momPartList.momPartList\",\"momPartList.momPartList_Drawing\":\"momPartList.momPartList_Drawing\",\"momPartList.momPartList_CompName\":\"momPartList.momPartList_CompName\",\"momPartList.momPartList_CompCode\":\"momPartList.momPartList_CompCode,momMaterialCode\",\"momPartList.momPartList_Mrl\":\"momPartList.momPartList_Mrl\",\"momPartList.momPartList_SingleWeight\":\"momPartList.momPartList_SingleWeight\",\"momPartList.momPartList_PlmGuige\":\"momPartList.momPartList_PlmGuige\",\"momPartList.momPartList_RouteLine\":\"momPartList.momPartList_RouteLine\",\"momPartList.momPartList_SsbjGuid\":\"momBJGUID\"}"
                } ],
                "cmpId" : "43f68561-eae4-4495-b318-d629615523f8",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "43f68561-eae4-4495-b318-d629615523f8",
                "label" : "BatchEditCommands",
                "name" : "批量编辑控制器"
              }
            } ]
          }
        } ],
        "externalComponents" : [ ],
        "isComposedFrm" : false
      },
      "options" : {
        "enableTextArea" : true,
        "renderMode" : "compile",
        "enableDeleteSourceCode" : true,
        "changeSetPolicy" : "valid",
        "enableServerSideChangeDetection" : true,
        "combineFormMode" : "custom"
      }
    },
    "CreationDate" : null,
    "Id" : "d340debb-4291-4581-86f1-a244a359fe74"
  },
  "ExtendRule" : null,
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLFGMLJEJKLJCRK/bo-dgmomglfgmljejkljcrk-front/metadata/components",
  "ExtendProperty" : "",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}