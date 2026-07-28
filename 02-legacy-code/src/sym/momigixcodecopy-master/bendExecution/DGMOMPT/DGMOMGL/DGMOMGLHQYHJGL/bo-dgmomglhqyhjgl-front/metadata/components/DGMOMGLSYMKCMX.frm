{
  "Header" : {
    "Code" : "DGMOMGLSYMKCMX",
    "Type" : "Form",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJGL.DGMOMGLHQYHJGL.Front",
    "CertId" : null,
    "Name" : "库存明细列表",
    "FileName" : "DGMOMGLSYMKCMX.frm",
    "BizobjectID" : "d2e69a37-1128-6b10-905c-746c72bd103a",
    "Language" : null,
    "Extendable" : false,
    "ID" : "8638f1e8-e8ed-47fb-a18d-f4a4faabcd13",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "36a7b984-ac85-4e14-985c-31f1a01ab26c",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJGL.DGMOMGLHQYHJGL.Front",
      "Code" : "DGMOMGLSYMKCMX.frm",
      "Name" : "DGMOMGLSYMKCMX.frm",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "d2e69a37-1128-6b10-905c-746c72bd103a"
    }
  } ],
  "Content" : {
    "code" : null,
    "name" : null,
    "CreationDate" : null,
    "Id" : "8638f1e8-e8ed-47fb-a18d-f4a4faabcd13",
    "Contents" : {
      "module" : {
        "id" : "DGMOMGLSYMKCMX",
        "code" : "DGMOMGLSYMKCMX",
        "name" : "库存明细列表",
        "caption" : "库存明细列表",
        "type" : "Module",
        "creator" : "sym",
        "creationDate" : "2023-10-03T03:20:45.994Z",
        "updateVersion" : "191104",
        "showTitle" : true,
        "bootstrap" : "list-template",
        "templateId" : "list-template",
        "schemas" : [ {
          "eapiId" : "77afb2b1-841a-4602-904b-dfe1b4a950bb",
          "eapiCode" : "DGMOMGLSYMKCMX_frm",
          "eapiName" : "库存明细列表_frm",
          "eapiNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJGL.DGMOMGLHQYHJGL.Front",
          "voPath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYHJGL/bo-dgmomglhqyhjgl-front/metadata/components",
          "voNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJGL.DGMOMGLHQYHJGL.Front",
          "name" : "库存明细列表_frm",
          "id" : "17d66914-4869-4a31-bf17-7d800599235b",
          "variables" : [ ],
          "entities" : [ {
            "name" : "库存明细",
            "id" : "3bd1415a-fa6d-475d-84c8-4486a8bb61af",
            "type" : {
              "$type" : "EntityType",
              "fields" : [ {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "multiLanguage" : false,
                "require" : true,
                "name" : "主键",
                "id" : "4ea8c166-57f9-4c36-a706-2bd3db2d386a",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "ID",
                "label" : "id",
                "originalId" : "4ea8c166-57f9-4c36-a706-2bd3db2d386a",
                "code" : "ID",
                "bindingPath" : "id",
                "bindingField" : "id"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "multiLanguage" : false,
                "require" : false,
                "name" : "版本",
                "id" : "3326e4f5-c92a-4e53-857b-a8d97482cae2",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                },
                "path" : "Version",
                "label" : "version",
                "originalId" : "3326e4f5-c92a-4e53-857b-a8d97482cae2",
                "code" : "Version",
                "bindingPath" : "version",
                "bindingField" : "version"
              }, {
                "$type" : "ComplexField",
                "name" : "出入库明细id",
                "id" : "5136bee0-a8ee-4772-a528-fd6e14f0c34b",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "出入库明细id",
                    "id" : "cf0d3123-0b5f-4efd-8014-0d668ca63227",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomlnOrOutBoundId.MomlnOrOutBoundId",
                    "label" : "momlnOrOutBoundId",
                    "originalId" : "cf0d3123-0b5f-4efd-8014-0d668ca63227",
                    "code" : "MomlnOrOutBoundId",
                    "bindingPath" : "momlnOrOutBoundId.momlnOrOutBoundId",
                    "bindingField" : "momlnOrOutBoundId"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "物料编码",
                    "id" : "42db7b72-3caf-4ff0-8604-251c562a5d3c",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 99,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomlnOrOutBoundId.MomlnOrOutBoundld_MomMaterialId_MomMaterialCode",
                    "label" : "momlnOrOutBoundld_MomMaterialId_MomMaterialCode",
                    "originalId" : "42db7b72-3caf-4ff0-8604-251c562a5d3c",
                    "code" : "MomMaterialCode(MomMaterialId)",
                    "bindingPath" : "momlnOrOutBoundId.momlnOrOutBoundld_MomMaterialId_MomMaterialCode",
                    "bindingField" : "momlnOrOutBoundId_MomlnOrOutBoundld_MomMaterialId_MomMaterialCode"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "物料名称",
                    "id" : "794a083c-88a8-4629-a8de-99384ff0afed",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 99,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomlnOrOutBoundId.MomlnOrOutBoundld_MomMaterialId_MomMaterialName",
                    "label" : "momlnOrOutBoundld_MomMaterialId_MomMaterialName",
                    "originalId" : "794a083c-88a8-4629-a8de-99384ff0afed",
                    "code" : "MomMaterialName(MomMaterialId)",
                    "bindingPath" : "momlnOrOutBoundId.momlnOrOutBoundld_MomMaterialId_MomMaterialName",
                    "bindingField" : "momlnOrOutBoundId_MomlnOrOutBoundld_MomMaterialId_MomMaterialName"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "牌号",
                    "id" : "c40906d5-202f-4e3d-abb2-2c9cd8955f8c",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 99,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomlnOrOutBoundId.MomlnOrOutBoundld_MomMaterialId_MomMark",
                    "label" : "momlnOrOutBoundld_MomMaterialId_MomMark",
                    "originalId" : "c40906d5-202f-4e3d-abb2-2c9cd8955f8c",
                    "code" : "MomMark(MomMaterialId)",
                    "bindingPath" : "momlnOrOutBoundId.momlnOrOutBoundld_MomMaterialId_MomMark",
                    "bindingField" : "momlnOrOutBoundId_MomlnOrOutBoundld_MomMaterialId_MomMark"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "规格",
                    "id" : "5db77b16-10be-4458-81d8-5f3115785dac",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 99,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomlnOrOutBoundId.MomlnOrOutBoundld_MomMaterialId_MomSpecifications",
                    "label" : "momlnOrOutBoundld_MomMaterialId_MomSpecifications",
                    "originalId" : "5db77b16-10be-4458-81d8-5f3115785dac",
                    "code" : "MomSpecifications(MomMaterialId)",
                    "bindingPath" : "momlnOrOutBoundId.momlnOrOutBoundld_MomMaterialId_MomSpecifications",
                    "bindingField" : "momlnOrOutBoundId_MomlnOrOutBoundld_MomMaterialId_MomSpecifications"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "EnumField"
                    },
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "是否专用",
                    "id" : "3ab923b6-995b-4c55-a009-35fe461a4559",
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
                        "name" : "是",
                        "value" : "1"
                      } ]
                    },
                    "path" : "MomlnOrOutBoundId.MomlnOrOutBoundld_MomMaterialId_MomIsSpecialUse",
                    "label" : "momlnOrOutBoundld_MomMaterialId_MomIsSpecialUse",
                    "originalId" : "3ab923b6-995b-4c55-a009-35fe461a4559",
                    "code" : "MomIsSpecialUse(MomMaterialId)",
                    "bindingPath" : "momlnOrOutBoundId.momlnOrOutBoundld_MomMaterialId_MomIsSpecialUse",
                    "bindingField" : "momlnOrOutBoundId_MomlnOrOutBoundld_MomMaterialId_MomIsSpecialUse"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "单位",
                    "id" : "3973eda3-836d-4d9e-ac5a-27e86ce13a53",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomlnOrOutBoundId.MomlnOrOutBoundld_MomMaterialId_MomUnit",
                    "label" : "momlnOrOutBoundld_MomMaterialId_MomUnit",
                    "originalId" : "3973eda3-836d-4d9e-ac5a-27e86ce13a53",
                    "code" : "MomUnit(MomMaterialId)",
                    "bindingPath" : "momlnOrOutBoundId.momlnOrOutBoundld_MomMaterialId_MomUnit",
                    "bindingField" : "momlnOrOutBoundId_MomlnOrOutBoundld_MomMaterialId_MomUnit"
                  } ],
                  "entities" : [ ],
                  "primary" : "momlnOrOutBoundId",
                  "name" : "DGMOMGLLJJCKGLSLCRKCf0d",
                  "displayName" : "申领出入库信息"
                },
                "path" : "MomlnOrOutBoundId",
                "label" : "momlnOrOutBoundId",
                "originalId" : "5136bee0-a8ee-4772-a528-fd6e14f0c34b",
                "code" : "MomlnOrOutBoundId",
                "bindingPath" : "momlnOrOutBoundId",
                "bindingField" : "momlnOrOutBoundId"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "NumericBox"
                },
                "multiLanguage" : false,
                "require" : false,
                "name" : "可用库存",
                "id" : "86fe2226-69c9-49f1-8aee-24771231bc17",
                "type" : {
                  "$type" : "NumericType",
                  "length" : 18,
                  "name" : "Number",
                  "displayName" : "数字",
                  "precision" : 2
                },
                "path" : "MomAvailableStock",
                "label" : "momAvailableStock",
                "originalId" : "86fe2226-69c9-49f1-8aee-24771231bc17",
                "code" : "MomAvailableStock",
                "bindingPath" : "momAvailableStock",
                "bindingField" : "momAvailableStock"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "NumericBox"
                },
                "multiLanguage" : false,
                "require" : false,
                "name" : "待出库数量",
                "id" : "0e12c7a1-278a-48b1-b0ae-760ef584d836",
                "type" : {
                  "$type" : "NumericType",
                  "length" : 18,
                  "name" : "Number",
                  "displayName" : "数字",
                  "precision" : 2
                },
                "path" : "MomOutBoundQuantity",
                "label" : "momOutBoundQuantity",
                "originalId" : "0e12c7a1-278a-48b1-b0ae-760ef584d836",
                "code" : "MomOutBoundQuantity",
                "bindingPath" : "momOutBoundQuantity",
                "bindingField" : "momOutBoundQuantity"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "NumericBox"
                },
                "multiLanguage" : false,
                "require" : false,
                "name" : "实物库存",
                "id" : "3ad243b1-7518-4a61-9d61-08fa9070e9ca",
                "type" : {
                  "$type" : "NumericType",
                  "length" : 18,
                  "name" : "Number",
                  "displayName" : "数字",
                  "precision" : 2
                },
                "path" : "MomPhysicallnventory",
                "label" : "momPhysicallnventory",
                "originalId" : "3ad243b1-7518-4a61-9d61-08fa9070e9ca",
                "code" : "MomPhysicallnventory",
                "bindingPath" : "momPhysicallnventory",
                "bindingField" : "momPhysicallnventory"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "NumericBox"
                },
                "multiLanguage" : false,
                "require" : false,
                "name" : "可领用库存",
                "id" : "1119ff7a-636a-42e8-9eca-c6673f8bd2f5",
                "type" : {
                  "$type" : "NumericType",
                  "length" : 18,
                  "name" : "Number",
                  "displayName" : "数字",
                  "precision" : 2
                },
                "path" : "MomCollectibleQuantity",
                "label" : "momCollectibleQuantity",
                "originalId" : "1119ff7a-636a-42e8-9eca-c6673f8bd2f5",
                "code" : "MomCollectibleQuantity",
                "bindingPath" : "momCollectibleQuantity",
                "bindingField" : "momCollectibleQuantity"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "multiLanguage" : false,
                "require" : false,
                "name" : "备用字段1",
                "id" : "592e1a78-728c-484d-9d07-d4c84aa850fa",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy1",
                "label" : "momBy1",
                "originalId" : "592e1a78-728c-484d-9d07-d4c84aa850fa",
                "code" : "MomBy1",
                "bindingPath" : "momBy1",
                "bindingField" : "momBy1"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "multiLanguage" : false,
                "require" : false,
                "name" : "备用字段2",
                "id" : "ff8c641d-6e6f-4791-b9e9-8a6112975586",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy2",
                "label" : "momBy2",
                "originalId" : "ff8c641d-6e6f-4791-b9e9-8a6112975586",
                "code" : "MomBy2",
                "bindingPath" : "momBy2",
                "bindingField" : "momBy2"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "multiLanguage" : false,
                "require" : false,
                "name" : "备用字段3",
                "id" : "00450918-390c-4952-9bfd-52dbfd2a5778",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy3",
                "label" : "momBy3",
                "originalId" : "00450918-390c-4952-9bfd-52dbfd2a5778",
                "code" : "MomBy3",
                "bindingPath" : "momBy3",
                "bindingField" : "momBy3"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "multiLanguage" : false,
                "require" : false,
                "name" : "备用字段4",
                "id" : "6850b1e9-524a-46bc-9e0e-b29fba363927",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy4",
                "label" : "momBy4",
                "originalId" : "6850b1e9-524a-46bc-9e0e-b29fba363927",
                "code" : "MomBy4",
                "bindingPath" : "momBy4",
                "bindingField" : "momBy4"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "multiLanguage" : false,
                "require" : false,
                "name" : "备用字段5",
                "id" : "c96993df-849e-4545-9abe-1da4795543f9",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy5",
                "label" : "momBy5",
                "originalId" : "c96993df-849e-4545-9abe-1da4795543f9",
                "code" : "MomBy5",
                "bindingPath" : "momBy5",
                "bindingField" : "momBy5"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "multiLanguage" : false,
                "require" : false,
                "name" : "备用字段6",
                "id" : "fec3bf65-093d-4794-a4dc-a1b85bf3f2df",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy6",
                "label" : "momBy6",
                "originalId" : "fec3bf65-093d-4794-a4dc-a1b85bf3f2df",
                "code" : "MomBy6",
                "bindingPath" : "momBy6",
                "bindingField" : "momBy6"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "multiLanguage" : false,
                "require" : false,
                "name" : "备用字段7",
                "id" : "f2d1ba28-ac95-4d36-9b53-92f6aa436bb7",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy7",
                "label" : "momBy7",
                "originalId" : "f2d1ba28-ac95-4d36-9b53-92f6aa436bb7",
                "code" : "MomBy7",
                "bindingPath" : "momBy7",
                "bindingField" : "momBy7"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "multiLanguage" : false,
                "require" : false,
                "name" : "备用字段8",
                "id" : "a2bf7770-b15a-422c-a33b-7b84d6280219",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy8",
                "label" : "momBy8",
                "originalId" : "a2bf7770-b15a-422c-a33b-7b84d6280219",
                "code" : "MomBy8",
                "bindingPath" : "momBy8",
                "bindingField" : "momBy8"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "multiLanguage" : false,
                "require" : false,
                "name" : "备用字段9",
                "id" : "bde7c54d-4e4f-4c31-a180-ae0f6a2d5ca5",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy9",
                "label" : "momBy9",
                "originalId" : "bde7c54d-4e4f-4c31-a180-ae0f6a2d5ca5",
                "code" : "MomBy9",
                "bindingPath" : "momBy9",
                "bindingField" : "momBy9"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "multiLanguage" : false,
                "require" : false,
                "name" : "备用字段10",
                "id" : "276eef24-6883-4ed9-9fbc-deac3dff1dd9",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy10",
                "label" : "momBy10",
                "originalId" : "276eef24-6883-4ed9-9fbc-deac3dff1dd9",
                "code" : "MomBy10",
                "bindingPath" : "momBy10",
                "bindingField" : "momBy10"
              }, {
                "$type" : "ComplexField",
                "name" : "数据新增和更新的人和时间",
                "id" : "502f7420-8711-4347-847e-a5a4df1216ff",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "AdministrativeInfo502f",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "创建人",
                    "id" : "502f7420-cbd0-415b-b9b5-2dd85c02e3d8",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 256,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCreateEdit.CreatedBy",
                    "label" : "createdBy",
                    "originalId" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8",
                    "code" : "CreatedBy",
                    "bindingPath" : "momCreateEdit.createdBy",
                    "bindingField" : "momCreateEdit_CreatedBy"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "创建时间",
                    "id" : "502f7420-1961-459e-8e08-c613ea144d1c",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomCreateEdit.CreatedOn",
                    "label" : "createdOn",
                    "originalId" : "c4b07f76-1961-459e-8e08-c613ea144d1c",
                    "code" : "CreatedOn",
                    "bindingPath" : "momCreateEdit.createdOn",
                    "bindingField" : "momCreateEdit_CreatedOn"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "最后修改人",
                    "id" : "502f7420-db7d-4441-a911-2d11ca7e8a44",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 256,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCreateEdit.LastChangedBy",
                    "label" : "lastChangedBy",
                    "originalId" : "980fa808-db7d-4441-a911-2d11ca7e8a44",
                    "code" : "LastChangedBy",
                    "bindingPath" : "momCreateEdit.lastChangedBy",
                    "bindingField" : "momCreateEdit_LastChangedBy"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "最后修改时间",
                    "id" : "502f7420-495b-4f29-a8fa-30644dd72fe6",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomCreateEdit.LastChangedOn",
                    "label" : "lastChangedOn",
                    "originalId" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6",
                    "code" : "LastChangedOn",
                    "bindingPath" : "momCreateEdit.lastChangedOn",
                    "bindingField" : "momCreateEdit_LastChangedOn"
                  } ],
                  "displayName" : "更新信息"
                },
                "path" : "MomCreateEdit",
                "label" : "momCreateEdit",
                "originalId" : "502f7420-8711-4347-847e-a5a4df1216ff",
                "code" : "MomCreateEdit",
                "bindingPath" : "momCreateEdit",
                "bindingField" : "momCreateEdit"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "multiLanguage" : false,
                "require" : false,
                "name" : "是否弃用(0:否，1: 是)",
                "id" : "4999d4a3-b92d-42d1-9659-753ffdb7434f",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomlsAbandon",
                "label" : "momlsAbandon",
                "originalId" : "4999d4a3-b92d-42d1-9659-753ffdb7434f",
                "code" : "MomlsAbandon",
                "bindingPath" : "momlsAbandon",
                "bindingField" : "momlsAbandon"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "CheckBox"
                },
                "multiLanguage" : false,
                "require" : false,
                "name" : "数据状态(0:有效，1:无效)",
                "id" : "35c166ec-5ccd-481f-a880-f774b429d6e3",
                "type" : {
                  "$type" : "BooleanType",
                  "name" : "Boolean",
                  "displayName" : "布尔"
                },
                "path" : "MomDataState",
                "label" : "momDataState",
                "originalId" : "35c166ec-5ccd-481f-a880-f774b429d6e3",
                "code" : "MomDataState",
                "bindingPath" : "momDataState",
                "bindingField" : "momDataState"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "multiLanguage" : false,
                "require" : false,
                "name" : "数据所属车间",
                "id" : "149fb5c3-8929-454f-80c2-183d5c574bc1",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "Workshopld",
                "label" : "workshopld",
                "originalId" : "149fb5c3-8929-454f-80c2-183d5c574bc1",
                "code" : "Workshopld",
                "bindingPath" : "workshopld",
                "bindingField" : "workshopld"
              }, {
                "$type" : "ComplexField",
                "name" : "仓库id",
                "id" : "470c5c77-a3d4-430e-98a3-7b3d743bb908",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "仓库id",
                    "id" : "f990b703-8368-4675-a009-c1c9e052174e",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWarehouseId.MomWarehouseId",
                    "label" : "momWarehouseId",
                    "originalId" : "f990b703-8368-4675-a009-c1c9e052174e",
                    "code" : "MomWarehouseId",
                    "bindingPath" : "momWarehouseId.momWarehouseId",
                    "bindingField" : "momWarehouseId"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "仓库名称",
                    "id" : "4021c8ef-6631-446c-b8f4-df7c582b47f3",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 100,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWarehouseId.MomWarehouse_MomWarehouseName",
                    "label" : "momWarehouse_MomWarehouseName",
                    "originalId" : "4021c8ef-6631-446c-b8f4-df7c582b47f3",
                    "code" : "MomWarehouseName",
                    "bindingPath" : "momWarehouseId.momWarehouse_MomWarehouseName",
                    "bindingField" : "momWarehouseId_MomWarehouse_MomWarehouseName"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "仓库编码",
                    "id" : "dcf23547-bbcb-48da-80e5-dc1935831c78",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 30,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWarehouseId.MomWarehouse_MomWarehouseCode",
                    "label" : "momWarehouse_MomWarehouseCode",
                    "originalId" : "dcf23547-bbcb-48da-80e5-dc1935831c78",
                    "code" : "MomWarehouseCode",
                    "bindingPath" : "momWarehouseId.momWarehouse_MomWarehouseCode",
                    "bindingField" : "momWarehouseId_MomWarehouse_MomWarehouseCode"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "仓库负责人",
                    "id" : "51271047-abc8-4aef-a1a2-f205fe4a28eb",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 100,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWarehouseId.MomWarehouse_MomWarehouseHead",
                    "label" : "momWarehouse_MomWarehouseHead",
                    "originalId" : "51271047-abc8-4aef-a1a2-f205fe4a28eb",
                    "code" : "MomWarehouseHead",
                    "bindingPath" : "momWarehouseId.momWarehouse_MomWarehouseHead",
                    "bindingField" : "momWarehouseId_MomWarehouse_MomWarehouseHead"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "所属工厂",
                    "id" : "d1ca685f-beb2-4c03-85df-989a9fd7182f",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 100,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWarehouseId.MomWarehouse_MomAffiliatedFactory",
                    "label" : "momWarehouse_MomAffiliatedFactory",
                    "originalId" : "d1ca685f-beb2-4c03-85df-989a9fd7182f",
                    "code" : "MomAffiliatedFactory",
                    "bindingPath" : "momWarehouseId.momWarehouse_MomAffiliatedFactory",
                    "bindingField" : "momWarehouseId_MomWarehouse_MomAffiliatedFactory"
                  } ],
                  "entities" : [ ],
                  "primary" : "momWarehouseId",
                  "name" : "DGMOMGLLJJCKGLCKXXF990",
                  "displayName" : "仓库信息"
                },
                "path" : "MomWarehouseId",
                "label" : "momWarehouseId",
                "originalId" : "470c5c77-a3d4-430e-98a3-7b3d743bb908",
                "code" : "MomWarehouseId",
                "bindingPath" : "momWarehouseId",
                "bindingField" : "momWarehouseId"
              }, {
                "$type" : "ComplexField",
                "name" : "物料信息id",
                "id" : "923508df-d15e-4e58-8f6b-3c8c6af36af9",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "物料信息id",
                    "id" : "cc90cf0f-3662-484b-b794-ff9677b15c8e",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomMaterialId.MomMaterialId",
                    "label" : "momMaterialId",
                    "originalId" : "cc90cf0f-3662-484b-b794-ff9677b15c8e",
                    "code" : "MomMaterialId",
                    "bindingPath" : "momMaterialId.momMaterialId",
                    "bindingField" : "momMaterialId"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "物料编码",
                    "id" : "bab598da-bcc7-493c-9dec-c003f57c0f84",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 99,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomMaterialCode",
                    "label" : "momMaterialId_MomMaterialCode",
                    "originalId" : "bab598da-bcc7-493c-9dec-c003f57c0f84",
                    "code" : "MomMaterialCode",
                    "bindingPath" : "momMaterialId.momMaterialId_MomMaterialCode",
                    "bindingField" : "momMaterialId_MomMaterialId_MomMaterialCode"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "物料名称",
                    "id" : "fdbf8a89-bfa1-4d72-8c4d-4800173759f0",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 99,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomMaterialName",
                    "label" : "momMaterialId_MomMaterialName",
                    "originalId" : "fdbf8a89-bfa1-4d72-8c4d-4800173759f0",
                    "code" : "MomMaterialName",
                    "bindingPath" : "momMaterialId.momMaterialId_MomMaterialName",
                    "bindingField" : "momMaterialId_MomMaterialId_MomMaterialName"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "规格",
                    "id" : "13417c10-6eaf-452a-9151-6047a2bffe4b",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 99,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomSpecifications",
                    "label" : "momMaterialId_MomSpecifications",
                    "originalId" : "13417c10-6eaf-452a-9151-6047a2bffe4b",
                    "code" : "MomSpecifications",
                    "bindingPath" : "momMaterialId.momMaterialId_MomSpecifications",
                    "bindingField" : "momMaterialId_MomMaterialId_MomSpecifications"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "牌号",
                    "id" : "4ab52713-6808-437c-9db3-d5812946ba01",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 99,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomMark",
                    "label" : "momMaterialId_MomMark",
                    "originalId" : "4ab52713-6808-437c-9db3-d5812946ba01",
                    "code" : "MomMark",
                    "bindingPath" : "momMaterialId.momMaterialId_MomMark",
                    "bindingField" : "momMaterialId_MomMaterialId_MomMark"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "有效期",
                    "id" : "3d9cc75d-2aac-4a0e-ad3d-f1e6f342aec6",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomPeriodValidity",
                    "label" : "momMaterialId_MomPeriodValidity",
                    "originalId" : "3d9cc75d-2aac-4a0e-ad3d-f1e6f342aec6",
                    "code" : "MomPeriodValidity",
                    "bindingPath" : "momMaterialId.momMaterialId_MomPeriodValidity",
                    "bindingField" : "momMaterialId_MomMaterialId_MomPeriodValidity"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "单位",
                    "id" : "00ef83a8-4ed2-48ce-a4cb-c6ce4b37974b",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomUnit",
                    "label" : "momMaterialId_MomUnit",
                    "originalId" : "00ef83a8-4ed2-48ce-a4cb-c6ce4b37974b",
                    "code" : "MomUnit",
                    "bindingPath" : "momMaterialId.momMaterialId_MomUnit",
                    "bindingField" : "momMaterialId_MomMaterialId_MomUnit"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "数量",
                    "id" : "835eda27-711f-4636-b279-6762d03ffd1a",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 0,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 0
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomQuantity",
                    "label" : "momMaterialId_MomQuantity",
                    "originalId" : "835eda27-711f-4636-b279-6762d03ffd1a",
                    "code" : "MomQuantity",
                    "bindingPath" : "momMaterialId.momMaterialId_MomQuantity",
                    "bindingField" : "momMaterialId_MomMaterialId_MomQuantity"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "超期时间",
                    "id" : "5b966f8b-061a-4728-a525-ab7555cc0491",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomOverdueTime",
                    "label" : "momMaterialId_MomOverdueTime",
                    "originalId" : "5b966f8b-061a-4728-a525-ab7555cc0491",
                    "code" : "MomOverdueTime",
                    "bindingPath" : "momMaterialId.momMaterialId_MomOverdueTime",
                    "bindingField" : "momMaterialId_MomMaterialId_MomOverdueTime"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "工号",
                    "id" : "d4c11e74-6233-4e47-9239-e8867f52d596",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomJobNumber",
                    "label" : "momMaterialId_MomJobNumber",
                    "originalId" : "d4c11e74-6233-4e47-9239-e8867f52d596",
                    "code" : "MomJobNumber",
                    "bindingPath" : "momMaterialId.momMaterialId_MomJobNumber",
                    "bindingField" : "momMaterialId_MomMaterialId_MomJobNumber"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "检验编码",
                    "id" : "a35a680e-ab34-4784-9ee5-314ba4226546",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomInspectionCode",
                    "label" : "momMaterialId_MomInspectionCode",
                    "originalId" : "a35a680e-ab34-4784-9ee5-314ba4226546",
                    "code" : "MomInspectionCode",
                    "bindingPath" : "momMaterialId.momMaterialId_MomInspectionCode",
                    "bindingField" : "momMaterialId_MomMaterialId_MomInspectionCode"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "发放时间",
                    "id" : "13c2af43-4bda-4249-b430-1d2cafb7f778",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomDistributionTime",
                    "label" : "momMaterialId_MomDistributionTime",
                    "originalId" : "13c2af43-4bda-4249-b430-1d2cafb7f778",
                    "code" : "MomDistributionTime",
                    "bindingPath" : "momMaterialId.momMaterialId_MomDistributionTime",
                    "bindingField" : "momMaterialId_MomMaterialId_MomDistributionTime"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "库存上限",
                    "id" : "f4ce167c-cd05-4e4c-8945-5a718a6df639",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 0,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 0
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomInventoryUpperLimit",
                    "label" : "momMaterialId_MomInventoryUpperLimit",
                    "originalId" : "f4ce167c-cd05-4e4c-8945-5a718a6df639",
                    "code" : "MomInventoryUpperLimit",
                    "bindingPath" : "momMaterialId.momMaterialId_MomInventoryUpperLimit",
                    "bindingField" : "momMaterialId_MomMaterialId_MomInventoryUpperLimit"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "库存下限",
                    "id" : "efb8c012-86c8-40a8-825a-3543821edb87",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 0,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 0
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomInventoryLowerLimit",
                    "label" : "momMaterialId_MomInventoryLowerLimit",
                    "originalId" : "efb8c012-86c8-40a8-825a-3543821edb87",
                    "code" : "MomInventoryLowerLimit",
                    "bindingPath" : "momMaterialId.momMaterialId_MomInventoryLowerLimit",
                    "bindingField" : "momMaterialId_MomMaterialId_MomInventoryLowerLimit"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "标准烘焙时间",
                    "id" : "d1ba4ea1-034c-426b-96a9-9cf31d4aa401",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 0,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 0
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomStandardBakingTime",
                    "label" : "momMaterialId_MomStandardBakingTime",
                    "originalId" : "d1ba4ea1-034c-426b-96a9-9cf31d4aa401",
                    "code" : "MomStandardBakingTime",
                    "bindingPath" : "momMaterialId.momMaterialId_MomStandardBakingTime",
                    "bindingField" : "momMaterialId_MomMaterialId_MomStandardBakingTime"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "烘焙时间上限",
                    "id" : "5b51fff3-c368-4dbc-8bc1-5e42d5324da8",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 0,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 0
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomBakingTimeUpperLimit",
                    "label" : "momMaterialId_MomBakingTimeUpperLimit",
                    "originalId" : "5b51fff3-c368-4dbc-8bc1-5e42d5324da8",
                    "code" : "MomBakingTimeUpperLimit",
                    "bindingPath" : "momMaterialId.momMaterialId_MomBakingTimeUpperLimit",
                    "bindingField" : "momMaterialId_MomMaterialId_MomBakingTimeUpperLimit"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "烘焙时间下限",
                    "id" : "c6b804d1-d92d-4ac2-9dfb-ccbc92b1e7bc",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 0,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 0
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomBakingTimeLowerLimit",
                    "label" : "momMaterialId_MomBakingTimeLowerLimit",
                    "originalId" : "c6b804d1-d92d-4ac2-9dfb-ccbc92b1e7bc",
                    "code" : "MomBakingTimeLowerLimit",
                    "bindingPath" : "momMaterialId.momMaterialId_MomBakingTimeLowerLimit",
                    "bindingField" : "momMaterialId_MomMaterialId_MomBakingTimeLowerLimit"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "标准烘焙温度",
                    "id" : "6e0efcc0-bb1e-40c9-ae41-bce22f08ac31",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 0,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 0
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomStandardBakingTemp",
                    "label" : "momMaterialId_MomStandardBakingTemp",
                    "originalId" : "6e0efcc0-bb1e-40c9-ae41-bce22f08ac31",
                    "code" : "MomStandardBakingTemp",
                    "bindingPath" : "momMaterialId.momMaterialId_MomStandardBakingTemp",
                    "bindingField" : "momMaterialId_MomMaterialId_MomStandardBakingTemp"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "烘焙温度上限",
                    "id" : "69ab9e2e-9af4-4059-941e-a1f92738456f",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 0,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 0
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomUpperLimitOfBakingTemp",
                    "label" : "momMaterialId_MomUpperLimitOfBakingTemp",
                    "originalId" : "69ab9e2e-9af4-4059-941e-a1f92738456f",
                    "code" : "MomUpperLimitOfBakingTemp",
                    "bindingPath" : "momMaterialId.momMaterialId_MomUpperLimitOfBakingTemp",
                    "bindingField" : "momMaterialId_MomMaterialId_MomUpperLimitOfBakingTemp"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "烘焙温度下限",
                    "id" : "0a390d3f-99ac-4bac-a97c-f356d4460e3b",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 0,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 0
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomLowerLimitOfBakingTemp",
                    "label" : "momMaterialId_MomLowerLimitOfBakingTemp",
                    "originalId" : "0a390d3f-99ac-4bac-a97c-f356d4460e3b",
                    "code" : "MomLowerLimitOfBakingTemp",
                    "bindingPath" : "momMaterialId.momMaterialId_MomLowerLimitOfBakingTemp",
                    "bindingField" : "momMaterialId_MomMaterialId_MomLowerLimitOfBakingTemp"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "常规最大烘焙次数",
                    "id" : "7f83ff03-615c-407e-aab7-5abf43ae3a14",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 0,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 0
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomRegularMaximumBakingTimes",
                    "label" : "momMaterialId_MomRegularMaximumBakingTimes",
                    "originalId" : "7f83ff03-615c-407e-aab7-5abf43ae3a14",
                    "code" : "MomRegularMaximumBakingTimes",
                    "bindingPath" : "momMaterialId.momMaterialId_MomRegularMaximumBakingTimes",
                    "bindingField" : "momMaterialId_MomMaterialId_MomRegularMaximumBakingTimes"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "EnumField"
                    },
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "是否核电",
                    "id" : "ad9d37db-092f-4e5a-82d6-6338e3ca841d",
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
                        "name" : "是",
                        "value" : "1"
                      } ]
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomIsNuclearPower",
                    "label" : "momMaterialId_MomIsNuclearPower",
                    "originalId" : "ad9d37db-092f-4e5a-82d6-6338e3ca841d",
                    "code" : "MomIsNuclearPower",
                    "bindingPath" : "momMaterialId.momMaterialId_MomIsNuclearPower",
                    "bindingField" : "momMaterialId_MomMaterialId_MomIsNuclearPower"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "核电最大烘焙次数",
                    "id" : "ef09f201-a028-4504-901f-bb185b50c9c1",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 0,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 0
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomNuclearPowerMaxBakingTimes",
                    "label" : "momMaterialId_MomNuclearPowerMaxBakingTimes",
                    "originalId" : "ef09f201-a028-4504-901f-bb185b50c9c1",
                    "code" : "MomNuclearPowerMaxBakingTimes",
                    "bindingPath" : "momMaterialId.momMaterialId_MomNuclearPowerMaxBakingTimes",
                    "bindingField" : "momMaterialId_MomMaterialId_MomNuclearPowerMaxBakingTimes"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "出库时长限制",
                    "id" : "ba0b1e90-9140-4a04-8061-77b678152ff0",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 0,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 0
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomOutboundTimeLimit",
                    "label" : "momMaterialId_MomOutboundTimeLimit",
                    "originalId" : "ba0b1e90-9140-4a04-8061-77b678152ff0",
                    "code" : "MomOutboundTimeLimit",
                    "bindingPath" : "momMaterialId.momMaterialId_MomOutboundTimeLimit",
                    "bindingField" : "momMaterialId_MomMaterialId_MomOutboundTimeLimit"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "EnumField"
                    },
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "是否专用",
                    "id" : "5c71c820-af1f-4347-8845-498a7dc29ee4",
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
                        "name" : "是",
                        "value" : "1"
                      } ]
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomIsSpecialUse",
                    "label" : "momMaterialId_MomIsSpecialUse",
                    "originalId" : "5c71c820-af1f-4347-8845-498a7dc29ee4",
                    "code" : "MomIsSpecialUse",
                    "bindingPath" : "momMaterialId.momMaterialId_MomIsSpecialUse",
                    "bindingField" : "momMaterialId_MomMaterialId_MomIsSpecialUse"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "MultiTextBox"
                    },
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "备注",
                    "id" : "acef9fa9-816a-4844-8df2-c3de1ea25e14",
                    "type" : {
                      "$type" : "TextType",
                      "length" : 0,
                      "name" : "Text",
                      "displayName" : "文本"
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomNotes",
                    "label" : "momMaterialId_MomNotes",
                    "originalId" : "acef9fa9-816a-4844-8df2-c3de1ea25e14",
                    "code" : "MomNotes",
                    "bindingPath" : "momMaterialId.momMaterialId_MomNotes",
                    "bindingField" : "momMaterialId_MomMaterialId_MomNotes"
                  } ],
                  "entities" : [ ],
                  "primary" : "momMaterialId",
                  "name" : "DGMOMGLLJJCKGLJCSJWHCC90",
                  "displayName" : "基础数据维护"
                },
                "path" : "MomMaterialId",
                "label" : "momMaterialId",
                "originalId" : "923508df-d15e-4e58-8f6b-3c8c6af36af9",
                "code" : "MomMaterialId",
                "bindingPath" : "momMaterialId",
                "bindingField" : "momMaterialId"
              }, {
                "$type" : "ComplexField",
                "name" : "货位id",
                "id" : "ecf01a02-48d2-47ab-9cd7-7d60e74eb1af",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "货位id",
                    "id" : "8b5b88a3-097c-4876-86df-ff20ca71c498",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomGoodsAllocationId.MomGoodsAllocationId",
                    "label" : "momGoodsAllocationId",
                    "originalId" : "8b5b88a3-097c-4876-86df-ff20ca71c498",
                    "code" : "MomGoodsAllocationId",
                    "bindingPath" : "momGoodsAllocationId.momGoodsAllocationId",
                    "bindingField" : "momGoodsAllocationId"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "货位",
                    "id" : "72fcc8c2-4b7e-413e-927f-6d9b479fad22",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 99,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomGoodsAllocationId.MomGoodsAllocation_MomGoodsAllocation",
                    "label" : "momGoodsAllocation_MomGoodsAllocation",
                    "originalId" : "72fcc8c2-4b7e-413e-927f-6d9b479fad22",
                    "code" : "MomGoodsAllocation",
                    "bindingPath" : "momGoodsAllocationId.momGoodsAllocation_MomGoodsAllocation",
                    "bindingField" : "momGoodsAllocationId_MomGoodsAllocation_MomGoodsAllocation"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "MultiTextBox"
                    },
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "备注",
                    "id" : "6b098134-e206-4867-9c88-138d351f0b4d",
                    "type" : {
                      "$type" : "TextType",
                      "length" : 0,
                      "name" : "Text",
                      "displayName" : "文本"
                    },
                    "path" : "MomGoodsAllocationId.MomGoodsAllocation_MomNotes",
                    "label" : "momGoodsAllocation_MomNotes",
                    "originalId" : "6b098134-e206-4867-9c88-138d351f0b4d",
                    "code" : "MomNotes",
                    "bindingPath" : "momGoodsAllocationId.momGoodsAllocation_MomNotes",
                    "bindingField" : "momGoodsAllocationId_MomGoodsAllocation_MomNotes"
                  } ],
                  "entities" : [ ],
                  "primary" : "momGoodsAllocationId",
                  "name" : "DGMOMGLLJJCKGLHWXX8b5b",
                  "displayName" : "货位信息"
                },
                "path" : "MomGoodsAllocationId",
                "label" : "momGoodsAllocationId",
                "originalId" : "ecf01a02-48d2-47ab-9cd7-7d60e74eb1af",
                "code" : "MomGoodsAllocationId",
                "bindingPath" : "momGoodsAllocationId",
                "bindingField" : "momGoodsAllocationId"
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
                "id" : "dd27dd06-f5e4-486e-9074-92f208d71993",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                },
                "path" : "MomStartBakingTime",
                "bindingPath" : "momStartBakingTime",
                "bindingField" : "momStartBakingTime",
                "code" : "MomStartBakingTime",
                "label" : "momStartBakingTime",
                "originalId" : "dd27dd06-f5e4-486e-9074-92f208d71993"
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
                "id" : "9b9169c5-df96-4ee6-8177-400671223d03",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                },
                "path" : "MomEndBakingTime",
                "bindingPath" : "momEndBakingTime",
                "bindingField" : "momEndBakingTime",
                "code" : "MomEndBakingTime",
                "label" : "momEndBakingTime",
                "originalId" : "9b9169c5-df96-4ee6-8177-400671223d03"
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
                "id" : "3ff0796e-62f4-4376-86ef-4861e1ffd8a0",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomInspectionCode",
                "originalId" : "3ff0796e-62f4-4376-86ef-4861e1ffd8a0",
                "label" : "momInspectionCode",
                "code" : "MomInspectionCode",
                "bindingField" : "momInspectionCode",
                "bindingPath" : "momInspectionCode"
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
                "id" : "8dc4efe1-ee23-4ffd-ad1e-8ea8cd2ad633",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                },
                "path" : "MomPeriodValidity",
                "originalId" : "8dc4efe1-ee23-4ffd-ad1e-8ea8cd2ad633",
                "label" : "momPeriodValidity",
                "code" : "MomPeriodValidity",
                "bindingField" : "momPeriodValidity",
                "bindingPath" : "momPeriodValidity"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "NumericBox"
                },
                "multiLanguage" : false,
                "readonly" : false,
                "require" : false,
                "name" : "烘焙次数",
                "id" : "3933c652-456c-4c9f-9cf9-bd92e5492442",
                "type" : {
                  "$type" : "NumericType",
                  "length" : 0,
                  "name" : "Number",
                  "displayName" : "数字",
                  "precision" : 0
                },
                "path" : "MomBakingCount",
                "label" : "momBakingCount",
                "code" : "MomBakingCount",
                "originalId" : "3933c652-456c-4c9f-9cf9-bd92e5492442",
                "bindingField" : "momBakingCount",
                "bindingPath" : "momBakingCount"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "EnumField"
                },
                "readonly" : false,
                "name" : "是否可下发",
                "id" : "3f70ad53-2752-4a7f-bc0f-e97907028221",
                "type" : {
                  "$type" : "EnumType",
                  "name" : "Enum",
                  "displayName" : "枚举",
                  "enumValues" : [ {
                    "name" : "否",
                    "value" : "0"
                  }, {
                    "name" : "是",
                    "value" : "1"
                  } ],
                  "valueType" : {
                    "$type" : "StringType",
                    "length" : 36,
                    "name" : "String",
                    "displayName" : "字符串"
                  }
                },
                "path" : "MomIsGrant",
                "originalId" : "3f70ad53-2752-4a7f-bc0f-e97907028221",
                "code" : "MomIsGrant",
                "label" : "momIsGrant",
                "bindingField" : "momIsGrant",
                "bindingPath" : "momIsGrant"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "EnumField"
                },
                "readonly" : false,
                "name" : "是否专用",
                "id" : "df0bdf94-7135-40e8-b545-064ea1963591",
                "type" : {
                  "$type" : "EnumType",
                  "name" : "Enum",
                  "displayName" : "枚举",
                  "enumValues" : [ {
                    "name" : "否",
                    "value" : "0"
                  }, {
                    "name" : "是",
                    "value" : "1"
                  } ],
                  "valueType" : {
                    "$type" : "StringType",
                    "length" : 36,
                    "name" : "String",
                    "displayName" : "字符串"
                  }
                },
                "path" : "MomIsSpecialUse",
                "originalId" : "df0bdf94-7135-40e8-b545-064ea1963591",
                "code" : "MomIsSpecialUse",
                "label" : "momIsSpecialUse",
                "bindingField" : "momIsSpecialUse",
                "bindingPath" : "momIsSpecialUse"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "name" : "部件图号",
                "id" : "9f77699b-af7f-4d8e-a057-2fafd90d5da9",
                "type" : {
                  "$type" : "StringType",
                  "length" : 50,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomPartNo",
                "originalId" : "9f77699b-af7f-4d8e-a057-2fafd90d5da9",
                "code" : "MomPartNo",
                "label" : "momPartNo",
                "bindingField" : "momPartNo",
                "bindingPath" : "momPartNo"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "name" : "工号",
                "id" : "c91c2b2c-11d0-4ecf-91bc-67fd0cfa08df",
                "type" : {
                  "$type" : "StringType",
                  "length" : 50,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomJobNumber",
                "originalId" : "c91c2b2c-11d0-4ecf-91bc-67fd0cfa08df",
                "code" : "MomJobNumber",
                "label" : "momJobNumber",
                "bindingField" : "momJobNumber",
                "bindingPath" : "momJobNumber"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "EnumField"
                },
                "readonly" : false,
                "name" : "超期标识(0:未处理 1:已处理)",
                "id" : "017345a4-e220-4e62-a248-b2c271d54ad8",
                "type" : {
                  "$type" : "EnumType",
                  "name" : "Enum",
                  "displayName" : "枚举",
                  "enumValues" : [ {
                    "name" : "未处理",
                    "value" : "0"
                  }, {
                    "name" : "已处理",
                    "value" : "1"
                  } ],
                  "valueType" : {
                    "$type" : "StringType",
                    "length" : 36,
                    "name" : "String",
                    "displayName" : "字符串"
                  }
                },
                "path" : "MomOverdueIdentification",
                "originalId" : "017345a4-e220-4e62-a248-b2c271d54ad8",
                "code" : "MomOverdueIdentification",
                "label" : "momOverdueIdentification",
                "bindingField" : "momOverdueIdentification",
                "bindingPath" : "momOverdueIdentification"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "readonly" : false,
                "name" : "达到温度时间",
                "id" : "9265d0e4-cb65-4226-8eb2-9e5176c2a26b",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                },
                "path" : "MomReachTempTime",
                "originalId" : "9265d0e4-cb65-4226-8eb2-9e5176c2a26b",
                "code" : "MomReachTempTime",
                "label" : "momReachTempTime",
                "bindingField" : "momReachTempTime",
                "bindingPath" : "momReachTempTime"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "NumericBox"
                },
                "readonly" : false,
                "name" : "实际最高温度",
                "id" : "5350d2da-7a28-48f9-9e72-622725ddb44b",
                "type" : {
                  "$type" : "NumericType",
                  "length" : 18,
                  "name" : "Number",
                  "displayName" : "数字",
                  "precision" : 2
                },
                "path" : "MomActualMaxTemp",
                "originalId" : "5350d2da-7a28-48f9-9e72-622725ddb44b",
                "code" : "MomActualMaxTemp",
                "label" : "momActualMaxTemp",
                "bindingField" : "momActualMaxTemp",
                "bindingPath" : "momActualMaxTemp"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "NumericBox"
                },
                "readonly" : false,
                "name" : "实际最低温度",
                "id" : "6a0cedc2-9cb8-41cd-9579-76654090839d",
                "type" : {
                  "$type" : "NumericType",
                  "length" : 18,
                  "name" : "Number",
                  "displayName" : "数字",
                  "precision" : 2
                },
                "path" : "MomActualMinTemp",
                "originalId" : "6a0cedc2-9cb8-41cd-9579-76654090839d",
                "code" : "MomActualMinTemp",
                "label" : "momActualMinTemp",
                "bindingField" : "momActualMinTemp",
                "bindingPath" : "momActualMinTemp"
              }, {
                "$type" : "ComplexField",
                "name" : "库区id",
                "id" : "3bfa8888-274a-4fd0-ac42-cde90e005a89",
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
                    "name" : "库区id",
                    "id" : "927b8e43-bbf5-44c7-b26d-0db3d279f4c0",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomReservoirAreaId.MomReservoirAreaId",
                    "originalId" : "927b8e43-bbf5-44c7-b26d-0db3d279f4c0",
                    "bindingPath" : "momReservoirAreaId.momReservoirAreaId",
                    "bindingField" : "momReservoirAreaId",
                    "code" : "MomReservoirAreaId",
                    "label" : "momReservoirAreaId"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "库区编码",
                    "id" : "044397b9-113a-445a-8224-76cc583895e2",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 30,
                      "name" : "String"
                    },
                    "path" : "MomReservoirAreaId.MomReservoirAreaId_MomReservoirAreaCode",
                    "originalId" : "044397b9-113a-445a-8224-76cc583895e2",
                    "bindingPath" : "momReservoirAreaId.momReservoirAreaId_MomReservoirAreaCode",
                    "bindingField" : "momReservoirAreaId_MomReservoirAreaId_MomReservoirAreaCode",
                    "code" : "MomReservoirAreaCode",
                    "label" : "momReservoirAreaId_MomReservoirAreaCode"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "库区名称",
                    "id" : "fbb72d08-7891-40d0-8f3a-ac012e38ec47",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 99,
                      "name" : "String"
                    },
                    "path" : "MomReservoirAreaId.MomReservoirAreaId_MomReservoirAreaName",
                    "originalId" : "fbb72d08-7891-40d0-8f3a-ac012e38ec47",
                    "bindingPath" : "momReservoirAreaId.momReservoirAreaId_MomReservoirAreaName",
                    "bindingField" : "momReservoirAreaId_MomReservoirAreaId_MomReservoirAreaName",
                    "code" : "MomReservoirAreaName",
                    "label" : "momReservoirAreaId_MomReservoirAreaName"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "EnumField"
                    },
                    "require" : false,
                    "name" : "库区类型",
                    "id" : "f59c7912-550f-4de1-9476-ab8b31424ee6",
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
                    "path" : "MomReservoirAreaId.MomReservoirAreaId_MomReservoirAreaType",
                    "originalId" : "f59c7912-550f-4de1-9476-ab8b31424ee6",
                    "bindingPath" : "momReservoirAreaId.momReservoirAreaId_MomReservoirAreaType",
                    "bindingField" : "momReservoirAreaId_MomReservoirAreaId_MomReservoirAreaType",
                    "code" : "MomReservoirAreaType",
                    "label" : "momReservoirAreaId_MomReservoirAreaType"
                  } ],
                  "primary" : "momReservoirAreaId",
                  "entities" : [ ],
                  "displayName" : "库区信息",
                  "name" : "DGMOMGLLJJCKGLKQXX927b"
                },
                "path" : "MomReservoirAreaId",
                "originalId" : "3bfa8888-274a-4fd0-ac42-cde90e005a89",
                "bindingPath" : "momReservoirAreaId",
                "bindingField" : "momReservoirAreaId",
                "code" : "MomReservoirAreaId",
                "label" : "momReservoirAreaId"
              } ],
              "entities" : [ ],
              "primary" : "id",
              "name" : "DGMOMGLLJJCKGLKCMX",
              "displayName" : "库存明细"
            },
            "label" : "dgmomglljjckglkcmxs",
            "code" : "DGMOMGLLJJCKGLKCMX"
          } ],
          "sourceType" : "vo",
          "code" : "DGMOMGLSYMKCMX_frm",
          "extendProperties" : {
            "enableStdTimeFormat" : true
          },
          "sourceUri" : "api/dgmompt/dgmomgl/v1.0/DGMOMGLSYMKCMX_frm"
        } ],
        "states" : [ ],
        "contents" : [ ],
        "stateMachines" : [ {
          "id" : "DGMOMGLSYMKCMX_state_machine",
          "name" : "库存明细列表_frm",
          "uri" : "465b7b3e-9297-4e1c-9d20-73376d67b693",
          "code" : "DGMOMGLSYMKCMX_frm",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJGL.DGMOMGLHQYHJGL.Front"
        } ],
        "viewmodels" : [ {
          "id" : "root-viewmodel",
          "code" : "root-viewmodel",
          "name" : "库存明细",
          "fields" : [ ],
          "stateMachine" : "DGMOMGLSYMKCMX_state_machine",
          "serviceRefs" : [ ],
          "commands" : [ {
            "id" : "93ee1cd2-cf0b-40b3-b99f-958a3d1fad1c",
            "code" : "Load1",
            "name" : "加载数据",
            "params" : [ {
              "name" : "filter",
              "shownName" : "过滤条件",
              "value" : "[{\"filterField\":\"MomWarehouseId.MomWarehouseId\",\"value\":\"{UISTATE~/#{root-component}/momWarehouseId}\",\"lbracket\":\"\",\"rbracket\":\"\",\"relation\":0,\"compare\":\"0\",\"expresstype\":0}]",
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
              "value" : "[{\"filterField\":\"MomWarehouseId.MomWarehouseId\",\"value\":\"{UISTATE~/#{root-component}/momWarehouseId}\",\"lbracket\":\"\",\"rbracket\":\"\",\"relation\":\"1\",\"compare\":0,\"expresstype\":0},{\"filterField\":\"MomReservoirAreaId.MomReservoirAreaId\",\"value\":\"{UISTATE~/#{root-component}/momReservoirAreaId}\",\"lbracket\":\"\",\"rbracket\":\"\",\"relation\":0,\"compare\":0,\"expresstype\":0}]",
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
            "id" : "9a6aca43-05c8-4188-8a74-2b0755e45de9",
            "code" : "rootviewmodelLoad1",
            "name" : "加载数据1",
            "params" : [ {
              "name" : "filter",
              "shownName" : "过滤条件",
              "value" : "[{\"filterField\":\"MomWarehouseId.MomWarehouseId\",\"value\":\"{UISTATE~/#{root-component}/momWarehouseId}\",\"lbracket\":\"\",\"rbracket\":\"\",\"relation\":0,\"compare\":\"0\",\"expresstype\":0}]",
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
            "id" : "1d387172-a8e0-4162-aa9d-eb3a6667b90c",
            "code" : "rootviewmodelLoad2",
            "name" : "加载数据2",
            "params" : [ {
              "name" : "filter",
              "shownName" : "过滤条件",
              "value" : "[{\"filterField\":\"MomWarehouseId.MomWarehouseId\",\"value\":\"{UISTATE~/#{root-component}/momWarehouseId}\",\"lbracket\":\"\",\"rbracket\":\"\",\"relation\":0,\"compare\":\"0\",\"expresstype\":0}]",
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
          } ],
          "states" : [ {
            "id" : "ad1250a9-fe0c-4dcf-81fe-9c2c52608c66",
            "category" : "locale",
            "code" : "originalFilterConditionList",
            "name" : "筛选方案筛选条件",
            "type" : "String"
          }, {
            "id" : "15576278-12f4-4844-b59b-5d637a5e4f76",
            "code" : "momWarehouseId",
            "name" : "仓库id",
            "defaultValue" : "",
            "type" : "String",
            "category" : "remote"
          }, {
            "id" : "a2991242-a4fd-45d1-8c40-bc5f28b326a1",
            "code" : "momReservoirAreaId",
            "name" : "库区id",
            "defaultValue" : "",
            "type" : "String",
            "category" : "remote"
          } ],
          "bindTo" : "/",
          "enableUnifiedSession" : false
        }, {
          "id" : "data-grid-component-viewmodel",
          "code" : "data-grid-component-viewmodel",
          "name" : "库存明细",
          "fields" : [ {
            "type" : "Form",
            "id" : "bab598da-bcc7-493c-9dec-c003f57c0f84",
            "fieldName" : "momMaterialId_MomMaterialId_MomMaterialCode",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "fdbf8a89-bfa1-4d72-8c4d-4800173759f0",
            "fieldName" : "momMaterialId_MomMaterialId_MomMaterialName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "13417c10-6eaf-452a-9151-6047a2bffe4b",
            "fieldName" : "momMaterialId_MomMaterialId_MomSpecifications",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "4ab52713-6808-437c-9db3-d5812946ba01",
            "fieldName" : "momMaterialId_MomMaterialId_MomMark",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "00ef83a8-4ed2-48ce-a4cb-c6ce4b37974b",
            "fieldName" : "momMaterialId_MomMaterialId_MomUnit",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "72fcc8c2-4b7e-413e-927f-6d9b479fad22",
            "fieldName" : "momGoodsAllocationId_MomGoodsAllocation_MomGoodsAllocation",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "dd27dd06-f5e4-486e-9074-92f208d71993",
            "fieldName" : "momStartBakingTime",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "9b9169c5-df96-4ee6-8177-400671223d03",
            "fieldName" : "momEndBakingTime",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "3ad243b1-7518-4a61-9d61-08fa9070e9ca",
            "fieldName" : "momPhysicallnventory",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "3ff0796e-62f4-4376-86ef-4861e1ffd8a0",
            "fieldName" : "momInspectionCode",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "8dc4efe1-ee23-4ffd-ad1e-8ea8cd2ad633",
            "fieldName" : "momPeriodValidity",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "3933c652-456c-4c9f-9cf9-bd92e5492442",
            "fieldName" : "momBakingCount",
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
              "value" : "Filter1"
            }, {
              "name" : "loadCommandFrameId",
              "shownName" : "目标组件",
              "value" : "#{root-component}"
            } ],
            "handlerName" : "ChangePage",
            "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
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
                    "html" : "<span class=\"f-title-icon f-text-orna-manage\"><i class=\"f-icon f-icon-page-title-administer\"></i></span><h4 class=\"f-title-text\">{{'title'|lang:lang:'库存明细列表'}}</h4>"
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
                    "visible" : true,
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
                    "visible" : true,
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
                    "visible" : true,
                    "click" : "Remove1",
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null
                  } ],
                  "visible" : false,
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
              "dataSource" : "dgmomglljjckglkcmxs",
              "fields" : [ {
                "id" : "momMaterialId_MomMaterialId_MomMaterialCode_bab598da_s8fy",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "物料编码",
                "captionTemplate" : null,
                "dataField" : "momMaterialId.momMaterialId_MomMaterialCode",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momMaterialId_MomMaterialId_MomMaterialCode",
                  "field" : "bab598da-bcc7-493c-9dec-c003f57c0f84",
                  "fullPath" : "MomMaterialId.MomMaterialId_MomMaterialCode"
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
                "enableFilter" : true,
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
                "id" : "momMaterialId_MomMaterialId_MomMaterialName_fdbf8a89_kcbw",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "物料名称",
                "captionTemplate" : null,
                "dataField" : "momMaterialId.momMaterialId_MomMaterialName",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momMaterialId_MomMaterialId_MomMaterialName",
                  "field" : "fdbf8a89-bfa1-4d72-8c4d-4800173759f0",
                  "fullPath" : "MomMaterialId.MomMaterialId_MomMaterialName"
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
                "enableFilter" : true,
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
                "id" : "momInspectionCode_3ff0796e_2ro8",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "检验编码",
                "binding" : {
                  "type" : "Form",
                  "path" : "momInspectionCode",
                  "field" : "3ff0796e-62f4-4376-86ef-4861e1ffd8a0",
                  "fullPath" : "MomInspectionCode"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momInspectionCode",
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
                "localizationType" : "Date"
              }, {
                "id" : "momMaterialId_MomMaterialId_MomSpecifications_13417c10_28h9",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "规格",
                "captionTemplate" : null,
                "dataField" : "momMaterialId.momMaterialId_MomSpecifications",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momMaterialId_MomMaterialId_MomSpecifications",
                  "field" : "13417c10-6eaf-452a-9151-6047a2bffe4b",
                  "fullPath" : "MomMaterialId.MomMaterialId_MomSpecifications"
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
                "enableFilter" : true,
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
                "id" : "momMaterialId_MomMaterialId_MomMark_4ab52713_aaze",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "牌号",
                "captionTemplate" : null,
                "dataField" : "momMaterialId.momMaterialId_MomMark",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momMaterialId_MomMaterialId_MomMark",
                  "field" : "4ab52713-6808-437c-9db3-d5812946ba01",
                  "fullPath" : "MomMaterialId.MomMaterialId_MomMark"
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
                "enableFilter" : true,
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
                "id" : "momMaterialId_MomMaterialId_MomUnit_00ef83a8_omb1",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "单位",
                "captionTemplate" : null,
                "dataField" : "momMaterialId.momMaterialId_MomUnit",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momMaterialId_MomMaterialId_MomUnit",
                  "field" : "00ef83a8-4ed2-48ce-a4cb-c6ce4b37974b",
                  "fullPath" : "MomMaterialId.MomMaterialId_MomUnit"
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
                "enableFilter" : true,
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
                "id" : "momPhysicallnventory_3ad243b1_cl8r",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "实物库存",
                "binding" : {
                  "type" : "Form",
                  "path" : "momPhysicallnventory",
                  "field" : "3ad243b1-7518-4a61-9d61-08fa9070e9ca",
                  "fullPath" : "MomPhysicallnventory"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momPhysicallnventory",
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
                "id" : "momGoodsAllocationId_MomGoodsAllocation_MomGoodsAllocation_72fcc8c2_fj7b",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "货位",
                "captionTemplate" : null,
                "dataField" : "momGoodsAllocationId.momGoodsAllocation_MomGoodsAllocation",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momGoodsAllocationId_MomGoodsAllocation_MomGoodsAllocation",
                  "field" : "72fcc8c2-4b7e-413e-927f-6d9b479fad22",
                  "fullPath" : "MomGoodsAllocationId.MomGoodsAllocation_MomGoodsAllocation"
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
                "enableFilter" : true,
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
                "id" : "momStartBakingTime_dd27dd06_4k2w",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "开始烘焙时间",
                "binding" : {
                  "type" : "Form",
                  "path" : "momStartBakingTime",
                  "field" : "dd27dd06-f5e4-486e-9074-92f208d71993",
                  "fullPath" : "MomStartBakingTime"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momStartBakingTime",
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
                "enableFilter" : true,
                "headerStyler" : "",
                "styler" : "",
                "localization" : false,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "localizationType" : "DateTime"
              }, {
                "id" : "momEndBakingTime_9b9169c5_9xwm",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "完成烘焙时间",
                "binding" : {
                  "type" : "Form",
                  "path" : "momEndBakingTime",
                  "field" : "9b9169c5-df96-4ee6-8177-400671223d03",
                  "fullPath" : "MomEndBakingTime"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momEndBakingTime",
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
                "enableFilter" : true,
                "headerStyler" : "",
                "styler" : "",
                "localization" : false,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "localizationType" : "DateTime"
              }, {
                "id" : "momBakingCount_3933c652_5irt",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "烘焙次数",
                "binding" : {
                  "type" : "Form",
                  "path" : "momBakingCount",
                  "field" : "3933c652-456c-4c9f-9cf9-bd92e5492442",
                  "fullPath" : "MomBakingCount"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momBakingCount",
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
                "id" : "momPeriodValidity_8dc4efe1_1ija",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "有效期",
                "binding" : {
                  "type" : "Form",
                  "path" : "momPeriodValidity",
                  "field" : "8dc4efe1-ee23-4ffd-ad1e-8ea8cd2ad633",
                  "fullPath" : "MomPeriodValidity"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momPeriodValidity",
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
                "localizationType" : "DateTime"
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
              "fitColumns" : true,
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
              "enableFilterRow" : true,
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
              "filterType" : "enableFilterRow",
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
              "draggable" : false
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
          }, {
            "host" : "9a6aca43-05c8-4188-8a74-2b0755e45de9",
            "handler" : "Load"
          }, {
            "host" : "1d387172-a8e0-4162-aa9d-eb3a6667b90c",
            "handler" : "Load"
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
          "id" : "6858b0e7-ea0c-4eea-bbca-415ccd3f75d5",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLHQYHJGL/bo-dgmomglhqyhjgl-front/metadata/components",
          "name" : "DGMOMGLSYMKCMX_frm_Controller.webcmd",
          "refedHandlers" : [ ],
          "code" : "DGMOMGLSYMKCMX_frm_Controller",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJGL.DGMOMGLHQYHJGL.Front"
        } ],
        "serviceRefs" : [ ],
        "projectName" : "bo-dgmomglhqyhjgl-front",
        "showType" : "page",
        "toolbar" : {
          "items" : { },
          "configs" : { }
        },
        "declarations" : {
          "events" : [ {
            "code" : "search",
            "name" : "点击查询刷新",
            "event" : "onQuery",
            "path" : "root-component.root-layout.query-scheme-section.query-scheme-1",
            "params" : [ {
              "code" : "momWarehouseId",
              "name" : "仓库id",
              "value" : "{UISTATE~/#{root-component}/momWarehouseId}"
            }, {
              "code" : "momReservoirAreaId",
              "name" : "库区id",
              "value" : "{UISTATE~/#{root-component}/momReservoirAreaId}"
            } ],
            "type" : "controlEvent"
          } ],
          "commands" : [ {
            "code" : "load",
            "name" : "加载数据",
            "command" : "Filter1",
            "path" : "root-viewmodel.Filter1",
            "componentId" : "root-component"
          }, {
            "code" : "load1",
            "name" : "load1",
            "command" : "rootviewmodelLoad1",
            "path" : "root-viewmodel.rootviewmodelLoad1",
            "componentId" : "root-component"
          }, {
            "code" : "load2",
            "name" : "1oad2",
            "command" : "rootviewmodelLoad2",
            "path" : "root-viewmodel.rootviewmodelLoad2",
            "componentId" : "root-component"
          } ],
          "states" : [ {
            "code" : "momwarehouseId",
            "name" : "接收的仓库id",
            "state" : "momWarehouseId",
            "path" : "root-viewmodel.momWarehouseId"
          }, {
            "code" : "momReservoirAreaId",
            "name" : "接收的库区id",
            "state" : "momReservoirAreaId",
            "path" : "root-viewmodel.momReservoirAreaId"
          } ]
        },
        "subscriptions" : [ ],
        "extraImports" : [ ],
        "expressions" : [ ],
        "metadataId" : "8638f1e8-e8ed-47fb-a18d-f4a4faabcd13",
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
                "id" : "77556491-41c0-4356-8ccf-25e39817060e",
                "label" : "Add1",
                "name" : "在新页签中新增数据",
                "handlerName" : "Add",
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
                  "value" : "[{\"filterField\":\"MomWarehouseId.MomWarehouseId\",\"value\":\"{UISTATE~/#{root-component}/momWarehouseId}\",\"lbracket\":\"\",\"rbracket\":\"\",\"relation\":\"1\",\"compare\":0,\"expresstype\":0},{\"filterField\":\"MomReservoirAreaId.MomReservoirAreaId\",\"value\":\"{UISTATE~/#{root-component}/momReservoirAreaId}\",\"lbracket\":\"\",\"rbracket\":\"\",\"relation\":0,\"compare\":0,\"expresstype\":0}]",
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
        } ]
      },
      "options" : {
        "enableTextArea" : true,
        "renderMode" : "compile",
        "enableDeleteSourceCode" : true,
        "changeSetPolicy" : "valid",
        "enableServerSideChangeDetection" : false
      }
    }
  },
  "ExtendRule" : null,
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYHJGL/bo-dgmomglhqyhjgl-front/metadata/components",
  "ExtendProperty" : "",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}