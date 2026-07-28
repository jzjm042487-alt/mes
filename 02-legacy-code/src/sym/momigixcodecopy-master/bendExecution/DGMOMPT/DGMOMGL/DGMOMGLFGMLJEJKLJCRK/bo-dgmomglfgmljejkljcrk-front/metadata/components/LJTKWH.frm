{
  "Header" : {
    "Code" : "LJTKWH",
    "Type" : "Form",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMLJEJKLJCRK.DGMOMGLFGMLJEJKLJCRK.Front",
    "CertId" : null,
    "Name" : "退库维护",
    "FileName" : "LJTKWH.frm",
    "BizobjectID" : "e4ca6269-6433-35bc-95bc-65eabfc962d4",
    "Language" : null,
    "Extendable" : false,
    "NameLanguage" : null,
    "ID" : "0c3a2f89-427c-4f7a-8d75-ffe4e18a0658",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "0422bc1e-a177-4b66-a1f1-d35942e8a94b",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMLJEJKLJCRK.DGMOMGLFGMLJEJKLJCRK.Front",
      "Code" : "LJTKWH.frm",
      "Name" : "LJTKWH.frm",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "e4ca6269-6433-35bc-95bc-65eabfc962d4"
    }
  } ],
  "Content" : {
    "code" : null,
    "name" : null,
    "CreationDate" : null,
    "Id" : "0c3a2f89-427c-4f7a-8d75-ffe4e18a0658",
    "Contents" : {
      "module" : {
        "id" : "LJTKWH",
        "code" : "LJTKWH",
        "name" : "退库维护",
        "caption" : "退库维护",
        "type" : "Module",
        "creator" : "hqy",
        "creationDate" : "2023-10-12T08:47:56.285Z",
        "updateVersion" : "191104",
        "showTitle" : true,
        "bootstrap" : "card-template",
        "templateId" : "card-template",
        "schemas" : [ {
          "eapiId" : "1e7edff3-c198-469e-913f-dd4c23a4bdd3",
          "eapiCode" : "LJTKWH_frm",
          "eapiName" : "退库维护_frm",
          "eapiNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMLJEJKLJCRK.DGMOMGLFGMLJEJKLJCRK.Front",
          "voPath" : "DGMOMPT/DGMOMGL/DGMOMGLFGMLJEJKLJCRK/bo-dgmomglfgmljejkljcrk-front/metadata/components",
          "voNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMLJEJKLJCRK.DGMOMGLFGMLJEJKLJCRK.Front",
          "name" : "退库维护_frm",
          "id" : "f8ce386b-eddb-41d5-a50e-f738dc5dd38e",
          "sourceUri" : "api/dgmompt/dgmomgl/v1.0/LJTKWH_frm",
          "variables" : [ ],
          "sourceType" : "vo",
          "code" : "LJTKWH_frm",
          "extendProperties" : {
            "enableStdTimeFormat" : true
          },
          "entities" : [ {
            "name" : "零件出入库",
            "id" : "95eba986-e94f-4574-a094-a3776e056c13",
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
                "id" : "3ad110e9-e463-4449-b0df-4b1b4d8e71e8",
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
                "originalId" : "3ad110e9-e463-4449-b0df-4b1b4d8e71e8"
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
                "id" : "1bec2367-4680-4f48-9f86-a593b860ed7a",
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
                "originalId" : "1bec2367-4680-4f48-9f86-a593b860ed7a"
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
                "id" : "ef9ebac4-b028-4658-a796-7a0a59020c38",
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
                "originalId" : "ef9ebac4-b028-4658-a796-7a0a59020c38"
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
                "id" : "1838900d-a900-46b0-a1a5-cd5a7700a44b",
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
                "originalId" : "1838900d-a900-46b0-a1a5-cd5a7700a44b"
              }, {
                "$type" : "ComplexField",
                "name" : "入库仓库id",
                "id" : "495b5973-3334-47a9-920d-24798a9e6844",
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
                    "id" : "09d279fd-7c9a-491c-a357-1d4a08904dfb",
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
                    "originalId" : "09d279fd-7c9a-491c-a357-1d4a08904dfb"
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
                    "id" : "0553d39d-3436-4657-bb58-d5a342237fc1",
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
                    "originalId" : "0553d39d-3436-4657-bb58-d5a342237fc1"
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
                    "id" : "7e1f01d5-6a63-4e7d-a6bb-3640fe4caf54",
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
                    "originalId" : "7e1f01d5-6a63-4e7d-a6bb-3640fe4caf54"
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
                    "id" : "31c25fbf-16ea-4ef2-9db1-2828a78a1658",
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
                    "originalId" : "31c25fbf-16ea-4ef2-9db1-2828a78a1658"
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
                    "id" : "9108c541-10ab-4790-979a-01d1688c736b",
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
                    "originalId" : "9108c541-10ab-4790-979a-01d1688c736b"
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
                    "id" : "8036fccc-2768-4249-a7eb-f2616277bead",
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
                    "originalId" : "8036fccc-2768-4249-a7eb-f2616277bead"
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
                    "id" : "37fd1ba2-de33-4432-9609-490059e35986",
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
                    "originalId" : "37fd1ba2-de33-4432-9609-490059e35986"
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
                    "id" : "5217f9b3-e592-4371-a722-f383a382a5d3",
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
                    "originalId" : "5217f9b3-e592-4371-a722-f383a382a5d3"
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
                    "id" : "a566db0a-bbc4-4577-96b3-3ab8acb16aff",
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
                    "originalId" : "a566db0a-bbc4-4577-96b3-3ab8acb16aff"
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
                    "id" : "8cb4706f-259d-43b8-94d3-e8f3471a900b",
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
                    "originalId" : "8cb4706f-259d-43b8-94d3-e8f3471a900b"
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
                "originalId" : "495b5973-3334-47a9-920d-24798a9e6844"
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
                "id" : "99524d13-6b1b-4f68-80ff-f817b73fc073",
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
                "originalId" : "99524d13-6b1b-4f68-80ff-f817b73fc073"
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
                "id" : "28ec3128-8371-49c8-ac6f-8b98e939ef7f",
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
                "originalId" : "28ec3128-8371-49c8-ac6f-8b98e939ef7f"
              }, {
                "$type" : "ComplexField",
                "name" : "经手人",
                "id" : "4124115a-f7c1-407c-852d-8123306b3763",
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
                    "id" : "cf52289e-87fb-4dc3-aacb-9cb9fd0d9e45",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomHandledBy.MomHandledBy_ID",
                    "label" : "momHandledBy_ID",
                    "originalId" : "cf52289e-87fb-4dc3-aacb-9cb9fd0d9e45",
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
                    "id" : "924e4420-8a87-4b4e-a559-51c5fcc85816",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomHandledBy.MomHandledBy_Code",
                    "label" : "momHandledBy_Code",
                    "originalId" : "924e4420-8a87-4b4e-a559-51c5fcc85816",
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
                    "id" : "a2d776bf-0478-4314-b0e0-ae538448a22e",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomHandledBy.MomHandledBy_Name",
                    "label" : "momHandledBy_Name",
                    "originalId" : "a2d776bf-0478-4314-b0e0-ae538448a22e",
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
                "bindingPath" : "momHandledBy",
                "bindingField" : "momHandledBy",
                "code" : "MomHandledBy",
                "originalId" : "4124115a-f7c1-407c-852d-8123306b3763"
              }, {
                "$type" : "ComplexField",
                "name" : "生产计划id",
                "id" : "af694d9e-e47f-40c8-89be-6e1b8bdd63d8",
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
                    "id" : "fcfc14d7-b76e-4741-bc2a-a95c0db3e5a9",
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
                    "originalId" : "fcfc14d7-b76e-4741-bc2a-a95c0db3e5a9"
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
                    "id" : "df7b4855-836f-44ec-aaca-c9e97a4bfcda",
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
                    "originalId" : "df7b4855-836f-44ec-aaca-c9e97a4bfcda"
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
                    "id" : "6b8fc3bf-91ee-4d57-9d60-8513a51f6d94",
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
                    "originalId" : "6b8fc3bf-91ee-4d57-9d60-8513a51f6d94"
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
                    "id" : "52dd0d90-b0c4-49ee-8674-ea983f74fe51",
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
                    "originalId" : "52dd0d90-b0c4-49ee-8674-ea983f74fe51"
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
                "originalId" : "af694d9e-e47f-40c8-89be-6e1b8bdd63d8"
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
                "id" : "5f9d176b-6261-447f-adfd-db123df69fde",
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
                "originalId" : "5f9d176b-6261-447f-adfd-db123df69fde"
              }, {
                "$type" : "ComplexField",
                "name" : "新增和更新的人和时间",
                "id" : "dd1631a5-c8e1-4679-b1e3-6a3bc6c3b661",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "AdministrativeInfoDD16",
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
                    "id" : "dd1631a5-cbd0-415b-b9b5-2dd85c02e3d8",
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
                    "id" : "dd1631a5-1961-459e-8e08-c613ea144d1c",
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
                    "id" : "dd1631a5-db7d-4441-a911-2d11ca7e8a44",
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
                    "id" : "dd1631a5-495b-4f29-a8fa-30644dd72fe6",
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
                "originalId" : "dd1631a5-c8e1-4679-b1e3-6a3bc6c3b661"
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
                "id" : "f812212d-a2e4-4ee8-b97e-62363b28badf",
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
                "originalId" : "f812212d-a2e4-4ee8-b97e-62363b28badf"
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
                "id" : "c332c149-7bfd-4faa-aad6-c684f5bad0f5",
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
                "originalId" : "c332c149-7bfd-4faa-aad6-c684f5bad0f5"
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
                "id" : "912b73d1-0975-47ff-b9a0-f3779cfdb16e",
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
                "originalId" : "912b73d1-0975-47ff-b9a0-f3779cfdb16e"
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
                "id" : "95e97d82-6b11-40cb-95ae-83d7b98eccad",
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
                "originalId" : "95e97d82-6b11-40cb-95ae-83d7b98eccad"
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
                "id" : "8091463d-5b06-45e1-b496-07c976c3f2af",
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
                "originalId" : "8091463d-5b06-45e1-b496-07c976c3f2af"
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
                "originalId" : "a7b0fda4-e2bc-4d16-b3ac-8701d2e3feb3",
                "bindingPath" : "momReportLossesCode",
                "bindingField" : "momReportLossesCode",
                "label" : "momReportLossesCode",
                "name" : "报损编号",
                "id" : "a7b0fda4-e2bc-4d16-b3ac-8701d2e3feb3",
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
                "originalId" : "e0792e13-1523-4c4a-971e-7609cb93b3d0",
                "bindingPath" : "momReportOverflowCode",
                "bindingField" : "momReportOverflowCode",
                "label" : "momReportOverflowCode",
                "name" : "报溢编号",
                "id" : "e0792e13-1523-4c4a-971e-7609cb93b3d0",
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
                "originalId" : "60ad6db4-a61e-49a7-81f5-8b15c9c8dd10",
                "bindingPath" : "momTeamId",
                "bindingField" : "momTeamId",
                "label" : "momTeamId",
                "name" : "班组id",
                "id" : "60ad6db4-a61e-49a7-81f5-8b15c9c8dd10",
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
                    "originalId" : "9e732114-a342-4fd7-910f-d97d329d0dfe",
                    "bindingPath" : "momTeamId.momTeamId_ID",
                    "bindingField" : "momTeamId_MomTeamId_ID",
                    "label" : "momTeamId_ID",
                    "name" : "主键",
                    "id" : "9e732114-a342-4fd7-910f-d97d329d0dfe",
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
                    "originalId" : "22e82ada-2b57-44f5-8d55-b89685675ec6",
                    "bindingPath" : "momTeamId.momTeamId_MomTeamName",
                    "bindingField" : "momTeamId_MomTeamId_MomTeamName",
                    "label" : "momTeamId_MomTeamName",
                    "name" : "班组名称",
                    "id" : "22e82ada-2b57-44f5-8d55-b89685675ec6",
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
                "id" : "c685e70c-e649-4fde-a99d-4fc6bbf7d61f",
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
                "originalId" : "c685e70c-e649-4fde-a99d-4fc6bbf7d61f",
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
                "id" : "38bed95c-1b6d-4284-82bc-ff7bddb5918a",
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
                "originalId" : "38bed95c-1b6d-4284-82bc-ff7bddb5918a",
                "code" : "MomPartDrawingNo"
              }, {
                "$type" : "ComplexField",
                "name" : "申请人",
                "id" : "bc05857d-f1fd-4282-8979-10f26dbf9706",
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
                    "id" : "9b807753-f542-4da3-8fdf-7425519ae56a",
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
                    "originalId" : "9b807753-f542-4da3-8fdf-7425519ae56a",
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
                    "id" : "64d1cf7a-a65c-412b-9d0b-f1064e34bdc0",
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
                    "originalId" : "64d1cf7a-a65c-412b-9d0b-f1064e34bdc0",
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
                    "id" : "9b71e628-2b49-440b-9084-043e17811dab",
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
                    "originalId" : "9b71e628-2b49-440b-9084-043e17811dab",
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
                "originalId" : "bc05857d-f1fd-4282-8979-10f26dbf9706",
                "code" : "MomApplicant"
              } ],
              "primary" : "id",
              "entities" : [ {
                "name" : "零件出入库明细",
                "id" : "2d06a0f8-a9fb-4ae0-bacb-82549f160ed9",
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
                    "id" : "fe25d999-0654-4f91-a534-f8aedf91fa8c",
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
                    "originalId" : "fe25d999-0654-4f91-a534-f8aedf91fa8c"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : true,
                    "multiLanguage" : false,
                    "name" : "上级对象主键",
                    "id" : "f6fbcbc3-70aa-413f-9424-b6b5e6750318",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "ParentID",
                    "label" : "parentID",
                    "bindingPath" : "parentID",
                    "bindingField" : "parentID",
                    "code" : "ParentID",
                    "originalId" : "f6fbcbc3-70aa-413f-9424-b6b5e6750318"
                  }, {
                    "$type" : "ComplexField",
                    "name" : "零件清单id",
                    "id" : "76b2c1b6-d089-4bc3-aba2-02d754b2ba35",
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
                        "bindingPath" : "momPartList.momPartList",
                        "bindingField" : "momPartList",
                        "code" : "MomPartList",
                        "originalId" : "6bc38100-b755-4607-be35-d4d68550c5ca"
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
                        "id" : "bf2c7e08-7cd9-446b-be25-4b40219f9023",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomPartList.MomPartList_ID",
                        "label" : "momPartList_ID",
                        "bindingPath" : "momPartList.momPartList_ID",
                        "bindingField" : "momPartList_MomPartList_ID",
                        "code" : "ID",
                        "originalId" : "bf2c7e08-7cd9-446b-be25-4b40219f9023"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "multiLanguage" : false,
                        "name" : "图号(零件图)",
                        "id" : "70827b69-6752-475a-b275-2860b047c3f9",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 255,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomPartList.MomPartList_Drawing",
                        "label" : "momPartList_Drawing",
                        "bindingPath" : "momPartList.momPartList_Drawing",
                        "bindingField" : "momPartList_MomPartList_Drawing",
                        "code" : "Drawing",
                        "originalId" : "70827b69-6752-475a-b275-2860b047c3f9"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "multiLanguage" : false,
                        "name" : "零件编码",
                        "id" : "577789c0-08ee-4e5c-bf8d-787316635416",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 255,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomPartList.MomPartList_CompCode",
                        "label" : "momPartList_CompCode",
                        "bindingPath" : "momPartList.momPartList_CompCode",
                        "bindingField" : "momPartList_MomPartList_CompCode",
                        "code" : "CompCode",
                        "originalId" : "577789c0-08ee-4e5c-bf8d-787316635416"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "multiLanguage" : false,
                        "name" : "零件名称",
                        "id" : "4b96e95b-5263-40c5-9dc9-03fe37ed584f",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 255,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomPartList.MomPartList_CompName",
                        "label" : "momPartList_CompName",
                        "bindingPath" : "momPartList.momPartList_CompName",
                        "bindingField" : "momPartList_MomPartList_CompName",
                        "code" : "CompName",
                        "originalId" : "4b96e95b-5263-40c5-9dc9-03fe37ed584f"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "multiLanguage" : false,
                        "name" : "材料",
                        "id" : "d6dc37e2-99ae-4bf3-ba2f-36eef3a13df6",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 255,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomPartList.MomPartList_Mrl",
                        "label" : "momPartList_Mrl",
                        "bindingPath" : "momPartList.momPartList_Mrl",
                        "bindingField" : "momPartList_MomPartList_Mrl",
                        "code" : "Mrl",
                        "originalId" : "d6dc37e2-99ae-4bf3-ba2f-36eef3a13df6"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "multiLanguage" : false,
                        "name" : "单重",
                        "id" : "c4c94e9e-f963-411f-87ac-abe05c73be3d",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 255,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomPartList.MomPartList_SingleWeight",
                        "label" : "momPartList_SingleWeight",
                        "bindingPath" : "momPartList.momPartList_SingleWeight",
                        "bindingField" : "momPartList_MomPartList_SingleWeight",
                        "code" : "SingleWeight",
                        "originalId" : "c4c94e9e-f963-411f-87ac-abe05c73be3d"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "multiLanguage" : false,
                        "name" : "PLM零件规格",
                        "id" : "a1bf688a-0582-4d49-a4c8-244919ec952f",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 255,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomPartList.MomPartList_PlmGuige",
                        "label" : "momPartList_PlmGuige",
                        "bindingPath" : "momPartList.momPartList_PlmGuige",
                        "bindingField" : "momPartList_MomPartList_PlmGuige",
                        "code" : "PlmGuige",
                        "originalId" : "a1bf688a-0582-4d49-a4c8-244919ec952f"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "multiLanguage" : false,
                        "name" : "工艺路线",
                        "id" : "97c6a6ba-9b5a-448e-95e1-62731e517f15",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 255,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomPartList.MomPartList_RouteLine",
                        "label" : "momPartList_RouteLine",
                        "bindingPath" : "momPartList.momPartList_RouteLine",
                        "bindingField" : "momPartList_MomPartList_RouteLine",
                        "code" : "RouteLine",
                        "originalId" : "97c6a6ba-9b5a-448e-95e1-62731e517f15"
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
                        "id" : "0504f682-cc18-4ffc-ae1c-3817256d3d36",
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
                        "originalId" : "0504f682-cc18-4ffc-ae1c-3817256d3d36",
                        "code" : "SsbjGuid"
                      } ],
                      "primary" : "momPartList",
                      "entities" : [ ],
                      "name" : "DgFgmComponent6bc3",
                      "displayName" : "零件清单实体"
                    },
                    "path" : "MomPartList",
                    "label" : "momPartList",
                    "bindingPath" : "momPartList",
                    "bindingField" : "momPartList",
                    "code" : "MomPartList",
                    "originalId" : "76b2c1b6-d089-4bc3-aba2-02d754b2ba35"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "当前库存",
                    "id" : "9c763386-8210-4caa-ba85-6f9da693cbd0",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 18,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 2
                    },
                    "path" : "MomCurrentInventory",
                    "label" : "momCurrentInventory",
                    "bindingPath" : "momCurrentInventory",
                    "bindingField" : "momCurrentInventory",
                    "code" : "MomCurrentInventory",
                    "originalId" : "9c763386-8210-4caa-ba85-6f9da693cbd0"
                  }, {
                    "$type" : "ComplexField",
                    "name" : "入库货位",
                    "id" : "66c74f2c-95be-417a-bd59-3d6bb6617e49",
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
                        "id" : "e709e488-cffe-4ff5-880f-c9512d634cf4",
                        "originalId" : "e709e488-cffe-4ff5-880f-c9512d634cf4",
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
                        "id" : "0132a80a-da3a-481d-be8b-1d618020ae81",
                        "originalId" : "0132a80a-da3a-481d-be8b-1d618020ae81",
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
                        "id" : "c0f3a443-53b7-4c37-8bd4-32456ec8f189",
                        "originalId" : "c0f3a443-53b7-4c37-8bd4-32456ec8f189",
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
                        "id" : "8ee42734-f8e1-45c0-9360-a7f4aab0025c",
                        "originalId" : "8ee42734-f8e1-45c0-9360-a7f4aab0025c",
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
                        "id" : "acacd9ed-03f9-4eb4-bd25-3a3b73cfd90e",
                        "originalId" : "acacd9ed-03f9-4eb4-bd25-3a3b73cfd90e",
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
                        "id" : "6111d5c7-d838-4e32-8178-f6a4c806ec2d",
                        "originalId" : "6111d5c7-d838-4e32-8178-f6a4c806ec2d",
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
                        "id" : "04ee5984-7ace-4a32-ac7c-7a6aea50e923",
                        "originalId" : "04ee5984-7ace-4a32-ac7c-7a6aea50e923",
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
                        "id" : "4528c5c8-7739-4858-a715-65f0506b6f18",
                        "originalId" : "4528c5c8-7739-4858-a715-65f0506b6f18",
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
                        "id" : "55c3b30a-7ae5-4184-8daf-57254773f8f7",
                        "originalId" : "55c3b30a-7ae5-4184-8daf-57254773f8f7",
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
                        "id" : "0d35f2c4-3335-4068-90ca-3e791baef5e3",
                        "originalId" : "0d35f2c4-3335-4068-90ca-3e791baef5e3",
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
                        "id" : "fbe6f2fb-5209-4eec-a177-f2ee1ae97c64",
                        "originalId" : "fbe6f2fb-5209-4eec-a177-f2ee1ae97c64",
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
                    "label" : "momGoodsAllocation",
                    "bindingPath" : "momGoodsAllocation",
                    "bindingField" : "momGoodsAllocation",
                    "code" : "MomGoodsAllocation",
                    "originalId" : "66c74f2c-95be-417a-bd59-3d6bb6617e49"
                  }, {
                    "$type" : "ComplexField",
                    "name" : "入库库区",
                    "id" : "bfbe5531-54ea-4a4c-b4c2-111df11d3705",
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
                        "bindingPath" : "momReservoirArea.momReservoirArea",
                        "bindingField" : "momReservoirArea",
                        "code" : "MomReservoirArea",
                        "originalId" : "433339e7-a2cc-4755-a22e-4712496a7892"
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
                        "id" : "87a3a0a6-0b49-4d4f-9e7f-3ee26897438d",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomReservoirArea.MomReservoirArea_ID",
                        "label" : "momReservoirArea_ID",
                        "bindingPath" : "momReservoirArea.momReservoirArea_ID",
                        "bindingField" : "momReservoirArea_MomReservoirArea_ID",
                        "code" : "ID",
                        "originalId" : "87a3a0a6-0b49-4d4f-9e7f-3ee26897438d"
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
                        "id" : "c1b4a0fd-9112-4945-b617-bfe5f801d8b8",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomReservoirArea.MomReservoirArea_MomWarehouseName",
                        "label" : "momReservoirArea_MomWarehouseName",
                        "bindingPath" : "momReservoirArea.momReservoirArea_MomWarehouseName",
                        "bindingField" : "momReservoirArea_MomReservoirArea_MomWarehouseName",
                        "code" : "MomWarehouseName",
                        "originalId" : "c1b4a0fd-9112-4945-b617-bfe5f801d8b8"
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
                        "id" : "def00cdf-3c07-478e-89be-d50f7069c3cf",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 30,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomReservoirArea.MomReservoirArea_MomReservoirAreaCode",
                        "label" : "momReservoirArea_MomReservoirAreaCode",
                        "bindingPath" : "momReservoirArea.momReservoirArea_MomReservoirAreaCode",
                        "bindingField" : "momReservoirArea_MomReservoirArea_MomReservoirAreaCode",
                        "code" : "MomReservoirAreaCode",
                        "originalId" : "def00cdf-3c07-478e-89be-d50f7069c3cf"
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
                        "id" : "c1b3a9ef-9d2e-40b7-902a-c73be1854e21",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 99,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomReservoirArea.MomReservoirArea_MomReservoirAreaName",
                        "label" : "momReservoirArea_MomReservoirAreaName",
                        "bindingPath" : "momReservoirArea.momReservoirArea_MomReservoirAreaName",
                        "bindingField" : "momReservoirArea_MomReservoirArea_MomReservoirAreaName",
                        "code" : "MomReservoirAreaName",
                        "originalId" : "c1b3a9ef-9d2e-40b7-902a-c73be1854e21"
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
                        "id" : "4a380fc3-fe6a-441e-8b0c-f1a740cf6295",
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
                        "path" : "MomReservoirArea.MomReservoirArea_MomReservoirAreaType",
                        "label" : "momReservoirArea_MomReservoirAreaType",
                        "bindingPath" : "momReservoirArea.momReservoirArea_MomReservoirAreaType",
                        "bindingField" : "momReservoirArea_MomReservoirArea_MomReservoirAreaType",
                        "code" : "MomReservoirAreaType",
                        "originalId" : "4a380fc3-fe6a-441e-8b0c-f1a740cf6295"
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
                        "id" : "a93eaa90-a4d3-44ce-95af-e9ea981b36ef",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomReservoirArea.MomReservoirArea_MomAssignmentGroup",
                        "label" : "momReservoirArea_MomAssignmentGroup",
                        "bindingPath" : "momReservoirArea.momReservoirArea_MomAssignmentGroup",
                        "bindingField" : "momReservoirArea_MomReservoirArea_MomAssignmentGroup",
                        "code" : "MomAssignmentGroup",
                        "originalId" : "a93eaa90-a4d3-44ce-95af-e9ea981b36ef"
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
                        "id" : "19d7708d-a0d5-4ee2-b460-fa753ee109e0",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomReservoirArea.MomReservoirArea_MomWarehouseName_ID",
                        "label" : "momReservoirArea_MomWarehouseName_ID",
                        "bindingPath" : "momReservoirArea.momReservoirArea_MomWarehouseName_ID",
                        "bindingField" : "momReservoirArea_MomReservoirArea_MomWarehouseName_ID",
                        "code" : "ID(MomWarehouseName)",
                        "originalId" : "19d7708d-a0d5-4ee2-b460-fa753ee109e0"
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
                        "id" : "6b43754d-f0f1-4744-a666-9e91345c036b",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 99,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomReservoirArea.MomReservoirArea_MomWarehouseName_MomWarehouseName",
                        "label" : "momReservoirArea_MomWarehouseName_MomWarehouseName",
                        "bindingPath" : "momReservoirArea.momReservoirArea_MomWarehouseName_MomWarehouseName",
                        "bindingField" : "momReservoirArea_MomReservoirArea_MomWarehouseName_MomWarehouseName",
                        "code" : "MomWarehouseName(MomWarehouseName)",
                        "originalId" : "6b43754d-f0f1-4744-a666-9e91345c036b"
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
                        "id" : "dc1fb62d-cf3f-4265-af24-75b1b16ad11c",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomReservoirArea.MomReservoirArea_MomAssignmentGroup_ID",
                        "label" : "momReservoirArea_MomAssignmentGroup_ID",
                        "bindingPath" : "momReservoirArea.momReservoirArea_MomAssignmentGroup_ID",
                        "bindingField" : "momReservoirArea_MomReservoirArea_MomAssignmentGroup_ID",
                        "code" : "ID(MomAssignmentGroup)",
                        "originalId" : "dc1fb62d-cf3f-4265-af24-75b1b16ad11c"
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
                        "id" : "f3b0544a-38f3-4b0c-a122-ff4d738f5192",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomReservoirArea.MomReservoirArea_MomAssignmentGroup_MomTeamName",
                        "label" : "momReservoirArea_MomAssignmentGroup_MomTeamName",
                        "bindingPath" : "momReservoirArea.momReservoirArea_MomAssignmentGroup_MomTeamName",
                        "bindingField" : "momReservoirArea_MomReservoirArea_MomAssignmentGroup_MomTeamName",
                        "code" : "MomTeamName(MomAssignmentGroup)",
                        "originalId" : "f3b0544a-38f3-4b0c-a122-ff4d738f5192"
                      } ],
                      "primary" : "momReservoirArea",
                      "entities" : [ ],
                      "name" : "DGMOMGLLJJCKGLKQXX4333",
                      "displayName" : "库区信息"
                    },
                    "path" : "MomReservoirArea",
                    "label" : "momReservoirArea",
                    "bindingPath" : "momReservoirArea",
                    "bindingField" : "momReservoirArea",
                    "code" : "MomReservoirArea",
                    "originalId" : "bfbe5531-54ea-4a4c-b4c2-111df11d3705"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "入库数量",
                    "id" : "a6da2f1e-331c-4f8d-bef1-2e8ce40008f2",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 18,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 2
                    },
                    "path" : "MomNumber",
                    "label" : "momNumber",
                    "bindingPath" : "momNumber",
                    "bindingField" : "momNumber",
                    "code" : "MomNumber",
                    "originalId" : "a6da2f1e-331c-4f8d-bef1-2e8ce40008f2"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "箱号",
                    "id" : "e8da4a7a-5920-4513-acf7-f5feaa8e15ee",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBoxNo",
                    "label" : "momBoxNo",
                    "bindingPath" : "momBoxNo",
                    "bindingField" : "momBoxNo",
                    "code" : "MomBoxNo",
                    "originalId" : "e8da4a7a-5920-4513-acf7-f5feaa8e15ee"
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
                    "id" : "de56bff2-da6c-4634-b67c-9d3c445533bd",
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
                    "originalId" : "de56bff2-da6c-4634-b67c-9d3c445533bd"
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
                    "id" : "027b67cb-b3a5-4038-9674-5e82e1452c12",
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
                    "originalId" : "027b67cb-b3a5-4038-9674-5e82e1452c12"
                  }, {
                    "$type" : "ComplexField",
                    "name" : "新增和更新的人和时间",
                    "id" : "fbd1ba57-8254-478c-bfc2-4b6d212c9646",
                    "type" : {
                      "$type" : "ObjectType",
                      "name" : "AdministrativeInfoFbd1",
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
                        "id" : "fbd1ba57-cbd0-415b-b9b5-2dd85c02e3d8",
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
                        "id" : "fbd1ba57-1961-459e-8e08-c613ea144d1c",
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
                        "id" : "fbd1ba57-db7d-4441-a911-2d11ca7e8a44",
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
                        "id" : "fbd1ba57-495b-4f29-a8fa-30644dd72fe6",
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
                    "originalId" : "fbd1ba57-8254-478c-bfc2-4b6d212c9646"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "EnumField"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "是否红冲",
                    "id" : "a86eccde-132d-4fea-b354-f2910b05cc46",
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
                    "bindingPath" : "momRedRush",
                    "bindingField" : "momRedRush",
                    "code" : "MomRedRush",
                    "originalId" : "a86eccde-132d-4fea-b354-f2910b05cc46"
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
                    "name" : "出入库时间",
                    "id" : "d4533f1a-5b5e-4445-afd8-bf2b0981c635",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomlnOrOutBoundTime",
                    "label" : "momlnOrOutBoundTime",
                    "bindingPath" : "momlnOrOutBoundTime",
                    "bindingField" : "momlnOrOutBoundTime",
                    "code" : "MomlnOrOutBoundTime",
                    "originalId" : "d4533f1a-5b5e-4445-afd8-bf2b0981c635"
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
                    "id" : "eda1a6c6-9a72-488a-941d-6ce1fa92cb8d",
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
                    "originalId" : "eda1a6c6-9a72-488a-941d-6ce1fa92cb8d"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "id" : "834b0d83-a84b-4fd8-a8dd-5aaa6bd318a4",
                    "originalId" : "834b0d83-a84b-4fd8-a8dd-5aaa6bd318a4",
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
                    "id" : "7239e18c-ce8e-4446-9558-0ce6794212f9",
                    "code" : "ReturnableInventoryQuantity",
                    "originalId" : "7239e18c-ce8e-4446-9558-0ce6794212f9",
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
                    "id" : "8a892b28-7a1b-434f-aff6-69aea8701b8c",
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
                    "originalId" : "8a892b28-7a1b-434f-aff6-69aea8701b8c",
                    "code" : "MomMaterialCode"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "物料ID",
                    "id" : "bb78bf96-da6e-4e0a-8486-43b14eb2e63b",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 100,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomMaterialId",
                    "label" : "momMaterialId",
                    "bindingField" : "momMaterialId",
                    "bindingPath" : "momMaterialId",
                    "originalId" : "bb78bf96-da6e-4e0a-8486-43b14eb2e63b",
                    "code" : "MomMaterialId"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "部件guid",
                    "id" : "709b9055-9298-4f20-909e-7f247232b072",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 100,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBJGUID",
                    "label" : "momBJGUID",
                    "bindingField" : "momBJGUID",
                    "bindingPath" : "momBJGUID",
                    "originalId" : "709b9055-9298-4f20-909e-7f247232b072",
                    "code" : "MomBJGUID"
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
                    "id" : "246d6912-af77-4305-9ae8-4b209f68c9b1",
                    "originalId" : "246d6912-af77-4305-9ae8-4b209f68c9b1",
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
                    "id" : "99c7b634-63bc-40e6-badb-644239facc3e",
                    "originalId" : "99c7b634-63bc-40e6-badb-644239facc3e",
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
                    "id" : "3a4a706d-411a-4914-a6a9-a1d8f9ab039a",
                    "originalId" : "3a4a706d-411a-4914-a6a9-a1d8f9ab039a",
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
                  "name" : "DGMOMLJCRKMXSYM",
                  "displayName" : "零件出入库明细"
                },
                "label" : "dgmomljcrkmxsyms",
                "code" : "DGMOMLJCRKMXSYM"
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
          "id" : "LJTKWH_state_machine",
          "name" : "退库维护_frm",
          "uri" : "a8543f35-ad3c-4028-8c6f-fb96e42ca13a",
          "code" : "LJTKWH_frm",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMLJEJKLJCRK.DGMOMGLFGMLJEJKLJCRK.Front"
        } ],
        "viewmodels" : [ {
          "id" : "root-viewmodel",
          "code" : "root-viewmodel",
          "name" : "零件出入库",
          "fields" : [ ],
          "stateMachine" : "LJTKWH_state_machine",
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
            "id" : "e9e655dd-ef38-40ec-826d-10511be32430",
            "code" : "rootviewmodelcopytk1",
            "name" : "复制1",
            "params" : [ {
              "name" : "action",
              "shownName" : "迁移动作",
              "value" : "Create",
              "defaultValue" : null
            } ],
            "handlerName" : "copytk",
            "cmpId" : "c6e5abd5-566a-48d3-b45b-95230d9c5910",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "8c3f6b8b-0957-4b47-bcc9-88d2007ddff3",
            "code" : "rootviewmodelClose1",
            "name" : "关闭1",
            "params" : [ ],
            "handlerName" : "Close",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "root-component"
          }, {
            "id" : "0dfd44c7-f5f8-485b-8b6b-3f54f6b88ca9",
            "code" : "rootviewmodelinitadd1",
            "name" : "新增单据类型默认值1",
            "params" : [ {
              "name" : "action",
              "shownName" : "迁移动作",
              "value" : "Create",
              "defaultValue" : null
            } ],
            "handlerName" : "initadd",
            "cmpId" : "c6e5abd5-566a-48d3-b45b-95230d9c5910",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "ce28775d-0483-4661-aa89-27e46a783ce9",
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
            "id" : "a8951a92-e83e-4520-8394-3f812157914b",
            "code" : "toolBarItemClick",
            "name" : "保存点击事件",
            "params" : [ {
              "name" : "mainid",
              "shownName" : "mainid",
              "value" : "{DATA~/#{root-component}/id}",
              "defaultValue" : null
            } ],
            "handlerName" : "toolBarItemClick",
            "cmpId" : "c6e5abd5-566a-48d3-b45b-95230d9c5910",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "d837d809-62a7-4cb1-a1a1-e47d1ed14f27",
            "code" : "rootviewmodeltoolBarItemClicktk1",
            "name" : "存草稿点击事件1",
            "params" : [ ],
            "handlerName" : "toolBarItemClicktk",
            "cmpId" : "c6e5abd5-566a-48d3-b45b-95230d9c5910",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "0beeaeae-ffa3-4cd5-8242-1b9e49b09727",
            "code" : "rootviewmodelreturnadd1",
            "name" : "退库新增1",
            "params" : [ {
              "name" : "action",
              "shownName" : "迁移动作",
              "value" : "Create",
              "defaultValue" : null
            } ],
            "handlerName" : "returnadd",
            "cmpId" : "c6e5abd5-566a-48d3-b45b-95230d9c5910",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "5f06279d-45cb-41f8-b342-8330407fecf4",
            "code" : "rootviewmodelopenHiddenHelp1",
            "name" : "参照帮助批量新增数据1",
            "params" : [ {
              "name" : "helpId",
              "shownName" : "帮助元数据标识",
              "value" : "helpId",
              "defaultValue" : null
            } ],
            "handlerName" : "openHiddenHelp",
            "cmpId" : "43f68561-eae4-4495-b318-d629615523f8",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "690cd555-fe07-48d0-8ad2-49fead3ff388",
            "code" : "rootviewmodeltabToolbarItemClick21",
            "name" : "批量选择货位点击事件21",
            "params" : [ {
              "name" : "val",
              "shownName" : "val",
              "value" : "{DATA~/#{basic-form-component}/momWarehouseId/momWarehouseId}",
              "defaultValue" : null
            }, {
              "name" : "reservoirareaid",
              "shownName" : "reservoirareaid",
              "value" : "{DATA~/#{dgmomljcrkmxsym-component}/dgmomljcrkmxsyms/momGoodsAllocation/momGoodsAllocation_MomReservoirAreaMessage}",
              "defaultValue" : null
            } ],
            "handlerName" : "tabToolbarItemClick2",
            "cmpId" : "c6e5abd5-566a-48d3-b45b-95230d9c5910",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "054b04c2-5e71-432b-99dd-ae271fd289f2",
            "code" : "rootviewmodelmyload11",
            "name" : "初始化默认仓库1",
            "params" : [ ],
            "handlerName" : "myload1",
            "cmpId" : "c6e5abd5-566a-48d3-b45b-95230d9c5910",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "root-component"
          }, {
            "id" : "4f1aa421-9190-46ef-a219-7dff6e3ee56c",
            "code" : "tabToolbarItemClick",
            "name" : "按钮点击事件",
            "params" : [ ],
            "handlerName" : "tabToolbarItemClick",
            "cmpId" : "c6e5abd5-566a-48d3-b45b-95230d9c5910",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "9e95e260-48f1-4496-9e5e-d947a7868e1a",
            "code" : "rootviewmodelopenDialog1",
            "name" : "弹出窗口1",
            "params" : [ {
              "name" : "config",
              "shownName" : "模态框配置",
              "value" : "{\"width\":\"1200\",\"height\":\"800\",\"title\":\"\",\"cancelChanges\":true}",
              "defaultValue" : null
            }, {
              "name" : "modalId",
              "shownName" : "模态框内的组件",
              "value" : "modalcontainer_8700",
              "defaultValue" : null
            }, {
              "name" : "params",
              "shownName" : "传递给弹框的表单变量",
              "value" : "{\"action\":\"View1\",\"originalFilterConditionList\":\"{DATA~/#{root-component}/momProductionPlan/momProductionPlan_momPartsDrawingNumber}\",\"type\":\"tuiku\"}",
              "defaultValue" : null
            } ],
            "handlerName" : "openDialog",
            "cmpId" : "622b5a66-ea4e-4b29-a9ba-7fa59622aafa",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "root-component"
          }, {
            "id" : "2e4df7ec-d283-46a0-bd44-25611fff83fc",
            "code" : "rootviewmodeltableAdd1",
            "name" : "明细批量新增数据1",
            "params" : [ ],
            "handlerName" : "tableAdd",
            "cmpId" : "c6e5abd5-566a-48d3-b45b-95230d9c5910",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          } ],
          "states" : [ {
            "id" : "e8a522a5-e4ad-466f-8e74-c05bb718651f",
            "code" : "momjobnumberplanidtk",
            "name" : "出库生产计划id",
            "defaultValue" : "",
            "type" : "String",
            "category" : "remote"
          }, {
            "id" : "53db81dc-d749-4ef0-87a1-4e425d0b5351",
            "code" : "momstoreidtk",
            "name" : "仓库id",
            "defaultValue" : "",
            "type" : "String",
            "category" : "remote"
          }, {
            "id" : "ea56d58f-5416-4621-8fd3-807d9aeaa539",
            "code" : "reservoirareaidtk",
            "name" : "库区id",
            "defaultValue" : "",
            "type" : "String",
            "category" : "remote"
          }, {
            "id" : "060f2731-685e-42d6-a06e-babd20f132f3",
            "code" : "addlisttableinfo",
            "name" : "零件信息添加",
            "type" : "Array",
            "category" : "locale"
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
            "id" : "0553d39d-3436-4657-bb58-d5a342237fc1",
            "fieldName" : "momWarehouseId_MomWarehouseId_MomWarehouseName",
            "groupId" : null,
            "groupName" : null,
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
              "name" : "退库仓库",
              "require" : true,
              "readonly" : false
            }
          }, {
            "type" : "Form",
            "id" : "99524d13-6b1b-4f68-80ff-f817b73fc073",
            "fieldName" : "momDocumentType",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "change",
            "fieldSchema" : {
              "type" : {
                "enumValues" : [ {
                  "name" : "退库",
                  "value" : "3"
                } ]
              },
              "require" : true
            }
          }, {
            "type" : "Form",
            "id" : "28ec3128-8371-49c8-ac6f-8b98e939ef7f",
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
            "id" : "fcfc14d7-b76e-4741-bc2a-a95c0db3e5a9",
            "fieldName" : "momProductionPlan_MomProductionPlan_momJobNumber",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "LookupEdit",
                "dataSource" : {
                  "uri" : "DGMOMLJCRKSYM.momProductionPlan_MomProductionPlan_momJobNumber",
                  "displayName" : "生产管理帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "valueField" : "id",
                "textField" : "momJobNumber",
                "displayType" : "List",
                "mapFields" : "{'id':'momProductionPlan.momProductionPlan','momJobNumber':'momProductionPlan.momProductionPlan_momJobNumber,momJobNumber','momPartsDrawingNumber':'momProductionPlan.momProductionPlan_momPartsDrawingNumber,momPartDrawingNo','momPartsDrawingName':'momProductionPlan.momProductionPlan_momPartsDrawingName'}",
                "helpId" : "fc066f4e-5ced-45e1-a60b-3a6fdafa6708"
              },
              "name" : "工号",
              "require" : true,
              "readonly" : false
            }
          }, {
            "type" : "Form",
            "id" : "df7b4855-836f-44ec-aaca-c9e97a4bfcda",
            "fieldName" : "momProductionPlan_MomProductionPlan_momPartsDrawingNumber",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "6b8fc3bf-91ee-4d57-9d60-8513a51f6d94",
            "fieldName" : "momProductionPlan_MomProductionPlan_momPartsDrawingName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "f812212d-a2e4-4ee8-b97e-62363b28badf",
            "fieldName" : "momNotes",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "8091463d-5b06-45e1-b496-07c976c3f2af",
            "fieldName" : "momReturnNumber",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "退库编号",
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "a2d776bf-0478-4314-b0e0-ae538448a22e",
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
            "id" : "912b73d1-0975-47ff-b9a0-f3779cfdb16e",
            "fieldName" : "momTotalNumber",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          } ],
          "serviceRefs" : [ ],
          "commands" : [ ],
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
            "id" : "70827b69-6752-475a-b275-2860b047c3f9",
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
            "id" : "4b96e95b-5263-40c5-9dc9-03fe37ed584f",
            "fieldName" : "momPartList_MomPartList_CompName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "LookupEdit",
                "dataSource" : {
                  "uri" : "DGMOMLJCRKMXSYM.momPartList_MomPartList_CompName",
                  "displayName" : "零件图号帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "valueField" : "id",
                "textField" : "compName",
                "displayType" : "List",
                "mapFields" : "{'id':'momPartList.momPartList','drawing':'momPartList.momPartList_Drawing','compCode':'momPartList.momPartList_CompCode','compName':'momPartList.momPartList_CompName','mrl':'momPartList.momPartList_Mrl','singleWeight':'momPartList.momPartList_SingleWeight','plmGuige':'momPartList.momPartList_PlmGuige','routeLine':'momPartList.momPartList_RouteLine','qty':'momNumber'}",
                "helpId" : "7c02c5e5-039a-473e-a4d3-456eb4778461"
              },
              "name" : "零件名称",
              "require" : true,
              "readonly" : false
            },
            "valueChanging" : null,
            "valueChanged" : null
          }, {
            "type" : "Form",
            "id" : "d6dc37e2-99ae-4bf3-ba2f-36eef3a13df6",
            "fieldName" : "momPartList_MomPartList_Mrl",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "c4c94e9e-f963-411f-87ac-abe05c73be3d",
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
            "id" : "c1b3a9ef-9d2e-40b7-902a-c73be1854e21",
            "fieldName" : "momReservoirArea_MomReservoirArea_MomReservoirAreaName",
            "groupId" : null,
            "groupName" : null,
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
              "name" : "退库库区",
              "require" : true,
              "readonly" : true
            },
            "valueChanging" : null,
            "valueChanged" : null
          }, {
            "type" : "Form",
            "id" : "a6da2f1e-331c-4f8d-bef1-2e8ce40008f2",
            "fieldName" : "momNumber",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "退库数量",
              "editor" : {
                "minValue" : 0
              },
              "readonly" : false
            }
          }, {
            "type" : "Form",
            "id" : "e8da4a7a-5920-4513-acf7-f5feaa8e15ee",
            "fieldName" : "momBoxNo",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "require" : false,
              "readonly" : false
            }
          }, {
            "type" : "Form",
            "id" : "de56bff2-da6c-4634-b67c-9d3c445533bd",
            "fieldName" : "momNotes",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : false
            }
          }, {
            "type" : "Form",
            "id" : "8ee42734-f8e1-45c0-9360-a7f4aab0025c",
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
                  "displayName" : "零件出入库用货位帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "valueField" : "id",
                "textField" : "momGoodsAllocation",
                "displayType" : "List",
                "mapFields" : "{'id':'momGoodsAllocation.momGoodsAllocation','momGoodsAllocation':'momGoodsAllocation.momGoodsAllocation_MomGoodsAllocation','momReservoirAreaMessage.momReservoirAreaMessage_MomReservoirAreaName':'momReservoirArea.momReservoirArea_MomReservoirAreaName','momReservoirAreaMessage.momReservoirAreaMessage':'momReservoirArea.momReservoirArea'}",
                "helpId" : "cdee1cd2-bb06-41f1-92e8-95b2e91407fc"
              },
              "name" : "退库货位",
              "require" : true,
              "readonly" : false
            }
          } ],
          "states" : [ ],
          "bindTo" : "/dgmomljcrkmxsyms",
          "parent" : "root-viewmodel",
          "commands" : [ {
            "id" : "5c0345e4-323d-46c0-bea6-c57547211562",
            "code" : "dgmomljcrkmxsymAddItem1",
            "name" : "增加一条子表数据",
            "params" : [ ],
            "handlerName" : "AddItem",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "dgmomljcrkmxsym-component"
          }, {
            "id" : "67cfbf01-cdc0-477b-acd4-dc87af951bb8",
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
            "id" : "9790cf00-3e9d-43e5-85da-9aec01cae70d",
            "code" : "rootviewmodelbatchDelete1",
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
            "isNewGenerated" : true,
            "targetComponent" : "dgmomljcrkmxsym-component"
          }, {
            "id" : "eb396de8-844f-40ee-983f-94bdcc8e7d7c",
            "code" : "momPartListMomPartListCompNameBeforeShow",
            "name" : "零件名称面板显示前事件",
            "params" : [ {
              "name" : "planid",
              "shownName" : "planid",
              "value" : "{DATA~/#{basic-form-component}/momProductionPlan/momProductionPlan}",
              "defaultValue" : null
            }, {
              "name" : "momstoreid",
              "shownName" : "momstoreid",
              "value" : "{DATA~/#{basic-form-component}/momWarehouseId/momWarehouseId}",
              "defaultValue" : null
            } ],
            "handlerName" : "momPartListMomPartListCompNameBeforeShow",
            "cmpId" : "c6e5abd5-566a-48d3-b45b-95230d9c5910",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "dgmomljcrkmxsym-component"
          }, {
            "id" : "b74733e6-4b6d-455c-9b83-60ebc8a9c49a",
            "code" : "momReservoirAreaMomReservoirAreaMomReservoirAreaNameBeforeShow",
            "name" : "入库库区面板显示前事件",
            "params" : [ {
              "name" : "val",
              "shownName" : "val",
              "value" : "{DATA~/#{basic-form-component}/momWarehouseId/momWarehouseId}",
              "defaultValue" : null
            } ],
            "handlerName" : "momReservoirAreaMomReservoirAreaMomReservoirAreaNameBeforeShow",
            "cmpId" : "c6e5abd5-566a-48d3-b45b-95230d9c5910",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "dgmomljcrkmxsym-component"
          }, {
            "id" : "86c61b5a-cd82-41e1-9f13-405e8533596e",
            "code" : "momGoodsAllocationMomGoodsAllocationMomGoodsAllocationBeforeShow",
            "name" : "入库货位面板显示前事件",
            "params" : [ {
              "name" : "val",
              "shownName" : "val",
              "value" : "{DATA~/#{basic-form-component}/momWarehouseId/momWarehouseId}"
            }, {
              "name" : "reservoirareaid",
              "shownName" : "reservoirareaid",
              "value" : "{DATA~/#{dgmomljcrkmxsym-component}/dgmomljcrkmxsyms/momGoodsAllocation/momGoodsAllocation_MomReservoirAreaMessage}"
            } ],
            "handlerName" : "momGoodsAllocationMomGoodsAllocationMomGoodsAllocationBeforeShow",
            "cmpId" : "c6e5abd5-566a-48d3-b45b-95230d9c5910",
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "dgmomljcrkmxsym-component"
          }, {
            "id" : "c666a704-37cc-4fbf-b7e7-6e99d7e25fd3",
            "code" : "dgmomljcrkmxsymcomponentviewmodelbatchAppendByPathBasedOnHelpSelections1",
            "name" : "批量新增从表/从从表1",
            "params" : [ {
              "name" : "frameId",
              "shownName" : "目标组件",
              "value" : "#{dgmomljcrkmxsym-component}",
              "defaultValue" : null
            }, {
              "name" : "mapFields",
              "shownName" : "字段映射",
              "value" : "{\"id\":\"momPartList.momPartList\",\"drawing\":\"momPartList.momPartList_Drawing\",\"compCode\":\"momPartList.momPartList_CompCode,momMaterialCode\",\"compName\":\"momPartList.momPartList_CompName\",\"mrl\":\"momPartList.momPartList_Mrl\",\"singleWeight\":\"momPartList.momPartList_SingleWeight\",\"plmGuige\":\"momPartList.momPartList_PlmGuige\",\"routeLine\":\"momPartList.momPartList_RouteLine\",\"qty\":\"momNumber\",\"ssbjGuid\":\"momBJGUID\"}",
              "defaultValue" : null
            } ],
            "handlerName" : "batchAppendByPathBasedOnHelpSelections",
            "cmpId" : "43f68561-eae4-4495-b318-d629615523f8",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "dgmomljcrkmxsym-component"
          }, {
            "id" : "b91fa7a8-e2a2-4e0a-afe6-3ae68ded1e61",
            "code" : "rootviewmodelopenBatchEditDialog1",
            "name" : "批量编辑列表数据1",
            "params" : [ {
              "name" : "frameId",
              "shownName" : "目标组件",
              "value" : "#{dgmomljcrkmxsym-component}",
              "defaultValue" : null
            }, {
              "name" : "transitAction",
              "shownName" : "状态机动作",
              "value" : "Edit",
              "defaultValue" : null
            } ],
            "handlerName" : "openBatchEditDialog",
            "cmpId" : "43f68561-eae4-4495-b318-d629615523f8",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "dgmomljcrkmxsym-component"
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
                    "html" : "<span class=\"f-title-icon f-text-orna-bill\"><i class=\"f-icon f-icon-page-title-record\"></i></span><h4 class=\"f-title-text\">退库维护</h4>"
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
                    "id" : "toolBarItem-q6dt",
                    "type" : "ToolBarItem",
                    "appearance" : {
                      "class" : "btn-primary"
                    },
                    "disable" : false,
                    "text" : "保存",
                    "items" : [ ],
                    "visible" : true,
                    "click" : "toolBarItemClick",
                    "usageMode" : "button",
                    "modalConfig" : null,
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true
                  }, {
                    "id" : "toolBarItem-98xq",
                    "type" : "ToolBarItem",
                    "appearance" : {
                      "class" : "btn-primary"
                    },
                    "disable" : false,
                    "text" : "取消",
                    "items" : [ ],
                    "visible" : true,
                    "click" : "rootviewmodelClose1",
                    "usageMode" : "button",
                    "modalConfig" : null,
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true
                  }, {
                    "id" : "toolBarItem-ipy6",
                    "type" : "ToolBarItem",
                    "appearance" : {
                      "class" : "btn-primary"
                    },
                    "disable" : false,
                    "text" : "存草稿",
                    "items" : [ ],
                    "visible" : true,
                    "click" : "rootviewmodeltoolBarItemClicktk1",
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
                        "title" : "零件退库明细",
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
                            "id" : "dgmomljcrkmxsymAddButton",
                            "type" : "TabToolbarItem",
                            "title" : "新增",
                            "disable" : "!viewModel.stateMachine['canAddDetail']",
                            "appearance" : {
                              "class" : "btn btn-secondary f-btn-ml"
                            },
                            "visible" : false,
                            "click" : "rootviewmodelopenHiddenHelp1",
                            "visibleControlledByRules" : true,
                            "disableControlledByRules" : true,
                            "items" : [ ],
                            "split" : false
                          }, {
                            "id" : "tabToolbarItem-8tgu",
                            "type" : "TabToolbarItem",
                            "title" : "新增",
                            "disable" : false,
                            "appearance" : {
                              "class" : "btn btn-secondary f-btn-ml"
                            },
                            "visible" : true,
                            "click" : "rootviewmodelopenDialog1",
                            "visibleControlledByRules" : true,
                            "disableControlledByRules" : true,
                            "items" : [ ],
                            "split" : false
                          }, {
                            "id" : "dgmomljcrkmxsymRemoveButton",
                            "type" : "TabToolbarItem",
                            "title" : "删除",
                            "disable" : "!viewModel.stateMachine['canRemoveDetail']",
                            "appearance" : {
                              "class" : "btn btn-secondary f-btn-ml"
                            },
                            "visible" : true,
                            "click" : "root-viewmodel.dgmomljcrkmxsym-component-viewmodel.rootviewmodelbatchDelete1",
                            "visibleControlledByRules" : true,
                            "disableControlledByRules" : true,
                            "items" : [ ],
                            "split" : false
                          }, {
                            "id" : "tabToolbarItem-hce8",
                            "type" : "TabToolbarItem",
                            "title" : "批量选择货位",
                            "disable" : false,
                            "appearance" : {
                              "class" : "btn btn-secondary f-btn-ml"
                            },
                            "visible" : true,
                            "click" : "rootviewmodeltabToolbarItemClick21",
                            "visibleControlledByRules" : true,
                            "disableControlledByRules" : true,
                            "items" : [ ],
                            "split" : false
                          }, {
                            "id" : "tabToolbarItem-6143",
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
                }, {
                  "id" : "modalcontainer_8700",
                  "type" : "ModalContainer",
                  "appearance" : null,
                  "visible" : true,
                  "contentType" : "form",
                  "externalCmp" : "LJTHHelpList-j2ym-component",
                  "url" : null,
                  "useIsolateJs" : false,
                  "component" : "LJTHHelpList-j2ym-component-LJTHHelpList-root-component"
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
                "id" : "momReturnNumber_8091463d_h74t",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "退库编号",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momReturnNumber",
                  "field" : "8091463d-5b06-45e1-b496-07c976c3f2af",
                  "fullPath" : "MomReturnNumber"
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
                "path" : "momReturnNumber",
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
                "id" : "momWarehouseId_MomWarehouseId_MomWarehouseName_0553d39d_v25m",
                "type" : "LookupEdit",
                "titleSourceType" : "static",
                "title" : "退库仓库",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momWarehouseId_MomWarehouseId_MomWarehouseName",
                  "field" : "0553d39d-3436-4657-bb58-d5a342237fc1",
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
                "helpId" : "4a786305-4f06-4aa5-a02a-ec5306445d33",
                "showSelected" : false,
                "useNewLayout" : false,
                "enableMultiFieldSearch" : false,
                "separator" : ",",
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true,
                "requireControlledByRules" : true
              }, {
                "id" : "momDocumentType_99524d13_qis8",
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
                  "field" : "99524d13-6b1b-4f68-80ff-f817b73fc073",
                  "fullPath" : "MomDocumentType"
                },
                "placeHolder" : "",
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : true,
                "disable" : false,
                "enumData" : [ {
                  "name" : "退库",
                  "value" : "3"
                } ],
                "holdPlace" : false,
                "isTextArea" : true,
                "linkedLabelEnabled" : false,
                "linkedLabelClick" : null,
                "visible" : true,
                "tabindex" : -1,
                "hasDefaultFocus" : false,
                "focusState" : null,
                "titleWidth" : null,
                "idField" : "value",
                "textField" : "name",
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
                "path" : "momDocumentType",
                "viewType" : "text",
                "noSearch" : false,
                "maxSearchLength" : null,
                "enableAppend" : false,
                "inputAppendType" : "button",
                "inputAppendDisabled" : false,
                "autoHeight" : false,
                "maxHeight" : 500,
                "labelAutoOverflow" : false,
                "updateOn" : "change",
                "showDisabledItem" : true,
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true,
                "requireControlledByRules" : true
              }, {
                "id" : "momDocumentTime_28ec3128_18v6",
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
                  "field" : "28ec3128-8371-49c8-ac6f-8b98e939ef7f",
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
                "id" : "momProductionPlan_MomProductionPlan_momJobNumber_fcfc14d7_l9si",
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
                  "field" : "fcfc14d7-b76e-4741-bc2a-a95c0db3e5a9",
                  "fullPath" : "MomProductionPlan.MomProductionPlan_momJobNumber"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : true,
                "disable" : false,
                "placeHolder" : "",
                "dataSource" : {
                  "uri" : "DGMOMLJCRKSYM.momProductionPlan_MomProductionPlan_momJobNumber",
                  "displayName" : "生产管理帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "textField" : "momJobNumber",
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
                "mapFields" : "{'id':'momProductionPlan.momProductionPlan','momJobNumber':'momProductionPlan.momProductionPlan_momJobNumber,momJobNumber','momPartsDrawingNumber':'momProductionPlan.momProductionPlan_momPartsDrawingNumber,momPartDrawingNo','momPartsDrawingName':'momProductionPlan.momProductionPlan_momPartsDrawingName'}",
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
                "helpId" : "fc066f4e-5ced-45e1-a60b-3a6fdafa6708",
                "showSelected" : false,
                "useNewLayout" : false,
                "enableMultiFieldSearch" : false,
                "separator" : ",",
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true,
                "requireControlledByRules" : true
              }, {
                "id" : "momHandledBy_MomHandledBy_Name_a2d776bf_mbkw",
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
                  "field" : "a2d776bf-0478-4314-b0e0-ae538448a22e",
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
                "id" : "momProductionPlan_MomProductionPlan_momPartsDrawingNumber_df7b4855_615j",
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
                  "field" : "df7b4855-836f-44ec-aaca-c9e97a4bfcda",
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
                "id" : "momProductionPlan_MomProductionPlan_momPartsDrawingName_6b8fc3bf_vk4x",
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
                  "field" : "6b8fc3bf-91ee-4d57-9d60-8513a51f6d94",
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
                "id" : "momNotes_f812212d_c9ri",
                "type" : "MultiTextBox",
                "titleSourceType" : "static",
                "title" : "备注",
                "binding" : {
                  "type" : "Form",
                  "path" : "momNotes",
                  "field" : "f812212d-a2e4-4ee8-b97e-62363b28badf",
                  "fullPath" : "MomNotes"
                },
                "placeHolder" : "",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : false,
                "disable" : false,
                "format" : null,
                "validation" : null,
                "value" : null,
                "maxLength" : 0,
                "linkedLabelEnabled" : false,
                "linkedLabelClick" : null,
                "visible" : true,
                "holdPlace" : false,
                "isTextArea" : true,
                "tabindex" : -1,
                "hasDefaultFocus" : false,
                "focusState" : null,
                "titleWidth" : null,
                "autoHeight" : false,
                "path" : "momNotes",
                "editType" : "default",
                "dialogWidth" : 500,
                "dialogHeight" : 400,
                "maxHeight" : 500,
                "enableWordCount" : false,
                "countType" : "surplus",
                "onlyShowInDialog" : false,
                "enableAppend" : false,
                "inputAppendType" : "button",
                "inputAppendDisabled" : false,
                "useComments" : false,
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true,
                "requireControlledByRules" : true
              }, {
                "id" : "momTotalNumber_912b73d1_pa7w",
                "type" : "NumericBox",
                "titleSourceType" : "static",
                "title" : "库存总数",
                "controlSource" : "Farris",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momTotalNumber",
                  "field" : "912b73d1-0975-47ff-b9a0-f3779cfdb16e",
                  "fullPath" : "MomTotalNumber"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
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
                "visible" : false,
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
                "path" : "momTotalNumber",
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
                "id" : "momPartList_MomPartList_CompName_4b96e95b_1j3x",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "零件名称",
                "captionTemplate" : null,
                "dataField" : "momPartList.momPartList_CompName",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momPartList_MomPartList_CompName",
                  "field" : "4b96e95b-5263-40c5-9dc9-03fe37ed584f",
                  "fullPath" : "MomPartList.MomPartList_CompName"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 200
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momPartList_MomPartList_CompName_4b96e95b_q2pi",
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
                    "field" : "4b96e95b-5263-40c5-9dc9-03fe37ed584f",
                    "fullPath" : "MomPartList.MomPartList_CompName"
                  },
                  "require" : true,
                  "disable" : false,
                  "placeHolder" : "",
                  "dataSource" : {
                    "uri" : "DGMOMLJCRKMXSYM.momPartList_MomPartList_CompName",
                    "displayName" : "零件图号帮助",
                    "idField" : "id",
                    "type" : "ViewObject"
                  },
                  "textField" : "compName",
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
                  "mapFields" : "{'id':'momPartList.momPartList','drawing':'momPartList.momPartList_Drawing','compCode':'momPartList.momPartList_CompCode','compName':'momPartList.momPartList_CompName','mrl':'momPartList.momPartList_Mrl','singleWeight':'momPartList.momPartList_SingleWeight','plmGuige':'momPartList.momPartList_PlmGuige','routeLine':'momPartList.momPartList_RouteLine','qty':'momNumber'}",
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
                  "fieldValueChanging" : null,
                  "fieldValueChanged" : null,
                  "helpId" : "7c02c5e5-039a-473e-a4d3-456eb4778461",
                  "showSelected" : false,
                  "useNewLayout" : false,
                  "enableMultiFieldSearch" : false,
                  "separator" : ",",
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
                "readonly" : false,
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
                "id" : "momPartList_MomPartList_Drawing_70827b69_sjjq",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "零件图号",
                "captionTemplate" : null,
                "dataField" : "momPartList.momPartList_Drawing",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momPartList_MomPartList_Drawing",
                  "field" : "70827b69-6752-475a-b275-2860b047c3f9",
                  "fullPath" : "MomPartList.MomPartList_Drawing"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momPartList_MomPartList_Drawing_70827b69_ceao",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "零件图号",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momPartList_MomPartList_Drawing",
                    "field" : "70827b69-6752-475a-b275-2860b047c3f9"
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
                "id" : "momPartList_MomPartList_Mrl_d6dc37e2_3f92",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "材料",
                "captionTemplate" : null,
                "dataField" : "momPartList.momPartList_Mrl",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momPartList_MomPartList_Mrl",
                  "field" : "d6dc37e2-99ae-4bf3-ba2f-36eef3a13df6",
                  "fullPath" : "MomPartList.MomPartList_Mrl"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momPartList_MomPartList_Mrl_d6dc37e2_jitf",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "材料",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momPartList_MomPartList_Mrl",
                    "field" : "d6dc37e2-99ae-4bf3-ba2f-36eef3a13df6"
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
                "id" : "momNumber_a6da2f1e_3wmt",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "退库数量",
                "captionTemplate" : null,
                "dataField" : "momNumber",
                "dataType" : "number",
                "binding" : {
                  "type" : "Form",
                  "path" : "momNumber",
                  "field" : "a6da2f1e-331c-4f8d-bef1-2e8ce40008f2",
                  "fullPath" : "MomNumber"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momNumber_a6da2f1e_x72n",
                  "type" : "NumericBox",
                  "titleSourceType" : "static",
                  "title" : "退库数量",
                  "controlSource" : "Farris",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momNumber",
                    "field" : "a6da2f1e-331c-4f8d-bef1-2e8ce40008f2"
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
                  "showZero" : true,
                  "showButton" : true,
                  "path" : "momNumber",
                  "localization" : false,
                  "enableAppend" : false,
                  "inputAppendType" : "button",
                  "inputAppendDisabled" : false,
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
                  "type" : "number",
                  "precision" : 2,
                  "thousand" : ",",
                  "decimal" : ".",
                  "prefix" : "",
                  "suffix" : ""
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
                "bigNumber" : false,
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true
              }, {
                "id" : "momPartList_MomPartList_SingleWeight_c4c94e9e_3a3k",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "重量/kg",
                "captionTemplate" : null,
                "dataField" : "momPartList.momPartList_SingleWeight",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momPartList_MomPartList_SingleWeight",
                  "field" : "c4c94e9e-f963-411f-87ac-abe05c73be3d",
                  "fullPath" : "MomPartList.MomPartList_SingleWeight"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momPartList_MomPartList_SingleWeight_c4c94e9e_iee9",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "重量/kg",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momPartList_MomPartList_SingleWeight",
                    "field" : "c4c94e9e-f963-411f-87ac-abe05c73be3d"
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
                "id" : "momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_8ee42734_d9t9",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "退库货位",
                "binding" : {
                  "type" : "Form",
                  "path" : "momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation",
                  "field" : "8ee42734-f8e1-45c0-9360-a7f4aab0025c",
                  "fullPath" : "MomGoodsAllocation.MomGoodsAllocation_MomGoodsAllocation"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momGoodsAllocation.momGoodsAllocation_MomGoodsAllocation",
                "dataType" : "string",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_8ee42734_8gba",
                  "type" : "LookupEdit",
                  "titleSourceType" : "static",
                  "title" : "退库货位",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation",
                    "field" : "8ee42734-f8e1-45c0-9360-a7f4aab0025c",
                    "fullPath" : "MomGoodsAllocation.MomGoodsAllocation_MomGoodsAllocation"
                  },
                  "require" : true,
                  "disable" : false,
                  "placeHolder" : "",
                  "dataSource" : {
                    "uri" : "DGMOMLJCRKMXSYM.momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation",
                    "displayName" : "零件出入库用货位帮助",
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
                  "mapFields" : "{'id':'momGoodsAllocation.momGoodsAllocation','momGoodsAllocation':'momGoodsAllocation.momGoodsAllocation_MomGoodsAllocation','momReservoirAreaMessage.momReservoirAreaMessage_MomReservoirAreaName':'momReservoirArea.momReservoirArea_MomReservoirAreaName','momReservoirAreaMessage.momReservoirAreaMessage':'momReservoirArea.momReservoirArea'}",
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
                  "helpId" : "cdee1cd2-bb06-41f1-92e8-95b2e91407fc",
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
                "id" : "momReservoirArea_MomReservoirArea_MomReservoirAreaName_c1b3a9ef_y7qu",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "退库库区",
                "captionTemplate" : null,
                "dataField" : "momReservoirArea.momReservoirArea_MomReservoirAreaName",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momReservoirArea_MomReservoirArea_MomReservoirAreaName",
                  "field" : "c1b3a9ef-9d2e-40b7-902a-c73be1854e21",
                  "fullPath" : "MomReservoirArea.MomReservoirArea_MomReservoirAreaName"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 200
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momReservoirArea_MomReservoirArea_MomReservoirAreaName_c1b3a9ef_7w0w",
                  "type" : "LookupEdit",
                  "titleSourceType" : "static",
                  "title" : "退库库区",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momReservoirArea_MomReservoirArea_MomReservoirAreaName",
                    "field" : "c1b3a9ef-9d2e-40b7-902a-c73be1854e21",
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
                  "fieldValueChanged" : null,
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
                "id" : "momBoxNo_e8da4a7a_i56h",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "箱号",
                "captionTemplate" : null,
                "dataField" : "momBoxNo",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momBoxNo",
                  "field" : "e8da4a7a-5920-4513-acf7-f5feaa8e15ee",
                  "fullPath" : "MomBoxNo"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momBoxNo_e8da4a7a_e9oi",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "箱号",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momBoxNo",
                    "field" : "e8da4a7a-5920-4513-acf7-f5feaa8e15ee"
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
                "readonly" : false,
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
                "id" : "momNotes_de56bff2_nz31",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "备注",
                "binding" : {
                  "type" : "Form",
                  "path" : "momNotes",
                  "field" : "de56bff2-da6c-4634-b67c-9d3c445533bd",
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
                  "id" : "momNotes_de56bff2_nfza",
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
                    "field" : "de56bff2-da6c-4634-b67c-9d3c445533bd",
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
              "showBorder" : false,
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
              "autoHeight" : true,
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
                "uri" : "root.any",
                "displayName" : "零件图号帮助",
                "idField" : "id",
                "type" : "ViewObject"
              },
              "textField" : "compName",
              "valueField" : "id",
              "displayType" : "List",
              "multiSelect" : true,
              "pageSize" : 20,
              "pageIndex" : null,
              "pagination" : null,
              "dialogTitle" : "",
              "showMaxButton" : null,
              "showCloseButton" : null,
              "resizable" : null,
              "buttonAlign" : null,
              "mapFields" : "",
              "lookupPicking" : null,
              "lookupPicked" : "dgmomljcrkmxsymcomponentviewmodelbatchAppendByPathBasedOnHelpSelections1",
              "linkedLabelEnabled" : false,
              "linkedLabelClick" : null,
              "visible" : true,
              "enableExtendLoadMethod" : true,
              "editable" : false,
              "clear" : null,
              "helpId" : "7c02c5e5-039a-473e-a4d3-456eb4778461",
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
              "pageList" : "10,20,30,50",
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
            "host" : "5c0345e4-323d-46c0-bea6-c57547211562",
            "handler" : "AddItem"
          }, {
            "host" : "67cfbf01-cdc0-477b-acd4-dc87af951bb8",
            "handler" : "RemoveItem"
          }, {
            "host" : "9790cf00-3e9d-43e5-85da-9aec01cae70d",
            "handler" : "batchDelete"
          }, {
            "host" : "8c3f6b8b-0957-4b47-bcc9-88d2007ddff3",
            "handler" : "Close"
          }, {
            "host" : "ce28775d-0483-4661-aa89-27e46a783ce9",
            "handler" : "SaveAndClose"
          } ],
          "code" : "CardController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        }, {
          "id" : "c6e5abd5-566a-48d3-b45b-95230d9c5910",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLFGMLJEJKLJCRK/bo-dgmomglfgmljejkljcrk-front/metadata/components",
          "name" : "LJTKWH_frm_Controller.webcmd",
          "refedHandlers" : [ {
            "host" : "e9e655dd-ef38-40ec-826d-10511be32430",
            "handler" : "copytk"
          }, {
            "host" : "0dfd44c7-f5f8-485b-8b6b-3f54f6b88ca9",
            "handler" : "initadd"
          }, {
            "host" : "a8951a92-e83e-4520-8394-3f812157914b",
            "handler" : "toolBarItemClick"
          }, {
            "host" : "eb396de8-844f-40ee-983f-94bdcc8e7d7c",
            "handler" : "momPartListMomPartListCompNameBeforeShow"
          }, {
            "host" : "b74733e6-4b6d-455c-9b83-60ebc8a9c49a",
            "handler" : "momReservoirAreaMomReservoirAreaMomReservoirAreaNameBeforeShow"
          }, {
            "host" : "86c61b5a-cd82-41e1-9f13-405e8533596e",
            "handler" : "momGoodsAllocationMomGoodsAllocationMomGoodsAllocationBeforeShow"
          }, {
            "host" : "93240457-118e-4116-8ddf-1b850b5d5eb1",
            "handler" : "toolBarItemClicktk"
          }, {
            "host" : "d837d809-62a7-4cb1-a1a1-e47d1ed14f27",
            "handler" : "toolBarItemClicktk"
          }, {
            "host" : "0beeaeae-ffa3-4cd5-8242-1b9e49b09727",
            "handler" : "returnadd"
          }, {
            "host" : "690cd555-fe07-48d0-8ad2-49fead3ff388",
            "handler" : "tabToolbarItemClick2"
          }, {
            "host" : "054b04c2-5e71-432b-99dd-ae271fd289f2",
            "handler" : "myload1"
          }, {
            "host" : "4f1aa421-9190-46ef-a219-7dff6e3ee56c",
            "handler" : "tabToolbarItemClick"
          }, {
            "host" : "2e4df7ec-d283-46a0-bd44-25611fff83fc",
            "handler" : "tableAdd"
          } ],
          "code" : "LJTKWH_frm_Controller",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMLJEJKLJCRK.DGMOMGLFGMLJEJKLJCRK.Front"
        }, {
          "id" : "43f68561-eae4-4495-b318-d629615523f8",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLFGMLJEJKLJCRK/bo-dgmomglfgmljejkljcrk-front/metadata/components",
          "name" : "BatchEditCommands.webcmd",
          "refedHandlers" : [ {
            "host" : "5f06279d-45cb-41f8-b342-8330407fecf4",
            "handler" : "openHiddenHelp"
          }, {
            "host" : "193973ab-ca2c-4212-9e58-a82928ec52ba",
            "handler" : "clearHelpSelections"
          }, {
            "host" : "39477a35-3a1a-4c59-be3a-66fbbf49e75c",
            "handler" : "batchAppendByPathBasedOnHelpSelections"
          }, {
            "host" : "c666a704-37cc-4fbf-b7e7-6e99d7e25fd3",
            "handler" : "batchAppendByPathBasedOnHelpSelections"
          }, {
            "host" : "b91fa7a8-e2a2-4e0a-afe6-3ae68ded1e61",
            "handler" : "openBatchEditDialog"
          } ],
          "code" : "BatchEditCommands",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        }, {
          "id" : "622b5a66-ea4e-4b29-a9ba-7fa59622aafa",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLFGMLJEJKLJCRK/bo-dgmomglfgmljejkljcrk-front/metadata/components",
          "name" : "DialogController.webcmd",
          "refedHandlers" : [ {
            "host" : "9e95e260-48f1-4496-9e5e-d947a7868e1a",
            "handler" : "openDialog"
          } ],
          "code" : "DialogController",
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
          "commands" : [ {
            "code" : "rootviewmodeluserAdd1",
            "name" : "零件明细添加",
            "command" : "rootviewmodeltableAdd1",
            "path" : "root-viewmodel.rootviewmodeltableAdd1",
            "componentId" : "root-component"
          } ],
          "states" : [ {
            "code" : "addlisttableinfo",
            "name" : "明细数据添加",
            "state" : "addlisttableinfo",
            "path" : "root-viewmodel.addlisttableinfo"
          } ]
        },
        "subscriptions" : [ {
          "sourceComponent" : "LJTHHelpList-j2ym-component",
          "subscribeOn" : "addclick",
          "targetComponent" : "LJTKWH",
          "invoke" : "rootviewmodeluserAdd1",
          "invokeComponentId" : "root-component",
          "paramMappings" : [ {
            "sourceCode" : "selectinfo",
            "targetCode" : "addlisttableinfo",
            "targetType" : "State",
            "targetPath" : "root-viewmodel.addlisttableinfo"
          } ]
        } ],
        "extraImports" : [ ],
        "expressions" : [ {
          "fieldId" : "912b73d1-0975-47ff-b9a0-f3779cfdb16e",
          "expression" : [ ]
        }, {
          "fieldId" : "a6da2f1e-331c-4f8d-bef1-2e8ce40008f2",
          "expression" : [ {
            "id" : "a6da2f1e-331c-4f8d-bef1-2e8ce40008f2_validate",
            "type" : "validate",
            "value" : "{\"expr\":\"DGMOMLJCRKSYM.dgmomljcrkmxsyms[0].momNumber!==0\",\"sexpr\":\"\"}",
            "message" : "退库数量不能为0!"
          } ]
        } ],
        "metadataId" : "0c3a2f89-427c-4f7a-8d75-ffe4e18a0658",
        "actions" : [ {
          "sourceComponent" : {
            "id" : "toolBarItem-q6dt",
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
                "id" : "a8951a92-e83e-4520-8394-3f812157914b",
                "label" : "toolBarItemClick",
                "name" : "保存点击事件",
                "handlerName" : "toolBarItemClick",
                "params" : [ {
                  "name" : "mainid",
                  "shownName" : "mainid",
                  "value" : "{DATA~/#{root-component}/id}",
                  "defaultValue" : null
                } ],
                "cmpId" : "c6e5abd5-566a-48d3-b45b-95230d9c5910",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "c6e5abd5-566a-48d3-b45b-95230d9c5910",
                "label" : "LJTKWH_frm_Controller",
                "name" : "退库维护_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "toolBarItem-98xq",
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
                "id" : "8c3f6b8b-0957-4b47-bcc9-88d2007ddff3",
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
            "id" : "toolBarItem-ipy6",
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
                "id" : "d837d809-62a7-4cb1-a1a1-e47d1ed14f27",
                "label" : "rootviewmodeltoolBarItemClicktk1",
                "name" : "存草稿点击事件1",
                "handlerName" : "toolBarItemClicktk",
                "params" : [ ],
                "cmpId" : "c6e5abd5-566a-48d3-b45b-95230d9c5910",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "c6e5abd5-566a-48d3-b45b-95230d9c5910",
                "label" : "LJTKWH_frm_Controller",
                "name" : "退库维护_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "dgmomljcrkmxsymAddButton",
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
                "id" : "5f06279d-45cb-41f8-b342-8330407fecf4",
                "label" : "rootviewmodelopenHiddenHelp1",
                "name" : "参照帮助批量新增数据1",
                "handlerName" : "openHiddenHelp",
                "params" : [ {
                  "name" : "helpId",
                  "shownName" : "帮助元数据标识",
                  "value" : "helpId",
                  "defaultValue" : null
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
        }, {
          "sourceComponent" : {
            "id" : "tabToolbarItem-8tgu",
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
                "id" : "9e95e260-48f1-4496-9e5e-d947a7868e1a",
                "label" : "rootviewmodelopenDialog1",
                "name" : "弹出窗口1",
                "handlerName" : "openDialog",
                "params" : [ {
                  "name" : "config",
                  "shownName" : "模态框配置",
                  "value" : "{\"width\":\"1200\",\"height\":\"800\",\"title\":\"\",\"cancelChanges\":true}",
                  "defaultValue" : null
                }, {
                  "name" : "modalId",
                  "shownName" : "模态框内的组件",
                  "value" : "modalcontainer_8700",
                  "defaultValue" : null
                }, {
                  "name" : "params",
                  "shownName" : "传递给弹框的表单变量",
                  "value" : "{\"action\":\"View1\",\"originalFilterConditionList\":\"{DATA~/#{root-component}/momProductionPlan/momProductionPlan_momPartsDrawingNumber}\",\"type\":\"tuiku\"}",
                  "defaultValue" : null
                } ],
                "cmpId" : "622b5a66-ea4e-4b29-a9ba-7fa59622aafa",
                "isNewGenerated" : true,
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
            "id" : "dgmomljcrkmxsymRemoveButton",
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
                "id" : "9790cf00-3e9d-43e5-85da-9aec01cae70d",
                "label" : "rootviewmodelbatchDelete1",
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
            "id" : "tabToolbarItem-hce8",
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
                "id" : "690cd555-fe07-48d0-8ad2-49fead3ff388",
                "label" : "rootviewmodeltabToolbarItemClick21",
                "name" : "批量选择货位点击事件21",
                "handlerName" : "tabToolbarItemClick2",
                "params" : [ {
                  "name" : "val",
                  "shownName" : "val",
                  "value" : "{DATA~/#{basic-form-component}/momWarehouseId/momWarehouseId}",
                  "defaultValue" : null
                }, {
                  "name" : "reservoirareaid",
                  "shownName" : "reservoirareaid",
                  "value" : "{DATA~/#{dgmomljcrkmxsym-component}/dgmomljcrkmxsyms/momGoodsAllocation/momGoodsAllocation_MomReservoirAreaMessage}",
                  "defaultValue" : null
                } ],
                "cmpId" : "c6e5abd5-566a-48d3-b45b-95230d9c5910",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "c6e5abd5-566a-48d3-b45b-95230d9c5910",
                "label" : "LJTKWH_frm_Controller",
                "name" : "退库维护_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "tabToolbarItem-6143",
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
                "id" : "4f1aa421-9190-46ef-a219-7dff6e3ee56c",
                "label" : "tabToolbarItemClick",
                "name" : "按钮点击事件",
                "handlerName" : "tabToolbarItemClick",
                "params" : [ ],
                "cmpId" : "c6e5abd5-566a-48d3-b45b-95230d9c5910",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "c6e5abd5-566a-48d3-b45b-95230d9c5910",
                "label" : "LJTKWH_frm_Controller",
                "name" : "退库维护_frm_Controller"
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
                "id" : "054b04c2-5e71-432b-99dd-ae271fd289f2",
                "label" : "rootviewmodelmyload11",
                "name" : "初始化默认仓库1",
                "handlerName" : "myload1",
                "params" : [ ],
                "cmpId" : "c6e5abd5-566a-48d3-b45b-95230d9c5910",
                "isNewGenerated" : true,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "c6e5abd5-566a-48d3-b45b-95230d9c5910",
                "label" : "LJTKWH_frm_Controller",
                "name" : "退库维护_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "momPartList_MomPartList_CompName_4b96e95b_q2pi",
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
                "id" : "eb396de8-844f-40ee-983f-94bdcc8e7d7c",
                "label" : "momPartListMomPartListCompNameBeforeShow",
                "name" : "零件名称面板显示前事件",
                "handlerName" : "momPartListMomPartListCompNameBeforeShow",
                "params" : [ {
                  "name" : "planid",
                  "shownName" : "planid",
                  "value" : "{DATA~/#{basic-form-component}/momProductionPlan/momProductionPlan}",
                  "defaultValue" : null
                }, {
                  "name" : "momstoreid",
                  "shownName" : "momstoreid",
                  "value" : "{DATA~/#{basic-form-component}/momWarehouseId/momWarehouseId}",
                  "defaultValue" : null
                } ],
                "cmpId" : "c6e5abd5-566a-48d3-b45b-95230d9c5910",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "c6e5abd5-566a-48d3-b45b-95230d9c5910",
                "label" : "LJTKWH_frm_Controller",
                "name" : "退库维护_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_8ee42734_8gba",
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
                "id" : "86c61b5a-cd82-41e1-9f13-405e8533596e",
                "label" : "momGoodsAllocationMomGoodsAllocationMomGoodsAllocationBeforeShow",
                "name" : "入库货位面板显示前事件",
                "handlerName" : "momGoodsAllocationMomGoodsAllocationMomGoodsAllocationBeforeShow",
                "params" : [ {
                  "name" : "val",
                  "shownName" : "val",
                  "value" : "{DATA~/#{basic-form-component}/momWarehouseId/momWarehouseId}"
                }, {
                  "name" : "reservoirareaid",
                  "shownName" : "reservoirareaid",
                  "value" : "{DATA~/#{dgmomljcrkmxsym-component}/dgmomljcrkmxsyms/momGoodsAllocation/momGoodsAllocation_MomReservoirAreaMessage}"
                } ],
                "cmpId" : "c6e5abd5-566a-48d3-b45b-95230d9c5910",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "c6e5abd5-566a-48d3-b45b-95230d9c5910",
                "label" : "LJTKWH_frm_Controller",
                "name" : "退库维护_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "momReservoirArea_MomReservoirArea_MomReservoirAreaName_c1b3a9ef_7w0w",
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
                "id" : "b74733e6-4b6d-455c-9b83-60ebc8a9c49a",
                "label" : "momReservoirAreaMomReservoirAreaMomReservoirAreaNameBeforeShow",
                "name" : "入库库区面板显示前事件",
                "handlerName" : "momReservoirAreaMomReservoirAreaMomReservoirAreaNameBeforeShow",
                "params" : [ {
                  "name" : "val",
                  "shownName" : "val",
                  "value" : "{DATA~/#{basic-form-component}/momWarehouseId/momWarehouseId}",
                  "defaultValue" : null
                } ],
                "cmpId" : "c6e5abd5-566a-48d3-b45b-95230d9c5910",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "c6e5abd5-566a-48d3-b45b-95230d9c5910",
                "label" : "LJTKWH_frm_Controller",
                "name" : "退库维护_frm_Controller"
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
                "id" : "5c0345e4-323d-46c0-bea6-c57547211562",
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
                "label" : "lookupPicked",
                "name" : "帮助后事件"
              },
              "targetComponent" : {
                "id" : "dgmomljcrkmxsym-component",
                "viewModelId" : "dgmomljcrkmxsym-component-viewmodel"
              },
              "command" : {
                "id" : "c666a704-37cc-4fbf-b7e7-6e99d7e25fd3",
                "label" : "dgmomljcrkmxsymcomponentviewmodelbatchAppendByPathBasedOnHelpSelections1",
                "name" : "批量新增从表/从从表1",
                "handlerName" : "batchAppendByPathBasedOnHelpSelections",
                "params" : [ {
                  "name" : "frameId",
                  "shownName" : "目标组件",
                  "value" : "#{dgmomljcrkmxsym-component}",
                  "defaultValue" : null
                }, {
                  "name" : "mapFields",
                  "shownName" : "字段映射",
                  "value" : "{\"id\":\"momPartList.momPartList\",\"drawing\":\"momPartList.momPartList_Drawing\",\"compCode\":\"momPartList.momPartList_CompCode,momMaterialCode\",\"compName\":\"momPartList.momPartList_CompName\",\"mrl\":\"momPartList.momPartList_Mrl\",\"singleWeight\":\"momPartList.momPartList_SingleWeight\",\"plmGuige\":\"momPartList.momPartList_PlmGuige\",\"routeLine\":\"momPartList.momPartList_RouteLine\",\"qty\":\"momNumber\",\"ssbjGuid\":\"momBJGUID\"}",
                  "defaultValue" : null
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
        "externalComponents" : [ {
          "id" : "LJTHHelpList-j2ym-component",
          "uri" : "44ecf90d-cb66-40ba-a5cc-475ea7551113",
          "name" : "零件帮助列表",
          "code" : "LJTHHelpList",
          "fileName" : "LJTHHelpList.frm",
          "filePath" : "DGMOMPT/DGMOMGL/DGMOMGLFGMLJEJKLJCRK/bo-dgmomglfgmljejkljcrk-front/metadata/components",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMLJEJKLJCRK.DGMOMGLFGMLJEJKLJCRK.Front",
          "declarations" : {
            "events" : [ {
              "code" : "addclick",
              "name" : "添加数据",
              "event" : "click",
              "path" : "root-component.root-layout.page-header.header-nav.page-header-toolbar.toolBarItem-plgq",
              "params" : [ {
                "code" : "selectinfo",
                "name" : "selectinfo",
                "value" : "{UISTATE~/#{root-component}/selectdatas}"
              } ],
              "type" : "controlEvent"
            } ],
            "commands" : [ ],
            "states" : [ {
              "code" : "selectdatas",
              "name" : "选中的数据",
              "state" : "selectdatas",
              "path" : "root-viewmodel.selectdatas"
            } ]
          },
          "type" : "ModalContainer",
          "containerId" : "modalcontainer_8700",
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
        "enableServerSideChangeDetection" : true,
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