{
  "Header" : {
    "Code" : "Returnstore",
    "Type" : "Form",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMLJEJKLJCRK.DGMOMGLFGMLJEJKLJCRK.Front",
    "CertId" : null,
    "Name" : "退库",
    "FileName" : "Returnstore.frm",
    "BizobjectID" : "e4ca6269-6433-35bc-95bc-65eabfc962d4",
    "Language" : null,
    "Extendable" : false,
    "NameLanguage" : null,
    "ID" : "2d6a337c-ef73-462d-a096-86c7d157c86f",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "d3bea865-81cd-4c8b-bf14-7b9ccd508864",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMLJEJKLJCRK.DGMOMGLFGMLJEJKLJCRK.Front",
      "Code" : "Returnstore.frm",
      "Name" : "Returnstore.frm",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "e4ca6269-6433-35bc-95bc-65eabfc962d4"
    }
  } ],
  "Content" : {
    "code" : null,
    "name" : null,
    "CreationDate" : null,
    "Id" : "2d6a337c-ef73-462d-a096-86c7d157c86f",
    "Contents" : {
      "module" : {
        "id" : "Returnstore",
        "code" : "Returnstore",
        "name" : "退库",
        "caption" : "退库",
        "type" : "Module",
        "creator" : "hqy",
        "creationDate" : "2023-10-12T08:25:37.317Z",
        "updateVersion" : "191104",
        "showTitle" : true,
        "bootstrap" : "list-template",
        "templateId" : "list-template",
        "schemas" : [ {
          "eapiId" : "75ec27ea-8828-4d7e-974d-0d3fe652ce1e",
          "eapiCode" : "Returnstore_frm",
          "eapiName" : "退库_frm",
          "eapiNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMLJEJKLJCRK.DGMOMGLFGMLJEJKLJCRK.Front",
          "voPath" : "DGMOMPT/DGMOMGL/DGMOMGLFGMLJEJKLJCRK/bo-dgmomglfgmljejkljcrk-front/metadata/components",
          "voNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMLJEJKLJCRK.DGMOMGLFGMLJEJKLJCRK.Front",
          "name" : "退库_frm",
          "id" : "750c6130-faf7-4467-b9a1-85ac6fd9fcf5",
          "sourceUri" : "api/dgmompt/dgmomgl/v1.0/Returnstore_frm",
          "variables" : [ ],
          "sourceType" : "vo",
          "code" : "Returnstore_frm",
          "extendProperties" : {
            "enableStdTimeFormat" : true
          },
          "entities" : [ {
            "name" : "零件出入库",
            "id" : "18b23e5f-8501-4d2b-9300-4b8772ef0d69",
            "type" : {
              "$type" : "EntityType",
              "fields" : [ {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "require" : true,
                "multiLanguage" : false,
                "name" : "主键",
                "id" : "be061dad-650e-4ca2-8ba9-e80491860e21",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "ID",
                "label" : "id",
                "bindingPath" : "id",
                "bindingField" : "id",
                "code" : "ID",
                "originalId" : "be061dad-650e-4ca2-8ba9-e80491860e21"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "name" : "版本",
                "id" : "1e512f95-74b2-40ec-9da7-e0b43b38291b",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                },
                "path" : "Version",
                "label" : "version",
                "bindingPath" : "version",
                "bindingField" : "version",
                "code" : "Version",
                "originalId" : "1e512f95-74b2-40ec-9da7-e0b43b38291b"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "name" : "单据编号",
                "id" : "0a8acc11-ea68-4531-8109-247192997ad8",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomCode",
                "label" : "momCode",
                "bindingPath" : "momCode",
                "bindingField" : "momCode",
                "code" : "MomCode",
                "originalId" : "0a8acc11-ea68-4531-8109-247192997ad8"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "name" : "厂商",
                "id" : "df22ace6-6192-4cb5-a54b-6b9c22154c71",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomManufacturers",
                "label" : "momManufacturers",
                "bindingPath" : "momManufacturers",
                "bindingField" : "momManufacturers",
                "code" : "MomManufacturers",
                "originalId" : "df22ace6-6192-4cb5-a54b-6b9c22154c71"
              }, {
                "$type" : "ComplexField",
                "name" : "入库仓库id",
                "id" : "df7f7eac-f7f2-422b-aa1c-5940a0fa0722",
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
                    "bindingPath" : "momWarehouseId.momWarehouseId",
                    "bindingField" : "momWarehouseId",
                    "code" : "MomWarehouseId",
                    "originalId" : "2b0741a6-00f4-4bd3-8aa7-272beaeff73d"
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
                    "id" : "89adb265-20a4-490f-9471-8f89816d37d4",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWarehouseId.MomWarehouseId_ID",
                    "label" : "momWarehouseId_ID",
                    "bindingPath" : "momWarehouseId.momWarehouseId_ID",
                    "bindingField" : "momWarehouseId_MomWarehouseId_ID",
                    "code" : "ID",
                    "originalId" : "89adb265-20a4-490f-9471-8f89816d37d4"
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
                    "id" : "4532776d-8fd6-4626-bbbd-e10f8455f4d8",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 100,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWarehouseId.MomWarehouseId_MomWarehouseName",
                    "label" : "momWarehouseId_MomWarehouseName",
                    "bindingPath" : "momWarehouseId.momWarehouseId_MomWarehouseName",
                    "bindingField" : "momWarehouseId_MomWarehouseId_MomWarehouseName",
                    "code" : "MomWarehouseName",
                    "originalId" : "4532776d-8fd6-4626-bbbd-e10f8455f4d8"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "仓库编码",
                    "id" : "40fb00bc-cad5-438a-a81f-81b0fe5c4d67",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 30,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWarehouseId.MomWarehouseId_MomWarehouseCode",
                    "label" : "momWarehouseId_MomWarehouseCode",
                    "bindingPath" : "momWarehouseId.momWarehouseId_MomWarehouseCode",
                    "bindingField" : "momWarehouseId_MomWarehouseId_MomWarehouseCode",
                    "code" : "MomWarehouseCode",
                    "originalId" : "40fb00bc-cad5-438a-a81f-81b0fe5c4d67"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "仓库负责人",
                    "id" : "482c924f-b9c1-4a3e-943b-adce9a6ee759",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 100,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWarehouseId.MomWarehouseId_MomWarehouseHead",
                    "label" : "momWarehouseId_MomWarehouseHead",
                    "bindingPath" : "momWarehouseId.momWarehouseId_MomWarehouseHead",
                    "bindingField" : "momWarehouseId_MomWarehouseId_MomWarehouseHead",
                    "code" : "MomWarehouseHead",
                    "originalId" : "482c924f-b9c1-4a3e-943b-adce9a6ee759"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "所属工厂",
                    "id" : "ef140b7b-5bc2-4fb6-8c67-65833c46b136",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 100,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWarehouseId.MomWarehouseId_MomAffiliatedFactory",
                    "label" : "momWarehouseId_MomAffiliatedFactory",
                    "bindingPath" : "momWarehouseId.momWarehouseId_MomAffiliatedFactory",
                    "bindingField" : "momWarehouseId_MomWarehouseId_MomAffiliatedFactory",
                    "code" : "MomAffiliatedFactory",
                    "originalId" : "ef140b7b-5bc2-4fb6-8c67-65833c46b136"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "ID",
                    "id" : "ece16ce0-451b-4cac-a22a-d905a7a86fd8",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWarehouseId.MomWarehouseId_MomWarehouseHead_ID",
                    "label" : "momWarehouseId_MomWarehouseHead_ID",
                    "bindingPath" : "momWarehouseId.momWarehouseId_MomWarehouseHead_ID",
                    "bindingField" : "momWarehouseId_MomWarehouseId_MomWarehouseHead_ID",
                    "code" : "ID(MomWarehouseHead)",
                    "originalId" : "ece16ce0-451b-4cac-a22a-d905a7a86fd8"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "名称",
                    "id" : "1579a0f8-0210-4397-819b-65bef210de7c",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWarehouseId.MomWarehouseId_MomWarehouseHead_Name",
                    "label" : "momWarehouseId_MomWarehouseHead_Name",
                    "bindingPath" : "momWarehouseId.momWarehouseId_MomWarehouseHead_Name",
                    "bindingField" : "momWarehouseId_MomWarehouseId_MomWarehouseHead_Name",
                    "code" : "Name(MomWarehouseHead)",
                    "originalId" : "1579a0f8-0210-4397-819b-65bef210de7c"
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
                    "id" : "63aa798c-fc5b-4fe3-902c-67cc74bb2510",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWarehouseId.MomWarehouseId_MomAffiliatedFactory_ID",
                    "label" : "momWarehouseId_MomAffiliatedFactory_ID",
                    "bindingPath" : "momWarehouseId.momWarehouseId_MomAffiliatedFactory_ID",
                    "bindingField" : "momWarehouseId_MomWarehouseId_MomAffiliatedFactory_ID",
                    "code" : "ID(MomAffiliatedFactory)",
                    "originalId" : "63aa798c-fc5b-4fe3-902c-67cc74bb2510"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "工厂名称",
                    "id" : "6d87ab2f-ff92-41a2-a5a0-210273cccf1d",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWarehouseId.MomWarehouseId_MomAffiliatedFactory_MomFactoryName",
                    "label" : "momWarehouseId_MomAffiliatedFactory_MomFactoryName",
                    "bindingPath" : "momWarehouseId.momWarehouseId_MomAffiliatedFactory_MomFactoryName",
                    "bindingField" : "momWarehouseId_MomWarehouseId_MomAffiliatedFactory_MomFactoryName",
                    "code" : "MomFactoryName(MomAffiliatedFactory)",
                    "originalId" : "6d87ab2f-ff92-41a2-a5a0-210273cccf1d"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "数据所属车间",
                    "id" : "b6d683ce-b2e2-4413-abe2-5ae588d22e28",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWarehouseId.MomWarehouseId_Workshopld",
                    "label" : "momWarehouseId_Workshopld",
                    "bindingPath" : "momWarehouseId.momWarehouseId_Workshopld",
                    "bindingField" : "momWarehouseId_MomWarehouseId_Workshopld",
                    "code" : "Workshopld",
                    "originalId" : "b6d683ce-b2e2-4413-abe2-5ae588d22e28"
                  } ],
                  "primary" : "momWarehouseId",
                  "entities" : [ ],
                  "name" : "DGMOMGLLJJCKGLCKXX2b07",
                  "displayName" : "仓库信息"
                },
                "path" : "MomWarehouseId",
                "label" : "momWarehouseId",
                "bindingPath" : "momWarehouseId",
                "bindingField" : "momWarehouseId",
                "code" : "MomWarehouseId",
                "originalId" : "df7f7eac-f7f2-422b-aa1c-5940a0fa0722"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "EnumField"
                },
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "name" : "单据类型",
                "id" : "19fc9a25-13ee-493b-a051-5e5e22b2b4bd",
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
                "bindingPath" : "momDocumentType",
                "bindingField" : "momDocumentType",
                "code" : "MomDocumentType",
                "originalId" : "19fc9a25-13ee-493b-a051-5e5e22b2b4bd"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "name" : "单据时间",
                "id" : "1f3bc044-5269-4901-9329-0435ddf8c9ba",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                },
                "path" : "MomDocumentTime",
                "label" : "momDocumentTime",
                "bindingPath" : "momDocumentTime",
                "bindingField" : "momDocumentTime",
                "code" : "MomDocumentTime",
                "originalId" : "1f3bc044-5269-4901-9329-0435ddf8c9ba"
              }, {
                "$type" : "ComplexField",
                "name" : "经手人",
                "id" : "74447664-a2a7-4c83-9c75-215dcaf9994f",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "path" : "MomHandledBy.MomHandledBy",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "label" : "momHandledBy",
                    "id" : "361ea665-1457-4008-9766-eca493233bf6",
                    "code" : "MomHandledBy",
                    "originalId" : "361ea665-1457-4008-9766-eca493233bf6",
                    "bindingPath" : "momHandledBy.momHandledBy",
                    "bindingField" : "momHandledBy",
                    "name" : "经手人"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "path" : "MomHandledBy.MomHandledBy_ID",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "label" : "momHandledBy_ID",
                    "id" : "bbeeb963-f9bb-4312-aa5e-91d9f65664a3",
                    "code" : "ID",
                    "originalId" : "bbeeb963-f9bb-4312-aa5e-91d9f65664a3",
                    "bindingPath" : "momHandledBy.momHandledBy_ID",
                    "bindingField" : "momHandledBy_MomHandledBy_ID",
                    "name" : "ID"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "path" : "MomHandledBy.MomHandledBy_Code",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "label" : "momHandledBy_Code",
                    "id" : "bd644969-4f2a-49d5-8d3a-5471070139e9",
                    "code" : "Code",
                    "originalId" : "bd644969-4f2a-49d5-8d3a-5471070139e9",
                    "bindingPath" : "momHandledBy.momHandledBy_Code",
                    "bindingField" : "momHandledBy_MomHandledBy_Code",
                    "name" : "编号"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "path" : "MomHandledBy.MomHandledBy_Name",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "label" : "momHandledBy_Name",
                    "id" : "93b4d836-baf8-4b22-a7ef-c6b8c68e96c9",
                    "code" : "Name",
                    "originalId" : "93b4d836-baf8-4b22-a7ef-c6b8c68e96c9",
                    "bindingPath" : "momHandledBy.momHandledBy_Name",
                    "bindingField" : "momHandledBy_MomHandledBy_Name",
                    "name" : "名称"
                  } ],
                  "primary" : "momHandledBy",
                  "entities" : [ ],
                  "displayName" : "用户",
                  "name" : "GspUser361e"
                },
                "path" : "MomHandledBy",
                "label" : "momHandledBy",
                "bindingPath" : "momHandledBy",
                "bindingField" : "momHandledBy",
                "code" : "MomHandledBy",
                "originalId" : "74447664-a2a7-4c83-9c75-215dcaf9994f"
              }, {
                "$type" : "ComplexField",
                "name" : "生产计划id",
                "id" : "58974a53-5be3-45e0-8c1e-a4843e432827",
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
                    "bindingPath" : "momProductionPlan.momProductionPlan",
                    "bindingField" : "momProductionPlan",
                    "code" : "MomProductionPlan",
                    "originalId" : "f8af019b-e9b6-4c2e-b590-82ffb01766ac"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "工号",
                    "id" : "7ddb9fbe-b2ae-4b91-b4c7-b534d5120661",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomProductionPlan.MomProductionPlan_momJobNumber",
                    "label" : "momProductionPlan_momJobNumber",
                    "bindingPath" : "momProductionPlan.momProductionPlan_momJobNumber",
                    "bindingField" : "momProductionPlan_MomProductionPlan_momJobNumber",
                    "code" : "momJobNumber",
                    "originalId" : "7ddb9fbe-b2ae-4b91-b4c7-b534d5120661"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "部件图号",
                    "id" : "5f25e3d3-ec30-4607-8bd7-f7b013ee1661",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomProductionPlan.MomProductionPlan_momPartsDrawingNumber",
                    "label" : "momProductionPlan_momPartsDrawingNumber",
                    "bindingPath" : "momProductionPlan.momProductionPlan_momPartsDrawingNumber",
                    "bindingField" : "momProductionPlan_MomProductionPlan_momPartsDrawingNumber",
                    "code" : "momPartsDrawingNumber",
                    "originalId" : "5f25e3d3-ec30-4607-8bd7-f7b013ee1661"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "部件名称",
                    "id" : "b970d9cf-a349-4b83-9ed4-dfbb23545c9d",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomProductionPlan.MomProductionPlan_momPartsDrawingName",
                    "label" : "momProductionPlan_momPartsDrawingName",
                    "bindingPath" : "momProductionPlan.momProductionPlan_momPartsDrawingName",
                    "bindingField" : "momProductionPlan_MomProductionPlan_momPartsDrawingName",
                    "code" : "momPartsDrawingName",
                    "originalId" : "b970d9cf-a349-4b83-9ed4-dfbb23545c9d"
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
                    "id" : "cd581109-8723-447c-ac31-ea4964e08adf",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomProductionPlan.MomProductionPlan_ID",
                    "label" : "momProductionPlan_ID",
                    "bindingPath" : "momProductionPlan.momProductionPlan_ID",
                    "bindingField" : "momProductionPlan_MomProductionPlan_ID",
                    "code" : "ID",
                    "originalId" : "cd581109-8723-447c-ac31-ea4964e08adf"
                  } ],
                  "primary" : "momProductionPlan",
                  "entities" : [ ],
                  "name" : "DGMOMGLCLFSCGLF8aF",
                  "displayName" : "生产管理"
                },
                "path" : "MomProductionPlan",
                "label" : "momProductionPlan",
                "bindingPath" : "momProductionPlan",
                "bindingField" : "momProductionPlan",
                "code" : "MomProductionPlan",
                "originalId" : "58974a53-5be3-45e0-8c1e-a4843e432827"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "CheckBox"
                },
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "name" : "数据状态(0:有效，1:无效)",
                "id" : "b16524ed-337b-444e-b623-586c11868bd9",
                "type" : {
                  "$type" : "BooleanType",
                  "name" : "Boolean",
                  "displayName" : "布尔"
                },
                "path" : "MomDataState",
                "label" : "momDataState",
                "bindingPath" : "momDataState",
                "bindingField" : "momDataState",
                "code" : "MomDataState",
                "originalId" : "b16524ed-337b-444e-b623-586c11868bd9"
              }, {
                "$type" : "ComplexField",
                "name" : "新增和更新的人和时间",
                "id" : "de42e5a1-f02f-497e-a946-7a22231d8a30",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "AdministrativeInfoDe42",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "创建人",
                    "id" : "de42e5a1-cbd0-415b-b9b5-2dd85c02e3d8",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 256,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCreateEdit.CreatedBy",
                    "label" : "createdBy",
                    "bindingPath" : "momCreateEdit.createdBy",
                    "bindingField" : "momCreateEdit_CreatedBy",
                    "code" : "CreatedBy",
                    "originalId" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "创建时间",
                    "id" : "de42e5a1-1961-459e-8e08-c613ea144d1c",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomCreateEdit.CreatedOn",
                    "label" : "createdOn",
                    "bindingPath" : "momCreateEdit.createdOn",
                    "bindingField" : "momCreateEdit_CreatedOn",
                    "code" : "CreatedOn",
                    "originalId" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "最后修改人",
                    "id" : "de42e5a1-db7d-4441-a911-2d11ca7e8a44",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 256,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCreateEdit.LastChangedBy",
                    "label" : "lastChangedBy",
                    "bindingPath" : "momCreateEdit.lastChangedBy",
                    "bindingField" : "momCreateEdit_LastChangedBy",
                    "code" : "LastChangedBy",
                    "originalId" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "最后修改时间",
                    "id" : "de42e5a1-495b-4f29-a8fa-30644dd72fe6",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomCreateEdit.LastChangedOn",
                    "label" : "lastChangedOn",
                    "bindingPath" : "momCreateEdit.lastChangedOn",
                    "bindingField" : "momCreateEdit_LastChangedOn",
                    "code" : "LastChangedOn",
                    "originalId" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
                  } ],
                  "displayName" : "更新信息"
                },
                "path" : "MomCreateEdit",
                "label" : "momCreateEdit",
                "bindingPath" : "momCreateEdit",
                "bindingField" : "momCreateEdit",
                "code" : "MomCreateEdit",
                "originalId" : "de42e5a1-f02f-497e-a946-7a22231d8a30"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "MultiTextBox"
                },
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "name" : "备注",
                "id" : "ddd592ca-7884-4c8e-8457-7904ebb6aa1c",
                "type" : {
                  "$type" : "TextType",
                  "length" : 0,
                  "name" : "Text",
                  "displayName" : "文本"
                },
                "path" : "MomNotes",
                "label" : "momNotes",
                "bindingPath" : "momNotes",
                "bindingField" : "momNotes",
                "code" : "MomNotes",
                "originalId" : "ddd592ca-7884-4c8e-8457-7904ebb6aa1c"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "EnumField"
                },
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "name" : "单据状态",
                "id" : "8944bbbb-813e-44ab-9841-bbe2e14f9a26",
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
                "bindingPath" : "momDocumentState",
                "bindingField" : "momDocumentState",
                "code" : "MomDocumentState",
                "originalId" : "8944bbbb-813e-44ab-9841-bbe2e14f9a26"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "NumericBox"
                },
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "name" : "库存总数",
                "id" : "b372f88d-8d85-4f19-95b8-2ba94bdc3f37",
                "type" : {
                  "$type" : "NumericType",
                  "length" : 18,
                  "name" : "Number",
                  "displayName" : "数字",
                  "precision" : 2
                },
                "path" : "MomTotalNumber",
                "label" : "momTotalNumber",
                "bindingPath" : "momTotalNumber",
                "bindingField" : "momTotalNumber",
                "code" : "MomTotalNumber",
                "originalId" : "b372f88d-8d85-4f19-95b8-2ba94bdc3f37"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "name" : "出库单据编号",
                "id" : "e0eca3fe-31bf-419f-a3e7-3474afd4cc7f",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomOutCode",
                "label" : "momOutCode",
                "bindingPath" : "momOutCode",
                "bindingField" : "momOutCode",
                "code" : "MomOutCode",
                "originalId" : "e0eca3fe-31bf-419f-a3e7-3474afd4cc7f"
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
                "id" : "e84b3570-a4cf-42c9-8fb6-8ab848857545",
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
                "originalId" : "e84b3570-a4cf-42c9-8fb6-8ab848857545"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "id" : "f83e6b67-dec7-43db-aba4-a436c1c5da76",
                "code" : "ChildId",
                "path" : "ChildId",
                "label" : "childId",
                "originalId" : "f83e6b67-dec7-43db-aba4-a436c1c5da76",
                "bindingField" : "childId",
                "bindingPath" : "childId",
                "name" : "子表数据id",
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
                "defaultValue" : "",
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "require" : false,
                "id" : "a75f9db1-f44e-4313-ba2e-df74e32cde33",
                "code" : "MomlnOrOutBoundTime",
                "path" : "MomlnOrOutBoundTime",
                "label" : "momlnOrOutBoundTime",
                "originalId" : "a75f9db1-f44e-4313-ba2e-df74e32cde33",
                "bindingField" : "momlnOrOutBoundTime",
                "bindingPath" : "momlnOrOutBoundTime",
                "name" : "入库时间",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                }
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "id" : "5b5328dd-add3-4e55-8c0a-c1306dcc34ac",
                "code" : "MomReservoirArea",
                "path" : "MomReservoirArea",
                "label" : "momReservoirArea",
                "originalId" : "5b5328dd-add3-4e55-8c0a-c1306dcc34ac",
                "bindingField" : "momReservoirArea",
                "bindingPath" : "momReservoirArea",
                "name" : "入库库区",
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
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "id" : "620b16f0-654c-47e1-b2e6-efe858a1de46",
                "code" : "MomGoodsAllocation",
                "path" : "MomGoodsAllocation",
                "label" : "momGoodsAllocation",
                "originalId" : "620b16f0-654c-47e1-b2e6-efe858a1de46",
                "bindingField" : "momGoodsAllocation",
                "bindingPath" : "momGoodsAllocation",
                "name" : "入库货位",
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
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "id" : "334c9ccf-36f9-4290-8d54-75c7b5d2fa4c",
                "code" : "MomProcessRoute",
                "path" : "MomProcessRoute",
                "label" : "momProcessRoute",
                "originalId" : "334c9ccf-36f9-4290-8d54-75c7b5d2fa4c",
                "bindingField" : "momProcessRoute",
                "bindingPath" : "momProcessRoute",
                "name" : "工艺路线",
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
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "id" : "6d8847d9-712d-4fec-b21e-7c4655989076",
                "code" : "MomBoxNo",
                "path" : "MomBoxNo",
                "label" : "momBoxNo",
                "originalId" : "6d8847d9-712d-4fec-b21e-7c4655989076",
                "bindingField" : "momBoxNo",
                "bindingPath" : "momBoxNo",
                "name" : "箱号",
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
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "id" : "9b63578f-2a8a-4395-b3a6-711d52b3e83e",
                "code" : "MomNumber",
                "path" : "MomNumber",
                "label" : "momNumber",
                "originalId" : "9b63578f-2a8a-4395-b3a6-711d52b3e83e",
                "bindingField" : "momNumber",
                "bindingPath" : "momNumber",
                "name" : "入库数量",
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
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "id" : "831f33d1-e482-4af1-b4e1-8c3e69fad0ca",
                "code" : "MomWeight",
                "path" : "MomWeight",
                "label" : "momWeight",
                "originalId" : "831f33d1-e482-4af1-b4e1-8c3e69fad0ca",
                "bindingField" : "momWeight",
                "bindingPath" : "momWeight",
                "name" : "重量",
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
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "id" : "429a72d3-442c-4b9d-8f2c-f27d9d9d48ad",
                "code" : "MomSpecifications",
                "path" : "MomSpecifications",
                "label" : "momSpecifications",
                "originalId" : "429a72d3-442c-4b9d-8f2c-f27d9d9d48ad",
                "bindingField" : "momSpecifications",
                "bindingPath" : "momSpecifications",
                "name" : "规格",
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
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "id" : "0599b250-0630-47f6-a781-da19b28dde7c",
                "code" : "MomMaterialQuality",
                "path" : "MomMaterialQuality",
                "label" : "momMaterialQuality",
                "originalId" : "0599b250-0630-47f6-a781-da19b28dde7c",
                "bindingField" : "momMaterialQuality",
                "bindingPath" : "momMaterialQuality",
                "name" : "材质",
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
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "id" : "29f63b71-f8d9-4b4d-8010-d3aae1cddd90",
                "code" : "MomPartDrawingNumber",
                "path" : "MomPartDrawingNumber",
                "label" : "momPartDrawingNumber",
                "originalId" : "29f63b71-f8d9-4b4d-8010-d3aae1cddd90",
                "bindingField" : "momPartDrawingNumber",
                "bindingPath" : "momPartDrawingNumber",
                "name" : "零件图号",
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
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "id" : "055a25b1-3aca-4c63-9115-7446e4075575",
                "code" : "MomPartName",
                "path" : "MomPartName",
                "label" : "momPartName",
                "originalId" : "055a25b1-3aca-4c63-9115-7446e4075575",
                "bindingField" : "momPartName",
                "bindingPath" : "momPartName",
                "name" : "零件名称",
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
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "id" : "aea0d2a5-3f18-4cee-822b-4af68dba4767",
                "code" : "MomPartNumber",
                "path" : "MomPartNumber",
                "label" : "momPartNumber",
                "originalId" : "aea0d2a5-3f18-4cee-822b-4af68dba4767",
                "bindingField" : "momPartNumber",
                "bindingPath" : "momPartNumber",
                "name" : "零件编号",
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
                "code" : "MomReportLossesCode",
                "path" : "MomReportLossesCode",
                "originalId" : "a7d3c87c-450c-4432-b640-b05ce3a2ea27",
                "bindingPath" : "momReportLossesCode",
                "bindingField" : "momReportLossesCode",
                "label" : "momReportLossesCode",
                "name" : "报损编号",
                "id" : "a7d3c87c-450c-4432-b640-b05ce3a2ea27",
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
                "originalId" : "48c55d3d-629d-48ec-aa60-0d464f0a885e",
                "bindingPath" : "momReportOverflowCode",
                "bindingField" : "momReportOverflowCode",
                "label" : "momReportOverflowCode",
                "name" : "报溢编号",
                "id" : "48c55d3d-629d-48ec-aa60-0d464f0a885e",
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
                "originalId" : "0e6d8db1-5601-4a86-81a4-0ac137d4db2c",
                "bindingPath" : "momTeamId",
                "bindingField" : "momTeamId",
                "label" : "momTeamId",
                "name" : "班组id",
                "id" : "0e6d8db1-5601-4a86-81a4-0ac137d4db2c",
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
                    "originalId" : "01faa501-e103-4101-8d8c-84c760c65c3b",
                    "bindingPath" : "momTeamId.momTeamId_ID",
                    "bindingField" : "momTeamId_MomTeamId_ID",
                    "label" : "momTeamId_ID",
                    "name" : "主键",
                    "id" : "01faa501-e103-4101-8d8c-84c760c65c3b",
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
                    "originalId" : "907b0d0a-a217-40d8-b9d8-81476ea68eef",
                    "bindingPath" : "momTeamId.momTeamId_MomTeamName",
                    "bindingField" : "momTeamId_MomTeamId_MomTeamName",
                    "label" : "momTeamId_MomTeamName",
                    "name" : "班组名称",
                    "id" : "907b0d0a-a217-40d8-b9d8-81476ea68eef",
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
                "multiLanguage" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "defaultValue" : "",
                "path" : "MomJobNumber",
                "id" : "a7ec58e6-21f9-4f9f-b036-927407bf1775",
                "originalId" : "a7ec58e6-21f9-4f9f-b036-927407bf1775",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 100,
                  "name" : "String"
                },
                "label" : "momJobNumber",
                "code" : "MomJobNumber",
                "bindingField" : "momJobNumber",
                "bindingPath" : "momJobNumber",
                "name" : "工号"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "defaultValue" : "",
                "path" : "MomPartDrawingNo",
                "id" : "aad451f5-558c-485b-9cb9-f8dbfd4cfc2b",
                "originalId" : "aad451f5-558c-485b-9cb9-f8dbfd4cfc2b",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 100,
                  "name" : "String"
                },
                "label" : "momPartDrawingNo",
                "code" : "MomPartDrawingNo",
                "bindingField" : "momPartDrawingNo",
                "bindingPath" : "momPartDrawingNo",
                "name" : "部件图号"
              }, {
                "$type" : "ComplexField",
                "path" : "MomApplicant",
                "id" : "dbf5f598-400d-4c63-8c15-c5a79407fb1c",
                "originalId" : "dbf5f598-400d-4c63-8c15-c5a79407fb1c",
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
                    "path" : "MomApplicant.MomApplicant",
                    "id" : "eadf4470-1e25-49a5-b9b9-e1eec7e07316",
                    "originalId" : "eadf4470-1e25-49a5-b9b9-e1eec7e07316",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "label" : "momApplicant",
                    "code" : "MomApplicant",
                    "bindingField" : "momApplicant",
                    "bindingPath" : "momApplicant.momApplicant",
                    "name" : "申请人"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "defaultValue" : "",
                    "path" : "MomApplicant.MomApplicant_ID",
                    "id" : "1eb4b0b5-570b-4161-ac3b-87bbdbcdfb55",
                    "originalId" : "1eb4b0b5-570b-4161-ac3b-87bbdbcdfb55",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "label" : "momApplicant_ID",
                    "code" : "ID",
                    "bindingField" : "momApplicant_MomApplicant_ID",
                    "bindingPath" : "momApplicant.momApplicant_ID",
                    "name" : "ID"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "defaultValue" : "",
                    "path" : "MomApplicant.MomApplicant_Code",
                    "id" : "eb444d58-1b33-405e-85f5-63ae8953ca87",
                    "originalId" : "eb444d58-1b33-405e-85f5-63ae8953ca87",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "label" : "momApplicant_Code",
                    "code" : "Code",
                    "bindingField" : "momApplicant_MomApplicant_Code",
                    "bindingPath" : "momApplicant.momApplicant_Code",
                    "name" : "编号"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "defaultValue" : "",
                    "path" : "MomApplicant.MomApplicant_Name",
                    "id" : "0bc04792-8a59-4132-8661-2413510b9722",
                    "originalId" : "0bc04792-8a59-4132-8661-2413510b9722",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "label" : "momApplicant_Name",
                    "code" : "Name",
                    "bindingField" : "momApplicant_MomApplicant_Name",
                    "bindingPath" : "momApplicant.momApplicant_Name",
                    "name" : "名称"
                  } ],
                  "primary" : "momApplicant",
                  "entities" : [ ],
                  "displayName" : "用户",
                  "name" : "GspUserEadf"
                },
                "label" : "momApplicant",
                "code" : "MomApplicant",
                "bindingField" : "momApplicant",
                "bindingPath" : "momApplicant",
                "name" : "申请人"
              } ],
              "primary" : "id",
              "entities" : [ {
                "id" : "a28fc54f-b9b1-45f4-a81c-fb87164d358b",
                "label" : "dgmomljcrkmxsyms",
                "code" : "DGMOMLJCRKMXSYM",
                "name" : "零件出入库明细",
                "type" : {
                  "$type" : "EntityType",
                  "entities" : [ ],
                  "primary" : "id",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : true,
                    "multiLanguage" : false,
                    "id" : "122ad395-3325-4032-a2ae-ce611004dc4d",
                    "originalId" : "122ad395-3325-4032-a2ae-ce611004dc4d",
                    "label" : "id",
                    "code" : "ID",
                    "name" : "主键",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "ID",
                    "bindingField" : "id",
                    "bindingPath" : "id"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : true,
                    "multiLanguage" : false,
                    "id" : "5ce264b8-cdc4-42a8-82f2-3f7d9bb63eb0",
                    "originalId" : "5ce264b8-cdc4-42a8-82f2-3f7d9bb63eb0",
                    "label" : "parentID",
                    "code" : "ParentID",
                    "name" : "上级对象主键",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "ParentID",
                    "bindingField" : "parentID",
                    "bindingPath" : "parentID"
                  }, {
                    "$type" : "ComplexField",
                    "id" : "18f1067b-6039-470a-97b6-f94e4305aee2",
                    "originalId" : "18f1067b-6039-470a-97b6-f94e4305aee2",
                    "label" : "momPartList",
                    "code" : "MomPartList",
                    "name" : "零件清单id",
                    "type" : {
                      "$type" : "EntityType",
                      "entities" : [ ],
                      "primary" : "momPartList",
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "id" : "6bc38100-b755-4607-be35-d4d68550c5ca",
                        "originalId" : "6bc38100-b755-4607-be35-d4d68550c5ca",
                        "label" : "momPartList",
                        "code" : "MomPartList",
                        "name" : "零件清单id",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomPartList.MomPartList",
                        "bindingField" : "momPartList",
                        "bindingPath" : "momPartList.momPartList"
                      }, {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "id" : "050a07fb-fe59-4728-9143-bdf92f166f32",
                        "originalId" : "050a07fb-fe59-4728-9143-bdf92f166f32",
                        "label" : "momPartList_ID",
                        "code" : "ID",
                        "name" : "主键",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomPartList.MomPartList_ID",
                        "bindingField" : "momPartList_MomPartList_ID",
                        "bindingPath" : "momPartList.momPartList_ID"
                      }, {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "id" : "ad138f0c-edcf-429e-8094-14852887a95e",
                        "originalId" : "ad138f0c-edcf-429e-8094-14852887a95e",
                        "label" : "momPartList_Drawing",
                        "code" : "Drawing",
                        "name" : "图号(零件图)",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 255,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomPartList.MomPartList_Drawing",
                        "bindingField" : "momPartList_MomPartList_Drawing",
                        "bindingPath" : "momPartList.momPartList_Drawing"
                      }, {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "id" : "23ab9e74-908f-44a3-a0a5-556de258cdd3",
                        "originalId" : "23ab9e74-908f-44a3-a0a5-556de258cdd3",
                        "label" : "momPartList_CompCode",
                        "code" : "CompCode",
                        "name" : "零件编码",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 255,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomPartList.MomPartList_CompCode",
                        "bindingField" : "momPartList_MomPartList_CompCode",
                        "bindingPath" : "momPartList.momPartList_CompCode"
                      }, {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "id" : "fd7ad8da-f922-4af3-90a5-5fa4aa75d761",
                        "originalId" : "fd7ad8da-f922-4af3-90a5-5fa4aa75d761",
                        "label" : "momPartList_CompName",
                        "code" : "CompName",
                        "name" : "零件名称",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 255,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomPartList.MomPartList_CompName",
                        "bindingField" : "momPartList_MomPartList_CompName",
                        "bindingPath" : "momPartList.momPartList_CompName"
                      }, {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "id" : "7a4a5f55-cdf4-4d75-80eb-018ed73ea45b",
                        "originalId" : "7a4a5f55-cdf4-4d75-80eb-018ed73ea45b",
                        "label" : "momPartList_Mrl",
                        "code" : "Mrl",
                        "name" : "材料",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 255,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomPartList.MomPartList_Mrl",
                        "bindingField" : "momPartList_MomPartList_Mrl",
                        "bindingPath" : "momPartList.momPartList_Mrl"
                      }, {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "id" : "d1532887-99ab-4b21-bd04-2a54d8827ccb",
                        "originalId" : "d1532887-99ab-4b21-bd04-2a54d8827ccb",
                        "label" : "momPartList_SingleWeight",
                        "code" : "SingleWeight",
                        "name" : "单重",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 255,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomPartList.MomPartList_SingleWeight",
                        "bindingField" : "momPartList_MomPartList_SingleWeight",
                        "bindingPath" : "momPartList.momPartList_SingleWeight"
                      }, {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "id" : "cad3260f-7ff9-48a0-8130-30affd62014c",
                        "originalId" : "cad3260f-7ff9-48a0-8130-30affd62014c",
                        "label" : "momPartList_PlmGuige",
                        "code" : "PlmGuige",
                        "name" : "PLM零件规格",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 255,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomPartList.MomPartList_PlmGuige",
                        "bindingField" : "momPartList_MomPartList_PlmGuige",
                        "bindingPath" : "momPartList.momPartList_PlmGuige"
                      }, {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "id" : "8e2a32ce-8e39-4a3f-b555-29d8bdece2af",
                        "originalId" : "8e2a32ce-8e39-4a3f-b555-29d8bdece2af",
                        "label" : "momPartList_RouteLine",
                        "code" : "RouteLine",
                        "name" : "工艺路线",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 255,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomPartList.MomPartList_RouteLine",
                        "bindingField" : "momPartList_MomPartList_RouteLine",
                        "bindingPath" : "momPartList.momPartList_RouteLine"
                      }, {
                        "$type" : "SimpleField",
                        "multiLanguage" : false,
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "defaultValue" : "",
                        "path" : "MomPartList.MomPartList_SsbjGuid",
                        "id" : "0b6bee6a-3ef3-4803-a3ac-a81c394b25b8",
                        "originalId" : "0b6bee6a-3ef3-4803-a3ac-a81c394b25b8",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 255,
                          "name" : "String"
                        },
                        "label" : "momPartList_SsbjGuid",
                        "code" : "SsbjGuid",
                        "bindingField" : "momPartList_MomPartList_SsbjGuid",
                        "bindingPath" : "momPartList.momPartList_SsbjGuid",
                        "name" : "所属部件GUID"
                      } ],
                      "name" : "DgFgmComponent6bc3",
                      "displayName" : "零件清单实体"
                    },
                    "path" : "MomPartList",
                    "bindingField" : "momPartList",
                    "bindingPath" : "momPartList"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "id" : "7d8ccbd9-e469-4cf2-ace6-721557c87ee3",
                    "originalId" : "7d8ccbd9-e469-4cf2-ace6-721557c87ee3",
                    "label" : "momCurrentInventory",
                    "code" : "MomCurrentInventory",
                    "name" : "当前库存",
                    "type" : {
                      "$type" : "NumericType",
                      "precision" : 2,
                      "length" : 18,
                      "name" : "Number",
                      "displayName" : "数字"
                    },
                    "path" : "MomCurrentInventory",
                    "bindingField" : "momCurrentInventory",
                    "bindingPath" : "momCurrentInventory"
                  }, {
                    "$type" : "ComplexField",
                    "id" : "6374363b-79a5-4cc2-a73b-5ae9150fb945",
                    "originalId" : "6374363b-79a5-4cc2-a73b-5ae9150fb945",
                    "label" : "momGoodsAllocation",
                    "code" : "MomGoodsAllocation",
                    "name" : "入库货位",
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
                        "id" : "8e2346a5-8c04-4ada-9117-ff22a2055387",
                        "originalId" : "8e2346a5-8c04-4ada-9117-ff22a2055387",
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
                        "id" : "78cdb6fe-71a7-460b-9c68-31df193c3c9c",
                        "originalId" : "78cdb6fe-71a7-460b-9c68-31df193c3c9c",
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
                        "id" : "73a76578-0ab0-47f6-ab34-87c5e45e50b6",
                        "originalId" : "73a76578-0ab0-47f6-ab34-87c5e45e50b6",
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
                        "id" : "8c041c90-62c6-4c66-b5de-94fb06c221be",
                        "originalId" : "8c041c90-62c6-4c66-b5de-94fb06c221be",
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
                        "id" : "561ea972-832b-4143-af4b-02ea118ad26c",
                        "originalId" : "561ea972-832b-4143-af4b-02ea118ad26c",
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
                        "id" : "3588b174-acbb-4e80-8b1b-9444c6ac7992",
                        "originalId" : "3588b174-acbb-4e80-8b1b-9444c6ac7992",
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
                        "id" : "53354651-3faf-4b8c-b2b6-c8bf96a1a9a8",
                        "originalId" : "53354651-3faf-4b8c-b2b6-c8bf96a1a9a8",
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
                        "id" : "3606b437-556f-419c-a7e8-a155bf2aa61a",
                        "originalId" : "3606b437-556f-419c-a7e8-a155bf2aa61a",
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
                        "id" : "66a0d289-c60c-4026-b0be-d86f7ec0cbbb",
                        "originalId" : "66a0d289-c60c-4026-b0be-d86f7ec0cbbb",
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
                        "id" : "c3976a65-55ba-4ee0-970b-f2b74996e91f",
                        "originalId" : "c3976a65-55ba-4ee0-970b-f2b74996e91f",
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
                        "id" : "d233f635-de99-451c-9a3f-2f90e24e5270",
                        "originalId" : "d233f635-de99-451c-9a3f-2f90e24e5270",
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
                    "bindingField" : "momGoodsAllocation",
                    "bindingPath" : "momGoodsAllocation"
                  }, {
                    "$type" : "ComplexField",
                    "id" : "eff95f88-d7b0-4a49-aa86-49c45a2afeac",
                    "originalId" : "eff95f88-d7b0-4a49-aa86-49c45a2afeac",
                    "label" : "momReservoirArea",
                    "code" : "MomReservoirArea",
                    "name" : "入库库区",
                    "type" : {
                      "$type" : "EntityType",
                      "entities" : [ ],
                      "primary" : "momReservoirArea",
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "id" : "433339e7-a2cc-4755-a22e-4712496a7892",
                        "originalId" : "433339e7-a2cc-4755-a22e-4712496a7892",
                        "label" : "momReservoirArea",
                        "code" : "MomReservoirArea",
                        "name" : "入库库区",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomReservoirArea.MomReservoirArea",
                        "bindingField" : "momReservoirArea",
                        "bindingPath" : "momReservoirArea.momReservoirArea"
                      }, {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "id" : "509b3d2e-3fca-4dd4-aa14-ca99ea677a45",
                        "originalId" : "509b3d2e-3fca-4dd4-aa14-ca99ea677a45",
                        "label" : "momReservoirArea_ID",
                        "code" : "ID",
                        "name" : "主键",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomReservoirArea.MomReservoirArea_ID",
                        "bindingField" : "momReservoirArea_MomReservoirArea_ID",
                        "bindingPath" : "momReservoirArea.momReservoirArea_ID"
                      }, {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "id" : "d052051e-d033-4f0a-81c8-cbca0770ea94",
                        "originalId" : "d052051e-d033-4f0a-81c8-cbca0770ea94",
                        "label" : "momReservoirArea_MomWarehouseName",
                        "code" : "MomWarehouseName",
                        "name" : "仓库名称",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomReservoirArea.MomReservoirArea_MomWarehouseName",
                        "bindingField" : "momReservoirArea_MomReservoirArea_MomWarehouseName",
                        "bindingPath" : "momReservoirArea.momReservoirArea_MomWarehouseName"
                      }, {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "id" : "7df2d20a-981f-4117-97e7-711e60744843",
                        "originalId" : "7df2d20a-981f-4117-97e7-711e60744843",
                        "label" : "momReservoirArea_MomReservoirAreaCode",
                        "code" : "MomReservoirAreaCode",
                        "name" : "库区编码",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 30,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomReservoirArea.MomReservoirArea_MomReservoirAreaCode",
                        "bindingField" : "momReservoirArea_MomReservoirArea_MomReservoirAreaCode",
                        "bindingPath" : "momReservoirArea.momReservoirArea_MomReservoirAreaCode"
                      }, {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "id" : "2ef562a3-104c-4b61-b614-8da856ef0c09",
                        "originalId" : "2ef562a3-104c-4b61-b614-8da856ef0c09",
                        "label" : "momReservoirArea_MomReservoirAreaName",
                        "code" : "MomReservoirAreaName",
                        "name" : "库区名称",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 99,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomReservoirArea.MomReservoirArea_MomReservoirAreaName",
                        "bindingField" : "momReservoirArea_MomReservoirArea_MomReservoirAreaName",
                        "bindingPath" : "momReservoirArea.momReservoirArea_MomReservoirAreaName"
                      }, {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "EnumField"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "id" : "29732db8-d9c6-4e68-9a4b-fbb5019b3c4b",
                        "originalId" : "29732db8-d9c6-4e68-9a4b-fbb5019b3c4b",
                        "label" : "momReservoirArea_MomReservoirAreaType",
                        "code" : "MomReservoirAreaType",
                        "name" : "库区类型",
                        "type" : {
                          "$type" : "EnumType",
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
                          } ],
                          "name" : "Enum",
                          "displayName" : "枚举"
                        },
                        "path" : "MomReservoirArea.MomReservoirArea_MomReservoirAreaType",
                        "bindingField" : "momReservoirArea_MomReservoirArea_MomReservoirAreaType",
                        "bindingPath" : "momReservoirArea.momReservoirArea_MomReservoirAreaType"
                      }, {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "id" : "d81288e1-8183-40b2-8f8d-879fa00ce8a4",
                        "originalId" : "d81288e1-8183-40b2-8f8d-879fa00ce8a4",
                        "label" : "momReservoirArea_MomAssignmentGroup",
                        "code" : "MomAssignmentGroup",
                        "name" : "所属作业组",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomReservoirArea.MomReservoirArea_MomAssignmentGroup",
                        "bindingField" : "momReservoirArea_MomReservoirArea_MomAssignmentGroup",
                        "bindingPath" : "momReservoirArea.momReservoirArea_MomAssignmentGroup"
                      }, {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "id" : "1b97b7ce-f203-47a2-8fa2-9a4c92359a08",
                        "originalId" : "1b97b7ce-f203-47a2-8fa2-9a4c92359a08",
                        "label" : "momReservoirArea_MomWarehouseName_ID",
                        "code" : "ID(MomWarehouseName)",
                        "name" : "主键",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomReservoirArea.MomReservoirArea_MomWarehouseName_ID",
                        "bindingField" : "momReservoirArea_MomReservoirArea_MomWarehouseName_ID",
                        "bindingPath" : "momReservoirArea.momReservoirArea_MomWarehouseName_ID"
                      }, {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "id" : "b6b52d80-6b82-450b-8944-5f1409934da8",
                        "originalId" : "b6b52d80-6b82-450b-8944-5f1409934da8",
                        "label" : "momReservoirArea_MomWarehouseName_MomWarehouseName",
                        "code" : "MomWarehouseName(MomWarehouseName)",
                        "name" : "仓库名称",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 99,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomReservoirArea.MomReservoirArea_MomWarehouseName_MomWarehouseName",
                        "bindingField" : "momReservoirArea_MomReservoirArea_MomWarehouseName_MomWarehouseName",
                        "bindingPath" : "momReservoirArea.momReservoirArea_MomWarehouseName_MomWarehouseName"
                      }, {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "id" : "ec58a649-c540-4652-be5c-2e36e3c9ca8f",
                        "originalId" : "ec58a649-c540-4652-be5c-2e36e3c9ca8f",
                        "label" : "momReservoirArea_MomAssignmentGroup_ID",
                        "code" : "ID(MomAssignmentGroup)",
                        "name" : "主键",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomReservoirArea.MomReservoirArea_MomAssignmentGroup_ID",
                        "bindingField" : "momReservoirArea_MomReservoirArea_MomAssignmentGroup_ID",
                        "bindingPath" : "momReservoirArea.momReservoirArea_MomAssignmentGroup_ID"
                      }, {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "id" : "fe5d0033-f197-4edc-992f-dbc915d7a173",
                        "originalId" : "fe5d0033-f197-4edc-992f-dbc915d7a173",
                        "label" : "momReservoirArea_MomAssignmentGroup_MomTeamName",
                        "code" : "MomTeamName(MomAssignmentGroup)",
                        "name" : "班组名称",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomReservoirArea.MomReservoirArea_MomAssignmentGroup_MomTeamName",
                        "bindingField" : "momReservoirArea_MomReservoirArea_MomAssignmentGroup_MomTeamName",
                        "bindingPath" : "momReservoirArea.momReservoirArea_MomAssignmentGroup_MomTeamName"
                      } ],
                      "name" : "DGMOMGLLJJCKGLKQXX4333",
                      "displayName" : "库区信息"
                    },
                    "path" : "MomReservoirArea",
                    "bindingField" : "momReservoirArea",
                    "bindingPath" : "momReservoirArea"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "id" : "4afeb4d9-edcc-4844-b866-6150c5085238",
                    "originalId" : "4afeb4d9-edcc-4844-b866-6150c5085238",
                    "label" : "momNumber",
                    "code" : "MomNumber",
                    "name" : "入库数量",
                    "type" : {
                      "$type" : "NumericType",
                      "precision" : 2,
                      "length" : 18,
                      "name" : "Number",
                      "displayName" : "数字"
                    },
                    "path" : "MomNumber",
                    "bindingField" : "momNumber",
                    "bindingPath" : "momNumber"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "id" : "3a305e78-3173-4908-a4d3-b9e0398309e8",
                    "originalId" : "3a305e78-3173-4908-a4d3-b9e0398309e8",
                    "label" : "momBoxNo",
                    "code" : "MomBoxNo",
                    "name" : "箱号",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBoxNo",
                    "bindingField" : "momBoxNo",
                    "bindingPath" : "momBoxNo"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "MultiTextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "id" : "4ff7059d-b9ac-431d-b4be-f7749dfffeba",
                    "originalId" : "4ff7059d-b9ac-431d-b4be-f7749dfffeba",
                    "label" : "momNotes",
                    "code" : "MomNotes",
                    "name" : "备注",
                    "type" : {
                      "$type" : "TextType",
                      "length" : 0,
                      "name" : "Text",
                      "displayName" : "文本"
                    },
                    "path" : "MomNotes",
                    "bindingField" : "momNotes",
                    "bindingPath" : "momNotes"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "CheckBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "id" : "3d9b5138-49e3-4b51-8e32-7dba9afdba23",
                    "originalId" : "3d9b5138-49e3-4b51-8e32-7dba9afdba23",
                    "label" : "momDataState",
                    "code" : "MomDataState",
                    "name" : "数据状态(0:有效，1:无效)",
                    "type" : {
                      "$type" : "BooleanType",
                      "name" : "Boolean",
                      "displayName" : "布尔"
                    },
                    "path" : "MomDataState",
                    "bindingField" : "momDataState",
                    "bindingPath" : "momDataState"
                  }, {
                    "$type" : "ComplexField",
                    "id" : "77d6622e-508c-4f00-9b8f-4ac86944ab73",
                    "originalId" : "77d6622e-508c-4f00-9b8f-4ac86944ab73",
                    "label" : "momCreateEdit",
                    "code" : "MomCreateEdit",
                    "name" : "新增和更新的人和时间",
                    "type" : {
                      "$type" : "ObjectType",
                      "name" : "AdministrativeInfo77d6",
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "id" : "77d6622e-cbd0-415b-b9b5-2dd85c02e3d8",
                        "originalId" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8",
                        "label" : "createdBy",
                        "code" : "CreatedBy",
                        "name" : "创建人",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 256,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomCreateEdit.CreatedBy",
                        "bindingField" : "momCreateEdit_CreatedBy",
                        "bindingPath" : "momCreateEdit.createdBy"
                      }, {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "DateBox",
                          "format" : "'yyyy-MM-dd'"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "id" : "77d6622e-1961-459e-8e08-c613ea144d1c",
                        "originalId" : "c4b07f76-1961-459e-8e08-c613ea144d1c",
                        "label" : "createdOn",
                        "code" : "CreatedOn",
                        "name" : "创建时间",
                        "type" : {
                          "$type" : "DateTimeType",
                          "name" : "DateTime",
                          "displayName" : "日期时间"
                        },
                        "path" : "MomCreateEdit.CreatedOn",
                        "bindingField" : "momCreateEdit_CreatedOn",
                        "bindingPath" : "momCreateEdit.createdOn"
                      }, {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "id" : "77d6622e-db7d-4441-a911-2d11ca7e8a44",
                        "originalId" : "980fa808-db7d-4441-a911-2d11ca7e8a44",
                        "label" : "lastChangedBy",
                        "code" : "LastChangedBy",
                        "name" : "最后修改人",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 256,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomCreateEdit.LastChangedBy",
                        "bindingField" : "momCreateEdit_LastChangedBy",
                        "bindingPath" : "momCreateEdit.lastChangedBy"
                      }, {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "DateBox",
                          "format" : "'yyyy-MM-dd'"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "id" : "77d6622e-495b-4f29-a8fa-30644dd72fe6",
                        "originalId" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6",
                        "label" : "lastChangedOn",
                        "code" : "LastChangedOn",
                        "name" : "最后修改时间",
                        "type" : {
                          "$type" : "DateTimeType",
                          "name" : "DateTime",
                          "displayName" : "日期时间"
                        },
                        "path" : "MomCreateEdit.LastChangedOn",
                        "bindingField" : "momCreateEdit_LastChangedOn",
                        "bindingPath" : "momCreateEdit.lastChangedOn"
                      } ],
                      "displayName" : "更新信息"
                    },
                    "path" : "MomCreateEdit",
                    "bindingField" : "momCreateEdit",
                    "bindingPath" : "momCreateEdit"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "EnumField"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "id" : "42730bb6-1761-4cec-b848-7dbdac2925a2",
                    "originalId" : "42730bb6-1761-4cec-b848-7dbdac2925a2",
                    "label" : "momRedRush",
                    "code" : "MomRedRush",
                    "name" : "是否红冲",
                    "type" : {
                      "$type" : "EnumType",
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
                      } ],
                      "name" : "Enum",
                      "displayName" : "枚举"
                    },
                    "path" : "MomRedRush",
                    "bindingField" : "momRedRush",
                    "bindingPath" : "momRedRush"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "id" : "a3b8e724-7b74-487e-8cab-71dc02171c73",
                    "originalId" : "a3b8e724-7b74-487e-8cab-71dc02171c73",
                    "label" : "momlnOrOutBoundTime",
                    "code" : "MomlnOrOutBoundTime",
                    "name" : "出入库时间",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomlnOrOutBoundTime",
                    "bindingField" : "momlnOrOutBoundTime",
                    "bindingPath" : "momlnOrOutBoundTime"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "id" : "3b11e2be-c075-4691-831b-8ae42e7f9ced",
                    "originalId" : "3b11e2be-c075-4691-831b-8ae42e7f9ced",
                    "label" : "momFlag",
                    "code" : "MomFlag",
                    "name" : "红冲后新数据的id",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomFlag",
                    "bindingField" : "momFlag",
                    "bindingPath" : "momFlag"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "id" : "42ed5cb6-623f-40cf-b06a-6b30343143ae",
                    "originalId" : "42ed5cb6-623f-40cf-b06a-6b30343143ae",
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
                    "id" : "4b559a70-db13-4548-ab04-369aaf6c45b5",
                    "code" : "ReturnableInventoryQuantity",
                    "originalId" : "4b559a70-db13-4548-ab04-369aaf6c45b5",
                    "bindingPath" : "returnableInventoryQuantity",
                    "bindingField" : "returnableInventoryQuantity",
                    "name" : "可退库数量"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "defaultValue" : "",
                    "path" : "MomMaterialCode",
                    "id" : "36ab9ba5-a311-4985-9f61-0f5961cec4d6",
                    "originalId" : "36ab9ba5-a311-4985-9f61-0f5961cec4d6",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 100,
                      "name" : "String"
                    },
                    "label" : "momMaterialCode",
                    "code" : "MomMaterialCode",
                    "bindingField" : "momMaterialCode",
                    "bindingPath" : "momMaterialCode",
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
                    "id" : "69f23890-1306-447f-bdec-310e3cd2f877",
                    "originalId" : "69f23890-1306-447f-bdec-310e3cd2f877",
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
                    "id" : "10b28590-6955-4054-ae02-9bacc1e1d2a3",
                    "originalId" : "10b28590-6955-4054-ae02-9bacc1e1d2a3",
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
                    "id" : "4dc7c88d-af64-4ace-9b91-4eaffeb054be",
                    "originalId" : "4dc7c88d-af64-4ace-9b91-4eaffeb054be",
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
                  "name" : "DGMOMLJCRKMXSYM",
                  "displayName" : "零件出入库明细"
                }
              } ],
              "name" : "DGMOMLJCRKSYM",
              "displayName" : "零件出入库"
            },
            "label" : "dgmomljcrksyms",
            "code" : "DGMOMLJCRKSYM"
          } ]
        } ],
        "states" : [ ],
        "contents" : [ ],
        "stateMachines" : [ {
          "id" : "Returnstore_state_machine",
          "name" : "退库_frm",
          "uri" : "81318e4b-3196-4e49-81c9-1e55762fdac6",
          "code" : "Returnstore_frm",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMLJEJKLJCRK.DGMOMGLFGMLJEJKLJCRK.Front"
        } ],
        "viewmodels" : [ {
          "id" : "root-viewmodel",
          "code" : "root-viewmodel",
          "name" : "零件出入库",
          "fields" : [ ],
          "stateMachine" : "Returnstore_state_machine",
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
            "id" : "af8f4961-30e4-44d9-b5fb-b4b0f2a2a0f9",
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
              "value" : "modalcontainer_5939",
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
            "id" : "2f01bdb3-2661-4986-858e-84c5bcac717f",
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
              "value" : "modalcontainer_5939",
              "defaultValue" : null
            }, {
              "name" : "params",
              "shownName" : "传递给弹框的表单变量",
              "value" : "{\"id\":\"{DATA~/#{data-grid-component}/id}\",\"action\":\"LoadAndEdit1\"}",
              "defaultValue" : null
            } ],
            "handlerName" : "openDialog",
            "cmpId" : "622b5a66-ea4e-4b29-a9ba-7fa59622aafa",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "79af9c2d-73e3-4e98-b22a-f2ad75639b6a",
            "code" : "rootviewmodelmymethodTK1",
            "name" : "选择单条数据1",
            "params" : [ {
              "name" : "method",
              "shownName" : "method",
              "value" : "rootviewmodelopenDialog2",
              "defaultValue" : null
            } ],
            "handlerName" : "mymethodTK",
            "cmpId" : "73064290-ea0b-4476-a323-bc34745a438c",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "b2fee396-81f3-465b-baff-095d067ba775",
            "code" : "rootviewmodeltoolBarItemClickTK1",
            "name" : "复制点击事件1",
            "params" : [ ],
            "handlerName" : "toolBarItemClickTK",
            "cmpId" : "73064290-ea0b-4476-a323-bc34745a438c",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "f5c389fc-4f23-4ef1-a992-770bb056d61b",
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
              "value" : "modalcontainer_5939",
              "defaultValue" : null
            }, {
              "name" : "params",
              "shownName" : "传递给弹框的表单变量",
              "value" : "{\"id\":\"{DATA~/#{data-grid-component}/id}\",\"action\":\"rootviewmodelcopytk1\"}",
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
            "id" : "4532776d-8fd6-4626-bbbd-e10f8455f4d8",
            "fieldName" : "momWarehouseId_MomWarehouseId_MomWarehouseName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "1f3bc044-5269-4901-9329-0435ddf8c9ba",
            "fieldName" : "momDocumentTime",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "ddd592ca-7884-4c8e-8457-7904ebb6aa1c",
            "fieldName" : "momNotes",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "e84b3570-a4cf-42c9-8fb6-8ab848857545",
            "fieldName" : "momReturnNumber",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "7ddb9fbe-b2ae-4b91-b4c7-b534d5120661",
            "fieldName" : "momProductionPlan_MomProductionPlan_momJobNumber",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "5f25e3d3-ec30-4607-8bd7-f7b013ee1661",
            "fieldName" : "momProductionPlan_MomProductionPlan_momPartsDrawingNumber",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "b970d9cf-a349-4b83-9ed4-dfbb23545c9d",
            "fieldName" : "momProductionPlan_MomProductionPlan_momPartsDrawingName",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "b372f88d-8d85-4f19-95b8-2ba94bdc3f37",
            "fieldName" : "momTotalNumber",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "a75f9db1-f44e-4313-ba2e-df74e32cde33",
            "fieldName" : "momlnOrOutBoundTime",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "退库时间"
            }
          }, {
            "type" : "Form",
            "id" : "9b63578f-2a8a-4395-b3a6-711d52b3e83e",
            "fieldName" : "momNumber",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "退库数量"
            }
          }, {
            "type" : "Form",
            "id" : "831f33d1-e482-4af1-b4e1-8c3e69fad0ca",
            "fieldName" : "momWeight",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "0599b250-0630-47f6-a781-da19b28dde7c",
            "fieldName" : "momMaterialQuality",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "29f63b71-f8d9-4b4d-8010-d3aae1cddd90",
            "fieldName" : "momPartDrawingNumber",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "055a25b1-3aca-4c63-9115-7446e4075575",
            "fieldName" : "momPartName",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "aea0d2a5-3f18-4cee-822b-4af68dba4767",
            "fieldName" : "momPartNumber",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "8944bbbb-813e-44ab-9841-bbe2e14f9a26",
            "fieldName" : "momDocumentState",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "change",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "93b4d836-baf8-4b22-a7ef-c6b8c68e96c9",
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
            "id" : "564f8c5e-7af4-4007-a71a-b0c72b8a1629",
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
              "value" : "modalcontainer_0695",
              "defaultValue" : null
            }, {
              "name" : "params",
              "shownName" : "传递给弹框的表单变量",
              "value" : "{\"id\":\"{DATA~/#{data-grid-component}/id}\",\"action\":\"LoadAndView1\"}",
              "defaultValue" : null
            } ],
            "handlerName" : "openDialog",
            "cmpId" : "622b5a66-ea4e-4b29-a9ba-7fa59622aafa",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "f53f6a71-422a-42df-8e95-33442245e60b",
            "code" : "datagridcomponentviewmodelopenDialog2",
            "name" : "弹出窗口2",
            "params" : [ {
              "name" : "config",
              "shownName" : "模态框配置",
              "value" : "{\"width\":\"1200\",\"height\":\"800\",\"cancelChanges\":true,\"title\":\"\"}",
              "defaultValue" : null
            }, {
              "name" : "modalId",
              "shownName" : "模态框内的组件",
              "value" : "modalcontainer_0695",
              "defaultValue" : null
            }, {
              "name" : "params",
              "shownName" : "传递给弹框的表单变量",
              "value" : "{\"id\":\"{DATA~/#{data-grid-component}/id}\",\"action\":\"LoadAndEdit1\"}",
              "defaultValue" : null
            } ],
            "handlerName" : "openDialog",
            "cmpId" : "622b5a66-ea4e-4b29-a9ba-7fa59622aafa",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "8652b604-ef52-4507-9075-8eb55a0327b2",
            "code" : "datagridcomponentviewmodelisEdit1",
            "name" : "是否能编辑1",
            "params" : [ {
              "name" : "state",
              "shownName" : "state",
              "value" : "{DATA~/#{data-grid-component}/momDocumentState}",
              "defaultValue" : null
            } ],
            "handlerName" : "isEdit",
            "cmpId" : "73064290-ea0b-4476-a323-bc34745a438c",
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
                  "id" : "be061dad-650e-4ca2-8ba9-e80491860e21",
                  "labelCode" : "ID",
                  "code" : "ID",
                  "name" : "主键",
                  "control" : {
                    "id" : "be061dad-650e-4ca2-8ba9-e80491860e21",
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
                  "id" : "1e512f95-74b2-40ec-9da7-e0b43b38291b",
                  "labelCode" : "Version",
                  "code" : "Version",
                  "name" : "版本",
                  "control" : {
                    "id" : "1e512f95-74b2-40ec-9da7-e0b43b38291b",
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
                  "id" : "0a8acc11-ea68-4531-8109-247192997ad8",
                  "labelCode" : "MomCode",
                  "code" : "MomCode",
                  "name" : "单据编号",
                  "control" : {
                    "id" : "0a8acc11-ea68-4531-8109-247192997ad8",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "df22ace6-6192-4cb5-a54b-6b9c22154c71",
                  "labelCode" : "MomManufacturers",
                  "code" : "MomManufacturers",
                  "name" : "厂商",
                  "control" : {
                    "id" : "df22ace6-6192-4cb5-a54b-6b9c22154c71",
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
                  "id" : "89adb265-20a4-490f-9471-8f89816d37d4",
                  "labelCode" : "MomWarehouseId.MomWarehouseId_ID",
                  "code" : "ID",
                  "name" : "主键",
                  "control" : {
                    "id" : "89adb265-20a4-490f-9471-8f89816d37d4",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "4532776d-8fd6-4626-bbbd-e10f8455f4d8",
                  "labelCode" : "MomWarehouseId.MomWarehouseId_MomWarehouseName",
                  "code" : "MomWarehouseName",
                  "name" : "仓库名称",
                  "control" : {
                    "id" : "4532776d-8fd6-4626-bbbd-e10f8455f4d8",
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
                  "id" : "40fb00bc-cad5-438a-a81f-81b0fe5c4d67",
                  "labelCode" : "MomWarehouseId.MomWarehouseId_MomWarehouseCode",
                  "code" : "MomWarehouseCode",
                  "name" : "仓库编码",
                  "control" : {
                    "id" : "40fb00bc-cad5-438a-a81f-81b0fe5c4d67",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "482c924f-b9c1-4a3e-943b-adce9a6ee759",
                  "labelCode" : "MomWarehouseId.MomWarehouseId_MomWarehouseHead",
                  "code" : "MomWarehouseHead",
                  "name" : "仓库负责人",
                  "control" : {
                    "id" : "482c924f-b9c1-4a3e-943b-adce9a6ee759",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "ef140b7b-5bc2-4fb6-8c67-65833c46b136",
                  "labelCode" : "MomWarehouseId.MomWarehouseId_MomAffiliatedFactory",
                  "code" : "MomAffiliatedFactory",
                  "name" : "所属工厂",
                  "control" : {
                    "id" : "ef140b7b-5bc2-4fb6-8c67-65833c46b136",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "ece16ce0-451b-4cac-a22a-d905a7a86fd8",
                  "labelCode" : "MomWarehouseId.MomWarehouseId_MomWarehouseHead_ID",
                  "code" : "ID(MomWarehouseHead)",
                  "name" : "ID",
                  "control" : {
                    "id" : "ece16ce0-451b-4cac-a22a-d905a7a86fd8",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "1579a0f8-0210-4397-819b-65bef210de7c",
                  "labelCode" : "MomWarehouseId.MomWarehouseId_MomWarehouseHead_Name",
                  "code" : "Name(MomWarehouseHead)",
                  "name" : "车间名称",
                  "control" : {
                    "id" : "1579a0f8-0210-4397-819b-65bef210de7c",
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
                  "id" : "63aa798c-fc5b-4fe3-902c-67cc74bb2510",
                  "labelCode" : "MomWarehouseId.MomWarehouseId_MomAffiliatedFactory_ID",
                  "code" : "ID(MomAffiliatedFactory)",
                  "name" : "主键",
                  "control" : {
                    "id" : "63aa798c-fc5b-4fe3-902c-67cc74bb2510",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "6d87ab2f-ff92-41a2-a5a0-210273cccf1d",
                  "labelCode" : "MomWarehouseId.MomWarehouseId_MomAffiliatedFactory_MomFactoryName",
                  "code" : "MomFactoryName(MomAffiliatedFactory)",
                  "name" : "工厂名称",
                  "control" : {
                    "id" : "6d87ab2f-ff92-41a2-a5a0-210273cccf1d",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "b6d683ce-b2e2-4413-abe2-5ae588d22e28",
                  "labelCode" : "MomWarehouseId.MomWarehouseId_Workshopld",
                  "code" : "Workshopld",
                  "name" : "数据所属车间",
                  "control" : {
                    "id" : "b6d683ce-b2e2-4413-abe2-5ae588d22e28",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "19fc9a25-13ee-493b-a051-5e5e22b2b4bd",
                  "labelCode" : "MomDocumentType",
                  "code" : "MomDocumentType",
                  "name" : "单据类型",
                  "control" : {
                    "id" : "19fc9a25-13ee-493b-a051-5e5e22b2b4bd",
                    "controltype" : "dropdown",
                    "require" : false,
                    "valueType" : "1",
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
                    "className" : "",
                    "multiSelect" : false,
                    "panelHeight" : null,
                    "idField" : "value",
                    "textField" : "name",
                    "uri" : ""
                  }
                }, {
                  "id" : "1f3bc044-5269-4901-9329-0435ddf8c9ba",
                  "labelCode" : "MomDocumentTime",
                  "code" : "MomDocumentTime",
                  "name" : "单据时间",
                  "control" : {
                    "id" : "1f3bc044-5269-4901-9329-0435ddf8c9ba",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false,
                    "startFieldCode" : "MomDocumentTime",
                    "endFieldCode" : "MomDocumentTime",
                    "className" : "",
                    "returnFormat" : "yyyy-MM-dd"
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
                  "id" : "7ddb9fbe-b2ae-4b91-b4c7-b534d5120661",
                  "labelCode" : "MomProductionPlan.MomProductionPlan_momJobNumber",
                  "code" : "momJobNumber",
                  "name" : "工号",
                  "control" : {
                    "id" : "7ddb9fbe-b2ae-4b91-b4c7-b534d5120661",
                    "controltype" : "combolist-help",
                    "require" : false,
                    "className" : "",
                    "helpId" : "fc066f4e-5ced-45e1-a60b-3a6fdafa6708",
                    "uri" : "DGMOMLJCRKSYM.momProductionPlan_MomProductionPlan_momJobNumber",
                    "idField" : "id",
                    "valueField" : "id",
                    "textField" : "momJobNumber",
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
                  "id" : "5f25e3d3-ec30-4607-8bd7-f7b013ee1661",
                  "labelCode" : "MomProductionPlan.MomProductionPlan_momPartsDrawingNumber",
                  "code" : "momPartsDrawingNumber",
                  "name" : "部件图号",
                  "control" : {
                    "id" : "5f25e3d3-ec30-4607-8bd7-f7b013ee1661",
                    "controltype" : "combolist-help",
                    "require" : false,
                    "className" : "",
                    "helpId" : "fc066f4e-5ced-45e1-a60b-3a6fdafa6708",
                    "uri" : "DGMOMLJCRKSYM.momProductionPlan_MomProductionPlan_momPartsDrawingNumber",
                    "idField" : "id",
                    "valueField" : "id",
                    "textField" : "momPartsDrawingNumber",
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
                  "id" : "b970d9cf-a349-4b83-9ed4-dfbb23545c9d",
                  "labelCode" : "MomProductionPlan.MomProductionPlan_momPartsDrawingName",
                  "code" : "momPartsDrawingName",
                  "name" : "部件名称",
                  "control" : {
                    "id" : "b970d9cf-a349-4b83-9ed4-dfbb23545c9d",
                    "controltype" : "combolist-help",
                    "require" : false,
                    "className" : "",
                    "helpId" : "fc066f4e-5ced-45e1-a60b-3a6fdafa6708",
                    "uri" : "DGMOMLJCRKSYM.momProductionPlan_MomProductionPlan_momPartsDrawingName",
                    "idField" : "id",
                    "valueField" : "id",
                    "textField" : "momJobNumber",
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
                  "id" : "cd581109-8723-447c-ac31-ea4964e08adf",
                  "labelCode" : "MomProductionPlan.MomProductionPlan_ID",
                  "code" : "ID",
                  "name" : "主键",
                  "control" : {
                    "id" : "cd581109-8723-447c-ac31-ea4964e08adf",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "b16524ed-337b-444e-b623-586c11868bd9",
                  "labelCode" : "MomDataState",
                  "code" : "MomDataState",
                  "name" : "数据状态(0:有效，1:无效)",
                  "control" : {
                    "id" : "b16524ed-337b-444e-b623-586c11868bd9",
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
                  "id" : "de42e5a1-cbd0-415b-b9b5-2dd85c02e3d8",
                  "labelCode" : "MomCreateEdit.CreatedBy",
                  "code" : "CreatedBy",
                  "name" : "创建人",
                  "control" : {
                    "id" : "de42e5a1-cbd0-415b-b9b5-2dd85c02e3d8",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "de42e5a1-1961-459e-8e08-c613ea144d1c",
                  "labelCode" : "MomCreateEdit.CreatedOn",
                  "code" : "CreatedOn",
                  "name" : "创建时间",
                  "control" : {
                    "id" : "de42e5a1-1961-459e-8e08-c613ea144d1c",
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
                  "id" : "de42e5a1-db7d-4441-a911-2d11ca7e8a44",
                  "labelCode" : "MomCreateEdit.LastChangedBy",
                  "code" : "LastChangedBy",
                  "name" : "最后修改人",
                  "control" : {
                    "id" : "de42e5a1-db7d-4441-a911-2d11ca7e8a44",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "de42e5a1-495b-4f29-a8fa-30644dd72fe6",
                  "labelCode" : "MomCreateEdit.LastChangedOn",
                  "code" : "LastChangedOn",
                  "name" : "最后修改时间",
                  "control" : {
                    "id" : "de42e5a1-495b-4f29-a8fa-30644dd72fe6",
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
                  "id" : "b372f88d-8d85-4f19-95b8-2ba94bdc3f37",
                  "labelCode" : "MomTotalNumber",
                  "code" : "MomTotalNumber",
                  "name" : "库存总数",
                  "control" : {
                    "id" : "b372f88d-8d85-4f19-95b8-2ba94bdc3f37",
                    "controltype" : "number",
                    "require" : false,
                    "className" : "",
                    "textAlign" : "left",
                    "precision" : 0,
                    "isBigNumber" : false
                  }
                }, {
                  "id" : "e0eca3fe-31bf-419f-a3e7-3474afd4cc7f",
                  "labelCode" : "MomOutCode",
                  "code" : "MomOutCode",
                  "name" : "出库单据编号",
                  "control" : {
                    "id" : "e0eca3fe-31bf-419f-a3e7-3474afd4cc7f",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "e84b3570-a4cf-42c9-8fb6-8ab848857545",
                  "labelCode" : "MomReturnNumber",
                  "code" : "MomReturnNumber",
                  "name" : "退库单据编号",
                  "control" : {
                    "id" : "e84b3570-a4cf-42c9-8fb6-8ab848857545",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "29f63b71-f8d9-4b4d-8010-d3aae1cddd90",
                  "labelCode" : "MomPartDrawingNumber",
                  "code" : "MomPartDrawingNumber",
                  "name" : "零件图号",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "29f63b71-f8d9-4b4d-8010-d3aae1cddd90",
                    "controltype" : "combolist-help",
                    "require" : false,
                    "helpId" : "7c02c5e5-039a-473e-a4d3-456eb4778461",
                    "uri" : "DGMOMLJCRKSYM.momPartDrawingNumber",
                    "idField" : "id",
                    "valueField" : "id",
                    "textField" : "drawing",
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
                    "className" : ""
                  }
                }, {
                  "id" : "8944bbbb-813e-44ab-9841-bbe2e14f9a26",
                  "labelCode" : "MomDocumentState",
                  "code" : "MomDocumentState",
                  "name" : "单据状态",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "8944bbbb-813e-44ab-9841-bbe2e14f9a26",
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
                } ],
                "presetFieldConfigs" : [ {
                  "id" : "e84b3570-a4cf-42c9-8fb6-8ab848857545",
                  "labelCode" : "MomReturnNumber",
                  "code" : "MomReturnNumber",
                  "name" : "退库单据编号",
                  "control" : {
                    "id" : "e84b3570-a4cf-42c9-8fb6-8ab848857545",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "4532776d-8fd6-4626-bbbd-e10f8455f4d8",
                  "labelCode" : "MomWarehouseId.MomWarehouseId_MomWarehouseName",
                  "code" : "MomWarehouseName",
                  "name" : "仓库名称",
                  "control" : {
                    "id" : "4532776d-8fd6-4626-bbbd-e10f8455f4d8",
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
                  "id" : "7ddb9fbe-b2ae-4b91-b4c7-b534d5120661",
                  "labelCode" : "MomProductionPlan.MomProductionPlan_momJobNumber",
                  "code" : "momJobNumber",
                  "name" : "工号",
                  "control" : {
                    "id" : "7ddb9fbe-b2ae-4b91-b4c7-b534d5120661",
                    "controltype" : "combolist-help",
                    "require" : false,
                    "className" : "",
                    "helpId" : "fc066f4e-5ced-45e1-a60b-3a6fdafa6708",
                    "uri" : "DGMOMLJCRKSYM.momProductionPlan_MomProductionPlan_momJobNumber",
                    "idField" : "id",
                    "valueField" : "id",
                    "textField" : "momJobNumber",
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
                  "id" : "5f25e3d3-ec30-4607-8bd7-f7b013ee1661",
                  "labelCode" : "MomProductionPlan.MomProductionPlan_momPartsDrawingNumber",
                  "code" : "momPartsDrawingNumber",
                  "name" : "部件图号",
                  "control" : {
                    "id" : "5f25e3d3-ec30-4607-8bd7-f7b013ee1661",
                    "controltype" : "combolist-help",
                    "require" : false,
                    "className" : "",
                    "helpId" : "fc066f4e-5ced-45e1-a60b-3a6fdafa6708",
                    "uri" : "DGMOMLJCRKSYM.momProductionPlan_MomProductionPlan_momPartsDrawingNumber",
                    "idField" : "id",
                    "valueField" : "id",
                    "textField" : "momPartsDrawingNumber",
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
                  "id" : "b970d9cf-a349-4b83-9ed4-dfbb23545c9d",
                  "labelCode" : "MomProductionPlan.MomProductionPlan_momPartsDrawingName",
                  "code" : "momPartsDrawingName",
                  "name" : "部件名称",
                  "control" : {
                    "id" : "b970d9cf-a349-4b83-9ed4-dfbb23545c9d",
                    "controltype" : "combolist-help",
                    "require" : false,
                    "className" : "",
                    "helpId" : "fc066f4e-5ced-45e1-a60b-3a6fdafa6708",
                    "uri" : "DGMOMLJCRKSYM.momProductionPlan_MomProductionPlan_momPartsDrawingName",
                    "idField" : "id",
                    "valueField" : "id",
                    "textField" : "momJobNumber",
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
                  "id" : "1f3bc044-5269-4901-9329-0435ddf8c9ba",
                  "labelCode" : "MomDocumentTime",
                  "code" : "MomDocumentTime",
                  "name" : "单据时间",
                  "control" : {
                    "id" : "1f3bc044-5269-4901-9329-0435ddf8c9ba",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false,
                    "startFieldCode" : "MomDocumentTime",
                    "endFieldCode" : "MomDocumentTime",
                    "className" : "",
                    "returnFormat" : "yyyy-MM-dd"
                  }
                } ],
                "formId" : "Returnstore",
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
                    "html" : "<span class=\"f-title-icon f-text-orna-manage\"><i class=\"f-icon f-icon-page-title-administer\"></i></span><h4 class=\"f-title-text\">{{'title'|lang:lang:'退库'}}</h4>"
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
                    "click" : "rootviewmodeltoolBarItemClickTK1",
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
                    "click" : "rootviewmodelmymethodTK1",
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
                "id" : "modalcontainer_5939",
                "type" : "ModalContainer",
                "appearance" : null,
                "visible" : true,
                "contentType" : "form",
                "externalCmp" : "LJTKWH-3pa2-component",
                "url" : null,
                "useIsolateJs" : true,
                "component" : "LJTKWH-3pa2-component-LJTKWH-root-component"
              }, {
                "id" : "modalcontainer_0695",
                "type" : "ModalContainer",
                "appearance" : null,
                "visible" : true,
                "contentType" : "form",
                "externalCmp" : "PartReturnhistory-2f7h-component",
                "url" : null,
                "useIsolateJs" : false,
                "component" : "PartReturnhistory-2f7h-component-PartReturnhistory-root-component"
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
                "id" : "momReturnNumber_e84b3570_0zou",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "退库单据编号",
                "captionTemplate" : null,
                "dataField" : "momReturnNumber",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momReturnNumber",
                  "field" : "e84b3570-a4cf-42c9-8fb6-8ab848857545",
                  "fullPath" : "MomReturnNumber"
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
                "id" : "momDocumentTime_1f3bc044_eldx",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "单据时间",
                "captionTemplate" : null,
                "dataField" : "momDocumentTime",
                "dataType" : "datetime",
                "binding" : {
                  "type" : "Form",
                  "path" : "momDocumentTime",
                  "field" : "1f3bc044-5269-4901-9329-0435ddf8c9ba",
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
                "id" : "momDocumentState_8944bbbb_cnsv",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "单据状态",
                "binding" : {
                  "type" : "Form",
                  "path" : "momDocumentState",
                  "field" : "8944bbbb-813e-44ab-9841-bbe2e14f9a26",
                  "fullPath" : "MomDocumentState"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momDocumentState",
                "dataType" : "enum",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : null,
                "draggable" : false,
                "frozen" : "none",
                "sortable" : true,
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
                  "type" : "enum"
                },
                "showTips" : false,
                "tipContent" : null,
                "multiLanguage" : false,
                "visible" : true,
                "enableFilter" : false,
                "headerStyler" : "",
                "styler" : "(value, rowData, rowIndex) => {\r\n    if (value == '2') {\r\n        return {\r\n            style: {\r\n                color: 'red',\r\n                fontWeight: 800\r\n            }\r\n        };\r\n    } else if (value == '0') {\r\n       return {\r\n            style: {\r\n                color: '#67c23a',\r\n                fontWeight: 800\r\n            }\r\n        }; \r\n    }else {\r\n        return {\r\n            style: {\r\n                color: '#2d2f33',\r\n                fontWeight: 800\r\n            }\r\n        };\r\n    }\r\n}",
                "localization" : false,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momWarehouseId_MomWarehouseId_MomWarehouseName_4532776d_o9w0",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "仓库名称",
                "captionTemplate" : null,
                "dataField" : "momWarehouseId.momWarehouseId_MomWarehouseName",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momWarehouseId_MomWarehouseId_MomWarehouseName",
                  "field" : "4532776d-8fd6-4626-bbbd-e10f8455f4d8",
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
                "id" : "momProductionPlan_MomProductionPlan_momJobNumber_7ddb9fbe_clwv",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "工号",
                "binding" : {
                  "type" : "Form",
                  "path" : "momProductionPlan_MomProductionPlan_momJobNumber",
                  "field" : "7ddb9fbe-b2ae-4b91-b4c7-b534d5120661",
                  "fullPath" : "MomProductionPlan.MomProductionPlan_momJobNumber"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momProductionPlan.momProductionPlan_momJobNumber",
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
                "id" : "momProductionPlan_MomProductionPlan_momPartsDrawingNumber_5f25e3d3_rymx",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "部件图号",
                "binding" : {
                  "type" : "Form",
                  "path" : "momProductionPlan_MomProductionPlan_momPartsDrawingNumber",
                  "field" : "5f25e3d3-ec30-4607-8bd7-f7b013ee1661",
                  "fullPath" : "MomProductionPlan.MomProductionPlan_momPartsDrawingNumber"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momProductionPlan.momProductionPlan_momPartsDrawingNumber",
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
                "id" : "momProductionPlan_MomProductionPlan_momPartsDrawingName_b970d9cf_iean",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "部件名称",
                "binding" : {
                  "type" : "Form",
                  "path" : "momProductionPlan_MomProductionPlan_momPartsDrawingName",
                  "field" : "b970d9cf-a349-4b83-9ed4-dfbb23545c9d",
                  "fullPath" : "MomProductionPlan.MomProductionPlan_momPartsDrawingName"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momProductionPlan.momProductionPlan_momPartsDrawingName",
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
                "id" : "momPartDrawingNumber_29f63b71_yhf9",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "零件图号",
                "binding" : {
                  "type" : "Form",
                  "path" : "momPartDrawingNumber",
                  "field" : "29f63b71-f8d9-4b4d-8010-d3aae1cddd90",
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
                "id" : "momPartName_055a25b1_3nqc",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "零件名称",
                "binding" : {
                  "type" : "Form",
                  "path" : "momPartName",
                  "field" : "055a25b1-3aca-4c63-9115-7446e4075575",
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
                "id" : "momPartNumber_aea0d2a5_c9yi",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "零件编号",
                "binding" : {
                  "type" : "Form",
                  "path" : "momPartNumber",
                  "field" : "aea0d2a5-3f18-4cee-822b-4af68dba4767",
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
                "id" : "momTotalNumber_b372f88d_o00l",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "库存总数",
                "binding" : {
                  "type" : "Form",
                  "path" : "momTotalNumber",
                  "field" : "b372f88d-8d85-4f19-95b8-2ba94bdc3f37",
                  "fullPath" : "MomTotalNumber"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momTotalNumber",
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
                "visible" : false,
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
                "visibleControlledByRules" : true
              }, {
                "id" : "momNumber_9b63578f_pe07",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "退库数量",
                "binding" : {
                  "type" : "Form",
                  "path" : "momNumber",
                  "field" : "9b63578f-2a8a-4395-b3a6-711d52b3e83e",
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
                "id" : "momMaterialQuality_0599b250_zngw",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "材质",
                "binding" : {
                  "type" : "Form",
                  "path" : "momMaterialQuality",
                  "field" : "0599b250-0630-47f6-a781-da19b28dde7c",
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
                "id" : "momWeight_831f33d1_iz5q",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "重量",
                "binding" : {
                  "type" : "Form",
                  "path" : "momWeight",
                  "field" : "831f33d1-e482-4af1-b4e1-8c3e69fad0ca",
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
                "id" : "momlnOrOutBoundTime_a75f9db1_x74u",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "退库时间",
                "binding" : {
                  "type" : "Form",
                  "path" : "momlnOrOutBoundTime",
                  "field" : "a75f9db1-f44e-4313-ba2e-df74e32cde33",
                  "fullPath" : "MomlnOrOutBoundTime"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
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
                "localizationType" : "DateTime",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momNotes_ddd592ca_n0uu",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "备注",
                "captionTemplate" : null,
                "dataField" : "momNotes",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momNotes",
                  "field" : "ddd592ca-7884-4c8e-8457-7904ebb6aa1c",
                  "fullPath" : "MomNotes"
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
                "id" : "momHandledBy_MomHandledBy_Name_93b4d836_juq3",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "名称",
                "binding" : {
                  "type" : "Form",
                  "path" : "momHandledBy_MomHandledBy_Name",
                  "field" : "93b4d836-baf8-4b22-a7ef-c6b8c68e96c9",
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
              } ],
              "focusedItem" : null,
              "focusedIndex" : null,
              "identifyField" : null,
              "multiSelect" : true,
              "selectable" : null,
              "showCheckbox" : true,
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
              "customCommandColumnTempl" : "<div class=\"f-btn-group \">\r\n    <div class=\"btn-group-sm btn-group f-btn-group-links\"><button (click)=\"this.viewModel.datagridcomponentviewmodelisEdit1()\" class=\"btn-link btn ng-star-inserted\">查看</button></div>\r\n</div>",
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
          "id" : "73064290-ea0b-4476-a323-bc34745a438c",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLFGMLJEJKLJCRK/bo-dgmomglfgmljejkljcrk-front/metadata/components",
          "name" : "Returnstore_frm_Controller.webcmd",
          "refedHandlers" : [ {
            "host" : "79af9c2d-73e3-4e98-b22a-f2ad75639b6a",
            "handler" : "mymethodTK"
          }, {
            "host" : "b2fee396-81f3-465b-baff-095d067ba775",
            "handler" : "toolBarItemClickTK"
          }, {
            "host" : "8652b604-ef52-4507-9075-8eb55a0327b2",
            "handler" : "isEdit"
          } ],
          "code" : "Returnstore_frm_Controller",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMLJEJKLJCRK.DGMOMGLFGMLJEJKLJCRK.Front"
        }, {
          "id" : "622b5a66-ea4e-4b29-a9ba-7fa59622aafa",
          "path" : "igix/Web/WebCmp/bo-webcmp/metadata/webcmd",
          "name" : "DialogController.webcmd",
          "code" : "DialogController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp",
          "refedHandlers" : [ {
            "host" : "564f8c5e-7af4-4007-a71a-b0c72b8a1629",
            "handler" : "openDialog"
          }, {
            "host" : "af8f4961-30e4-44d9-b5fb-b4b0f2a2a0f9",
            "handler" : "openDialog"
          }, {
            "host" : "2f01bdb3-2661-4986-858e-84c5bcac717f",
            "handler" : "openDialog"
          }, {
            "host" : "f5c389fc-4f23-4ef1-a992-770bb056d61b",
            "handler" : "openDialog"
          }, {
            "host" : "f53f6a71-422a-42df-8e95-33442245e60b",
            "handler" : "openDialog"
          } ]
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
          }, {
            "code" : "filter1",
            "name" : "查询1",
            "command" : "Filter1",
            "path" : "root-viewmodel.Filter1",
            "componentId" : "root-component"
          } ],
          "states" : [ ]
        },
        "subscriptions" : [ {
          "sourceComponent" : "LJTKWH-3pa2-component",
          "subscribeOn" : "saveclick",
          "targetComponent" : "Returnstore",
          "invoke" : "load1",
          "invokeComponentId" : "root-component",
          "paramMappings" : [ ]
        }, {
          "sourceComponent" : "LJTKWH-3pa2-component",
          "subscribeOn" : "savecaogao",
          "targetComponent" : "Returnstore",
          "invoke" : "filter1",
          "invokeComponentId" : "root-component",
          "paramMappings" : [ ]
        } ],
        "extraImports" : [ ],
        "expressions" : [ ],
        "metadataId" : "2d6a337c-ef73-462d-a096-86c7d157c86f",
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
                "id" : "af8f4961-30e4-44d9-b5fb-b4b0f2a2a0f9",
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
                  "value" : "modalcontainer_5939",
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
                "id" : "b2fee396-81f3-465b-baff-095d067ba775",
                "label" : "rootviewmodeltoolBarItemClickTK1",
                "name" : "复制点击事件1",
                "handlerName" : "toolBarItemClickTK",
                "params" : [ ],
                "cmpId" : "73064290-ea0b-4476-a323-bc34745a438c",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "73064290-ea0b-4476-a323-bc34745a438c",
                "label" : "Returnstore_frm_Controller",
                "name" : "退库_frm_Controller"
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
                "id" : "79af9c2d-73e3-4e98-b22a-f2ad75639b6a",
                "label" : "rootviewmodelmymethodTK1",
                "name" : "选择单条数据1",
                "handlerName" : "mymethodTK",
                "params" : [ {
                  "name" : "method",
                  "shownName" : "method",
                  "value" : "rootviewmodelopenDialog2",
                  "defaultValue" : null
                } ],
                "cmpId" : "73064290-ea0b-4476-a323-bc34745a438c",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "73064290-ea0b-4476-a323-bc34745a438c",
                "label" : "Returnstore_frm_Controller",
                "name" : "退库_frm_Controller"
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
          "id" : "LJTKWH-3pa2-component",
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
          "containerId" : "modalcontainer_5939",
          "useIsolateJs" : true,
          "projectName" : "bo-dgmomglfgmljejkljcrk-front",
          "serviceUnitPath" : "DGMOMPT/DGMOMGL",
          "contentType" : "form"
        }, {
          "id" : "PartReturnhistory-2f7h-component",
          "uri" : "142a65b2-5ae8-407c-bc24-17d94e080cc5",
          "name" : "退库历史查看",
          "code" : "PartReturnhistory",
          "fileName" : "PartReturnhistory.frm",
          "filePath" : "DGMOMPT/DGMOMGL/DGMOMGLFGMLJEJKLJCRK/bo-dgmomglfgmljejkljcrk-front/metadata/components",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMLJEJKLJCRK.DGMOMGLFGMLJEJKLJCRK.Front",
          "declarations" : {
            "events" : [ ],
            "commands" : [ ],
            "states" : [ ]
          },
          "type" : "ModalContainer",
          "containerId" : "modalcontainer_0695",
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
    }
  },
  "ExtendRule" : null,
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLFGMLJEJKLJCRK/bo-dgmomglfgmljejkljcrk-front/metadata/components",
  "ExtendProperty" : "",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}