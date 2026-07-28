{
  "Header" : {
    "Code" : "LJRKWH",
    "Type" : "Form",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMLJEJKLJCRK.DGMOMGLFGMLJEJKLJCRK.Front",
    "CertId" : null,
    "Name" : "零件入库维护",
    "FileName" : "LJRKWH.frm",
    "BizobjectID" : "e4ca6269-6433-35bc-95bc-65eabfc962d4",
    "Language" : null,
    "Extendable" : false,
    "ID" : "5390cb88-0dbe-4f1b-b7a1-c394806c0038",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "7c844507-1d6c-416c-b301-547ac329b73e",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMLJEJKLJCRK.DGMOMGLFGMLJEJKLJCRK.Front",
      "Code" : "LJRKWH.frm",
      "Name" : "LJRKWH.frm",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "e4ca6269-6433-35bc-95bc-65eabfc962d4"
    }
  } ],
  "Content" : {
    "code" : null,
    "name" : null,
    "CreationDate" : null,
    "Id" : "5390cb88-0dbe-4f1b-b7a1-c394806c0038",
    "Contents" : {
      "module" : {
        "id" : "LJRKWH",
        "code" : "LJRKWH",
        "name" : "零件入库维护",
        "caption" : "零件入库维护",
        "type" : "Module",
        "creator" : "sym",
        "creationDate" : "2023-10-11T01:57:20.484Z",
        "updateVersion" : "191104",
        "showTitle" : true,
        "bootstrap" : "card-template",
        "templateId" : "card-template",
        "schemas" : [ {
          "eapiId" : "1429eb71-423f-4ecf-a783-dcda8ef0ee3c",
          "eapiCode" : "LJRKWH_frm",
          "eapiName" : "零件入库维护_frm",
          "eapiNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMLJEJKLJCRK.DGMOMGLFGMLJEJKLJCRK.Front",
          "voPath" : "DGMOMPT/DGMOMGL/DGMOMGLFGMLJEJKLJCRK/bo-dgmomglfgmljejkljcrk-front/metadata/components",
          "voNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMLJEJKLJCRK.DGMOMGLFGMLJEJKLJCRK.Front",
          "name" : "零件入库维护_frm",
          "id" : "21fb4e5d-2984-4a5b-bd15-2d317d997c6c",
          "sourceUri" : "api/dgmompt/dgmomgl/v1.0/LJRKWH_frm",
          "sourceType" : "vo",
          "entities" : [ {
            "name" : "零件出入库",
            "id" : "5503bd19-32fa-4ab2-8883-238deedf10a0",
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
                "id" : "61d5097d-61ea-416c-a019-1611223cd096",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "ID",
                "label" : "id",
                "code" : "ID",
                "originalId" : "61d5097d-61ea-416c-a019-1611223cd096",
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
                "id" : "1b54a883-d29c-4d0e-b2ca-6614d0754334",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                },
                "path" : "Version",
                "label" : "version",
                "code" : "Version",
                "originalId" : "1b54a883-d29c-4d0e-b2ca-6614d0754334",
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
                "id" : "57584e47-cfe8-40c6-ac30-11b01ee9cf30",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomCode",
                "label" : "momCode",
                "code" : "MomCode",
                "originalId" : "57584e47-cfe8-40c6-ac30-11b01ee9cf30",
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
                "id" : "7fd9872b-e1ac-41ee-94ab-cae86f520a4f",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomManufacturers",
                "label" : "momManufacturers",
                "code" : "MomManufacturers",
                "originalId" : "7fd9872b-e1ac-41ee-94ab-cae86f520a4f",
                "bindingField" : "momManufacturers",
                "bindingPath" : "momManufacturers"
              }, {
                "$type" : "ComplexField",
                "name" : "入库仓库id",
                "id" : "a117a093-70ae-4a87-a6bd-1592688fa6fd",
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
                    "id" : "3e1bcf3e-95a4-4e2b-965e-05e52a9e1ec3",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWarehouseId.MomWarehouseId_ID",
                    "label" : "momWarehouseId_ID",
                    "code" : "ID",
                    "originalId" : "3e1bcf3e-95a4-4e2b-965e-05e52a9e1ec3",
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
                    "id" : "34f3e880-d929-4b53-a3b2-f162eec9b246",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 100,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWarehouseId.MomWarehouseId_MomWarehouseName",
                    "label" : "momWarehouseId_MomWarehouseName",
                    "code" : "MomWarehouseName",
                    "originalId" : "34f3e880-d929-4b53-a3b2-f162eec9b246",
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
                    "id" : "73b59b39-8476-483c-bace-8a395b311017",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 30,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWarehouseId.MomWarehouseId_MomWarehouseCode",
                    "label" : "momWarehouseId_MomWarehouseCode",
                    "code" : "MomWarehouseCode",
                    "originalId" : "73b59b39-8476-483c-bace-8a395b311017",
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
                    "id" : "864cc2d8-5f33-492a-8708-17a3a95305a4",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 100,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWarehouseId.MomWarehouseId_MomWarehouseHead",
                    "label" : "momWarehouseId_MomWarehouseHead",
                    "code" : "MomWarehouseHead",
                    "originalId" : "864cc2d8-5f33-492a-8708-17a3a95305a4",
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
                    "id" : "7fe43605-4a00-4ede-8910-7e2475aae3cd",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 100,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWarehouseId.MomWarehouseId_MomAffiliatedFactory",
                    "label" : "momWarehouseId_MomAffiliatedFactory",
                    "code" : "MomAffiliatedFactory",
                    "originalId" : "7fe43605-4a00-4ede-8910-7e2475aae3cd",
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
                    "id" : "644686e9-d397-4250-a125-f8b4ce539e16",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWarehouseId.MomWarehouseId_MomWarehouseHead_ID",
                    "label" : "momWarehouseId_MomWarehouseHead_ID",
                    "code" : "ID(MomWarehouseHead)",
                    "originalId" : "644686e9-d397-4250-a125-f8b4ce539e16",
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
                    "id" : "933d0e5b-1dfb-4d66-8575-67cb8560de1b",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWarehouseId.MomWarehouseId_MomWarehouseHead_Name",
                    "label" : "momWarehouseId_MomWarehouseHead_Name",
                    "code" : "Name(MomWarehouseHead)",
                    "originalId" : "933d0e5b-1dfb-4d66-8575-67cb8560de1b",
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
                    "id" : "62592259-bea9-45f8-b737-aa41755ca843",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWarehouseId.MomWarehouseId_MomAffiliatedFactory_ID",
                    "label" : "momWarehouseId_MomAffiliatedFactory_ID",
                    "code" : "ID(MomAffiliatedFactory)",
                    "originalId" : "62592259-bea9-45f8-b737-aa41755ca843",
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
                    "id" : "4d4f8c08-088e-400c-967f-9f093c07a97a",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWarehouseId.MomWarehouseId_MomAffiliatedFactory_MomFactoryName",
                    "label" : "momWarehouseId_MomAffiliatedFactory_MomFactoryName",
                    "code" : "MomFactoryName(MomAffiliatedFactory)",
                    "originalId" : "4d4f8c08-088e-400c-967f-9f093c07a97a",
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
                    "id" : "49ae4179-a36d-46c4-bf28-f5f70651de58",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWarehouseId.MomWarehouseId_Workshopld",
                    "label" : "momWarehouseId_Workshopld",
                    "code" : "Workshopld",
                    "originalId" : "49ae4179-a36d-46c4-bf28-f5f70651de58",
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
                "originalId" : "a117a093-70ae-4a87-a6bd-1592688fa6fd",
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
                "id" : "d10633e0-58a0-4396-8740-c4c4a6c185e2",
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
                "originalId" : "d10633e0-58a0-4396-8740-c4c4a6c185e2",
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
                "id" : "e41db02d-763f-4d42-a8c0-9c3f5ad4a210",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                },
                "path" : "MomDocumentTime",
                "label" : "momDocumentTime",
                "code" : "MomDocumentTime",
                "originalId" : "e41db02d-763f-4d42-a8c0-9c3f5ad4a210",
                "bindingField" : "momDocumentTime",
                "bindingPath" : "momDocumentTime"
              }, {
                "$type" : "ComplexField",
                "name" : "经手人",
                "id" : "01bac923-47f1-4beb-802f-d13f3ea81cc4",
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
                    "id" : "78fc9608-dbab-4478-a43f-681bd63d1d7f",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomHandledBy.MomHandledBy_ID",
                    "label" : "momHandledBy_ID",
                    "originalId" : "78fc9608-dbab-4478-a43f-681bd63d1d7f",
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
                    "id" : "5895a4df-0f1a-4d65-abca-c3e2115d3279",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomHandledBy.MomHandledBy_Code",
                    "label" : "momHandledBy_Code",
                    "originalId" : "5895a4df-0f1a-4d65-abca-c3e2115d3279",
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
                    "id" : "3eed1d08-adbb-420f-8d62-69f85e9875f3",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomHandledBy.MomHandledBy_Name",
                    "label" : "momHandledBy_Name",
                    "originalId" : "3eed1d08-adbb-420f-8d62-69f85e9875f3",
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
                "originalId" : "01bac923-47f1-4beb-802f-d13f3ea81cc4",
                "bindingField" : "momHandledBy",
                "bindingPath" : "momHandledBy"
              }, {
                "$type" : "ComplexField",
                "name" : "生产计划id",
                "id" : "a25f8d26-3604-4b05-bfb3-04848e14e354",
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
                    "id" : "b26c013f-93b4-4732-a658-5b9542a4cab2",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomProductionPlan.MomProductionPlan_momJobNumber",
                    "label" : "momProductionPlan_momJobNumber",
                    "code" : "momJobNumber",
                    "originalId" : "b26c013f-93b4-4732-a658-5b9542a4cab2",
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
                    "id" : "17372374-7438-4e28-ab26-73a7e0d1c0e7",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomProductionPlan.MomProductionPlan_momPartsDrawingNumber",
                    "label" : "momProductionPlan_momPartsDrawingNumber",
                    "code" : "momPartsDrawingNumber",
                    "originalId" : "17372374-7438-4e28-ab26-73a7e0d1c0e7",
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
                    "id" : "eb5e27e6-c204-4139-bd72-d76afb885f88",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomProductionPlan.MomProductionPlan_momPartsDrawingName",
                    "label" : "momProductionPlan_momPartsDrawingName",
                    "code" : "momPartsDrawingName",
                    "originalId" : "eb5e27e6-c204-4139-bd72-d76afb885f88",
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
                    "id" : "07088a58-04c3-4532-b0f3-598618ecadc7",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomProductionPlan.MomProductionPlan_ID",
                    "label" : "momProductionPlan_ID",
                    "code" : "ID",
                    "originalId" : "07088a58-04c3-4532-b0f3-598618ecadc7",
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
                "originalId" : "a25f8d26-3604-4b05-bfb3-04848e14e354",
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
                "id" : "bcac70f4-305a-4e51-8669-65006211d76e",
                "type" : {
                  "$type" : "BooleanType",
                  "name" : "Boolean",
                  "displayName" : "布尔"
                },
                "path" : "MomDataState",
                "label" : "momDataState",
                "code" : "MomDataState",
                "originalId" : "bcac70f4-305a-4e51-8669-65006211d76e",
                "bindingField" : "momDataState",
                "bindingPath" : "momDataState"
              }, {
                "$type" : "ComplexField",
                "name" : "新增和更新的人和时间",
                "id" : "7d9323c3-5540-46f8-98e4-3bab579999a5",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "AdministrativeInfo7d93",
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
                    "id" : "7d9323c3-cbd0-415b-b9b5-2dd85c02e3d8",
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
                    "id" : "7d9323c3-1961-459e-8e08-c613ea144d1c",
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
                    "id" : "7d9323c3-db7d-4441-a911-2d11ca7e8a44",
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
                    "id" : "7d9323c3-495b-4f29-a8fa-30644dd72fe6",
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
                "originalId" : "7d9323c3-5540-46f8-98e4-3bab579999a5",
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
                "id" : "4f4e0ae2-4f84-410b-8fa3-1bb701355c75",
                "type" : {
                  "$type" : "TextType",
                  "length" : 0,
                  "name" : "Text",
                  "displayName" : "文本"
                },
                "path" : "MomNotes",
                "label" : "momNotes",
                "code" : "MomNotes",
                "originalId" : "4f4e0ae2-4f84-410b-8fa3-1bb701355c75",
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
                "id" : "6efc6d46-b5bc-4478-ba33-d713348d49ae",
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
                "originalId" : "6efc6d46-b5bc-4478-ba33-d713348d49ae",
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
                "id" : "f7752510-3d3b-42e8-8a51-60e0da0ebbac",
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
                "originalId" : "f7752510-3d3b-42e8-8a51-60e0da0ebbac",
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
                "id" : "7122af03-044b-4f2e-988c-b3e0d1144251",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomOutCode",
                "label" : "momOutCode",
                "code" : "MomOutCode",
                "originalId" : "7122af03-044b-4f2e-988c-b3e0d1144251",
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
                "id" : "3235472f-1ca9-4587-9262-623860fede82",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomReturnNumber",
                "label" : "momReturnNumber",
                "originalId" : "3235472f-1ca9-4587-9262-623860fede82",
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
                "originalId" : "d07f60b4-d702-40a4-bd31-73732f333650",
                "bindingPath" : "momReportLossesCode",
                "bindingField" : "momReportLossesCode",
                "label" : "momReportLossesCode",
                "name" : "报损编号",
                "id" : "d07f60b4-d702-40a4-bd31-73732f333650",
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
                "originalId" : "9ded9ae9-2698-4e80-8486-e0e709a7c81f",
                "bindingPath" : "momReportOverflowCode",
                "bindingField" : "momReportOverflowCode",
                "label" : "momReportOverflowCode",
                "name" : "报溢编号",
                "id" : "9ded9ae9-2698-4e80-8486-e0e709a7c81f",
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
                "originalId" : "775d5d12-10cb-481a-b39a-cbbd283173a5",
                "bindingPath" : "momTeamId",
                "bindingField" : "momTeamId",
                "label" : "momTeamId",
                "name" : "班组id",
                "id" : "775d5d12-10cb-481a-b39a-cbbd283173a5",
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
                    "originalId" : "c061e07b-73e7-4dae-879a-2e612727969c",
                    "bindingPath" : "momTeamId.momTeamId_ID",
                    "bindingField" : "momTeamId_MomTeamId_ID",
                    "label" : "momTeamId_ID",
                    "name" : "主键",
                    "id" : "c061e07b-73e7-4dae-879a-2e612727969c",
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
                    "originalId" : "a9be27b0-f9ce-4d9b-be5a-bfd02cd9ad4e",
                    "bindingPath" : "momTeamId.momTeamId_MomTeamName",
                    "bindingField" : "momTeamId_MomTeamId_MomTeamName",
                    "label" : "momTeamId_MomTeamName",
                    "name" : "班组名称",
                    "id" : "a9be27b0-f9ce-4d9b-be5a-bfd02cd9ad4e",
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
                "id" : "6534681a-a741-4c73-a166-00040ff768ce",
                "bindingField" : "momJobNumber",
                "bindingPath" : "momJobNumber",
                "path" : "MomJobNumber",
                "originalId" : "6534681a-a741-4c73-a166-00040ff768ce",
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
                "id" : "b553f278-df2b-45c5-8596-bcf2a6f21f77",
                "bindingField" : "momPartDrawingNo",
                "bindingPath" : "momPartDrawingNo",
                "path" : "MomPartDrawingNo",
                "originalId" : "b553f278-df2b-45c5-8596-bcf2a6f21f77",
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
                    "id" : "7c21a522-4838-446f-8a81-c015733f54c8",
                    "bindingField" : "momApplicant_MomApplicant_ID",
                    "bindingPath" : "momApplicant.momApplicant_ID",
                    "path" : "MomApplicant.MomApplicant_ID",
                    "originalId" : "7c21a522-4838-446f-8a81-c015733f54c8",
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
                    "id" : "ec0caed9-1789-4e30-90c4-36a260e6bd86",
                    "bindingField" : "momApplicant_MomApplicant_Code",
                    "bindingPath" : "momApplicant.momApplicant_Code",
                    "path" : "MomApplicant.MomApplicant_Code",
                    "originalId" : "ec0caed9-1789-4e30-90c4-36a260e6bd86",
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
                    "id" : "16b1d76e-94c7-4987-a68e-b296bdc1be4b",
                    "bindingField" : "momApplicant_MomApplicant_Name",
                    "bindingPath" : "momApplicant.momApplicant_Name",
                    "path" : "MomApplicant.MomApplicant_Name",
                    "originalId" : "16b1d76e-94c7-4987-a68e-b296bdc1be4b",
                    "label" : "momApplicant_Name",
                    "code" : "Name",
                    "name" : "名称"
                  } ],
                  "primary" : "momApplicant",
                  "entities" : [ ],
                  "displayName" : "用户",
                  "name" : "GspUserEadf"
                },
                "id" : "ca249a35-79aa-45b4-a3f5-2b38690795f4",
                "bindingField" : "momApplicant",
                "bindingPath" : "momApplicant",
                "path" : "MomApplicant",
                "originalId" : "ca249a35-79aa-45b4-a3f5-2b38690795f4",
                "label" : "momApplicant",
                "code" : "MomApplicant",
                "name" : "申请人"
              } ],
              "entities" : [ {
                "name" : "零件出入库明细",
                "id" : "6354dbae-1723-4e89-88c8-355ac4c53c42",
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
                    "id" : "6df15b40-7a31-43ea-b00a-0cb03462ba6a",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "ID",
                    "label" : "id",
                    "code" : "ID",
                    "originalId" : "6df15b40-7a31-43ea-b00a-0cb03462ba6a",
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
                    "id" : "539e386d-d029-487b-a878-ebfaad699e52",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "ParentID",
                    "label" : "parentID",
                    "code" : "ParentID",
                    "originalId" : "539e386d-d029-487b-a878-ebfaad699e52",
                    "bindingField" : "parentID",
                    "bindingPath" : "parentID"
                  }, {
                    "$type" : "ComplexField",
                    "name" : "零件清单id",
                    "id" : "ee595e1c-ea8e-4d57-bb89-c52424e16026",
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
                        "id" : "4f1361a0-3682-4e04-b88c-c1803c6d58fe",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomPartList.MomPartList_ID",
                        "label" : "momPartList_ID",
                        "code" : "ID",
                        "originalId" : "4f1361a0-3682-4e04-b88c-c1803c6d58fe",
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
                        "name" : "零件编码",
                        "id" : "74e7e231-8805-4b44-ab0b-8b93f3980d6a",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 255,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomPartList.MomPartList_CompCode",
                        "label" : "momPartList_CompCode",
                        "code" : "CompCode",
                        "originalId" : "74e7e231-8805-4b44-ab0b-8b93f3980d6a",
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
                        "id" : "0941fbf1-228b-4d37-bc06-30853aa54bfb",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 255,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomPartList.MomPartList_CompName",
                        "label" : "momPartList_CompName",
                        "code" : "CompName",
                        "originalId" : "0941fbf1-228b-4d37-bc06-30853aa54bfb",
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
                        "id" : "d150bff6-f4de-43b9-8a72-8b7c499f7ba3",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 255,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomPartList.MomPartList_Mrl",
                        "label" : "momPartList_Mrl",
                        "code" : "Mrl",
                        "originalId" : "d150bff6-f4de-43b9-8a72-8b7c499f7ba3",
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
                        "id" : "9f1019f1-8119-4ad0-b61f-27a03396ea9f",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 255,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomPartList.MomPartList_SingleWeight",
                        "label" : "momPartList_SingleWeight",
                        "code" : "SingleWeight",
                        "originalId" : "9f1019f1-8119-4ad0-b61f-27a03396ea9f",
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
                        "id" : "9761f4ec-47f8-4cf6-aba5-4e1e481d2382",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 255,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomPartList.MomPartList_PlmGuige",
                        "label" : "momPartList_PlmGuige",
                        "code" : "PlmGuige",
                        "originalId" : "9761f4ec-47f8-4cf6-aba5-4e1e481d2382",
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
                        "name" : "图号(零件图)",
                        "id" : "389b0f8b-15ae-40d3-b7cd-f5b6023678aa",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 255,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomPartList.MomPartList_Drawing",
                        "label" : "momPartList_Drawing",
                        "code" : "Drawing",
                        "originalId" : "389b0f8b-15ae-40d3-b7cd-f5b6023678aa",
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
                        "name" : "工艺路线",
                        "id" : "ed2a4645-ada1-4a41-92e0-770190e2b8ee",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 255,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomPartList.MomPartList_RouteLine",
                        "label" : "momPartList_RouteLine",
                        "code" : "RouteLine",
                        "originalId" : "ed2a4645-ada1-4a41-92e0-770190e2b8ee",
                        "bindingField" : "momPartList_MomPartList_RouteLine",
                        "bindingPath" : "momPartList.momPartList_RouteLine"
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
                          "length" : 255,
                          "name" : "String"
                        },
                        "id" : "0c30362e-fcb5-4343-8d8b-05227e262300",
                        "bindingField" : "momPartList_MomPartList_SsbjGuid",
                        "bindingPath" : "momPartList.momPartList_SsbjGuid",
                        "path" : "MomPartList.MomPartList_SsbjGuid",
                        "originalId" : "0c30362e-fcb5-4343-8d8b-05227e262300",
                        "label" : "momPartList_SsbjGuid",
                        "code" : "SsbjGuid",
                        "name" : "所属部件GUID"
                      } ],
                      "entities" : [ ],
                      "primary" : "momPartList",
                      "name" : "DgFgmComponent6bc3",
                      "displayName" : "零件清单实体"
                    },
                    "path" : "MomPartList",
                    "label" : "momPartList",
                    "code" : "MomPartList",
                    "originalId" : "ee595e1c-ea8e-4d57-bb89-c52424e16026",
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
                    "id" : "f5b0eae2-be00-42fa-81da-6c997d8d8822",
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
                    "originalId" : "f5b0eae2-be00-42fa-81da-6c997d8d8822",
                    "bindingField" : "momCurrentInventory",
                    "bindingPath" : "momCurrentInventory"
                  }, {
                    "$type" : "ComplexField",
                    "name" : "入库货位",
                    "id" : "aab1302a-4fd0-4df0-b722-5a1ab53c1277",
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
                        "id" : "ba09a852-196e-438f-8e5a-2acdce835d88",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomGoodsAllocation.MomGoodsAllocation_ID",
                        "label" : "momGoodsAllocation_ID",
                        "code" : "ID",
                        "originalId" : "ba09a852-196e-438f-8e5a-2acdce835d88",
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
                        "id" : "c63b7891-27d3-4d29-b478-bf709dd27369",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomGoodsAllocation.MomGoodsAllocation_MomWarehouseName",
                        "label" : "momGoodsAllocation_MomWarehouseName",
                        "code" : "MomWarehouseName",
                        "originalId" : "c63b7891-27d3-4d29-b478-bf709dd27369",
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
                        "id" : "3e2f7e31-f679-4f3f-833e-2cefaa385a65",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomGoodsAllocation.MomGoodsAllocation_MomReservoirAreaMessage",
                        "label" : "momGoodsAllocation_MomReservoirAreaMessage",
                        "code" : "MomReservoirAreaMessage",
                        "originalId" : "3e2f7e31-f679-4f3f-833e-2cefaa385a65",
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
                        "id" : "b5026e93-2ab1-4e72-a49f-517dc785555d",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 99,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomGoodsAllocation.MomGoodsAllocation_MomGoodsAllocation",
                        "label" : "momGoodsAllocation_MomGoodsAllocation",
                        "code" : "MomGoodsAllocation",
                        "originalId" : "b5026e93-2ab1-4e72-a49f-517dc785555d",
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
                        "id" : "44836e19-12ef-4cff-b297-628b02fa8932",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 255,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomGoodsAllocation.MomGoodsAllocation_Workshopld",
                        "label" : "momGoodsAllocation_Workshopld",
                        "code" : "Workshopld",
                        "originalId" : "44836e19-12ef-4cff-b297-628b02fa8932",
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
                        "id" : "e8b0ab3d-db12-4d7e-8d07-c94ba5de8536",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomGoodsAllocation.MomGoodsAllocation_MomWarehouseName_ID",
                        "label" : "momGoodsAllocation_MomWarehouseName_ID",
                        "code" : "ID(MomWarehouseName)",
                        "originalId" : "e8b0ab3d-db12-4d7e-8d07-c94ba5de8536",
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
                        "id" : "afda8844-d24e-4e30-b627-9ea179ebef22",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 99,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomGoodsAllocation.MomGoodsAllocation_MomWarehouseName_MomWarehouseName",
                        "label" : "momGoodsAllocation_MomWarehouseName_MomWarehouseName",
                        "code" : "MomWarehouseName(MomWarehouseName)",
                        "originalId" : "afda8844-d24e-4e30-b627-9ea179ebef22",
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
                        "id" : "c4821e58-cd83-45ae-9e29-0c75678e9340",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 30,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomGoodsAllocation.MomGoodsAllocation_MomReservoirAreaMessage_MomReservoirAreaCode",
                        "label" : "momGoodsAllocation_MomReservoirAreaMessage_MomReservoirAreaCode",
                        "code" : "MomReservoirAreaCode(MomReservoirAreaMessage)",
                        "originalId" : "c4821e58-cd83-45ae-9e29-0c75678e9340",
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
                        "id" : "9959056b-2ffd-4023-a533-fa7cc1d15e63",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 99,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomGoodsAllocation.MomGoodsAllocation_MomReservoirAreaMessage_MomReservoirAreaName",
                        "label" : "momGoodsAllocation_MomReservoirAreaMessage_MomReservoirAreaName",
                        "code" : "MomReservoirAreaName(MomReservoirAreaMessage)",
                        "originalId" : "9959056b-2ffd-4023-a533-fa7cc1d15e63",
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
                        "id" : "d5206497-8b21-4fd6-b121-55ad821091b7",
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
                        "originalId" : "d5206497-8b21-4fd6-b121-55ad821091b7",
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
                        "id" : "76def266-a9c1-403b-af47-1bf4b5cefa6b",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomGoodsAllocation.MomGoodsAllocation_MomReservoirAreaMessage_ID",
                        "label" : "momGoodsAllocation_MomReservoirAreaMessage_ID",
                        "code" : "ID(MomReservoirAreaMessage)",
                        "originalId" : "76def266-a9c1-403b-af47-1bf4b5cefa6b",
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
                        "id" : "c3ff66e3-a249-4680-b5f0-a697caeddb3c",
                        "type" : {
                          "$type" : "TextType",
                          "length" : 0,
                          "name" : "Text",
                          "displayName" : "文本"
                        },
                        "path" : "MomGoodsAllocation.MomGoodsAllocation_MomNotes",
                        "label" : "momGoodsAllocation_MomNotes",
                        "code" : "MomNotes",
                        "originalId" : "c3ff66e3-a249-4680-b5f0-a697caeddb3c",
                        "bindingPath" : "momGoodsAllocation.momGoodsAllocation_MomNotes",
                        "bindingField" : "momGoodsAllocation_MomGoodsAllocation_MomNotes"
                      } ],
                      "primary" : "momGoodsAllocation",
                      "entities" : [ ],
                      "name" : "DGMOMGLLJJCKGLHWXXFcFc",
                      "displayName" : "货位信息"
                    },
                    "path" : "MomGoodsAllocation",
                    "label" : "momGoodsAllocation",
                    "code" : "MomGoodsAllocation",
                    "originalId" : "aab1302a-4fd0-4df0-b722-5a1ab53c1277",
                    "bindingField" : "momGoodsAllocation",
                    "bindingPath" : "momGoodsAllocation"
                  }, {
                    "$type" : "ComplexField",
                    "name" : "入库库区",
                    "id" : "aecf069f-0c23-4c11-be6d-ef9e03292b6f",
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
                        "id" : "e5cf6f65-82b9-42c5-9254-124a7d8a368d",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomReservoirArea.MomReservoirArea_ID",
                        "label" : "momReservoirArea_ID",
                        "code" : "ID",
                        "originalId" : "e5cf6f65-82b9-42c5-9254-124a7d8a368d",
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
                        "id" : "acec8444-a671-4f33-bacb-a5b2c4689728",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomReservoirArea.MomReservoirArea_MomWarehouseName",
                        "label" : "momReservoirArea_MomWarehouseName",
                        "code" : "MomWarehouseName",
                        "originalId" : "acec8444-a671-4f33-bacb-a5b2c4689728",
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
                        "id" : "ad111ae3-5759-4732-8460-b9e92a9f2c12",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 30,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomReservoirArea.MomReservoirArea_MomReservoirAreaCode",
                        "label" : "momReservoirArea_MomReservoirAreaCode",
                        "code" : "MomReservoirAreaCode",
                        "originalId" : "ad111ae3-5759-4732-8460-b9e92a9f2c12",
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
                        "id" : "5d896e5a-6a02-48c7-a0f7-d30eac18c1d2",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 99,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomReservoirArea.MomReservoirArea_MomReservoirAreaName",
                        "label" : "momReservoirArea_MomReservoirAreaName",
                        "code" : "MomReservoirAreaName",
                        "originalId" : "5d896e5a-6a02-48c7-a0f7-d30eac18c1d2",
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
                        "id" : "d58423b8-fc0d-40f8-a0f2-d10e93f24309",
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
                        "code" : "MomReservoirAreaType",
                        "originalId" : "d58423b8-fc0d-40f8-a0f2-d10e93f24309",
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
                        "id" : "5e9ef435-fd18-4f0b-aea0-62e65032bc1e",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomReservoirArea.MomReservoirArea_MomAssignmentGroup",
                        "label" : "momReservoirArea_MomAssignmentGroup",
                        "code" : "MomAssignmentGroup",
                        "originalId" : "5e9ef435-fd18-4f0b-aea0-62e65032bc1e",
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
                        "id" : "5d6dce0a-675e-4999-bd96-81b02533a7d1",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomReservoirArea.MomReservoirArea_MomWarehouseName_ID",
                        "label" : "momReservoirArea_MomWarehouseName_ID",
                        "code" : "ID(MomWarehouseName)",
                        "originalId" : "5d6dce0a-675e-4999-bd96-81b02533a7d1",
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
                        "id" : "50a5eaa7-3a89-4171-8d11-69f0b0f533c5",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 99,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomReservoirArea.MomReservoirArea_MomWarehouseName_MomWarehouseName",
                        "label" : "momReservoirArea_MomWarehouseName_MomWarehouseName",
                        "code" : "MomWarehouseName(MomWarehouseName)",
                        "originalId" : "50a5eaa7-3a89-4171-8d11-69f0b0f533c5",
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
                        "id" : "d26ad861-2522-4690-b6cd-748c7768d984",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomReservoirArea.MomReservoirArea_MomAssignmentGroup_ID",
                        "label" : "momReservoirArea_MomAssignmentGroup_ID",
                        "code" : "ID(MomAssignmentGroup)",
                        "originalId" : "d26ad861-2522-4690-b6cd-748c7768d984",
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
                        "id" : "ae694757-fbc9-4c95-a1cb-8420ca27dbf3",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomReservoirArea.MomReservoirArea_MomAssignmentGroup_MomTeamName",
                        "label" : "momReservoirArea_MomAssignmentGroup_MomTeamName",
                        "code" : "MomTeamName(MomAssignmentGroup)",
                        "originalId" : "ae694757-fbc9-4c95-a1cb-8420ca27dbf3",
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
                    "originalId" : "aecf069f-0c23-4c11-be6d-ef9e03292b6f",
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
                    "id" : "5e7b061b-7b30-498a-8936-60a3fd77f2cd",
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
                    "originalId" : "5e7b061b-7b30-498a-8936-60a3fd77f2cd",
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
                    "id" : "487447b1-c247-4a71-ae33-74b75246ec2c",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBoxNo",
                    "label" : "momBoxNo",
                    "code" : "MomBoxNo",
                    "originalId" : "487447b1-c247-4a71-ae33-74b75246ec2c",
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
                    "id" : "799a8c7c-332d-49e4-8930-315123a4189c",
                    "type" : {
                      "$type" : "TextType",
                      "length" : 0,
                      "name" : "Text",
                      "displayName" : "文本"
                    },
                    "path" : "MomNotes",
                    "label" : "momNotes",
                    "code" : "MomNotes",
                    "originalId" : "799a8c7c-332d-49e4-8930-315123a4189c",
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
                    "id" : "9e712f89-05a1-4f25-96ca-140a15614cca",
                    "type" : {
                      "$type" : "BooleanType",
                      "name" : "Boolean",
                      "displayName" : "布尔"
                    },
                    "path" : "MomDataState",
                    "label" : "momDataState",
                    "code" : "MomDataState",
                    "originalId" : "9e712f89-05a1-4f25-96ca-140a15614cca",
                    "bindingField" : "momDataState",
                    "bindingPath" : "momDataState"
                  }, {
                    "$type" : "ComplexField",
                    "name" : "新增和更新的人和时间",
                    "id" : "a309af21-802d-41ec-92b6-dcf7837731f8",
                    "type" : {
                      "$type" : "ObjectType",
                      "name" : "AdministrativeInfoA309",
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
                        "id" : "a309af21-cbd0-415b-b9b5-2dd85c02e3d8",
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
                        "id" : "a309af21-1961-459e-8e08-c613ea144d1c",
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
                        "id" : "a309af21-db7d-4441-a911-2d11ca7e8a44",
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
                        "id" : "a309af21-495b-4f29-a8fa-30644dd72fe6",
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
                    "originalId" : "a309af21-802d-41ec-92b6-dcf7837731f8",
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
                    "id" : "4d986704-c52b-4392-ba8d-513a22395be8",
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
                    "originalId" : "4d986704-c52b-4392-ba8d-513a22395be8",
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
                    "id" : "119ceb70-b36e-4bc6-bf42-810d0ae2b6f7",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomlnOrOutBoundTime",
                    "label" : "momlnOrOutBoundTime",
                    "code" : "MomlnOrOutBoundTime",
                    "originalId" : "119ceb70-b36e-4bc6-bf42-810d0ae2b6f7",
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
                    "name" : "红冲后新数据的id",
                    "id" : "29a5ce6c-3f9d-41ce-8704-2abb0e6074d4",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomFlag",
                    "label" : "momFlag",
                    "originalId" : "29a5ce6c-3f9d-41ce-8704-2abb0e6074d4",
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
                    "id" : "931a2a22-e1d1-4af5-b988-5af4ecb3fd3e",
                    "originalId" : "931a2a22-e1d1-4af5-b988-5af4ecb3fd3e",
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
                    "id" : "e0bd23ed-4446-4ec7-985f-6bd2fc157069",
                    "code" : "ReturnableInventoryQuantity",
                    "originalId" : "e0bd23ed-4446-4ec7-985f-6bd2fc157069",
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
                    "id" : "70dcc4b7-ef63-4f78-b54c-73a73d429e9d",
                    "bindingField" : "momMaterialCode",
                    "bindingPath" : "momMaterialCode",
                    "path" : "MomMaterialCode",
                    "originalId" : "70dcc4b7-ef63-4f78-b54c-73a73d429e9d",
                    "label" : "momMaterialCode",
                    "code" : "MomMaterialCode",
                    "name" : "物料编码"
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
                    "id" : "48dac5e6-8963-44ca-8aff-b3b76ef09029",
                    "bindingField" : "momMaterialId",
                    "bindingPath" : "momMaterialId",
                    "path" : "MomMaterialId",
                    "originalId" : "48dac5e6-8963-44ca-8aff-b3b76ef09029",
                    "label" : "momMaterialId",
                    "code" : "MomMaterialId",
                    "name" : "物料ID"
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
                    "id" : "37e01591-de1c-433c-8524-8d97d4eebfcd",
                    "bindingField" : "momBJGUID",
                    "bindingPath" : "momBJGUID",
                    "path" : "MomBJGUID",
                    "originalId" : "37e01591-de1c-433c-8524-8d97d4eebfcd",
                    "label" : "momBJGUID",
                    "code" : "MomBJGUID",
                    "name" : "部件guid"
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
                    "id" : "43768e60-973e-4ad2-8ec8-72aa8aa432d4",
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
                    "originalId" : "43768e60-973e-4ad2-8ec8-72aa8aa432d4",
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
                    "id" : "c9064509-968a-4283-aeda-b506720b8fb9",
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
                    "originalId" : "c9064509-968a-4283-aeda-b506720b8fb9",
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
                    "id" : "d8b9b4ca-23e8-4c7a-bfc2-7fdba7ebee9d",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBBID",
                    "label" : "momBBID",
                    "code" : "MomBBID",
                    "originalId" : "d8b9b4ca-23e8-4c7a-bfc2-7fdba7ebee9d",
                    "bindingPath" : "momBBID",
                    "bindingField" : "momBBID"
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
          "code" : "LJRKWH_frm",
          "variables" : [ ]
        } ],
        "states" : [ ],
        "contents" : [ ],
        "stateMachines" : [ {
          "id" : "LJRKWH_state_machine",
          "name" : "零件入库维护_frm",
          "uri" : "bb8325c4-97aa-4be1-a49a-9fb4474ba7e8",
          "code" : "LJRKWH_frm",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMLJEJKLJCRK.DGMOMGLFGMLJEJKLJCRK.Front"
        } ],
        "viewmodels" : [ {
          "id" : "root-viewmodel",
          "code" : "root-viewmodel",
          "name" : "零件出入库",
          "fields" : [ ],
          "stateMachine" : "LJRKWH_state_machine",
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
            "id" : "1ec3beb7-d591-4657-9c54-6ad60fd11917",
            "code" : "toolBarItemClick",
            "name" : "存草稿点击事件",
            "params" : [ ],
            "handlerName" : "toolBarItemClick",
            "cmpId" : "d0320763-3624-49ef-b123-63d7c2d7f545",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "a8140df6-08f9-4ad4-89b0-541a45c9a5fc",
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
            "id" : "449c9989-7e1c-4b89-824f-2b17a605039e",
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
            "id" : "43daf4c4-94c2-4f88-9cd2-98117afb390c",
            "code" : "rootviewmodelcopy1",
            "name" : "新增复制",
            "params" : [ {
              "name" : "action",
              "shownName" : "迁移动作",
              "value" : "Create",
              "defaultValue" : null
            } ],
            "handlerName" : "copy",
            "cmpId" : "d0320763-3624-49ef-b123-63d7c2d7f545",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "fd706b00-1bff-4044-bd1a-f368484ce935",
            "code" : "rootviewmodelmysave1",
            "name" : "自定义保存关闭1",
            "params" : [ {
              "name" : "mainid",
              "shownName" : "mainid",
              "value" : "{DATA~/#{root-component}/id}",
              "defaultValue" : null
            } ],
            "handlerName" : "mysave",
            "cmpId" : "d0320763-3624-49ef-b123-63d7c2d7f545",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "327cf952-f9e1-4542-bfb7-da47ed2fc636",
            "code" : "rootviewmodelinitadd1",
            "name" : "新增单据类型默认值1",
            "params" : [ {
              "name" : "action",
              "shownName" : "迁移动作",
              "value" : "Create",
              "defaultValue" : null
            } ],
            "handlerName" : "initadd",
            "cmpId" : "d0320763-3624-49ef-b123-63d7c2d7f545",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "8669d902-f4ca-402a-be5a-c48a34b2b0eb",
            "code" : "rootviewmodelOpenHiddenHelp1",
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
            "targetComponent" : "root-component"
          }, {
            "id" : "d27b139b-0ff0-4f24-9bb0-75c26c1f896b",
            "code" : "rootviewmodelopenHiddenHelp2",
            "name" : "参照帮助批量新增数据2",
            "params" : [ {
              "name" : "helpId",
              "shownName" : "帮助元数据标识",
              "value" : "helpId2",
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
            "id" : "cf96d29d-d035-4e44-a0d1-ebc120bdcc09",
            "code" : "rootviewmodelPopUp1",
            "name" : "弹出窗口1",
            "params" : [ {
              "name" : "mode",
              "shownName" : "打开方式",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "modalId",
              "shownName" : "弹出窗口标识",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "url",
              "shownName" : "远端表单路径",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "configs",
              "shownName" : "弹出窗口配置",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "tabType",
              "shownName" : "标签页类型",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "funcOrAppId",
              "shownName" : "菜单或应用标识",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "appEntrance",
              "shownName" : "应用入口",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "params",
              "shownName" : "参数",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "tabName",
              "shownName" : "标签页标题",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "enableRefresh",
              "shownName" : "启用自动刷新",
              "value" : "",
              "defaultValue" : "true"
            }, {
              "name" : "destructuring",
              "shownName" : "是否解构",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "PopUp",
            "cmpId" : "8d21e69c-70b3-44f6-88b5-fd6a8d3ce11b",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "root-component"
          }, {
            "id" : "b61393b7-8d16-4018-b6a0-9d301bced8d5",
            "code" : "rootviewmodelopenDialog1",
            "name" : "弹出窗口1",
            "params" : [ {
              "name" : "config",
              "shownName" : "模态框配置",
              "value" : "{\"width\":\"1200\",\"height\":\"800\",\"title\":\"\",\"cancelChanges\":true}"
            }, {
              "name" : "modalId",
              "shownName" : "模态框内的组件",
              "value" : "modalcontainer_5248"
            }, {
              "name" : "params",
              "shownName" : "传递给弹框的表单变量",
              "value" : "{\"action\":\"View1\",\"originalFilterConditionList\":\"{DATA~/#{root-component}/momProductionPlan/momProductionPlan_momPartsDrawingNumber}\",\"type\":\"ruku\",\"drawing\":\"{DATA~/#{basic-form-component}/momProductionPlan/momProductionPlan_momPartsDrawingNumber}\"}"
            } ],
            "handlerName" : "openDialog",
            "cmpId" : "622b5a66-ea4e-4b29-a9ba-7fa59622aafa",
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "3173e01e-6d0d-4ccb-8210-5cfb1b61fcd2",
            "code" : "rootviewmodeltableAdd1",
            "name" : "明细批量新增数据1",
            "params" : [ ],
            "handlerName" : "tableAdd",
            "cmpId" : "d0320763-3624-49ef-b123-63d7c2d7f545",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "3a637cb7-bf98-48e3-aa02-0a89442a1152",
            "code" : "rootviewmodelmyload11",
            "name" : "初始化默认仓库1",
            "params" : [ ],
            "handlerName" : "myload1",
            "cmpId" : "d0320763-3624-49ef-b123-63d7c2d7f545",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "root-component"
          }, {
            "id" : "9c61807e-2e0b-4ace-9cc9-17790a0d97f7",
            "code" : "tabToolbarItemClick",
            "name" : "按钮点击事件",
            "params" : [ ],
            "handlerName" : "tabToolbarItemClick",
            "cmpId" : "d0320763-3624-49ef-b123-63d7c2d7f545",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "ca43f4cf-0ef1-4787-bd02-aa37aa26a13b",
            "code" : "tabToolbarItemClick2",
            "name" : "批量选择货位点击事件2",
            "params" : [ {
              "name" : "val",
              "shownName" : "val",
              "value" : "{DATA~/#{root-component}/momWarehouseId/momWarehouseId}",
              "defaultValue" : null
            }, {
              "name" : "reservoirareaid",
              "shownName" : "reservoirareaid",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "tabToolbarItemClick2",
            "cmpId" : "d0320763-3624-49ef-b123-63d7c2d7f545",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          } ],
          "states" : [ {
            "id" : "c7766557-9d84-410e-baeb-9968ae5002b6",
            "code" : "momjobnumberplanid",
            "name" : "工号生产计划id",
            "defaultValue" : "",
            "type" : "String",
            "category" : "remote"
          }, {
            "id" : "a892d07f-e73b-4439-a561-ce3f5dd4e611",
            "code" : "momstoreid",
            "name" : "仓库id",
            "defaultValue" : "",
            "type" : "String",
            "category" : "remote"
          }, {
            "id" : "29c4dcb2-feb3-4cf9-87c8-5804714cecea",
            "code" : "originalid",
            "name" : "原始数据id",
            "defaultValue" : "",
            "type" : "String",
            "category" : "remote"
          }, {
            "id" : "bbf22c09-2256-417c-9311-7b445eb50969",
            "code" : "reservoirareaid",
            "name" : "库区id",
            "defaultValue" : "",
            "type" : "String",
            "category" : "remote"
          }, {
            "id" : "0f7a6e85-8c1b-47c6-9ca7-1ddd86272ab8",
            "code" : "drawing",
            "name" : "部件图号",
            "defaultValue" : "",
            "type" : "String",
            "category" : "remote"
          }, {
            "id" : "dec6ceec-d37e-4421-b985-0d9f848ef09f",
            "code" : "addlisttableinfo",
            "name" : "零件信息添加",
            "type" : "Array",
            "category" : "locale"
          } ],
          "bindTo" : "/",
          "enableUnifiedSession" : false
        }, {
          "id" : "basic-form-viewmodel",
          "code" : "basic-form-viewmodel",
          "name" : "零件出入库",
          "fields" : [ {
            "type" : "Form",
            "id" : "7fd9872b-e1ac-41ee-94ab-cae86f520a4f",
            "fieldName" : "momManufacturers",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "LookupEdit",
                "dataSource" : {
                  "uri" : "DGMOMLJCRKSYM.momManufacturers",
                  "displayName" : "厂商",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "valueField" : "momManufacturer",
                "textField" : "momManufacturer",
                "displayType" : "List",
                "mapFields" : "{'momManufacturer':'momManufacturers'}",
                "helpId" : "fdaadbef-95b4-4188-b003-3683a8241f15"
              },
              "name" : "厂商",
              "require" : true,
              "readonly" : false
            },
            "valueChanging" : null,
            "valueChanged" : null
          }, {
            "type" : "Form",
            "id" : "34f3e880-d929-4b53-a3b2-f162eec9b246",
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
              "name" : "仓库名称",
              "require" : true,
              "readonly" : false
            }
          }, {
            "type" : "Form",
            "id" : "d10633e0-58a0-4396-8740-c4c4a6c185e2",
            "fieldName" : "momDocumentType",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "change",
            "fieldSchema" : {
              "require" : true,
              "type" : {
                "enumValues" : [ {
                  "name" : "正常入库",
                  "value" : "0"
                } ]
              }
            }
          }, {
            "type" : "Form",
            "id" : "e41db02d-763f-4d42-a8c0-9c3f5ad4a210",
            "fieldName" : "momDocumentTime",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "require" : true,
              "editor" : {
                "format" : "yyyy-MM-dd HH:mm:ss"
              }
            }
          }, {
            "type" : "Form",
            "id" : "b26c013f-93b4-4732-a658-5b9542a4cab2",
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
            "id" : "17372374-7438-4e28-ab26-73a7e0d1c0e7",
            "fieldName" : "momProductionPlan_MomProductionPlan_momPartsDrawingNumber",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "eb5e27e6-c204-4139-bd72-d76afb885f88",
            "fieldName" : "momProductionPlan_MomProductionPlan_momPartsDrawingName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "4f4e0ae2-4f84-410b-8fa3-1bb701355c75",
            "fieldName" : "momNotes",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "3eed1d08-adbb-420f-8d62-69f85e9875f3",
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
              "name" : "经手人",
              "require" : false,
              "readonly" : false
            }
          }, {
            "type" : "Form",
            "id" : "f7752510-3d3b-42e8-8a51-60e0da0ebbac",
            "fieldName" : "momTotalNumber",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "NumericBox"
              },
              "name" : "库存总数",
              "require" : false,
              "readonly" : false
            }
          } ],
          "serviceRefs" : [ ],
          "commands" : [ {
            "id" : "e83905de-4a4c-4101-886e-15341762b101",
            "code" : "momManufacturersLookupPicking",
            "name" : "厂商帮助前事件",
            "params" : [ {
              "name" : "ckId",
              "shownName" : "ckId",
              "value" : "{DATA~/#{basic-form-component}/momWarehouseId/momWarehouseId}"
            } ],
            "handlerName" : "momManufacturersLookupPicking",
            "cmpId" : "d0320763-3624-49ef-b123-63d7c2d7f545",
            "isInvalid" : false,
            "isNewGenerated" : false,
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
            "id" : "0941fbf1-228b-4d37-bc06-30853aa54bfb",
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
                "mapFields" : "{'id':'momPartList.momPartList','drawing':'momPartList.momPartList_Drawing','compName':'momPartList.momPartList_CompName','mrl':'momPartList.momPartList_Mrl','singleWeight':'momPartList.momPartList_SingleWeight','plmGuige':'momPartList.momPartList_PlmGuige','routeLine':'momPartList.momPartList_RouteLine','qty':'momNumber','ssbjGuid':'momPartList.momPartList_SsbjGuid','compCode':'momMaterialCode,momPartList.momPartList_CompCode'}",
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
            "id" : "d150bff6-f4de-43b9-8a72-8b7c499f7ba3",
            "fieldName" : "momPartList_MomPartList_Mrl",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "材料",
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "9f1019f1-8119-4ad0-b61f-27a03396ea9f",
            "fieldName" : "momPartList_MomPartList_SingleWeight",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "重量/kg"
            }
          }, {
            "type" : "Form",
            "id" : "9761f4ec-47f8-4cf6-aba5-4e1e481d2382",
            "fieldName" : "momPartList_MomPartList_PlmGuige",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "规格",
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "389b0f8b-15ae-40d3-b7cd-f5b6023678aa",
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
            "id" : "f5b0eae2-be00-42fa-81da-6c997d8d8822",
            "fieldName" : "momCurrentInventory",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "487447b1-c247-4a71-ae33-74b75246ec2c",
            "fieldName" : "momBoxNo",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "TextBox"
              },
              "name" : "箱号",
              "require" : false,
              "readonly" : false
            }
          }, {
            "type" : "Form",
            "id" : "799a8c7c-332d-49e4-8930-315123a4189c",
            "fieldName" : "momNotes",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "ed2a4645-ada1-4a41-92e0-770190e2b8ee",
            "fieldName" : "momPartList_MomPartList_RouteLine",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "5e7b061b-7b30-498a-8936-60a3fd77f2cd",
            "fieldName" : "momNumber",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "minValue" : 0
              },
              "require" : true
            }
          }, {
            "type" : "Form",
            "id" : "74e7e231-8805-4b44-ab0b-8b93f3980d6a",
            "fieldName" : "momPartList_MomPartList_CompCode",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "b5026e93-2ab1-4e72-a49f-517dc785555d",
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
                  "displayName" : "货位信息入库用",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "valueField" : "id",
                "textField" : "momGoodsAllocation",
                "displayType" : "List",
                "mapFields" : "{'id':'momGoodsAllocation.momGoodsAllocation','momGoodsAllocation':'momGoodsAllocation.momGoodsAllocation_MomGoodsAllocation','momReservoirAreaMessage.momReservoirAreaMessage':'momReservoirArea.momReservoirArea','momReservoirAreaMessage.momReservoirAreaMessage_MomReservoirAreaName':'momReservoirArea.momReservoirArea_MomReservoirAreaName'}",
                "helpId" : "eac8134a-2ab0-493c-a2e9-6d3d2ecc49e1"
              },
              "name" : "入库货位",
              "require" : true,
              "readonly" : false
            }
          }, {
            "type" : "Form",
            "id" : "5d896e5a-6a02-48c7-a0f7-d30eac18c1d2",
            "fieldName" : "momReservoirArea_MomReservoirArea_MomReservoirAreaName",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "require" : true
            }
          } ],
          "states" : [ ],
          "bindTo" : "/dgmomljcrkmxsyms",
          "parent" : "root-viewmodel",
          "commands" : [ {
            "id" : "2b1f3598-54f1-4753-a4fa-c6c7990381e8",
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
            "id" : "e828398f-babb-4f28-98c5-e0fb6989b64f",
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
            "id" : "e0b36888-beb5-4c09-85ff-96270c77f351",
            "code" : "momGoodsAllocationMomGoodsAllocationMomGoodsAllocationBeforeShow",
            "name" : "入库货位面板显示前事件",
            "params" : [ {
              "name" : "val",
              "shownName" : "val",
              "value" : "{DATA~/#{basic-form-component}/momWarehouseId/momWarehouseId}",
              "defaultValue" : null
            }, {
              "name" : "reservoirareaid",
              "shownName" : "reservoirareaid",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "momGoodsAllocationMomGoodsAllocationMomGoodsAllocationBeforeShow",
            "cmpId" : "d0320763-3624-49ef-b123-63d7c2d7f545",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "dgmomljcrkmxsym-component"
          }, {
            "id" : "2d09c6a9-35de-4cd0-94bb-a735edf841cc",
            "code" : "dgmomljcrkmxsymcomponentviewmodelmomReservoirAreaMomReservoirAreaMomReservoirAreaNameBeforeShow1",
            "name" : "入库库区面板显示前事件1",
            "params" : [ {
              "name" : "val",
              "shownName" : "val",
              "value" : "{DATA~/#{basic-form-component}/momWarehouseId/momWarehouseId}",
              "defaultValue" : null
            } ],
            "handlerName" : "momReservoirAreaMomReservoirAreaMomReservoirAreaNameBeforeShow",
            "cmpId" : "d0320763-3624-49ef-b123-63d7c2d7f545",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "dgmomljcrkmxsym-component"
          }, {
            "id" : "6ae4b21e-43c3-4969-8ed1-c560eee474e2",
            "code" : "momPartListMomPartListCompNameBeforeShow",
            "name" : "零件名称面板显示前事件",
            "params" : [ {
              "name" : "val",
              "shownName" : "val",
              "value" : "{DATA~/#{basic-form-component}/momProductionPlan/momProductionPlan}",
              "defaultValue" : null
            }, {
              "name" : "momstoreid",
              "shownName" : "momstoreid",
              "value" : "{DATA~/#{basic-form-component}/momWarehouseId/momWarehouseId}",
              "defaultValue" : null
            }, {
              "name" : "componentdrawing",
              "shownName" : "componentdrawing",
              "value" : "{DATA~/#{root-component}/momProductionPlan/momProductionPlan_momPartsDrawingNumber}",
              "defaultValue" : null
            } ],
            "handlerName" : "momPartListMomPartListCompNameBeforeShow",
            "cmpId" : "d0320763-3624-49ef-b123-63d7c2d7f545",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "dgmomljcrkmxsym-component"
          }, {
            "id" : "6e60fb43-c2f1-4017-ad44-6a6955bdad81",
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
            "id" : "b1b9c01e-26dd-4626-8d8e-be0817fbfd38",
            "code" : "dgmomljcrkmxsymcomponentviewmodelbatchAppendByPathBasedOnHelpSelections1",
            "name" : "批量新增从表/从从表1",
            "params" : [ {
              "name" : "frameId",
              "shownName" : "目标组件",
              "value" : "#{dgmomljcrkmxsym-component}"
            }, {
              "name" : "mapFields",
              "shownName" : "字段映射",
              "value" : "{\"id\":\"momPartList.momPartList\",\"drawing\":\"momPartList.momPartList_Drawing\",\"compName\":\"momPartList.momPartList_CompName\",\"compCode\":\"momPartList.momPartList_CompCode\",\"mrl\":\"momPartList.momPartList_Mrl\",\"singleWeight\":\"momPartList.momPartList_SingleWeight\",\"plmGuige\":\"momPartList.momPartList_PlmGuige,momBJGUID\",\"routeLine\":\"momPartList.momPartList_RouteLine\",\"qty\":\"momNumber\"}"
            } ],
            "handlerName" : "batchAppendByPathBasedOnHelpSelections",
            "cmpId" : "43f68561-eae4-4495-b318-d629615523f8",
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "dgmomljcrkmxsym-component"
          }, {
            "id" : "f61f7caa-2596-4de1-9048-6a3318ed7b46",
            "code" : "lookupEditLookupPicking",
            "name" : "jkdHelp帮助前事件",
            "params" : [ {
              "name" : "componentdrawing",
              "shownName" : "componentdrawing",
              "value" : "{DATA~/#{basic-form-component}/momProductionPlan/momProductionPlan_momPartsDrawingNumber}"
            } ],
            "handlerName" : "lookupEditLookupPicking",
            "cmpId" : "d0320763-3624-49ef-b123-63d7c2d7f545",
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "dgmomljcrkmxsym-component"
          }, {
            "id" : "2fb4b2b9-457b-41b5-b24b-2f4f98a09e53",
            "code" : "dgmomljcrkmxsymcomponentviewmodelbatchAppendByPathBasedOnHelpSelections2",
            "name" : "批量新增从表/从从表2",
            "params" : [ {
              "name" : "frameId",
              "shownName" : "目标组件",
              "value" : "#{dgmomljcrkmxsym-component}",
              "defaultValue" : null
            }, {
              "name" : "mapFields",
              "shownName" : "字段映射",
              "value" : "{\"id\":\"momGoodsAllocation.momGoodsAllocation\",\"momGoodsAllocation\":\"momGoodsAllocation.momGoodsAllocation_MomGoodsAllocation\",\"momReservoirAreaMessage.momReservoirAreaMessage\":\"momReservoirArea.momReservoirArea\",\"momReservoirAreaMessage.momReservoirAreaName_MomReservoirAreaName\":\"momReservoirArea.momReservoirArea_MomReservoirAreaName\"}",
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
            "id" : "ea4fda79-81f4-4c12-8123-0b80d28bbcf0",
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
            "isNewGenerated" : false,
            "targetComponent" : "dgmomljcrkmxsym-component"
          }, {
            "id" : "da6c6ff0-aa19-4b7c-9b35-9b7e21c91ca6",
            "code" : "dgmomljcrkmxsymcomponentviewmodelmomGoodsAllocationMomGoodsAllocationMomGoodsAllocationBeforeShow1",
            "name" : "入库货位面板显示前事件1",
            "params" : [ {
              "name" : "val",
              "shownName" : "val",
              "value" : "{DATA~/#{root-component}/momWarehouseId/momWarehouseId}"
            }, {
              "name" : "reservoirareaid",
              "shownName" : "reservoirareaid",
              "value" : ""
            } ],
            "handlerName" : "momGoodsAllocationMomGoodsAllocationMomGoodsAllocationBeforeShow",
            "cmpId" : "d0320763-3624-49ef-b123-63d7c2d7f545",
            "isInvalid" : false,
            "isNewGenerated" : false,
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
                    "html" : "<span class=\"f-title-icon f-text-orna-bill\"><i class=\"f-icon f-icon-page-title-record\"></i></span><h4 class=\"f-title-text\">{{'title'|lang:lang:'零件入库维护'}}</h4>"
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
                    "modalConfig" : null
                  }, {
                    "id" : "button-cancel",
                    "type" : "ToolBarItem",
                    "text" : "取消",
                    "appearance" : null,
                    "disable" : "!viewModel.stateMachine['canCancel']",
                    "visible" : true,
                    "click" : "rootviewmodelClose1",
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null
                  }, {
                    "id" : "button-edit",
                    "type" : "ToolBarItem",
                    "text" : "存草稿",
                    "appearance" : null,
                    "disable" : false,
                    "visible" : true,
                    "click" : "toolBarItemClick",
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
              "id" : "main-container",
              "type" : "ContentContainer",
              "appearance" : {
                "class" : "f-page-main",
                "style" : "width:100%;"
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
                        "title" : "零件入库明细",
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
                            "click" : "rootviewmodelOpenHiddenHelp1"
                          }, {
                            "id" : "tabToolbarItem-8sof",
                            "type" : "TabToolbarItem",
                            "title" : "新增",
                            "disable" : false,
                            "appearance" : {
                              "class" : "btn btn-secondary f-btn-ml"
                            },
                            "visible" : true,
                            "click" : "rootviewmodelopenDialog1"
                          }, {
                            "id" : "tabToolbarItem-s8ow",
                            "type" : "TabToolbarItem",
                            "title" : "删除",
                            "disable" : false,
                            "appearance" : {
                              "class" : "btn btn-secondary f-btn-ml"
                            },
                            "visible" : true,
                            "click" : "root-viewmodel.dgmomljcrkmxsym-component-viewmodel.dgmomljcrkmxsymcomponentviewmodelbatchDelete1"
                          }, {
                            "id" : "tabToolbarItem-9d0t",
                            "type" : "TabToolbarItem",
                            "title" : "批量选择货位",
                            "disable" : false,
                            "appearance" : {
                              "class" : "btn btn-secondary f-btn-ml"
                            },
                            "visible" : true,
                            "click" : "tabToolbarItemClick2"
                          }, {
                            "id" : "tabToolbarItem-eplu",
                            "type" : "TabToolbarItem",
                            "title" : "按钮",
                            "disable" : false,
                            "appearance" : {
                              "class" : "btn btn-secondary f-btn-ml"
                            },
                            "visible" : false,
                            "click" : "tabToolbarItemClick"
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
                  "id" : "modalcontainer_5248",
                  "type" : "ModalContainer",
                  "appearance" : null,
                  "visible" : true,
                  "contentType" : "form",
                  "externalCmp" : "LJTHHelpList-laer-component",
                  "url" : null,
                  "useIsolateJs" : false,
                  "component" : "LJTHHelpList-laer-component-LJTHHelpList-root-component"
                } ],
                "visible" : true,
                "draggable" : false,
                "isLikeCardContainer" : true,
                "isScrollspyContainer" : false
              } ],
              "visible" : true,
              "isScrollspyContainer" : false,
              "isLikeCardContainer" : false,
              "inlineStyle" : null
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
                "id" : "momWarehouseId_MomWarehouseId_MomWarehouseName_34f3e880_u9ib",
                "type" : "LookupEdit",
                "titleSourceType" : "static",
                "title" : "仓库名称",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momWarehouseId_MomWarehouseId_MomWarehouseName",
                  "field" : "34f3e880-d929-4b53-a3b2-f162eec9b246",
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
                "helpId" : "4a786305-4f06-4aa5-a02a-ec5306445d33"
              }, {
                "id" : "momManufacturers_7fd9872b_yzbh",
                "type" : "LookupEdit",
                "titleSourceType" : "static",
                "title" : "厂商",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momManufacturers",
                  "field" : "7fd9872b-e1ac-41ee-94ab-cae86f520a4f",
                  "fullPath" : "MomManufacturers"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : true,
                "disable" : false,
                "placeHolder" : "",
                "dataSource" : {
                  "uri" : "DGMOMLJCRKSYM.momManufacturers",
                  "displayName" : "厂商",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "textField" : "momManufacturer",
                "valueField" : "momManufacturer",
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
                "mapFields" : "{'momManufacturer':'momManufacturers'}",
                "lookupStyle" : "popup",
                "holdPlace" : false,
                "isTextArea" : true,
                "useTip" : false,
                "useFavorite" : true,
                "noSearch" : false,
                "maxSearchLength" : 36,
                "enableToSelect" : true,
                "isRecordSize" : false,
                "lookupPicking" : "momManufacturersLookupPicking",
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
                "path" : "momManufacturers",
                "isRTControl" : false,
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "helpId" : "fdaadbef-95b4-4188-b003-3683a8241f15",
                "fieldValueChanging" : null,
                "fieldValueChanged" : null
              }, {
                "id" : "momDocumentType_d10633e0_yc2w",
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
                  "field" : "d10633e0-58a0-4396-8740-c4c4a6c185e2",
                  "fullPath" : "MomDocumentType"
                },
                "placeHolder" : "",
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : true,
                "disable" : false,
                "enumData" : [ {
                  "name" : "正常入库",
                  "value" : "0"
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
                "updateOn" : "change"
              }, {
                "id" : "momDocumentTime_e41db02d_1h1d",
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
                  "field" : "e41db02d-763f-4d42-a8c0-9c3f5ad4a210",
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
                "updateOn" : "blur"
              }, {
                "id" : "momProductionPlan_MomProductionPlan_momJobNumber_b26c013f_4lox",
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
                  "field" : "b26c013f-93b4-4732-a658-5b9542a4cab2",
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
                "helpId" : "fc066f4e-5ced-45e1-a60b-3a6fdafa6708"
              }, {
                "id" : "momProductionPlan_MomProductionPlan_momPartsDrawingNumber_17372374_gte3",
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
                  "field" : "17372374-7438-4e28-ab26-73a7e0d1c0e7",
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
                "updateOn" : "blur"
              }, {
                "id" : "momProductionPlan_MomProductionPlan_momPartsDrawingName_eb5e27e6_8rv1",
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
                  "field" : "eb5e27e6-c204-4139-bd72-d76afb885f88",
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
                "updateOn" : "blur"
              }, {
                "id" : "momNotes_4f4e0ae2_8w8i",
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
                  "field" : "4f4e0ae2-4f84-410b-8fa3-1bb701355c75",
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
                "fieldValueChanged" : ""
              }, {
                "id" : "momHandledBy_MomHandledBy_Name_3eed1d08_1rll",
                "type" : "LookupEdit",
                "titleSourceType" : "static",
                "title" : "经手人",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momHandledBy_MomHandledBy_Name",
                  "field" : "3eed1d08-adbb-420f-8d62-69f85e9875f3",
                  "fullPath" : "MomHandledBy.MomHandledBy_Name"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : false,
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
                "lookupStyle" : "popup",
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
                "path" : "momHandledBy.momHandledBy_Name",
                "isRTControl" : false,
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "fieldValueChanging" : "",
                "fieldValueChanged" : "",
                "helpId" : "915a0b20-975a-4df1-8cfd-888c3dda0009"
              }, {
                "id" : "momTotalNumber_f7752510_czbi",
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
                  "field" : "f7752510-3d3b-42e8-8a51-60e0da0ebbac",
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
                "isRTControl" : false,
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "fieldValueChanging" : "",
                "fieldValueChanged" : ""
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
                "id" : "momPartList_MomPartList_CompName_0941fbf1_k4wz",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "零件名称",
                "captionTemplate" : null,
                "dataField" : "momPartList.momPartList_CompName",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momPartList_MomPartList_CompName",
                  "field" : "0941fbf1-228b-4d37-bc06-30853aa54bfb",
                  "fullPath" : "MomPartList.MomPartList_CompName"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 200
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momPartList_MomPartList_CompName_0941fbf1_upr8",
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
                    "field" : "0941fbf1-228b-4d37-bc06-30853aa54bfb",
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
                  "mapFields" : "{'id':'momPartList.momPartList','drawing':'momPartList.momPartList_Drawing','compName':'momPartList.momPartList_CompName','mrl':'momPartList.momPartList_Mrl','singleWeight':'momPartList.momPartList_SingleWeight','plmGuige':'momPartList.momPartList_PlmGuige','routeLine':'momPartList.momPartList_RouteLine','qty':'momNumber','ssbjGuid':'momPartList.momPartList_SsbjGuid','compCode':'momMaterialCode,momPartList.momPartList_CompCode'}",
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
                  "path" : "momPartList.momPartList_CompName",
                  "isRTControl" : false,
                  "updateOn" : "blur",
                  "fieldValueChanging" : null,
                  "fieldValueChanged" : null,
                  "helpId" : "7c02c5e5-039a-473e-a4d3-456eb4778461",
                  "readonly" : false
                },
                "draggable" : false,
                "frozen" : "left",
                "sortable" : true,
                "sortOrder" : null,
                "resizeable" : true,
                "aggregate" : {
                  "type" : "sum",
                  "formatter" : {
                    "type" : "custom",
                    "customFormat" : "(value, rowData) => {\r\n    return '合计:';\r\n  }"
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
                "id" : "momPartList_MomPartList_CompCode_74e7e231_uuf9",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "零件编码",
                "binding" : {
                  "type" : "Form",
                  "path" : "momPartList_MomPartList_CompCode",
                  "field" : "74e7e231-8805-4b44-ab0b-8b93f3980d6a",
                  "fullPath" : "MomPartList.MomPartList_CompCode"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : true,
                "dataField" : "momPartList.momPartList_CompCode",
                "dataType" : "string",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momPartList_MomPartList_CompCode_74e7e231_em9f",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "零件编码",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momPartList_MomPartList_CompCode",
                    "field" : "74e7e231-8805-4b44-ab0b-8b93f3980d6a",
                    "fullPath" : "MomPartList.MomPartList_CompCode"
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
                "id" : "momPartList_MomPartList_Drawing_389b0f8b_uyzd",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "零件图号",
                "captionTemplate" : null,
                "dataField" : "momPartList.momPartList_Drawing",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momPartList_MomPartList_Drawing",
                  "field" : "389b0f8b-15ae-40d3-b7cd-f5b6023678aa",
                  "fullPath" : "MomPartList.MomPartList_Drawing"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momPartList_MomPartList_Drawing_389b0f8b_sh6a",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "零件图号",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momPartList_MomPartList_Drawing",
                    "field" : "389b0f8b-15ae-40d3-b7cd-f5b6023678aa"
                  },
                  "readonly" : false,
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
                "id" : "momPartList_MomPartList_Mrl_d150bff6_vq8f",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "材料",
                "captionTemplate" : null,
                "dataField" : "momPartList.momPartList_Mrl",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momPartList_MomPartList_Mrl",
                  "field" : "d150bff6-f4de-43b9-8a72-8b7c499f7ba3",
                  "fullPath" : "MomPartList.MomPartList_Mrl"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momPartList_MomPartList_Mrl_d150bff6_ecox",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "材料",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momPartList_MomPartList_Mrl",
                    "field" : "d150bff6-f4de-43b9-8a72-8b7c499f7ba3"
                  },
                  "readonly" : false,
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
                "id" : "momPartList_MomPartList_PlmGuige_9761f4ec_ln4j",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "规格",
                "captionTemplate" : null,
                "dataField" : "momPartList.momPartList_PlmGuige",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momPartList_MomPartList_PlmGuige",
                  "field" : "9761f4ec-47f8-4cf6-aba5-4e1e481d2382",
                  "fullPath" : "MomPartList.MomPartList_PlmGuige"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momPartList_MomPartList_PlmGuige_9761f4ec_22or",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "规格",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momPartList_MomPartList_PlmGuige",
                    "field" : "9761f4ec-47f8-4cf6-aba5-4e1e481d2382"
                  },
                  "readonly" : false,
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
                "id" : "momPartList_MomPartList_RouteLine_ed2a4645_hy4e",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "工艺路线",
                "binding" : {
                  "type" : "Form",
                  "path" : "momPartList_MomPartList_RouteLine",
                  "field" : "ed2a4645-ada1-4a41-92e0-770190e2b8ee",
                  "fullPath" : "MomPartList.MomPartList_RouteLine"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : true,
                "dataField" : "momPartList.momPartList_RouteLine",
                "dataType" : "string",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momPartList_MomPartList_RouteLine_ed2a4645_8naw",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "工艺路线",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momPartList_MomPartList_RouteLine",
                    "field" : "ed2a4645-ada1-4a41-92e0-770190e2b8ee",
                    "fullPath" : "MomPartList.MomPartList_RouteLine"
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
                "id" : "momPartList_MomPartList_SingleWeight_9f1019f1_rv2j",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "重量/kg",
                "captionTemplate" : null,
                "dataField" : "momPartList.momPartList_SingleWeight",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momPartList_MomPartList_SingleWeight",
                  "field" : "9f1019f1-8119-4ad0-b61f-27a03396ea9f",
                  "fullPath" : "MomPartList.MomPartList_SingleWeight"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momPartList_MomPartList_SingleWeight_9f1019f1_eg2k",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "重量/kg",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momPartList_MomPartList_SingleWeight",
                    "field" : "9f1019f1-8119-4ad0-b61f-27a03396ea9f"
                  },
                  "readonly" : false,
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
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "localizationType" : "Date"
              }, {
                "id" : "momCurrentInventory_f5b0eae2_3v8g",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "当前库存",
                "captionTemplate" : null,
                "dataField" : "momCurrentInventory",
                "dataType" : "number",
                "binding" : {
                  "type" : "Form",
                  "path" : "momCurrentInventory",
                  "field" : "f5b0eae2-be00-42fa-81da-6c997d8d8822",
                  "fullPath" : "MomCurrentInventory"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momCurrentInventory_f5b0eae2_r7zz",
                  "type" : "NumericBox",
                  "titleSourceType" : "static",
                  "title" : "当前库存",
                  "controlSource" : "Farris",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momCurrentInventory",
                    "field" : "f5b0eae2-be00-42fa-81da-6c997d8d8822"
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
                  "path" : "momCurrentInventory",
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
                "visible" : false,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : ""
              }, {
                "id" : "momNumber_5e7b061b_buek",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "入库数量",
                "binding" : {
                  "type" : "Form",
                  "path" : "momNumber",
                  "field" : "5e7b061b-7b30-498a-8936-60a3fd77f2cd",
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
                  "id" : "momNumber_5e7b061b_raq8",
                  "type" : "NumericBox",
                  "titleSourceType" : "static",
                  "title" : "入库数量",
                  "controlSource" : "Farris",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momNumber",
                    "field" : "5e7b061b-7b30-498a-8936-60a3fd77f2cd",
                    "fullPath" : "MomNumber"
                  },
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
                  "localization" : false,
                  "showZero" : true,
                  "showButton" : true,
                  "enableAppend" : false,
                  "inputAppendType" : "button",
                  "inputAppendDisabled" : false,
                  "autoHeight" : false,
                  "maxHeight" : 500,
                  "path" : "momNumber",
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
                  "type" : "sum",
                  "formatter" : {
                    "type" : "custom",
                    "customFormat" : " (value, rowData) => {\r\n    return value\r\n  }"
                  },
                  "styler" : "\r\n(value, rowData, rowIndex) => {\r\n    return {\r\n        style: {\r\n            'color': 'red',\r\n            'font-weight': 800\r\n        }\r\n    };\r\n}"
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
                  "decimal" : ".",
                  "prefix" : "",
                  "suffix" : ""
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
                "colTemplate" : ""
              }, {
                "id" : "momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_b5026e93_7lus",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "入库货位",
                "binding" : {
                  "type" : "Form",
                  "path" : "momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation",
                  "field" : "b5026e93-2ab1-4e72-a49f-517dc785555d",
                  "fullPath" : "MomGoodsAllocation.MomGoodsAllocation_MomGoodsAllocation"
                },
                "appearance" : null,
                "size" : {
                  "width" : 150
                },
                "readonly" : false,
                "dataField" : "momGoodsAllocation.momGoodsAllocation_MomGoodsAllocation",
                "dataType" : "string",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_b5026e93_stub",
                  "type" : "LookupEdit",
                  "titleSourceType" : "static",
                  "title" : "入库货位",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation",
                    "field" : "b5026e93-2ab1-4e72-a49f-517dc785555d",
                    "fullPath" : "MomGoodsAllocation.MomGoodsAllocation_MomGoodsAllocation"
                  },
                  "require" : true,
                  "disable" : false,
                  "placeHolder" : "",
                  "dataSource" : {
                    "uri" : "DGMOMLJCRKMXSYM.momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation",
                    "displayName" : "货位信息入库用",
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
                  "mapFields" : "{'id':'momGoodsAllocation.momGoodsAllocation','momGoodsAllocation':'momGoodsAllocation.momGoodsAllocation_MomGoodsAllocation','momReservoirAreaMessage.momReservoirAreaMessage':'momReservoirArea.momReservoirArea','momReservoirAreaMessage.momReservoirAreaMessage_MomReservoirAreaName':'momReservoirArea.momReservoirArea_MomReservoirAreaName'}",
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
                  "beforeShow" : "dgmomljcrkmxsymcomponentviewmodelmomGoodsAllocationMomGoodsAllocationMomGoodsAllocationBeforeShow1",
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
                  "helpId" : "eac8134a-2ab0-493c-a2e9-6d3d2ecc49e1",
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
                "id" : "momReservoirArea_MomReservoirArea_MomReservoirAreaName_5d896e5a_dt5o",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "库区名称",
                "binding" : {
                  "type" : "Form",
                  "path" : "momReservoirArea_MomReservoirArea_MomReservoirAreaName",
                  "field" : "5d896e5a-6a02-48c7-a0f7-d30eac18c1d2",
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
                "editor" : {
                  "id" : "momReservoirArea_MomReservoirArea_MomReservoirAreaName_5d896e5a_mgra",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "库区名称",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momReservoirArea_MomReservoirArea_MomReservoirAreaName",
                    "field" : "5d896e5a-6a02-48c7-a0f7-d30eac18c1d2",
                    "fullPath" : "MomReservoirArea.MomReservoirArea_MomReservoirAreaName"
                  },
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
                  "path" : "momReservoirArea.momReservoirArea_MomReservoirAreaName",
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
                "id" : "momBoxNo_487447b1_yn40",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "箱号",
                "captionTemplate" : null,
                "dataField" : "momBoxNo",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momBoxNo",
                  "field" : "487447b1-c247-4a71-ae33-74b75246ec2c",
                  "fullPath" : "MomBoxNo"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momBoxNo_487447b1_9rg4",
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
                    "field" : "487447b1-c247-4a71-ae33-74b75246ec2c",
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
                  "isRTControl" : false,
                  "updateOn" : "blur",
                  "readonly" : false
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
                "localizationType" : "Date"
              }, {
                "id" : "momNotes_799a8c7c_57ww",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "备注",
                "captionTemplate" : null,
                "dataField" : "momNotes",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momNotes",
                  "field" : "799a8c7c-332d-49e4-8930-315123a4189c",
                  "fullPath" : "MomNotes"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momNotes_799a8c7c_dd4d",
                  "type" : "MultiTextBox",
                  "titleSourceType" : "static",
                  "title" : "备注",
                  "binding" : {
                    "type" : "Form",
                    "path" : "momNotes",
                    "field" : "799a8c7c-332d-49e4-8930-315123a4189c"
                  },
                  "placeHolder" : "",
                  "appearance" : null,
                  "size" : null,
                  "readonly" : false,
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
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "localizationType" : "Date"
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
              "showLineNumber" : true,
              "appendRow" : "dgmomljcrkmxsymAddItem1",
              "pageChange" : null,
              "disableRow" : null,
              "beforeSelect" : null,
              "beforeUnSelect" : null,
              "beforeCheck" : null,
              "beforeUnCheck" : null,
              "dblClickRow" : null,
              "virtualized" : false,
              "showFooter" : true,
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
              "showScrollArrow" : true,
              "footerPosition" : "bottom",
              "footerStyler" : "() => {\r\n    return {\r\n        style: {\r\n            color: '#5A8129',\r\n            background: '#CCE7A4'\r\n        }\r\n    };\r\n}",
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
              "customCommandColumnTempl" : "<div class=\"f-btn-group \">\r\n    <div class=\"btn-group-sm btn-group f-btn-group-links\"><button (click)=\"this.viewModel.dgmomljcrkmxsymcomponentviewmodelopenDialog1()\" class=\"btn-link btn ng-star-inserted\">查看</button></div>\r\n</div>"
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
                "uri" : "root.tuhao",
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
              "lookupPicking" : "lookupEditLookupPicking",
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
              "path" : "momPartList.momPartList_ID",
              "updateOn" : "blur",
              "fieldValueChanging" : null,
              "fieldValueChanged" : null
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
            "host" : "2b1f3598-54f1-4753-a4fa-c6c7990381e8",
            "handler" : "AddItem"
          }, {
            "host" : "e828398f-babb-4f28-98c5-e0fb6989b64f",
            "handler" : "RemoveItem"
          }, {
            "host" : "a8140df6-08f9-4ad4-89b0-541a45c9a5fc",
            "handler" : "Close"
          }, {
            "host" : "449c9989-7e1c-4b89-824f-2b17a605039e",
            "handler" : "SaveAndClose"
          }, {
            "host" : "6e60fb43-c2f1-4017-ad44-6a6955bdad81",
            "handler" : "batchDelete"
          }, {
            "host" : "8669d902-f4ca-402a-be5a-c48a34b2b0eb",
            "handler" : "OpenHiddenHelp"
          } ],
          "code" : "CardController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        }, {
          "id" : "d0320763-3624-49ef-b123-63d7c2d7f545",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLFGMLJEJKLJCRK/bo-dgmomglfgmljejkljcrk-front/metadata/components",
          "name" : "LJRKWH_frm_Controller.webcmd",
          "refedHandlers" : [ {
            "host" : "1ec3beb7-d591-4657-9c54-6ad60fd11917",
            "handler" : "toolBarItemClick"
          }, {
            "host" : "e0b36888-beb5-4c09-85ff-96270c77f351",
            "handler" : "momGoodsAllocationMomGoodsAllocationMomGoodsAllocationBeforeShow"
          }, {
            "host" : "2d09c6a9-35de-4cd0-94bb-a735edf841cc",
            "handler" : "momReservoirAreaMomReservoirAreaMomReservoirAreaNameBeforeShow"
          }, {
            "host" : "6ae4b21e-43c3-4969-8ed1-c560eee474e2",
            "handler" : "momPartListMomPartListCompNameBeforeShow"
          }, {
            "host" : "43daf4c4-94c2-4f88-9cd2-98117afb390c",
            "handler" : "copy"
          }, {
            "host" : "fd706b00-1bff-4044-bd1a-f368484ce935",
            "handler" : "mysave"
          }, {
            "host" : "327cf952-f9e1-4542-bfb7-da47ed2fc636",
            "handler" : "initadd"
          }, {
            "host" : "f61f7caa-2596-4de1-9048-6a3318ed7b46",
            "handler" : "lookupEditLookupPicking"
          }, {
            "host" : "da6c6ff0-aa19-4b7c-9b35-9b7e21c91ca6",
            "handler" : "momGoodsAllocationMomGoodsAllocationMomGoodsAllocationBeforeShow"
          }, {
            "host" : "3173e01e-6d0d-4ccb-8210-5cfb1b61fcd2",
            "handler" : "tableAdd"
          }, {
            "host" : "3a637cb7-bf98-48e3-aa02-0a89442a1152",
            "handler" : "myload1"
          }, {
            "host" : "9c61807e-2e0b-4ace-9cc9-17790a0d97f7",
            "handler" : "tabToolbarItemClick"
          }, {
            "host" : "ca43f4cf-0ef1-4787-bd02-aa37aa26a13b",
            "handler" : "tabToolbarItemClick2"
          }, {
            "host" : "e83905de-4a4c-4101-886e-15341762b101",
            "handler" : "momManufacturersLookupPicking"
          } ],
          "code" : "LJRKWH_frm_Controller",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMLJEJKLJCRK.DGMOMGLFGMLJEJKLJCRK.Front"
        }, {
          "id" : "43f68561-eae4-4495-b318-d629615523f8",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLFGMLJEJKLJCRK/bo-dgmomglfgmljejkljcrk-front/metadata/components",
          "name" : "BatchEditCommands.webcmd",
          "refedHandlers" : [ {
            "host" : "4b00348a-fcf5-4e0a-a443-80574a815867",
            "handler" : "batchAppendByPathBasedOnHelpSelections"
          }, {
            "host" : "b1b9c01e-26dd-4626-8d8e-be0817fbfd38",
            "handler" : "batchAppendByPathBasedOnHelpSelections"
          }, {
            "host" : "d27b139b-0ff0-4f24-9bb0-75c26c1f896b",
            "handler" : "openHiddenHelp"
          }, {
            "host" : "2fb4b2b9-457b-41b5-b24b-2f4f98a09e53",
            "handler" : "batchAppendByPathBasedOnHelpSelections"
          }, {
            "host" : "ea4fda79-81f4-4c12-8123-0b80d28bbcf0",
            "handler" : "openBatchEditDialog"
          } ],
          "code" : "BatchEditCommands",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        }, {
          "id" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLFGMLJEJKLJCRK/bo-dgmomglfgmljejkljcrk-front/metadata/components",
          "name" : "EditableListController.webcmd",
          "refedHandlers" : [ {
            "host" : "c240f6b3-988d-466f-a424-922bd4bf5b9c",
            "handler" : "openBatchEditDialog"
          } ],
          "code" : "EditableListController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        }, {
          "id" : "8d21e69c-70b3-44f6-88b5-fd6a8d3ce11b",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLFGMLJEJKLJCRK/bo-dgmomglfgmljejkljcrk-front/metadata/components",
          "name" : "PopController.webcmd",
          "refedHandlers" : [ {
            "host" : "dbfd3f0d-5169-4289-8e1f-a072f474cac2",
            "handler" : "PopUp"
          }, {
            "host" : "cf96d29d-d035-4e44-a0d1-ebc120bdcc09",
            "handler" : "PopUp"
          } ],
          "code" : "PopController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        }, {
          "id" : "622b5a66-ea4e-4b29-a9ba-7fa59622aafa",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLFGMLJEJKLJCRK/bo-dgmomglfgmljejkljcrk-front/metadata/components",
          "name" : "DialogController.webcmd",
          "refedHandlers" : [ {
            "host" : "b61393b7-8d16-4018-b6a0-9d301bced8d5",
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
          "commands" : [ {
            "code" : "rootviewmodeluserAdd1",
            "name" : "明细添加",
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
          "sourceComponent" : "LJTHHelpList-laer-component",
          "subscribeOn" : "addclick",
          "targetComponent" : "LJRKWH",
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
          "fieldId" : "f7752510-3d3b-42e8-8a51-60e0da0ebbac",
          "expression" : [ ]
        }, {
          "fieldId" : "f5b0eae2-be00-42fa-81da-6c997d8d8822",
          "expression" : [ ]
        }, {
          "fieldId" : "5e7b061b-7b30-498a-8936-60a3fd77f2cd",
          "expression" : [ {
            "id" : "5e7b061b-7b30-498a-8936-60a3fd77f2cd_validate",
            "type" : "validate",
            "value" : "{\"expr\":\"DGMOMLJCRKSYM.dgmomljcrkmxsyms[0].momNumber!==0\",\"sexpr\":\"\"}",
            "message" : "入库数量需要不能小于0!"
          } ]
        } ],
        "metadataId" : "5390cb88-0dbe-4f1b-b7a1-c394806c0038",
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
                "id" : "fd706b00-1bff-4044-bd1a-f368484ce935",
                "label" : "rootviewmodelmysave1",
                "name" : "自定义保存关闭1",
                "handlerName" : "mysave",
                "params" : [ {
                  "name" : "mainid",
                  "shownName" : "mainid",
                  "value" : "{DATA~/#{root-component}/id}",
                  "defaultValue" : null
                } ],
                "cmpId" : "d0320763-3624-49ef-b123-63d7c2d7f545",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "d0320763-3624-49ef-b123-63d7c2d7f545",
                "label" : "LJRKWH_frm_Controller",
                "name" : "零件入库维护_frm_Controller"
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
                "id" : "a8140df6-08f9-4ad4-89b0-541a45c9a5fc",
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
                "id" : "1ec3beb7-d591-4657-9c54-6ad60fd11917",
                "label" : "toolBarItemClick",
                "name" : "存草稿点击事件",
                "handlerName" : "toolBarItemClick",
                "params" : [ ],
                "cmpId" : "d0320763-3624-49ef-b123-63d7c2d7f545",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "d0320763-3624-49ef-b123-63d7c2d7f545",
                "label" : "LJRKWH_frm_Controller",
                "name" : "零件入库维护_frm_Controller"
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
                "id" : "8669d902-f4ca-402a-be5a-c48a34b2b0eb",
                "label" : "rootviewmodelOpenHiddenHelp1",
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
            "id" : "tabToolbarItem-8sof",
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
                "id" : "b61393b7-8d16-4018-b6a0-9d301bced8d5",
                "label" : "rootviewmodelopenDialog1",
                "name" : "弹出窗口1",
                "handlerName" : "openDialog",
                "params" : [ {
                  "name" : "config",
                  "shownName" : "模态框配置",
                  "value" : "{\"width\":\"1200\",\"height\":\"800\",\"title\":\"\",\"cancelChanges\":true}"
                }, {
                  "name" : "modalId",
                  "shownName" : "模态框内的组件",
                  "value" : "modalcontainer_5248"
                }, {
                  "name" : "params",
                  "shownName" : "传递给弹框的表单变量",
                  "value" : "{\"action\":\"View1\",\"originalFilterConditionList\":\"{DATA~/#{root-component}/momProductionPlan/momProductionPlan_momPartsDrawingNumber}\",\"type\":\"ruku\",\"drawing\":\"{DATA~/#{basic-form-component}/momProductionPlan/momProductionPlan_momPartsDrawingNumber}\"}"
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
            "id" : "tabToolbarItem-s8ow",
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
                "id" : "6e60fb43-c2f1-4017-ad44-6a6955bdad81",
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
            "id" : "tabToolbarItem-9d0t",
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
                "id" : "ca43f4cf-0ef1-4787-bd02-aa37aa26a13b",
                "label" : "tabToolbarItemClick2",
                "name" : "批量选择货位点击事件2",
                "handlerName" : "tabToolbarItemClick2",
                "params" : [ {
                  "name" : "val",
                  "shownName" : "val",
                  "value" : "{DATA~/#{root-component}/momWarehouseId/momWarehouseId}",
                  "defaultValue" : null
                }, {
                  "name" : "reservoirareaid",
                  "shownName" : "reservoirareaid",
                  "value" : "",
                  "defaultValue" : null
                } ],
                "cmpId" : "d0320763-3624-49ef-b123-63d7c2d7f545",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "d0320763-3624-49ef-b123-63d7c2d7f545",
                "label" : "LJRKWH_frm_Controller",
                "name" : "零件入库维护_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "tabToolbarItem-eplu",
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
                "id" : "9c61807e-2e0b-4ace-9cc9-17790a0d97f7",
                "label" : "tabToolbarItemClick",
                "name" : "按钮点击事件",
                "handlerName" : "tabToolbarItemClick",
                "params" : [ ],
                "cmpId" : "d0320763-3624-49ef-b123-63d7c2d7f545",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "d0320763-3624-49ef-b123-63d7c2d7f545",
                "label" : "LJRKWH_frm_Controller",
                "name" : "零件入库维护_frm_Controller"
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
                "id" : "3a637cb7-bf98-48e3-aa02-0a89442a1152",
                "label" : "rootviewmodelmyload11",
                "name" : "初始化默认仓库1",
                "handlerName" : "myload1",
                "params" : [ ],
                "cmpId" : "d0320763-3624-49ef-b123-63d7c2d7f545",
                "isNewGenerated" : true,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "d0320763-3624-49ef-b123-63d7c2d7f545",
                "label" : "LJRKWH_frm_Controller",
                "name" : "零件入库维护_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "momManufacturers_7fd9872b_yzbh",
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
                "id" : "e83905de-4a4c-4101-886e-15341762b101",
                "label" : "momManufacturersLookupPicking",
                "name" : "厂商帮助前事件",
                "handlerName" : "momManufacturersLookupPicking",
                "params" : [ {
                  "name" : "ckId",
                  "shownName" : "ckId",
                  "value" : "{DATA~/#{basic-form-component}/momWarehouseId/momWarehouseId}"
                } ],
                "cmpId" : "d0320763-3624-49ef-b123-63d7c2d7f545",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "d0320763-3624-49ef-b123-63d7c2d7f545",
                "label" : "LJRKWH_frm_Controller",
                "name" : "零件入库维护_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_b5026e93_stub",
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
                "id" : "da6c6ff0-aa19-4b7c-9b35-9b7e21c91ca6",
                "label" : "dgmomljcrkmxsymcomponentviewmodelmomGoodsAllocationMomGoodsAllocationMomGoodsAllocationBeforeShow1",
                "name" : "入库货位面板显示前事件1",
                "handlerName" : "momGoodsAllocationMomGoodsAllocationMomGoodsAllocationBeforeShow",
                "params" : [ {
                  "name" : "val",
                  "shownName" : "val",
                  "value" : "{DATA~/#{root-component}/momWarehouseId/momWarehouseId}"
                }, {
                  "name" : "reservoirareaid",
                  "shownName" : "reservoirareaid",
                  "value" : ""
                } ],
                "cmpId" : "d0320763-3624-49ef-b123-63d7c2d7f545",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "d0320763-3624-49ef-b123-63d7c2d7f545",
                "label" : "LJRKWH_frm_Controller",
                "name" : "零件入库维护_frm_Controller"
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
                "id" : "2b1f3598-54f1-4753-a4fa-c6c7990381e8",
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
                "id" : "f61f7caa-2596-4de1-9048-6a3318ed7b46",
                "label" : "lookupEditLookupPicking",
                "name" : "jkdHelp帮助前事件",
                "handlerName" : "lookupEditLookupPicking",
                "params" : [ {
                  "name" : "componentdrawing",
                  "shownName" : "componentdrawing",
                  "value" : "{DATA~/#{basic-form-component}/momProductionPlan/momProductionPlan_momPartsDrawingNumber}"
                } ],
                "cmpId" : "d0320763-3624-49ef-b123-63d7c2d7f545",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "d0320763-3624-49ef-b123-63d7c2d7f545",
                "label" : "LJRKWH_frm_Controller",
                "name" : "零件入库维护_frm_Controller"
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
                "id" : "b1b9c01e-26dd-4626-8d8e-be0817fbfd38",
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
                  "value" : "{\"id\":\"momPartList.momPartList\",\"drawing\":\"momPartList.momPartList_Drawing\",\"compName\":\"momPartList.momPartList_CompName\",\"compCode\":\"momPartList.momPartList_CompCode\",\"mrl\":\"momPartList.momPartList_Mrl\",\"singleWeight\":\"momPartList.momPartList_SingleWeight\",\"plmGuige\":\"momPartList.momPartList_PlmGuige,momBJGUID\",\"routeLine\":\"momPartList.momPartList_RouteLine\",\"qty\":\"momNumber\"}"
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
          "id" : "LJTHHelpList-laer-component",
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
          "containerId" : "modalcontainer_5248",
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
        "enableServerSideChangeDetection" : true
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