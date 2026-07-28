{
  "Header" : {
    "Code" : "LJCKTAB",
    "Type" : "Form",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMLJEJKLJCRK.DGMOMGLFGMLJEJKLJCRK.Front",
    "CertId" : null,
    "Name" : "零件出库",
    "FileName" : "LJCKTAB.frm",
    "BizobjectID" : "e4ca6269-6433-35bc-95bc-65eabfc962d4",
    "Language" : null,
    "Extendable" : false,
    "NameLanguage" : null,
    "ID" : "b8763457-39ee-4aaa-8cf5-56a3b65f2b33",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "41377418-9482-4718-810e-07aec9e77374",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMLJEJKLJCRK.DGMOMGLFGMLJEJKLJCRK.Front",
      "Code" : "LJCKTAB.frm",
      "Name" : "LJCKTAB.frm",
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
        "id" : "LJCKTAB",
        "code" : "LJCKTAB",
        "name" : "零件出库",
        "caption" : "零件出库",
        "type" : "Module",
        "creator" : "sym",
        "creationDate" : "2023-10-10T09:38:21.502Z",
        "updateVersion" : "191104",
        "showTitle" : true,
        "bootstrap" : "list-template",
        "templateId" : "list-template",
        "schemas" : [ {
          "eapiId" : "ecc657b2-a0c7-42f5-aaee-a7ca8159f4d1",
          "eapiCode" : "LJCKTAB_frm",
          "eapiName" : "零件出库_frm",
          "eapiNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMLJEJKLJCRK.DGMOMGLFGMLJEJKLJCRK.Front",
          "voPath" : "DGMOMPT/DGMOMGL/DGMOMGLFGMLJEJKLJCRK/bo-dgmomglfgmljejkljcrk-front/metadata/components",
          "voNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMLJEJKLJCRK.DGMOMGLFGMLJEJKLJCRK.Front",
          "sourceType" : "vo",
          "extendProperties" : {
            "enableStdTimeFormat" : true
          },
          "variables" : [ ],
          "id" : "5ece6c49-94c3-424f-84ca-72f8ab3b06e0",
          "sourceUri" : "api/dgmompt/dgmomgl/v1.0/LJCKTAB_frm",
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
                "id" : "e66bcd31-7369-45d9-a8e5-d2b03e20c911",
                "originalId" : "e66bcd31-7369-45d9-a8e5-d2b03e20c911",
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
                "id" : "784c25a6-9b6a-4422-b55e-ecaaf7212c55",
                "originalId" : "784c25a6-9b6a-4422-b55e-ecaaf7212c55",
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
                "id" : "897977c2-45f5-4a38-afab-94dfe5d3d8c3",
                "originalId" : "897977c2-45f5-4a38-afab-94dfe5d3d8c3",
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
                "id" : "e3abbf41-c3be-4ff2-b28c-8e0f2e516557",
                "originalId" : "e3abbf41-c3be-4ff2-b28c-8e0f2e516557",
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
                    "id" : "73316e43-5b2c-4e73-92ea-b9a94d3d9e4e",
                    "originalId" : "73316e43-5b2c-4e73-92ea-b9a94d3d9e4e",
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
                    "id" : "7731cc9b-4b84-4485-9b70-58720373b1a1",
                    "originalId" : "7731cc9b-4b84-4485-9b70-58720373b1a1",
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
                    "id" : "3570dce1-f5d0-419f-983e-87f1ae1f9f0d",
                    "originalId" : "3570dce1-f5d0-419f-983e-87f1ae1f9f0d",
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
                    "id" : "8a95cf0c-4660-444f-8f8a-859cf08b393d",
                    "originalId" : "8a95cf0c-4660-444f-8f8a-859cf08b393d",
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
                    "id" : "2551dd5f-5c73-4fa5-837b-0064e43dc692",
                    "originalId" : "2551dd5f-5c73-4fa5-837b-0064e43dc692",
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
                    "id" : "faac5205-cee9-403b-9404-9a1ea1aee9be",
                    "originalId" : "faac5205-cee9-403b-9404-9a1ea1aee9be",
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
                    "id" : "7650987d-8674-4e8d-af67-2e3477388ced",
                    "originalId" : "7650987d-8674-4e8d-af67-2e3477388ced",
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
                    "id" : "feb04bd3-5fb5-4e3e-838e-9b53644f0404",
                    "originalId" : "feb04bd3-5fb5-4e3e-838e-9b53644f0404",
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
                    "id" : "55ddf7c2-8d13-45a0-940e-b1b8eaf6b625",
                    "originalId" : "55ddf7c2-8d13-45a0-940e-b1b8eaf6b625",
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
                    "id" : "05019912-ae3a-45e6-80e8-514173760800",
                    "originalId" : "05019912-ae3a-45e6-80e8-514173760800",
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
                "id" : "5116cbcc-898d-4fa4-8f3d-b09d3164171e",
                "originalId" : "5116cbcc-898d-4fa4-8f3d-b09d3164171e",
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
                "id" : "5abc060f-6bfb-497e-a72e-2de1572ef00f",
                "originalId" : "5abc060f-6bfb-497e-a72e-2de1572ef00f",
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
                "id" : "8df074cb-90d9-4574-a9ff-bd3d30a3ee64",
                "originalId" : "8df074cb-90d9-4574-a9ff-bd3d30a3ee64",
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
                    "id" : "33d82628-3176-4184-a925-f2748a533425",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomHandledBy.MomHandledBy_ID",
                    "label" : "momHandledBy_ID",
                    "originalId" : "33d82628-3176-4184-a925-f2748a533425",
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
                    "id" : "2d5547bc-4ccb-42b5-a700-91888a7a9941",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomHandledBy.MomHandledBy_Code",
                    "label" : "momHandledBy_Code",
                    "originalId" : "2d5547bc-4ccb-42b5-a700-91888a7a9941",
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
                    "id" : "29bb4aa5-338c-4f38-a101-bab05e303459",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomHandledBy.MomHandledBy_Name",
                    "label" : "momHandledBy_Name",
                    "originalId" : "29bb4aa5-338c-4f38-a101-bab05e303459",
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
                "id" : "0c404067-1092-48e9-a91c-782c7209455a",
                "originalId" : "0c404067-1092-48e9-a91c-782c7209455a",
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
                    "id" : "8f643978-1fe1-405a-9b7d-9c5b981e98a5",
                    "originalId" : "8f643978-1fe1-405a-9b7d-9c5b981e98a5",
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
                    "id" : "b0492c93-0e8d-4e91-afe7-1799cf0c4d56",
                    "originalId" : "b0492c93-0e8d-4e91-afe7-1799cf0c4d56",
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
                    "id" : "e79daf77-9a1a-4983-a630-6b16ccdcc78d",
                    "originalId" : "e79daf77-9a1a-4983-a630-6b16ccdcc78d",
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
                    "id" : "758782d2-d9d3-46bb-8e6b-b84663bce99c",
                    "originalId" : "758782d2-d9d3-46bb-8e6b-b84663bce99c",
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
                "id" : "877bff64-a2e5-4554-a5de-21637f8621ad",
                "originalId" : "877bff64-a2e5-4554-a5de-21637f8621ad",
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
                "id" : "421fc487-47dd-42ed-998b-cb8214f8c335",
                "originalId" : "421fc487-47dd-42ed-998b-cb8214f8c335",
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
                    "id" : "996617f2-cbd0-415b-b9b5-2dd85c02e3d8",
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
                    "id" : "996617f2-1961-459e-8e08-c613ea144d1c",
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
                    "id" : "996617f2-db7d-4441-a911-2d11ca7e8a44",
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
                    "id" : "996617f2-495b-4f29-a8fa-30644dd72fe6",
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
                    "id" : "996617f2-a671-4a90-82ba-273972ffa1ab",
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
                    "id" : "996617f2-bc80-478d-a669-a4728588686c",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCreateEdit.LastChangedById",
                    "originalId" : "5001a33f-bc80-478d-a669-a4728588686c"
                  } ],
                  "name" : "AdministrativeInfo9966",
                  "displayName" : "更新信息"
                },
                "path" : "MomCreateEdit",
                "id" : "996617f2-fb0f-4567-b6c5-fee596222344",
                "originalId" : "996617f2-fb0f-4567-b6c5-fee596222344",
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
                "id" : "338eaacc-0044-4891-bb5e-43c2c4ec0fc0",
                "originalId" : "338eaacc-0044-4891-bb5e-43c2c4ec0fc0",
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
                "id" : "620964b3-71b7-46d0-8495-fa824096a601",
                "originalId" : "620964b3-71b7-46d0-8495-fa824096a601",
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
                "id" : "205a3a7d-a1c5-4b68-a500-d1e7f8e1c879",
                "originalId" : "205a3a7d-a1c5-4b68-a500-d1e7f8e1c879",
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
                "id" : "88bff518-6850-4a17-85ae-62c2dc15e6af",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomOutCode",
                "label" : "momOutCode",
                "code" : "MomOutCode",
                "originalId" : "88bff518-6850-4a17-85ae-62c2dc15e6af",
                "bindingField" : "momOutCode",
                "bindingPath" : "momOutCode"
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
                "id" : "de27d2b0-7f2a-4f21-8155-c8492515dc47",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomPartNumber",
                "label" : "momPartNumber",
                "code" : "MomPartNumber",
                "originalId" : "de27d2b0-7f2a-4f21-8155-c8492515dc47",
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
                "id" : "c642cf8c-774c-455d-9e1a-f365dd69c9e2",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomPartName",
                "label" : "momPartName",
                "code" : "MomPartName",
                "originalId" : "c642cf8c-774c-455d-9e1a-f365dd69c9e2",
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
                "id" : "a54c533b-fc29-4700-8e17-044541ee0a7d",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomPartDrawingNumber",
                "label" : "momPartDrawingNumber",
                "code" : "MomPartDrawingNumber",
                "originalId" : "a54c533b-fc29-4700-8e17-044541ee0a7d",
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
                "id" : "fc715f9c-0a10-40db-99df-42776cf9cd67",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomMaterialQuality",
                "label" : "momMaterialQuality",
                "code" : "MomMaterialQuality",
                "originalId" : "fc715f9c-0a10-40db-99df-42776cf9cd67",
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
                "id" : "1563fea8-84a6-4d49-9419-9a1c43a08f1f",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomSpecifications",
                "label" : "momSpecifications",
                "code" : "MomSpecifications",
                "originalId" : "1563fea8-84a6-4d49-9419-9a1c43a08f1f",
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
                "id" : "696213a8-94e3-4db5-a7a2-e8d529275528",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomWeight",
                "label" : "momWeight",
                "code" : "MomWeight",
                "originalId" : "696213a8-94e3-4db5-a7a2-e8d529275528",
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
                "id" : "a5215cc9-dfc8-47db-9c81-a3592bbc2c09",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomNumber",
                "label" : "momNumber",
                "code" : "MomNumber",
                "originalId" : "a5215cc9-dfc8-47db-9c81-a3592bbc2c09",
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
                "id" : "219c9465-0959-476e-a75c-11047486e790",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBoxNo",
                "label" : "momBoxNo",
                "code" : "MomBoxNo",
                "originalId" : "219c9465-0959-476e-a75c-11047486e790",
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
                "id" : "55eb1675-e01b-48c5-a5cc-d3a1d2a75802",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomProcessRoute",
                "label" : "momProcessRoute",
                "code" : "MomProcessRoute",
                "originalId" : "55eb1675-e01b-48c5-a5cc-d3a1d2a75802",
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
                "id" : "545a01e9-468e-42ba-93bd-ccfe99a64662",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomGoodsAllocation",
                "label" : "momGoodsAllocation",
                "code" : "MomGoodsAllocation",
                "originalId" : "545a01e9-468e-42ba-93bd-ccfe99a64662",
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
                "id" : "ab6bbc45-6b85-4703-9cc2-d88cc73f96c8",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomReservoirArea",
                "label" : "momReservoirArea",
                "code" : "MomReservoirArea",
                "originalId" : "ab6bbc45-6b85-4703-9cc2-d88cc73f96c8",
                "bindingField" : "momReservoirArea",
                "bindingPath" : "momReservoirArea"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "入库时间",
                "id" : "a1050108-ea8f-446a-b785-0e2e68758fed",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomlnOrOutBoundTime",
                "label" : "momlnOrOutBoundTime",
                "code" : "MomlnOrOutBoundTime",
                "originalId" : "a1050108-ea8f-446a-b785-0e2e68758fed",
                "bindingField" : "momlnOrOutBoundTime",
                "bindingPath" : "momlnOrOutBoundTime"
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
                "id" : "29d1a9a7-f7e1-444f-a1a5-78d611f701ed",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "ChildId",
                "label" : "childId",
                "originalId" : "29d1a9a7-f7e1-444f-a1a5-78d611f701ed",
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
                "id" : "99eb4c31-3ae8-4475-bfb3-43823f448549",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomReturnNumber",
                "label" : "momReturnNumber",
                "originalId" : "99eb4c31-3ae8-4475-bfb3-43823f448549",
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
                "originalId" : "facf349f-d4bd-4115-a346-978379fdb243",
                "bindingPath" : "momReportLossesCode",
                "bindingField" : "momReportLossesCode",
                "label" : "momReportLossesCode",
                "name" : "报损编号",
                "id" : "facf349f-d4bd-4115-a346-978379fdb243",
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
                "originalId" : "0ac9a297-1e56-4e89-a5a0-d51c39e2017a",
                "bindingPath" : "momReportOverflowCode",
                "bindingField" : "momReportOverflowCode",
                "label" : "momReportOverflowCode",
                "name" : "报溢编号",
                "id" : "0ac9a297-1e56-4e89-a5a0-d51c39e2017a",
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
                "originalId" : "21c0bce4-f572-4a6f-b44b-8379adc93e07",
                "bindingPath" : "momTeamId",
                "bindingField" : "momTeamId",
                "label" : "momTeamId",
                "name" : "班组id",
                "id" : "21c0bce4-f572-4a6f-b44b-8379adc93e07",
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
                    "originalId" : "6fa65f42-b5e5-43da-af0b-d8d51753332e",
                    "bindingPath" : "momTeamId.momTeamId_ID",
                    "bindingField" : "momTeamId_MomTeamId_ID",
                    "label" : "momTeamId_ID",
                    "name" : "主键",
                    "id" : "6fa65f42-b5e5-43da-af0b-d8d51753332e",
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
                    "originalId" : "3adf46fd-8762-4431-931e-099ec1aedd9b",
                    "bindingPath" : "momTeamId.momTeamId_MomTeamName",
                    "bindingField" : "momTeamId_MomTeamId_MomTeamName",
                    "label" : "momTeamId_MomTeamName",
                    "name" : "班组名称",
                    "id" : "3adf46fd-8762-4431-931e-099ec1aedd9b",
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
                "id" : "49383225-9be5-4726-9688-896f35763854",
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
                "originalId" : "49383225-9be5-4726-9688-896f35763854",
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
                "id" : "b015f661-760b-437b-b732-51b32ef4a30a",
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
                "originalId" : "b015f661-760b-437b-b732-51b32ef4a30a",
                "code" : "MomPartDrawingNo"
              }, {
                "$type" : "ComplexField",
                "name" : "申请人",
                "id" : "f4ceda0a-fc19-423f-9f20-c262811f4931",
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
                    "id" : "638f4f68-0ae7-4e0f-9b81-d050c2a7129a",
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
                    "originalId" : "638f4f68-0ae7-4e0f-9b81-d050c2a7129a",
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
                    "id" : "fc446f04-7080-49af-a0d4-4199cf1ba03e",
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
                    "originalId" : "fc446f04-7080-49af-a0d4-4199cf1ba03e",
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
                    "id" : "3685f22f-cda9-4a9f-8e99-db6eb521a24f",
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
                    "originalId" : "3685f22f-cda9-4a9f-8e99-db6eb521a24f",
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
                "originalId" : "f4ceda0a-fc19-423f-9f20-c262811f4931",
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
                    "id" : "7f33ea68-e65a-4ace-a222-1ad324e84288",
                    "originalId" : "7f33ea68-e65a-4ace-a222-1ad324e84288",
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
                    "id" : "16018ab1-a14e-4c43-9737-b92778f3399b",
                    "originalId" : "16018ab1-a14e-4c43-9737-b92778f3399b",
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
                        "id" : "374bbb65-7bcc-411f-9589-93749233873d",
                        "originalId" : "374bbb65-7bcc-411f-9589-93749233873d",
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
                        "id" : "7456b4a3-00d8-4cb2-ae21-51078cc39ec4",
                        "originalId" : "7456b4a3-00d8-4cb2-ae21-51078cc39ec4",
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
                        "id" : "69c75b24-8f80-42b7-8ec9-e8d74a026316",
                        "originalId" : "69c75b24-8f80-42b7-8ec9-e8d74a026316",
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
                        "id" : "6a983eb2-070d-4515-b05e-57d74a8c84a6",
                        "originalId" : "6a983eb2-070d-4515-b05e-57d74a8c84a6",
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
                        "id" : "f9fff7d3-98b3-4248-b775-e7f8fe73101c",
                        "originalId" : "f9fff7d3-98b3-4248-b775-e7f8fe73101c",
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
                        "id" : "653cf883-b6a7-48ec-9448-f7f45c886557",
                        "originalId" : "653cf883-b6a7-48ec-9448-f7f45c886557",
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
                        "id" : "d4d507a1-12fc-4712-8012-803beb384c26",
                        "originalId" : "d4d507a1-12fc-4712-8012-803beb384c26",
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
                        "id" : "86e99b4a-9d05-4b26-aed4-0d4cdb853d3d",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 255,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomPartList.MomPartList_RouteLine",
                        "label" : "momPartList_RouteLine",
                        "code" : "RouteLine",
                        "originalId" : "86e99b4a-9d05-4b26-aed4-0d4cdb853d3d",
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
                        "id" : "45789db4-e226-47f9-8639-f084e757fda6",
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
                        "originalId" : "45789db4-e226-47f9-8639-f084e757fda6",
                        "code" : "SsbjGuid"
                      } ],
                      "primary" : "momPartList",
                      "entities" : [ ],
                      "displayName" : "零件清单实体",
                      "name" : "DgFgmComponent6bc3"
                    },
                    "path" : "MomPartList",
                    "id" : "73bf33f7-5401-4a24-b872-f2483187ab77",
                    "originalId" : "73bf33f7-5401-4a24-b872-f2483187ab77",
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
                    "id" : "4ac438d9-66e4-4b07-a6e2-24ba1058a7c3",
                    "originalId" : "4ac438d9-66e4-4b07-a6e2-24ba1058a7c3",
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
                        "id" : "bd057a02-d570-426a-bfeb-b72f11ffc627",
                        "originalId" : "bd057a02-d570-426a-bfeb-b72f11ffc627",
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
                        "id" : "5927fed8-1adc-4373-afd1-b1bddf986fec",
                        "originalId" : "5927fed8-1adc-4373-afd1-b1bddf986fec",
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
                        "id" : "30dd606a-ad12-4f8d-b04e-e19876499cce",
                        "originalId" : "30dd606a-ad12-4f8d-b04e-e19876499cce",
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
                        "id" : "b64f51be-865d-465b-98c7-01eb98b63da9",
                        "originalId" : "b64f51be-865d-465b-98c7-01eb98b63da9",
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
                        "id" : "c39d9701-50df-4e57-8f7e-692d4348758d",
                        "originalId" : "c39d9701-50df-4e57-8f7e-692d4348758d",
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
                        "id" : "44fe3400-f22f-47e4-b874-92ec33385dee",
                        "originalId" : "44fe3400-f22f-47e4-b874-92ec33385dee",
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
                        "id" : "86d1dcbd-a782-47c1-8908-dc4eb4e8ce29",
                        "originalId" : "86d1dcbd-a782-47c1-8908-dc4eb4e8ce29",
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
                        "id" : "96c38b74-096d-4231-8ed1-189e23231e75",
                        "originalId" : "96c38b74-096d-4231-8ed1-189e23231e75",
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
                        "id" : "7d58720c-fef7-4006-9cdd-eed215fc9b95",
                        "originalId" : "7d58720c-fef7-4006-9cdd-eed215fc9b95",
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
                        "id" : "52909fac-a61b-44c7-8345-2f7d20a4e29e",
                        "originalId" : "52909fac-a61b-44c7-8345-2f7d20a4e29e",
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
                        "id" : "45a4f5b5-8a14-4e21-a1bc-407b69dcda52",
                        "originalId" : "45a4f5b5-8a14-4e21-a1bc-407b69dcda52",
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
                    "id" : "bb45b70f-cb58-4115-aebf-d040ae63dd4b",
                    "originalId" : "bb45b70f-cb58-4115-aebf-d040ae63dd4b",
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
                        "id" : "b130c452-174a-4045-b82a-2ed7bf1414dd",
                        "originalId" : "b130c452-174a-4045-b82a-2ed7bf1414dd",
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
                        "id" : "05476e35-72fc-4d7b-8609-b2f623343ebb",
                        "originalId" : "05476e35-72fc-4d7b-8609-b2f623343ebb",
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
                        "id" : "7077f4cd-82a1-46db-9e1b-64b89cd6531f",
                        "originalId" : "7077f4cd-82a1-46db-9e1b-64b89cd6531f",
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
                        "id" : "d385a010-f869-4a70-a592-95a133cb1c07",
                        "originalId" : "d385a010-f869-4a70-a592-95a133cb1c07",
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
                        "id" : "fe674fca-4415-47ba-a364-a1d03e12a12a",
                        "originalId" : "fe674fca-4415-47ba-a364-a1d03e12a12a",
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
                        "id" : "6d2f9b06-371c-4767-9470-4ba44ef6f14b",
                        "originalId" : "6d2f9b06-371c-4767-9470-4ba44ef6f14b",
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
                        "id" : "651c54c1-ef5c-4138-99ec-f69b3b82aa7e",
                        "originalId" : "651c54c1-ef5c-4138-99ec-f69b3b82aa7e",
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
                        "id" : "d24c77dd-1375-4962-ad2d-3d6b66535713",
                        "originalId" : "d24c77dd-1375-4962-ad2d-3d6b66535713",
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
                        "id" : "0a7a9e82-6a89-4797-9876-22b469d0bcc0",
                        "originalId" : "0a7a9e82-6a89-4797-9876-22b469d0bcc0",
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
                        "id" : "0b2b5e74-a71a-446d-bcfd-fb984d8d9a2d",
                        "originalId" : "0b2b5e74-a71a-446d-bcfd-fb984d8d9a2d",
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
                    "id" : "4aafd71b-342f-4436-a870-c828c08bcefc",
                    "originalId" : "4aafd71b-342f-4436-a870-c828c08bcefc",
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
                    "id" : "52325700-9d0b-4704-b0df-5f41eacc8b24",
                    "originalId" : "52325700-9d0b-4704-b0df-5f41eacc8b24",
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
                    "id" : "d527ab15-95d6-4cd2-92da-a8535c20b64d",
                    "originalId" : "d527ab15-95d6-4cd2-92da-a8535c20b64d",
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
                    "id" : "376189a1-f215-4694-89d2-614aaa6a810d",
                    "originalId" : "376189a1-f215-4694-89d2-614aaa6a810d",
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
                    "id" : "3c58fa96-bf29-4adb-9ed6-cffc138b19f2",
                    "originalId" : "3c58fa96-bf29-4adb-9ed6-cffc138b19f2",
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
                        "id" : "a2ba56e3-cbd0-415b-b9b5-2dd85c02e3d8",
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
                        "id" : "a2ba56e3-1961-459e-8e08-c613ea144d1c",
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
                        "id" : "a2ba56e3-db7d-4441-a911-2d11ca7e8a44",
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
                        "id" : "a2ba56e3-495b-4f29-a8fa-30644dd72fe6",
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
                        "id" : "a2ba56e3-a671-4a90-82ba-273972ffa1ab",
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
                        "id" : "a2ba56e3-bc80-478d-a669-a4728588686c",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomCreateEdit.LastChangedById",
                        "originalId" : "5001a33f-bc80-478d-a669-a4728588686c"
                      } ],
                      "name" : "AdministrativeInfoA2bA",
                      "displayName" : "更新信息"
                    },
                    "path" : "MomCreateEdit",
                    "id" : "a2ba56e3-6e9d-4233-b074-b91802e692c9",
                    "originalId" : "a2ba56e3-6e9d-4233-b074-b91802e692c9",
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
                    "id" : "22af387f-938a-4e3f-8ec2-ffa06a71672c",
                    "originalId" : "22af387f-938a-4e3f-8ec2-ffa06a71672c",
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
                    "id" : "d7196a88-15cc-4e9a-899d-d7e80e8d955d",
                    "originalId" : "d7196a88-15cc-4e9a-899d-d7e80e8d955d",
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
                    "id" : "41b169ff-cd1a-45d4-bd60-05ef06f74956",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomFlag",
                    "label" : "momFlag",
                    "originalId" : "41b169ff-cd1a-45d4-bd60-05ef06f74956",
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
                    "id" : "c4723e9e-d874-4520-98e3-4c52438009ae",
                    "originalId" : "c4723e9e-d874-4520-98e3-4c52438009ae",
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
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "multiLanguage" : false,
                    "readonly" : false,
                    "name" : "可退库数量",
                    "id" : "97697f9f-df42-4922-b68b-ce6b681e70f8",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 18,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 2
                    },
                    "path" : "ReturnableInventoryQuantity",
                    "label" : "returnableInventoryQuantity",
                    "originalId" : "97697f9f-df42-4922-b68b-ce6b681e70f8",
                    "code" : "ReturnableInventoryQuantity",
                    "bindingField" : "returnableInventoryQuantity",
                    "bindingPath" : "returnableInventoryQuantity"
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
                    "id" : "6a841524-562b-47a8-9afd-d51cc617b32a",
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
                    "originalId" : "6a841524-562b-47a8-9afd-d51cc617b32a",
                    "code" : "MomMaterialCode"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "EnumField"
                    },
                    "name" : "发放状态",
                    "id" : "312189eb-6534-4258-988c-c4e669ce2bac",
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
                    "code" : "MomDistributionStatus",
                    "label" : "momDistributionStatus",
                    "originalId" : "312189eb-6534-4258-988c-c4e669ce2bac",
                    "bindingField" : "momDistributionStatus",
                    "bindingPath" : "momDistributionStatus"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "name" : "申请数量",
                    "id" : "9e78b7d9-0ecd-4cf9-9e42-a310ab7759f0",
                    "type" : {
                      "$type" : "NumericType",
                      "displayName" : "数字",
                      "length" : 18,
                      "name" : "Number",
                      "precision" : 2
                    },
                    "path" : "MomApplyNumber",
                    "code" : "MomApplyNumber",
                    "label" : "momApplyNumber",
                    "originalId" : "9e78b7d9-0ecd-4cf9-9e42-a310ab7759f0",
                    "bindingField" : "momApplyNumber",
                    "bindingPath" : "momApplyNumber"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "报表ID",
                    "id" : "7655d9b3-5604-4b9b-8a8c-7e6603992422",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomBBID",
                    "code" : "MomBBID",
                    "label" : "momBBID",
                    "originalId" : "7655d9b3-5604-4b9b-8a8c-7e6603992422",
                    "bindingField" : "momBBID",
                    "bindingPath" : "momBBID"
                  } ],
                  "primary" : "id",
                  "entities" : [ ],
                  "displayName" : "零件出入库明细",
                  "name" : "DGMOMLJCRKMXSYM"
                },
                "id" : "ea162205-aecf-417b-9d8f-48a2129127b6",
                "label" : "dgmomljcrkmxsyms",
                "code" : "DGMOMLJCRKMXSYM",
                "name" : "零件出入库明细"
              } ],
              "displayName" : "零件出入库",
              "name" : "DGMOMLJCRKSYM"
            },
            "id" : "b81883af-b311-45fa-82aa-6791613163f1",
            "label" : "dgmomljcrksyms",
            "code" : "DGMOMLJCRKSYM",
            "name" : "零件出入库"
          } ],
          "code" : "LJCKTAB_frm",
          "name" : "零件出库_frm"
        } ],
        "states" : [ ],
        "contents" : [ ],
        "stateMachines" : [ {
          "id" : "LJCKTAB_state_machine",
          "name" : "零件出库_frm",
          "uri" : "94392e93-c0ff-4975-a900-cfbe2997f3f6",
          "code" : "LJCKTAB_frm",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMLJEJKLJCRK.DGMOMGLFGMLJEJKLJCRK.Front"
        } ],
        "viewmodels" : [ {
          "id" : "root-viewmodel",
          "code" : "root-viewmodel",
          "name" : "零件出入库",
          "fields" : [ ],
          "stateMachine" : "LJCKTAB_state_machine",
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
            "id" : "dff793a0-05ac-4244-962c-8c8901a7b54b",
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
              "value" : "modalcontainer_3328",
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
            "id" : "6743e347-0aaf-4bb9-bf90-baa735706b63",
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
              "value" : "modalcontainer_3328",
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
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "4e1f2705-17ba-4da1-92b1-8a58a5792848",
            "code" : "rootviewmodelmymethodCK1",
            "name" : "选择单条数据1",
            "params" : [ {
              "name" : "method",
              "shownName" : "method",
              "value" : "rootviewmodelopenDialog2",
              "defaultValue" : null
            } ],
            "handlerName" : "mymethodCK",
            "cmpId" : "8d00a4c9-8dcf-43b8-b995-509a1f5d2f28",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "0d837de7-a041-4d05-849d-c9f9bcbbd1da",
            "code" : "rootviewmodeltoolBarItemClickCK1",
            "name" : "复制点击事件1",
            "params" : [ {
              "name" : "value",
              "shownName" : "value",
              "value" : "{DATA~/#{data-grid-component}/momDocumentState}",
              "defaultValue" : null
            } ],
            "handlerName" : "toolBarItemClickCK",
            "cmpId" : "8d00a4c9-8dcf-43b8-b995-509a1f5d2f28",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "1318c5a2-1934-404b-8306-a34b987fa69d",
            "code" : "rootviewmodelmymethodCK2",
            "name" : "选择单条数据2",
            "params" : [ {
              "name" : "method",
              "shownName" : "method",
              "value" : "rootviewmodelopenDialog4",
              "defaultValue" : null
            } ],
            "handlerName" : "mymethodCK",
            "cmpId" : "8d00a4c9-8dcf-43b8-b995-509a1f5d2f28",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "e843515d-3f70-4da9-9b98-ec112e99c621",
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
              "value" : "modalcontainer_3328",
              "defaultValue" : null
            }, {
              "name" : "params",
              "shownName" : "传递给弹框的表单变量",
              "value" : "{\"id\":\"{DATA~/#{data-grid-component}/id}\",\"action\":\"rootviewmodelcopyck1\"}",
              "defaultValue" : null
            } ],
            "handlerName" : "openDialog",
            "cmpId" : "622b5a66-ea4e-4b29-a9ba-7fa59622aafa",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "3622e741-f0da-4b72-b773-5d9ee12c095b",
            "code" : "rootviewmodelopenDialog4",
            "name" : "弹出窗口4",
            "params" : [ {
              "name" : "config",
              "shownName" : "模态框配置",
              "value" : "{\"width\":\"1200\",\"height\":\"800\",\"cancelChanges\":true,\"title\":\"出库退库\"}",
              "defaultValue" : null
            }, {
              "name" : "modalId",
              "shownName" : "模态框内的组件",
              "value" : "modalcontainer_5782",
              "defaultValue" : null
            }, {
              "name" : "params",
              "shownName" : "传递给弹框的表单变量",
              "value" : "{\"id\":\"{DATA~/#{data-grid-component}/id}\",\"action\":\"rootviewmodelreturnadd1\"}",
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
            "id" : "7731cc9b-4b84-4485-9b70-58720373b1a1",
            "fieldName" : "momWarehouseId_MomWarehouseId_MomWarehouseName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "出库仓库"
            }
          }, {
            "type" : "Form",
            "id" : "8df074cb-90d9-4574-a9ff-bd3d30a3ee64",
            "fieldName" : "momDocumentTime",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "8f643978-1fe1-405a-9b7d-9c5b981e98a5",
            "fieldName" : "momProductionPlan_MomProductionPlan_momJobNumber",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "b0492c93-0e8d-4e91-afe7-1799cf0c4d56",
            "fieldName" : "momProductionPlan_MomProductionPlan_momPartsDrawingNumber",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "e79daf77-9a1a-4983-a630-6b16ccdcc78d",
            "fieldName" : "momProductionPlan_MomProductionPlan_momPartsDrawingName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "620964b3-71b7-46d0-8495-fa824096a601",
            "fieldName" : "momDocumentState",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "change",
            "fieldSchema" : {
              "type" : {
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
                  "value" : "4",
                  "name" : "待入库"
                } ]
              }
            }
          }, {
            "type" : "Form",
            "id" : "88bff518-6850-4a17-85ae-62c2dc15e6af",
            "fieldName" : "momOutCode",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "单据编号"
            }
          }, {
            "type" : "Form",
            "id" : "de27d2b0-7f2a-4f21-8155-c8492515dc47",
            "fieldName" : "momPartNumber",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "c642cf8c-774c-455d-9e1a-f365dd69c9e2",
            "fieldName" : "momPartName",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "a54c533b-fc29-4700-8e17-044541ee0a7d",
            "fieldName" : "momPartDrawingNumber",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "fc715f9c-0a10-40db-99df-42776cf9cd67",
            "fieldName" : "momMaterialQuality",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "1563fea8-84a6-4d49-9419-9a1c43a08f1f",
            "fieldName" : "momSpecifications",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "696213a8-94e3-4db5-a7a2-e8d529275528",
            "fieldName" : "momWeight",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "a5215cc9-dfc8-47db-9c81-a3592bbc2c09",
            "fieldName" : "momNumber",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "出库数量"
            }
          }, {
            "type" : "Form",
            "id" : "545a01e9-468e-42ba-93bd-ccfe99a64662",
            "fieldName" : "momGoodsAllocation",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "出库货位"
            }
          }, {
            "type" : "Form",
            "id" : "338eaacc-0044-4891-bb5e-43c2c4ec0fc0",
            "fieldName" : "momNotes",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "29bb4aa5-338c-4f38-a101-bab05e303459",
            "fieldName" : "momHandledBy_MomHandledBy_Name",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "a1050108-ea8f-446a-b785-0e2e68758fed",
            "fieldName" : "momlnOrOutBoundTime",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "出库时间"
            }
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
            "id" : "1982a319-057e-4c99-bd0e-8ab8cdbeb087",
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
              "value" : "modalcontainer_6126",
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
            "pageSize" : 10,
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
                  "id" : "e66bcd31-7369-45d9-a8e5-d2b03e20c911",
                  "labelCode" : "ID",
                  "code" : "ID",
                  "name" : "主键",
                  "control" : {
                    "id" : "e66bcd31-7369-45d9-a8e5-d2b03e20c911",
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
                  "id" : "784c25a6-9b6a-4422-b55e-ecaaf7212c55",
                  "labelCode" : "Version",
                  "code" : "Version",
                  "name" : "版本",
                  "control" : {
                    "id" : "784c25a6-9b6a-4422-b55e-ecaaf7212c55",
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
                  "id" : "897977c2-45f5-4a38-afab-94dfe5d3d8c3",
                  "labelCode" : "MomCode",
                  "code" : "MomCode",
                  "name" : "单据编号",
                  "control" : {
                    "id" : "897977c2-45f5-4a38-afab-94dfe5d3d8c3",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "e3abbf41-c3be-4ff2-b28c-8e0f2e516557",
                  "labelCode" : "MomManufacturers",
                  "code" : "MomManufacturers",
                  "name" : "厂商",
                  "control" : {
                    "id" : "e3abbf41-c3be-4ff2-b28c-8e0f2e516557",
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
                  "id" : "73316e43-5b2c-4e73-92ea-b9a94d3d9e4e",
                  "labelCode" : "MomWarehouseId.MomWarehouseId_ID",
                  "code" : "ID",
                  "name" : "主键",
                  "control" : {
                    "id" : "73316e43-5b2c-4e73-92ea-b9a94d3d9e4e",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "7731cc9b-4b84-4485-9b70-58720373b1a1",
                  "labelCode" : "MomWarehouseId.MomWarehouseId_MomWarehouseName",
                  "code" : "MomWarehouseName",
                  "name" : "出库仓库",
                  "control" : {
                    "id" : "7731cc9b-4b84-4485-9b70-58720373b1a1",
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
                    "displayFields" : ""
                  }
                }, {
                  "id" : "3570dce1-f5d0-419f-983e-87f1ae1f9f0d",
                  "labelCode" : "MomWarehouseId.MomWarehouseId_MomWarehouseCode",
                  "code" : "MomWarehouseCode",
                  "name" : "仓库编码",
                  "control" : {
                    "id" : "3570dce1-f5d0-419f-983e-87f1ae1f9f0d",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "8a95cf0c-4660-444f-8f8a-859cf08b393d",
                  "labelCode" : "MomWarehouseId.MomWarehouseId_MomWarehouseHead",
                  "code" : "MomWarehouseHead",
                  "name" : "仓库负责人",
                  "control" : {
                    "id" : "8a95cf0c-4660-444f-8f8a-859cf08b393d",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "2551dd5f-5c73-4fa5-837b-0064e43dc692",
                  "labelCode" : "MomWarehouseId.MomWarehouseId_MomAffiliatedFactory",
                  "code" : "MomAffiliatedFactory",
                  "name" : "所属工厂",
                  "control" : {
                    "id" : "2551dd5f-5c73-4fa5-837b-0064e43dc692",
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
                  "id" : "faac5205-cee9-403b-9404-9a1ea1aee9be",
                  "labelCode" : "MomWarehouseId.MomWarehouseId_MomWarehouseHead_ID",
                  "code" : "ID(MomWarehouseHead)",
                  "name" : "ID",
                  "control" : {
                    "id" : "faac5205-cee9-403b-9404-9a1ea1aee9be",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "7650987d-8674-4e8d-af67-2e3477388ced",
                  "labelCode" : "MomWarehouseId.MomWarehouseId_MomWarehouseHead_Name",
                  "code" : "Name(MomWarehouseHead)",
                  "name" : "名称",
                  "control" : {
                    "id" : "7650987d-8674-4e8d-af67-2e3477388ced",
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
                  "id" : "feb04bd3-5fb5-4e3e-838e-9b53644f0404",
                  "labelCode" : "MomWarehouseId.MomWarehouseId_MomAffiliatedFactory_ID",
                  "code" : "ID(MomAffiliatedFactory)",
                  "name" : "主键",
                  "control" : {
                    "id" : "feb04bd3-5fb5-4e3e-838e-9b53644f0404",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "55ddf7c2-8d13-45a0-940e-b1b8eaf6b625",
                  "labelCode" : "MomWarehouseId.MomWarehouseId_MomAffiliatedFactory_MomFactoryName",
                  "code" : "MomFactoryName(MomAffiliatedFactory)",
                  "name" : "工厂名称",
                  "control" : {
                    "id" : "55ddf7c2-8d13-45a0-940e-b1b8eaf6b625",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "05019912-ae3a-45e6-80e8-514173760800",
                  "labelCode" : "MomWarehouseId.MomWarehouseId_Workshopld",
                  "code" : "Workshopld",
                  "name" : "数据所属车间",
                  "control" : {
                    "id" : "05019912-ae3a-45e6-80e8-514173760800",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "8df074cb-90d9-4574-a9ff-bd3d30a3ee64",
                  "labelCode" : "MomDocumentTime",
                  "code" : "MomDocumentTime",
                  "name" : "单据时间",
                  "control" : {
                    "id" : "8df074cb-90d9-4574-a9ff-bd3d30a3ee64",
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
                    "className" : ""
                  }
                }, {
                  "id" : "8f643978-1fe1-405a-9b7d-9c5b981e98a5",
                  "labelCode" : "MomProductionPlan.MomProductionPlan_momJobNumber",
                  "code" : "momJobNumber",
                  "name" : "工号",
                  "control" : {
                    "id" : "8f643978-1fe1-405a-9b7d-9c5b981e98a5",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "b0492c93-0e8d-4e91-afe7-1799cf0c4d56",
                  "labelCode" : "MomProductionPlan.MomProductionPlan_momPartsDrawingNumber",
                  "code" : "momPartsDrawingNumber",
                  "name" : "部件图号",
                  "control" : {
                    "id" : "b0492c93-0e8d-4e91-afe7-1799cf0c4d56",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "e79daf77-9a1a-4983-a630-6b16ccdcc78d",
                  "labelCode" : "MomProductionPlan.MomProductionPlan_momPartsDrawingName",
                  "code" : "momPartsDrawingName",
                  "name" : "零件图号",
                  "control" : {
                    "id" : "e79daf77-9a1a-4983-a630-6b16ccdcc78d",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "758782d2-d9d3-46bb-8e6b-b84663bce99c",
                  "labelCode" : "MomProductionPlan.MomProductionPlan_ID",
                  "code" : "ID",
                  "name" : "主键",
                  "control" : {
                    "id" : "758782d2-d9d3-46bb-8e6b-b84663bce99c",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "421fc487-47dd-42ed-998b-cb8214f8c335",
                  "labelCode" : "MomDataState",
                  "code" : "MomDataState",
                  "name" : "数据状态(0:有效，1:无效)",
                  "control" : {
                    "id" : "421fc487-47dd-42ed-998b-cb8214f8c335",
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
                  "id" : "996617f2-cbd0-415b-b9b5-2dd85c02e3d8",
                  "labelCode" : "MomCreateEdit.CreatedBy",
                  "code" : "CreatedBy",
                  "name" : "创建人",
                  "control" : {
                    "id" : "996617f2-cbd0-415b-b9b5-2dd85c02e3d8",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "996617f2-1961-459e-8e08-c613ea144d1c",
                  "labelCode" : "MomCreateEdit.CreatedOn",
                  "code" : "CreatedOn",
                  "name" : "创建时间",
                  "control" : {
                    "id" : "996617f2-1961-459e-8e08-c613ea144d1c",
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
                  "id" : "996617f2-db7d-4441-a911-2d11ca7e8a44",
                  "labelCode" : "MomCreateEdit.LastChangedBy",
                  "code" : "LastChangedBy",
                  "name" : "最后修改人",
                  "control" : {
                    "id" : "996617f2-db7d-4441-a911-2d11ca7e8a44",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "996617f2-495b-4f29-a8fa-30644dd72fe6",
                  "labelCode" : "MomCreateEdit.LastChangedOn",
                  "code" : "LastChangedOn",
                  "name" : "最后修改时间",
                  "control" : {
                    "id" : "996617f2-495b-4f29-a8fa-30644dd72fe6",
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
                  "id" : "205a3a7d-a1c5-4b68-a500-d1e7f8e1c879",
                  "labelCode" : "MomTotalNumber",
                  "code" : "MomTotalNumber",
                  "name" : "库存总数",
                  "control" : {
                    "id" : "205a3a7d-a1c5-4b68-a500-d1e7f8e1c879",
                    "controltype" : "number",
                    "require" : false,
                    "className" : "",
                    "textAlign" : "left",
                    "precision" : 0,
                    "isBigNumber" : false
                  }
                }, {
                  "id" : "a54c533b-fc29-4700-8e17-044541ee0a7d",
                  "labelCode" : "MomPartDrawingNumber",
                  "code" : "MomPartDrawingNumber",
                  "name" : "零件图号",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "a54c533b-fc29-4700-8e17-044541ee0a7d",
                    "controltype" : "text",
                    "require" : false,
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
                    },
                    "className" : ""
                  }
                }, {
                  "id" : "88bff518-6850-4a17-85ae-62c2dc15e6af",
                  "labelCode" : "MomOutCode",
                  "code" : "MomOutCode",
                  "name" : "出库单据编号",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "88bff518-6850-4a17-85ae-62c2dc15e6af",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "620964b3-71b7-46d0-8495-fa824096a601",
                  "labelCode" : "MomDocumentState",
                  "code" : "MomDocumentState",
                  "name" : "单据状态",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "620964b3-71b7-46d0-8495-fa824096a601",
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
                  "id" : "1563fea8-84a6-4d49-9419-9a1c43a08f1f",
                  "labelCode" : "MomSpecifications",
                  "code" : "MomSpecifications",
                  "name" : "规格",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "1563fea8-84a6-4d49-9419-9a1c43a08f1f",
                    "controltype" : "text",
                    "require" : false
                  }
                }, {
                  "id" : "c642cf8c-774c-455d-9e1a-f365dd69c9e2",
                  "labelCode" : "MomPartName",
                  "code" : "MomPartName",
                  "name" : "零件名称",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "c642cf8c-774c-455d-9e1a-f365dd69c9e2",
                    "controltype" : "text",
                    "require" : false,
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
                } ],
                "presetFieldConfigs" : [ {
                  "id" : "88bff518-6850-4a17-85ae-62c2dc15e6af",
                  "labelCode" : "MomOutCode",
                  "code" : "MomOutCode",
                  "name" : "出库单据编号",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "88bff518-6850-4a17-85ae-62c2dc15e6af",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "8f643978-1fe1-405a-9b7d-9c5b981e98a5",
                  "labelCode" : "MomProductionPlan.MomProductionPlan_momJobNumber",
                  "code" : "momJobNumber",
                  "name" : "工号",
                  "control" : {
                    "id" : "8f643978-1fe1-405a-9b7d-9c5b981e98a5",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "b0492c93-0e8d-4e91-afe7-1799cf0c4d56",
                  "labelCode" : "MomProductionPlan.MomProductionPlan_momPartsDrawingNumber",
                  "code" : "momPartsDrawingNumber",
                  "name" : "部件图号",
                  "control" : {
                    "id" : "b0492c93-0e8d-4e91-afe7-1799cf0c4d56",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "8df074cb-90d9-4574-a9ff-bd3d30a3ee64",
                  "labelCode" : "MomDocumentTime",
                  "code" : "MomDocumentTime",
                  "name" : "单据时间",
                  "control" : {
                    "id" : "8df074cb-90d9-4574-a9ff-bd3d30a3ee64",
                    "controltype" : "date-time",
                    "require" : false,
                    "enableCustomFormat" : true,
                    "format" : "yyyy-MM-dd HH:mm:ss",
                    "returnFormat" : "yyyy-MM-dd HH:mm:ss",
                    "className" : ""
                  }
                }, {
                  "id" : "7731cc9b-4b84-4485-9b70-58720373b1a1",
                  "labelCode" : "MomWarehouseId.MomWarehouseId_MomWarehouseName",
                  "code" : "MomWarehouseName",
                  "name" : "出库仓库",
                  "control" : {
                    "id" : "7731cc9b-4b84-4485-9b70-58720373b1a1",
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
                    "displayFields" : ""
                  }
                }, {
                  "id" : "a54c533b-fc29-4700-8e17-044541ee0a7d",
                  "labelCode" : "MomPartDrawingNumber",
                  "code" : "MomPartDrawingNumber",
                  "name" : "零件图号",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "a54c533b-fc29-4700-8e17-044541ee0a7d",
                    "controltype" : "text",
                    "require" : false,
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
                    },
                    "className" : ""
                  }
                }, {
                  "id" : "c642cf8c-774c-455d-9e1a-f365dd69c9e2",
                  "labelCode" : "MomPartName",
                  "code" : "MomPartName",
                  "name" : "零件名称",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "c642cf8c-774c-455d-9e1a-f365dd69c9e2",
                    "controltype" : "text",
                    "require" : false,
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
                  "id" : "1563fea8-84a6-4d49-9419-9a1c43a08f1f",
                  "labelCode" : "MomSpecifications",
                  "code" : "MomSpecifications",
                  "name" : "规格",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "1563fea8-84a6-4d49-9419-9a1c43a08f1f",
                    "controltype" : "text",
                    "require" : false
                  }
                } ],
                "formId" : "LJCKTAB",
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
                    "html" : "<span class=\"f-title-icon f-text-orna-manage\"><i class=\"f-icon f-icon-page-title-administer\"></i></span><h4 class=\"f-title-text\">{{'title'|lang:lang:'零件出库'}}</h4>"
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
                    "id" : "button-view",
                    "type" : "ToolBarItem",
                    "appearance" : {
                      "class" : "btn-primary"
                    },
                    "disable" : "!viewModel.stateMachine['canView']",
                    "text" : "复制",
                    "visible" : true,
                    "click" : "rootviewmodeltoolBarItemClickCK1",
                    "items" : [ ],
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
                    "click" : "rootviewmodelmymethodCK1",
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null,
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true
                  }, {
                    "id" : "toolBarItem-qthj",
                    "type" : "ToolBarItem",
                    "appearance" : {
                      "class" : "btn-primary"
                    },
                    "disable" : false,
                    "text" : "退库",
                    "items" : [ ],
                    "visible" : true,
                    "click" : "rootviewmodelmymethodCK2",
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
                "id" : "modalcontainer_6126",
                "type" : "ModalContainer",
                "appearance" : null,
                "visible" : true,
                "contentType" : "form",
                "externalCmp" : "PartOuthistory-3q3b-component",
                "url" : null,
                "useIsolateJs" : false,
                "component" : "PartOuthistory-3q3b-component-PartOuthistory-root-component"
              }, {
                "id" : "data-grid-component-ref",
                "type" : "ComponentRef",
                "component" : "data-grid-component",
                "visible" : true
              }, {
                "id" : "modalcontainer_3328",
                "type" : "ModalContainer",
                "appearance" : null,
                "visible" : true,
                "contentType" : "form",
                "externalCmp" : "LJCKWH-0uzv-component",
                "url" : null,
                "useIsolateJs" : false,
                "component" : "LJCKWH-0uzv-component-LJCKWH-root-component"
              }, {
                "id" : "modalcontainer_5782",
                "type" : "ModalContainer",
                "appearance" : null,
                "visible" : true,
                "contentType" : "form",
                "externalCmp" : "LJTKWH-b9tu-component",
                "url" : null,
                "useIsolateJs" : true,
                "component" : "LJTKWH-b9tu-component-LJTKWH-root-component"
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
                "class" : "f-component-grid",
                "style" : "padding-bottom:80px"
              },
              "size" : null,
              "dataSource" : "dgmomljcrksyms",
              "fields" : [ {
                "id" : "momOutCode_88bff518_n9ly",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "单据编号",
                "binding" : {
                  "type" : "Form",
                  "path" : "momOutCode",
                  "field" : "88bff518-6850-4a17-85ae-62c2dc15e6af",
                  "fullPath" : "MomOutCode"
                },
                "appearance" : null,
                "size" : {
                  "width" : 150
                },
                "readonly" : false,
                "dataField" : "momOutCode",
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
                "id" : "momDocumentTime_8df074cb_gcle",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "单据时间",
                "captionTemplate" : null,
                "dataField" : "momDocumentTime",
                "dataType" : "datetime",
                "binding" : {
                  "type" : "Form",
                  "path" : "momDocumentTime",
                  "field" : "8df074cb-90d9-4574-a9ff-bd3d30a3ee64",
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
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momWarehouseId_MomWarehouseId_MomWarehouseName_7731cc9b_kfis",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "出库仓库",
                "captionTemplate" : null,
                "dataField" : "momWarehouseId.momWarehouseId_MomWarehouseName",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momWarehouseId_MomWarehouseId_MomWarehouseName",
                  "field" : "7731cc9b-4b84-4485-9b70-58720373b1a1",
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
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momDocumentState_620964b3_b86u",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "单据状态",
                "captionTemplate" : null,
                "dataField" : "momDocumentState",
                "dataType" : "enum",
                "binding" : {
                  "type" : "Form",
                  "path" : "momDocumentState",
                  "field" : "620964b3-71b7-46d0-8495-fa824096a601",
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
                  "value" : "4",
                  "name" : "待入库"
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
                "styler" : "(value, rowData, rowIndex) => {\r\n    if (value == '2') {\r\n        return {\r\n            style: {\r\n                color: 'red',\r\n                fontWeight: 800\r\n            }\r\n        };\r\n    } else if (value == '0') {\r\n       return {\r\n            style: {\r\n                color: '#67c23a',\r\n                fontWeight: 800\r\n            }\r\n        }; \r\n    }else {\r\n        return {\r\n            style: {\r\n                color: '#2d2f33',\r\n                fontWeight: 800\r\n            }\r\n        };\r\n    }\r\n}",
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
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momProductionPlan_MomProductionPlan_momJobNumber_8f643978_4rzc",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "工号",
                "captionTemplate" : null,
                "dataField" : "momProductionPlan.momProductionPlan_momJobNumber",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momProductionPlan_MomProductionPlan_momJobNumber",
                  "field" : "8f643978-1fe1-405a-9b7d-9c5b981e98a5",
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
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momProductionPlan_MomProductionPlan_momPartsDrawingName_e79daf77_gvoh",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "部件名称",
                "captionTemplate" : null,
                "dataField" : "momProductionPlan.momProductionPlan_momPartsDrawingName",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momProductionPlan_MomProductionPlan_momPartsDrawingName",
                  "field" : "e79daf77-9a1a-4983-a630-6b16ccdcc78d",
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
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momProductionPlan_MomProductionPlan_momPartsDrawingNumber_b0492c93_jo7v",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "部件图号",
                "captionTemplate" : null,
                "dataField" : "momProductionPlan.momProductionPlan_momPartsDrawingNumber",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momProductionPlan_MomProductionPlan_momPartsDrawingNumber",
                  "field" : "b0492c93-0e8d-4e91-afe7-1799cf0c4d56",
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
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momPartNumber_de27d2b0_qfr6",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "零件编号",
                "binding" : {
                  "type" : "Form",
                  "path" : "momPartNumber",
                  "field" : "de27d2b0-7f2a-4f21-8155-c8492515dc47",
                  "fullPath" : "MomPartNumber"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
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
                "id" : "momPartName_c642cf8c_nc9v",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "零件名称",
                "binding" : {
                  "type" : "Form",
                  "path" : "momPartName",
                  "field" : "c642cf8c-774c-455d-9e1a-f365dd69c9e2",
                  "fullPath" : "MomPartName"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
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
                "id" : "momPartDrawingNumber_a54c533b_rq2n",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "零件图号",
                "binding" : {
                  "type" : "Form",
                  "path" : "momPartDrawingNumber",
                  "field" : "a54c533b-fc29-4700-8e17-044541ee0a7d",
                  "fullPath" : "MomPartDrawingNumber"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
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
                "id" : "momMaterialQuality_fc715f9c_iecd",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "材质",
                "binding" : {
                  "type" : "Form",
                  "path" : "momMaterialQuality",
                  "field" : "fc715f9c-0a10-40db-99df-42776cf9cd67",
                  "fullPath" : "MomMaterialQuality"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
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
                "id" : "momSpecifications_1563fea8_dyq0",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "规格",
                "binding" : {
                  "type" : "Form",
                  "path" : "momSpecifications",
                  "field" : "1563fea8-84a6-4d49-9419-9a1c43a08f1f",
                  "fullPath" : "MomSpecifications"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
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
                "id" : "momWeight_696213a8_q2xo",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "重量",
                "binding" : {
                  "type" : "Form",
                  "path" : "momWeight",
                  "field" : "696213a8-94e3-4db5-a7a2-e8d529275528",
                  "fullPath" : "MomWeight"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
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
                "id" : "momNumber_a5215cc9_nz5x",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "出库数量",
                "binding" : {
                  "type" : "Form",
                  "path" : "momNumber",
                  "field" : "a5215cc9-dfc8-47db-9c81-a3592bbc2c09",
                  "fullPath" : "MomNumber"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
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
                "id" : "momGoodsAllocation_545a01e9_9nkn",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "出库货位",
                "binding" : {
                  "type" : "Form",
                  "path" : "momGoodsAllocation",
                  "field" : "545a01e9-468e-42ba-93bd-ccfe99a64662",
                  "fullPath" : "MomGoodsAllocation"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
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
                "id" : "momlnOrOutBoundTime_a1050108_x07x",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "出库时间",
                "binding" : {
                  "type" : "Form",
                  "path" : "momlnOrOutBoundTime",
                  "field" : "a1050108-ea8f-446a-b785-0e2e68758fed",
                  "fullPath" : "MomlnOrOutBoundTime"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momlnOrOutBoundTime",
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
                "id" : "momHandledBy_MomHandledBy_Name_29bb4aa5_y6gk",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "经办人",
                "binding" : {
                  "type" : "Form",
                  "path" : "momHandledBy_MomHandledBy_Name",
                  "field" : "29bb4aa5-338c-4f38-a101-bab05e303459",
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
                "id" : "momNotes_338eaacc_4gu1",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "备注",
                "binding" : {
                  "type" : "Form",
                  "path" : "momNotes",
                  "field" : "338eaacc-0044-4891-bb5e-43c2c4ec0fc0",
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
              "styler" : "",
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
              "lockPagination" : false,
              "showPageSize" : false,
              "editable" : null,
              "fixedColumns" : [ ],
              "enableCommandColumn" : "custom",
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
              "headerWrap" : true,
              "emptyTemplate" : null,
              "emptyDataHeight" : 36,
              "maxHeight" : 400,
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
              "pageSize" : 10,
              "customCommandColumnTempl" : "<div class=\"f-btn-group \">\r\n    <div class=\"btn-group-sm btn-group f-btn-group-links\"><button (click)=\"this.viewModel.datagridcomponentviewmodelopenDialog1()\" class=\"btn-link btn ng-star-inserted\">查看</button></div>\r\n</div>",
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
          "id" : "8d21e69c-70b3-44f6-88b5-fd6a8d3ce11b",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLFGMLJEJKLJCRK/bo-dgmomglfgmljejkljcrk-front/metadata/components",
          "name" : "PopController.webcmd",
          "refedHandlers" : [ {
            "host" : "513010c6-0721-4fbc-8cbf-641deb4fa004",
            "handler" : "PopUp"
          }, {
            "host" : "2446979f-dfd2-42dc-95a7-b3d2a1ed3bdb",
            "handler" : "PopUp"
          } ],
          "code" : "PopController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        }, {
          "id" : "622b5a66-ea4e-4b29-a9ba-7fa59622aafa",
          "path" : "igix/Web/WebCmp/bo-webcmp/metadata/webcmd",
          "name" : "DialogController.webcmd",
          "code" : "DialogController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp",
          "refedHandlers" : [ {
            "host" : "dff793a0-05ac-4244-962c-8c8901a7b54b",
            "handler" : "openDialog"
          }, {
            "host" : "6743e347-0aaf-4bb9-bf90-baa735706b63",
            "handler" : "openDialog"
          }, {
            "host" : "1982a319-057e-4c99-bd0e-8ab8cdbeb087",
            "handler" : "openDialog"
          }, {
            "host" : "e843515d-3f70-4da9-9b98-ec112e99c621",
            "handler" : "openDialog"
          }, {
            "host" : "3622e741-f0da-4b72-b773-5d9ee12c095b",
            "handler" : "openDialog"
          } ]
        }, {
          "id" : "8d00a4c9-8dcf-43b8-b995-509a1f5d2f28",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLFGMLJEJKLJCRK/bo-dgmomglfgmljejkljcrk-front/metadata/components",
          "name" : "LJCKTAB_frm_Controller.webcmd",
          "refedHandlers" : [ {
            "host" : "4e1f2705-17ba-4da1-92b1-8a58a5792848",
            "handler" : "mymethodCK"
          }, {
            "host" : "0d837de7-a041-4d05-849d-c9f9bcbbd1da",
            "handler" : "toolBarItemClickCK"
          }, {
            "host" : "1318c5a2-1934-404b-8306-a34b987fa69d",
            "handler" : "mymethodCK"
          } ],
          "code" : "LJCKTAB_frm_Controller",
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
            "command" : "Load1",
            "path" : "root-viewmodel.Load1",
            "componentId" : "root-component"
          } ],
          "states" : [ ]
        },
        "subscriptions" : [ {
          "sourceComponent" : "LJCKWH-0uzv-component",
          "subscribeOn" : "saveclick",
          "targetComponent" : "LJCKTAB",
          "invoke" : "load1",
          "invokeComponentId" : "root-component",
          "paramMappings" : [ ]
        } ],
        "extraImports" : [ ],
        "expressions" : [ ],
        "metadataId" : "b8763457-39ee-4aaa-8cf5-56a3b65f2b33",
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
                "id" : "dff793a0-05ac-4244-962c-8c8901a7b54b",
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
                  "value" : "modalcontainer_3328",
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
                "id" : "0d837de7-a041-4d05-849d-c9f9bcbbd1da",
                "label" : "rootviewmodeltoolBarItemClickCK1",
                "name" : "复制点击事件1",
                "handlerName" : "toolBarItemClickCK",
                "params" : [ {
                  "name" : "value",
                  "shownName" : "value",
                  "value" : "{DATA~/#{data-grid-component}/momDocumentState}",
                  "defaultValue" : null
                } ],
                "cmpId" : "8d00a4c9-8dcf-43b8-b995-509a1f5d2f28",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "8d00a4c9-8dcf-43b8-b995-509a1f5d2f28",
                "label" : "LJCKTAB_frm_Controller",
                "name" : "零件出库_frm_Controller"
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
                "id" : "4e1f2705-17ba-4da1-92b1-8a58a5792848",
                "label" : "rootviewmodelmymethodCK1",
                "name" : "选择单条数据1",
                "handlerName" : "mymethodCK",
                "params" : [ {
                  "name" : "method",
                  "shownName" : "method",
                  "value" : "rootviewmodelopenDialog2",
                  "defaultValue" : null
                } ],
                "cmpId" : "8d00a4c9-8dcf-43b8-b995-509a1f5d2f28",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "8d00a4c9-8dcf-43b8-b995-509a1f5d2f28",
                "label" : "LJCKTAB_frm_Controller",
                "name" : "零件出库_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "toolBarItem-qthj",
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
                "id" : "1318c5a2-1934-404b-8306-a34b987fa69d",
                "label" : "rootviewmodelmymethodCK2",
                "name" : "选择单条数据2",
                "handlerName" : "mymethodCK",
                "params" : [ {
                  "name" : "method",
                  "shownName" : "method",
                  "value" : "rootviewmodelopenDialog4",
                  "defaultValue" : null
                } ],
                "cmpId" : "8d00a4c9-8dcf-43b8-b995-509a1f5d2f28",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "8d00a4c9-8dcf-43b8-b995-509a1f5d2f28",
                "label" : "LJCKTAB_frm_Controller",
                "name" : "零件出库_frm_Controller"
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
          "id" : "LJCKWH-0uzv-component",
          "uri" : "d340debb-4291-4581-86f1-a244a359fe74",
          "name" : "零件出库维护",
          "code" : "LJCKWH",
          "fileName" : "LJCKWH.frm",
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
            } ],
            "commands" : [ ],
            "states" : [ ]
          },
          "type" : "ModalContainer",
          "containerId" : "modalcontainer_3328",
          "useIsolateJs" : false,
          "projectName" : "bo-dgmomglfgmljejkljcrk-front",
          "serviceUnitPath" : "DGMOMPT/DGMOMGL",
          "contentType" : "form"
        }, {
          "id" : "PartOuthistory-3q3b-component",
          "uri" : "28dc6763-a16e-4688-8d40-568f7fa7a7c0",
          "name" : "零件出库历史查看",
          "code" : "PartOuthistory",
          "fileName" : "PartOuthistory.frm",
          "filePath" : "DGMOMPT/DGMOMGL/DGMOMGLFGMLJEJKLJCRK/bo-dgmomglfgmljejkljcrk-front/metadata/components",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMLJEJKLJCRK.DGMOMGLFGMLJEJKLJCRK.Front",
          "declarations" : {
            "events" : [ ],
            "commands" : [ ],
            "states" : [ ]
          },
          "type" : "ModalContainer",
          "containerId" : "modalcontainer_6126",
          "useIsolateJs" : false,
          "projectName" : "bo-dgmomglfgmljejkljcrk-front",
          "serviceUnitPath" : "DGMOMPT/DGMOMGL",
          "contentType" : "form"
        }, {
          "id" : "LJTKWH-b9tu-component",
          "uri" : "0c3a2f89-427c-4f7a-8d75-ffe4e18a0658",
          "name" : "退库维护",
          "code" : "LJTKWH",
          "fileName" : "LJTKWH.frm",
          "filePath" : "DGMOMPT/DGMOMGL/DGMOMGLFGMLJEJKLJCRK/bo-dgmomglfgmljejkljcrk-front/metadata/components",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMLJEJKLJCRK.DGMOMGLFGMLJEJKLJCRK.Front",
          "declarations" : {
            "events" : [ {
              "code" : "saveclick",
              "name" : "点击保存",
              "event" : "click",
              "path" : "root-component.root-layout.page-header.header-nav.page-header-toolbar.toolBarItem-q6dt",
              "params" : [ ],
              "type" : "controlEvent"
            }, {
              "code" : "savecaogao",
              "name" : "存草稿",
              "event" : "click",
              "path" : "root-component.root-layout.page-header.header-nav.page-header-toolbar.toolBarItem-ipy6",
              "params" : [ ],
              "type" : "controlEvent"
            } ],
            "commands" : [ ],
            "states" : [ ]
          },
          "type" : "ModalContainer",
          "containerId" : "modalcontainer_5782",
          "useIsolateJs" : true,
          "projectName" : "bo-dgmomglfgmljejkljcrk-front",
          "serviceUnitPath" : "DGMOMPT/DGMOMGL",
          "contentType" : "form"
        } ],
        "isComposedFrm" : true,
        "customClass" : {
          "root-component" : "f-component-grid > f-datagrid-pager{\r\n    position: absolute;\r\n    bottom: 30px !important;\r\n    left: 0;\r\n    width: 100%;\r\n    height: 2.5rem;\r\n    z-index: 1000 ;\r\n}",
          "data-grid-component" : ""
        }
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
    "Id" : "b8763457-39ee-4aaa-8cf5-56a3b65f2b33"
  },
  "ExtendRule" : null,
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLFGMLJEJKLJCRK/bo-dgmomglfgmljejkljcrk-front/metadata/components",
  "ExtendProperty" : "",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}