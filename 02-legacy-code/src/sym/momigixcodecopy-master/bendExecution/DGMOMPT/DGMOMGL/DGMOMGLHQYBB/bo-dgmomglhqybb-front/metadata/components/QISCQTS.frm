{
  "Header" : {
    "Code" : "QISCQTS",
    "Type" : "Form",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYBB.DGMOMGLHQYBB.Front",
    "CertId" : null,
    "Name" : "QIS超期推送记录",
    "FileName" : "QISCQTS.frm",
    "BizobjectID" : "85e5e692-2f81-612c-a10f-c23e0612172b",
    "Language" : null,
    "Extendable" : false,
    "ID" : "dc3ecf09-c414-4e7c-8440-d6c373b2ea56",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "87842d6d-3a7e-4f35-a3b6-11e17bcc39d9",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYBB.DGMOMGLHQYBB.Front",
      "Code" : "QISCQTS.frm",
      "Name" : "QISCQTS.frm",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "85e5e692-2f81-612c-a10f-c23e0612172b"
    }
  } ],
  "Content" : {
    "code" : null,
    "name" : null,
    "Id" : "dc3ecf09-c414-4e7c-8440-d6c373b2ea56",
    "Contents" : {
      "module" : {
        "id" : "QISCQTS",
        "code" : "QISCQTS",
        "name" : "QIS超期推送记录",
        "caption" : "QIS超期推送记录",
        "type" : "Module",
        "creator" : "sym",
        "creationDate" : "2024-12-02T02:38:19.726Z",
        "updateVersion" : "191104",
        "showTitle" : true,
        "bootstrap" : "list-template",
        "templateId" : "list-template",
        "schemas" : [ {
          "eapiId" : "f43e04a4-faa9-4837-b4c3-2f050ceee0ff",
          "eapiCode" : "QISCQTS_frm",
          "eapiName" : "QIS超期推送记录_frm",
          "eapiNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYBB.DGMOMGLHQYBB.Front",
          "voPath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYBB/bo-dgmomglhqybb-front/metadata/components",
          "voNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYBB.DGMOMGLHQYBB.Front",
          "name" : "QIS超期推送记录_frm",
          "id" : "84fe1be4-8efa-4fad-8e4f-80acd802a2dd",
          "sourceType" : "vo",
          "code" : "QISCQTS_frm",
          "extendProperties" : {
            "enableStdTimeFormat" : true
          },
          "variables" : [ ],
          "entities" : [ {
            "name" : "库存明细",
            "id" : "72ec0663-d49b-4b72-adcd-8f234466ab1d",
            "type" : {
              "$type" : "EntityType",
              "fields" : [ {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "multiLanguage" : false,
                "require" : true,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "主键",
                "id" : "79bbf9ed-3c1f-484a-ac8d-a6c38de646e4",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "path" : "ID",
                "code" : "ID",
                "bindingField" : "id",
                "bindingPath" : "id",
                "originalId" : "79bbf9ed-3c1f-484a-ac8d-a6c38de646e4",
                "label" : "id"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "name" : "版本",
                "id" : "b68d80c1-34a4-4050-a1ac-0a2ae0e33214",
                "type" : {
                  "$type" : "DateTimeType",
                  "displayName" : "日期时间",
                  "name" : "DateTime"
                },
                "path" : "Version",
                "code" : "Version",
                "bindingField" : "version",
                "bindingPath" : "version",
                "originalId" : "b68d80c1-34a4-4050-a1ac-0a2ae0e33214",
                "label" : "version"
              }, {
                "$type" : "ComplexField",
                "name" : "出入库明细id",
                "id" : "1e4e3df3-de6f-48bc-9522-783fd01c8f5d",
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
                    "name" : "出入库明细id",
                    "id" : "cf0d3123-0b5f-4efd-8014-0d668ca63227",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomlnOrOutBoundId.MomlnOrOutBoundId",
                    "code" : "MomlnOrOutBoundId",
                    "bindingField" : "momlnOrOutBoundId",
                    "bindingPath" : "momlnOrOutBoundId.momlnOrOutBoundId",
                    "originalId" : "cf0d3123-0b5f-4efd-8014-0d668ca63227",
                    "label" : "momlnOrOutBoundId"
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
                    "id" : "9fc6bbb3-85c0-48fc-b133-72b2fc7436ab",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 99,
                      "name" : "String"
                    },
                    "path" : "MomlnOrOutBoundId.MomlnOrOutBoundld_MomMaterialId_MomMaterialCode",
                    "code" : "MomMaterialCode(MomMaterialId)",
                    "bindingField" : "momlnOrOutBoundId_MomlnOrOutBoundld_MomMaterialId_MomMaterialCode",
                    "bindingPath" : "momlnOrOutBoundId.momlnOrOutBoundld_MomMaterialId_MomMaterialCode",
                    "originalId" : "9fc6bbb3-85c0-48fc-b133-72b2fc7436ab",
                    "label" : "momlnOrOutBoundld_MomMaterialId_MomMaterialCode"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "物料名称",
                    "id" : "d95de696-14f4-4cb5-af3d-2e3f10b16b21",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 99,
                      "name" : "String"
                    },
                    "path" : "MomlnOrOutBoundId.MomlnOrOutBoundld_MomMaterialId_MomMaterialName",
                    "code" : "MomMaterialName(MomMaterialId)",
                    "bindingField" : "momlnOrOutBoundId_MomlnOrOutBoundld_MomMaterialId_MomMaterialName",
                    "bindingPath" : "momlnOrOutBoundId.momlnOrOutBoundld_MomMaterialId_MomMaterialName",
                    "originalId" : "d95de696-14f4-4cb5-af3d-2e3f10b16b21",
                    "label" : "momlnOrOutBoundld_MomMaterialId_MomMaterialName"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "牌号",
                    "id" : "bb5488c2-607e-4d62-a458-b9167158c939",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 99,
                      "name" : "String"
                    },
                    "path" : "MomlnOrOutBoundId.MomlnOrOutBoundld_MomMaterialId_MomMark",
                    "code" : "MomMark(MomMaterialId)",
                    "bindingField" : "momlnOrOutBoundId_MomlnOrOutBoundld_MomMaterialId_MomMark",
                    "bindingPath" : "momlnOrOutBoundId.momlnOrOutBoundld_MomMaterialId_MomMark",
                    "originalId" : "bb5488c2-607e-4d62-a458-b9167158c939",
                    "label" : "momlnOrOutBoundld_MomMaterialId_MomMark"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "规格",
                    "id" : "7b48f0ba-2252-486b-8426-2d23bc6502d2",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 99,
                      "name" : "String"
                    },
                    "path" : "MomlnOrOutBoundId.MomlnOrOutBoundld_MomMaterialId_MomSpecifications",
                    "code" : "MomSpecifications(MomMaterialId)",
                    "bindingField" : "momlnOrOutBoundId_MomlnOrOutBoundld_MomMaterialId_MomSpecifications",
                    "bindingPath" : "momlnOrOutBoundId.momlnOrOutBoundld_MomMaterialId_MomSpecifications",
                    "originalId" : "7b48f0ba-2252-486b-8426-2d23bc6502d2",
                    "label" : "momlnOrOutBoundld_MomMaterialId_MomSpecifications"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "EnumField"
                    },
                    "name" : "是否专用",
                    "id" : "3f74cc48-6830-49b2-8d73-2cc68b322f62",
                    "type" : {
                      "$type" : "EnumType",
                      "displayName" : "枚举",
                      "name" : "Enum",
                      "enumValues" : [ {
                        "name" : "否",
                        "value" : "0"
                      }, {
                        "name" : "是",
                        "value" : "1"
                      } ],
                      "valueType" : {
                        "$type" : "StringType",
                        "displayName" : "字符串",
                        "length" : 36,
                        "name" : "String"
                      }
                    },
                    "path" : "MomlnOrOutBoundId.MomlnOrOutBoundld_MomMaterialId_MomIsSpecialUse",
                    "code" : "MomIsSpecialUse(MomMaterialId)",
                    "bindingField" : "momlnOrOutBoundId_MomlnOrOutBoundld_MomMaterialId_MomIsSpecialUse",
                    "bindingPath" : "momlnOrOutBoundId.momlnOrOutBoundld_MomMaterialId_MomIsSpecialUse",
                    "originalId" : "3f74cc48-6830-49b2-8d73-2cc68b322f62",
                    "label" : "momlnOrOutBoundld_MomMaterialId_MomIsSpecialUse"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "单位",
                    "id" : "2d870d69-5f27-4d03-93df-d5b44d5b58fa",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "path" : "MomlnOrOutBoundId.MomlnOrOutBoundld_MomMaterialId_MomUnit",
                    "code" : "MomUnit(MomMaterialId)",
                    "bindingField" : "momlnOrOutBoundId_MomlnOrOutBoundld_MomMaterialId_MomUnit",
                    "bindingPath" : "momlnOrOutBoundId.momlnOrOutBoundld_MomMaterialId_MomUnit",
                    "originalId" : "2d870d69-5f27-4d03-93df-d5b44d5b58fa",
                    "label" : "momlnOrOutBoundld_MomMaterialId_MomUnit"
                  } ],
                  "primary" : "momlnOrOutBoundId",
                  "entities" : [ ],
                  "displayName" : "申领出入库信息",
                  "name" : "DGMOMGLLJJCKGLSLCRKCf0d"
                },
                "path" : "MomlnOrOutBoundId",
                "code" : "MomlnOrOutBoundId",
                "bindingField" : "momlnOrOutBoundId",
                "bindingPath" : "momlnOrOutBoundId",
                "originalId" : "1e4e3df3-de6f-48bc-9522-783fd01c8f5d",
                "label" : "momlnOrOutBoundId"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "NumericBox"
                },
                "name" : "可用库存",
                "id" : "14342ca5-75ec-4f2b-9bed-c456d583efec",
                "type" : {
                  "$type" : "NumericType",
                  "displayName" : "数字",
                  "length" : 18,
                  "name" : "Number",
                  "precision" : 2
                },
                "path" : "MomAvailableStock",
                "code" : "MomAvailableStock",
                "bindingField" : "momAvailableStock",
                "bindingPath" : "momAvailableStock",
                "originalId" : "14342ca5-75ec-4f2b-9bed-c456d583efec",
                "label" : "momAvailableStock"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "NumericBox"
                },
                "name" : "待出库数量",
                "id" : "f98b1636-748e-4e4d-b0d1-4ca6797de699",
                "type" : {
                  "$type" : "NumericType",
                  "displayName" : "数字",
                  "length" : 18,
                  "name" : "Number",
                  "precision" : 2
                },
                "path" : "MomOutBoundQuantity",
                "code" : "MomOutBoundQuantity",
                "bindingField" : "momOutBoundQuantity",
                "bindingPath" : "momOutBoundQuantity",
                "originalId" : "f98b1636-748e-4e4d-b0d1-4ca6797de699",
                "label" : "momOutBoundQuantity"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "NumericBox"
                },
                "name" : "实物库存",
                "id" : "341f637f-983e-47e1-a5bf-79d04423610f",
                "type" : {
                  "$type" : "NumericType",
                  "displayName" : "数字",
                  "length" : 18,
                  "name" : "Number",
                  "precision" : 2
                },
                "path" : "MomPhysicallnventory",
                "code" : "MomPhysicallnventory",
                "bindingField" : "momPhysicallnventory",
                "bindingPath" : "momPhysicallnventory",
                "originalId" : "341f637f-983e-47e1-a5bf-79d04423610f",
                "label" : "momPhysicallnventory"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "NumericBox"
                },
                "name" : "可领用库存",
                "id" : "44cf5553-0a8f-4b2f-bdb6-b763d328d710",
                "type" : {
                  "$type" : "NumericType",
                  "displayName" : "数字",
                  "length" : 18,
                  "name" : "Number",
                  "precision" : 2
                },
                "path" : "MomCollectibleQuantity",
                "code" : "MomCollectibleQuantity",
                "bindingField" : "momCollectibleQuantity",
                "bindingPath" : "momCollectibleQuantity",
                "originalId" : "44cf5553-0a8f-4b2f-bdb6-b763d328d710",
                "label" : "momCollectibleQuantity"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "备用字段1",
                "id" : "10ef3957-b214-4d74-8ca6-54933c8e2be8",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "path" : "MomBy1",
                "code" : "MomBy1",
                "bindingField" : "momBy1",
                "bindingPath" : "momBy1",
                "originalId" : "10ef3957-b214-4d74-8ca6-54933c8e2be8",
                "label" : "momBy1"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "备用字段2",
                "id" : "e721d67c-4759-4250-968f-ee4e2284aa90",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "path" : "MomBy2",
                "code" : "MomBy2",
                "bindingField" : "momBy2",
                "bindingPath" : "momBy2",
                "originalId" : "e721d67c-4759-4250-968f-ee4e2284aa90",
                "label" : "momBy2"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "备用字段3",
                "id" : "ca534229-ee38-466a-86ea-ef6f21880638",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "path" : "MomBy3",
                "code" : "MomBy3",
                "bindingField" : "momBy3",
                "bindingPath" : "momBy3",
                "originalId" : "ca534229-ee38-466a-86ea-ef6f21880638",
                "label" : "momBy3"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "备用字段4",
                "id" : "54ab3d47-bbf5-4766-b2ae-642a235d220e",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "path" : "MomBy4",
                "code" : "MomBy4",
                "bindingField" : "momBy4",
                "bindingPath" : "momBy4",
                "originalId" : "54ab3d47-bbf5-4766-b2ae-642a235d220e",
                "label" : "momBy4"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "备用字段5",
                "id" : "afae7855-2776-45df-8162-467a9f49c023",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "path" : "MomBy5",
                "code" : "MomBy5",
                "bindingField" : "momBy5",
                "bindingPath" : "momBy5",
                "originalId" : "afae7855-2776-45df-8162-467a9f49c023",
                "label" : "momBy5"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "备用字段6",
                "id" : "bec7fb05-4029-441f-828e-3a93ee6448ab",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "path" : "MomBy6",
                "code" : "MomBy6",
                "bindingField" : "momBy6",
                "bindingPath" : "momBy6",
                "originalId" : "bec7fb05-4029-441f-828e-3a93ee6448ab",
                "label" : "momBy6"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "备用字段7",
                "id" : "a5d8414a-7921-452e-bfac-ce32e3434f4d",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "path" : "MomBy7",
                "code" : "MomBy7",
                "bindingField" : "momBy7",
                "bindingPath" : "momBy7",
                "originalId" : "a5d8414a-7921-452e-bfac-ce32e3434f4d",
                "label" : "momBy7"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "备用字段8",
                "id" : "9b0480a3-6fc5-4dee-b663-94fcfec7ec3e",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "path" : "MomBy8",
                "code" : "MomBy8",
                "bindingField" : "momBy8",
                "bindingPath" : "momBy8",
                "originalId" : "9b0480a3-6fc5-4dee-b663-94fcfec7ec3e",
                "label" : "momBy8"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "备用字段9",
                "id" : "6ad7d3fa-c978-4818-a911-3488891b97a8",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "path" : "MomBy9",
                "code" : "MomBy9",
                "bindingField" : "momBy9",
                "bindingPath" : "momBy9",
                "originalId" : "6ad7d3fa-c978-4818-a911-3488891b97a8",
                "label" : "momBy9"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "备用字段10",
                "id" : "35d4e29a-3df0-4cf5-9bd2-d6bd5f946c7c",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "path" : "MomBy10",
                "code" : "MomBy10",
                "bindingField" : "momBy10",
                "bindingPath" : "momBy10",
                "originalId" : "35d4e29a-3df0-4cf5-9bd2-d6bd5f946c7c",
                "label" : "momBy10"
              }, {
                "$type" : "ComplexField",
                "name" : "数据新增和更新的人和时间",
                "id" : "3012f3f4-4ad8-4d68-a03b-c1d411461eb8",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "AdministrativeInfo3012",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "创建人",
                    "id" : "3012f3f4-cbd0-415b-b9b5-2dd85c02e3d8",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 256,
                      "name" : "String"
                    },
                    "path" : "MomCreateEdit.CreatedBy",
                    "code" : "CreatedBy",
                    "bindingField" : "momCreateEdit_CreatedBy",
                    "bindingPath" : "momCreateEdit.createdBy",
                    "originalId" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8",
                    "label" : "createdBy"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "name" : "创建时间",
                    "id" : "3012f3f4-1961-459e-8e08-c613ea144d1c",
                    "type" : {
                      "$type" : "DateTimeType",
                      "displayName" : "日期时间",
                      "name" : "DateTime"
                    },
                    "path" : "MomCreateEdit.CreatedOn",
                    "code" : "CreatedOn",
                    "bindingField" : "momCreateEdit_CreatedOn",
                    "bindingPath" : "momCreateEdit.createdOn",
                    "originalId" : "c4b07f76-1961-459e-8e08-c613ea144d1c",
                    "label" : "createdOn"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "最后修改人",
                    "id" : "3012f3f4-db7d-4441-a911-2d11ca7e8a44",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 256,
                      "name" : "String"
                    },
                    "path" : "MomCreateEdit.LastChangedBy",
                    "code" : "LastChangedBy",
                    "bindingField" : "momCreateEdit_LastChangedBy",
                    "bindingPath" : "momCreateEdit.lastChangedBy",
                    "originalId" : "980fa808-db7d-4441-a911-2d11ca7e8a44",
                    "label" : "lastChangedBy"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "name" : "最后修改时间",
                    "id" : "3012f3f4-495b-4f29-a8fa-30644dd72fe6",
                    "type" : {
                      "$type" : "DateTimeType",
                      "displayName" : "日期时间",
                      "name" : "DateTime"
                    },
                    "path" : "MomCreateEdit.LastChangedOn",
                    "code" : "LastChangedOn",
                    "bindingField" : "momCreateEdit_LastChangedOn",
                    "bindingPath" : "momCreateEdit.lastChangedOn",
                    "originalId" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6",
                    "label" : "lastChangedOn"
                  } ],
                  "displayName" : "更新信息"
                },
                "path" : "MomCreateEdit",
                "code" : "MomCreateEdit",
                "bindingField" : "momCreateEdit",
                "bindingPath" : "momCreateEdit",
                "originalId" : "3012f3f4-4ad8-4d68-a03b-c1d411461eb8",
                "label" : "momCreateEdit"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "是否弃用(0:否，1: 是)",
                "id" : "a3e1ca0b-8a36-48f4-83eb-1df611064978",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "path" : "MomlsAbandon",
                "code" : "MomlsAbandon",
                "bindingField" : "momlsAbandon",
                "bindingPath" : "momlsAbandon",
                "originalId" : "a3e1ca0b-8a36-48f4-83eb-1df611064978",
                "label" : "momlsAbandon"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "CheckBox"
                },
                "name" : "数据状态(0:有效，1:无效)",
                "id" : "733b3c14-59ae-4f5c-8ca9-9f40ceabaeb6",
                "type" : {
                  "$type" : "BooleanType",
                  "displayName" : "布尔",
                  "name" : "Boolean"
                },
                "path" : "MomDataState",
                "code" : "MomDataState",
                "bindingField" : "momDataState",
                "bindingPath" : "momDataState",
                "originalId" : "733b3c14-59ae-4f5c-8ca9-9f40ceabaeb6",
                "label" : "momDataState"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "数据所属车间",
                "id" : "8516a0cd-9e72-4089-93b8-2c278e652048",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "path" : "Workshopld",
                "code" : "Workshopld",
                "bindingField" : "workshopld",
                "bindingPath" : "workshopld",
                "originalId" : "8516a0cd-9e72-4089-93b8-2c278e652048",
                "label" : "workshopld"
              }, {
                "$type" : "ComplexField",
                "name" : "仓库id",
                "id" : "178ee1c5-1fd7-4d43-a95e-7c0c5dee2469",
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
                    "name" : "仓库id",
                    "id" : "f990b703-8368-4675-a009-c1c9e052174e",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomWarehouseId.MomWarehouseId",
                    "code" : "MomWarehouseId",
                    "bindingField" : "momWarehouseId",
                    "bindingPath" : "momWarehouseId.momWarehouseId",
                    "originalId" : "f990b703-8368-4675-a009-c1c9e052174e",
                    "label" : "momWarehouseId"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "仓库名称",
                    "id" : "b6265993-ed95-4021-bb99-5e54723bc345",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 100,
                      "name" : "String"
                    },
                    "path" : "MomWarehouseId.MomWarehouse_MomWarehouseName",
                    "code" : "MomWarehouseName",
                    "bindingField" : "momWarehouseId_MomWarehouse_MomWarehouseName",
                    "bindingPath" : "momWarehouseId.momWarehouse_MomWarehouseName",
                    "originalId" : "b6265993-ed95-4021-bb99-5e54723bc345",
                    "label" : "momWarehouse_MomWarehouseName"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "仓库编码",
                    "id" : "be7d8dd7-c0f7-4fa0-be35-481547619294",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 30,
                      "name" : "String"
                    },
                    "path" : "MomWarehouseId.MomWarehouse_MomWarehouseCode",
                    "code" : "MomWarehouseCode",
                    "bindingField" : "momWarehouseId_MomWarehouse_MomWarehouseCode",
                    "bindingPath" : "momWarehouseId.momWarehouse_MomWarehouseCode",
                    "originalId" : "be7d8dd7-c0f7-4fa0-be35-481547619294",
                    "label" : "momWarehouse_MomWarehouseCode"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "仓库负责人",
                    "id" : "b96951d9-7858-498b-82f5-110efe8c56a8",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 100,
                      "name" : "String"
                    },
                    "path" : "MomWarehouseId.MomWarehouse_MomWarehouseHead",
                    "code" : "MomWarehouseHead",
                    "bindingField" : "momWarehouseId_MomWarehouse_MomWarehouseHead",
                    "bindingPath" : "momWarehouseId.momWarehouse_MomWarehouseHead",
                    "originalId" : "b96951d9-7858-498b-82f5-110efe8c56a8",
                    "label" : "momWarehouse_MomWarehouseHead"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "所属工厂",
                    "id" : "51d78e90-6d71-44fb-8a82-6509c99a8785",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 100,
                      "name" : "String"
                    },
                    "path" : "MomWarehouseId.MomWarehouse_MomAffiliatedFactory",
                    "code" : "MomAffiliatedFactory",
                    "bindingField" : "momWarehouseId_MomWarehouse_MomAffiliatedFactory",
                    "bindingPath" : "momWarehouseId.momWarehouse_MomAffiliatedFactory",
                    "originalId" : "51d78e90-6d71-44fb-8a82-6509c99a8785",
                    "label" : "momWarehouse_MomAffiliatedFactory"
                  } ],
                  "primary" : "momWarehouseId",
                  "entities" : [ ],
                  "displayName" : "仓库信息",
                  "name" : "DGMOMGLLJJCKGLCKXXF990"
                },
                "path" : "MomWarehouseId",
                "code" : "MomWarehouseId",
                "bindingField" : "momWarehouseId",
                "bindingPath" : "momWarehouseId",
                "originalId" : "178ee1c5-1fd7-4d43-a95e-7c0c5dee2469",
                "label" : "momWarehouseId"
              }, {
                "$type" : "ComplexField",
                "name" : "库区id",
                "id" : "68cae93b-2cf2-456f-9f43-86dd620ccb69",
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
                    "name" : "库区id",
                    "id" : "927b8e43-bbf5-44c7-b26d-0db3d279f4c0",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomReservoirAreaId.MomReservoirAreaId",
                    "code" : "MomReservoirAreaId",
                    "bindingField" : "momReservoirAreaId",
                    "bindingPath" : "momReservoirAreaId.momReservoirAreaId",
                    "originalId" : "927b8e43-bbf5-44c7-b26d-0db3d279f4c0",
                    "label" : "momReservoirAreaId"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "库区编码",
                    "id" : "fcf55aef-bec9-4221-a574-6e23709a6651",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 30,
                      "name" : "String"
                    },
                    "path" : "MomReservoirAreaId.MomReservoirAreaId_MomReservoirAreaCode",
                    "code" : "MomReservoirAreaCode",
                    "bindingField" : "momReservoirAreaId_MomReservoirAreaId_MomReservoirAreaCode",
                    "bindingPath" : "momReservoirAreaId.momReservoirAreaId_MomReservoirAreaCode",
                    "originalId" : "fcf55aef-bec9-4221-a574-6e23709a6651",
                    "label" : "momReservoirAreaId_MomReservoirAreaCode"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "库区名称",
                    "id" : "4b0ca5cc-399c-4478-a222-95a6fbe3d378",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 99,
                      "name" : "String"
                    },
                    "path" : "MomReservoirAreaId.MomReservoirAreaId_MomReservoirAreaName",
                    "code" : "MomReservoirAreaName",
                    "bindingField" : "momReservoirAreaId_MomReservoirAreaId_MomReservoirAreaName",
                    "bindingPath" : "momReservoirAreaId.momReservoirAreaId_MomReservoirAreaName",
                    "originalId" : "4b0ca5cc-399c-4478-a222-95a6fbe3d378",
                    "label" : "momReservoirAreaId_MomReservoirAreaName"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "EnumField"
                    },
                    "name" : "库区类型",
                    "id" : "0c5dc2bc-c01d-4784-87c5-9d3c1638afdb",
                    "type" : {
                      "$type" : "EnumType",
                      "displayName" : "枚举",
                      "name" : "Enum",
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
                      }
                    },
                    "path" : "MomReservoirAreaId.MomReservoirAreaId_MomReservoirAreaType",
                    "code" : "MomReservoirAreaType",
                    "bindingField" : "momReservoirAreaId_MomReservoirAreaId_MomReservoirAreaType",
                    "bindingPath" : "momReservoirAreaId.momReservoirAreaId_MomReservoirAreaType",
                    "originalId" : "0c5dc2bc-c01d-4784-87c5-9d3c1638afdb",
                    "label" : "momReservoirAreaId_MomReservoirAreaType"
                  } ],
                  "primary" : "momReservoirAreaId",
                  "entities" : [ ],
                  "displayName" : "库区信息",
                  "name" : "DGMOMGLLJJCKGLKQXX927b"
                },
                "path" : "MomReservoirAreaId",
                "code" : "MomReservoirAreaId",
                "bindingField" : "momReservoirAreaId",
                "bindingPath" : "momReservoirAreaId",
                "originalId" : "68cae93b-2cf2-456f-9f43-86dd620ccb69",
                "label" : "momReservoirAreaId"
              }, {
                "$type" : "ComplexField",
                "name" : "物料信息id",
                "id" : "8445b688-61ae-4c02-bcb1-7686c227a3ef",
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
                    "name" : "物料信息id",
                    "id" : "cc90cf0f-3662-484b-b794-ff9677b15c8e",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomMaterialId.MomMaterialId",
                    "code" : "MomMaterialId",
                    "bindingField" : "momMaterialId",
                    "bindingPath" : "momMaterialId.momMaterialId",
                    "originalId" : "cc90cf0f-3662-484b-b794-ff9677b15c8e",
                    "label" : "momMaterialId"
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
                    "id" : "4825534c-00b1-44bc-8d94-19f744f34a99",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 99,
                      "name" : "String"
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomMaterialCode",
                    "code" : "MomMaterialCode",
                    "bindingField" : "momMaterialId_MomMaterialId_MomMaterialCode",
                    "bindingPath" : "momMaterialId.momMaterialId_MomMaterialCode",
                    "originalId" : "4825534c-00b1-44bc-8d94-19f744f34a99",
                    "label" : "momMaterialId_MomMaterialCode"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "物料名称",
                    "id" : "72523a75-ffe4-4043-a169-2995daf5cbeb",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 99,
                      "name" : "String"
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomMaterialName",
                    "code" : "MomMaterialName",
                    "bindingField" : "momMaterialId_MomMaterialId_MomMaterialName",
                    "bindingPath" : "momMaterialId.momMaterialId_MomMaterialName",
                    "originalId" : "72523a75-ffe4-4043-a169-2995daf5cbeb",
                    "label" : "momMaterialId_MomMaterialName"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "规格",
                    "id" : "8a886b6e-4b62-4b2e-b5db-3812726f5ed5",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 99,
                      "name" : "String"
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomSpecifications",
                    "code" : "MomSpecifications",
                    "bindingField" : "momMaterialId_MomMaterialId_MomSpecifications",
                    "bindingPath" : "momMaterialId.momMaterialId_MomSpecifications",
                    "originalId" : "8a886b6e-4b62-4b2e-b5db-3812726f5ed5",
                    "label" : "momMaterialId_MomSpecifications"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "牌号",
                    "id" : "2aae92ff-7dc0-4f1b-848c-c93f66b75843",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 99,
                      "name" : "String"
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomMark",
                    "code" : "MomMark",
                    "bindingField" : "momMaterialId_MomMaterialId_MomMark",
                    "bindingPath" : "momMaterialId.momMaterialId_MomMark",
                    "originalId" : "2aae92ff-7dc0-4f1b-848c-c93f66b75843",
                    "label" : "momMaterialId_MomMark"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "name" : "有效期",
                    "id" : "63a598ef-0074-4e71-ba4c-ff0afe97ffb8",
                    "type" : {
                      "$type" : "DateTimeType",
                      "displayName" : "日期时间",
                      "name" : "DateTime"
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomPeriodValidity",
                    "code" : "MomPeriodValidity",
                    "bindingField" : "momMaterialId_MomMaterialId_MomPeriodValidity",
                    "bindingPath" : "momMaterialId.momMaterialId_MomPeriodValidity",
                    "originalId" : "63a598ef-0074-4e71-ba4c-ff0afe97ffb8",
                    "label" : "momMaterialId_MomPeriodValidity"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "单位",
                    "id" : "b8115420-c02f-4de6-a1d6-35221a38b34c",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomUnit",
                    "code" : "MomUnit",
                    "bindingField" : "momMaterialId_MomMaterialId_MomUnit",
                    "bindingPath" : "momMaterialId.momMaterialId_MomUnit",
                    "originalId" : "b8115420-c02f-4de6-a1d6-35221a38b34c",
                    "label" : "momMaterialId_MomUnit"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "name" : "数量",
                    "id" : "d9b15606-348e-4793-a032-84994a52511a",
                    "type" : {
                      "$type" : "NumericType",
                      "displayName" : "数字",
                      "length" : 0,
                      "name" : "Number",
                      "precision" : 0
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomQuantity",
                    "code" : "MomQuantity",
                    "bindingField" : "momMaterialId_MomMaterialId_MomQuantity",
                    "bindingPath" : "momMaterialId.momMaterialId_MomQuantity",
                    "originalId" : "d9b15606-348e-4793-a032-84994a52511a",
                    "label" : "momMaterialId_MomQuantity"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "name" : "超期时间",
                    "id" : "ad581873-60a4-4fd7-a011-9fb2469c6779",
                    "type" : {
                      "$type" : "DateTimeType",
                      "displayName" : "日期时间",
                      "name" : "DateTime"
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomOverdueTime",
                    "code" : "MomOverdueTime",
                    "bindingField" : "momMaterialId_MomMaterialId_MomOverdueTime",
                    "bindingPath" : "momMaterialId.momMaterialId_MomOverdueTime",
                    "originalId" : "ad581873-60a4-4fd7-a011-9fb2469c6779",
                    "label" : "momMaterialId_MomOverdueTime"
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
                    "id" : "ec2874d2-9a4e-436f-9e6c-afff6c6d8069",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomJobNumber",
                    "code" : "MomJobNumber",
                    "bindingField" : "momMaterialId_MomMaterialId_MomJobNumber",
                    "bindingPath" : "momMaterialId.momMaterialId_MomJobNumber",
                    "originalId" : "ec2874d2-9a4e-436f-9e6c-afff6c6d8069",
                    "label" : "momMaterialId_MomJobNumber"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "检验编码",
                    "id" : "06f1ec04-4512-449c-9685-415b2d31bcda",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomInspectionCode",
                    "code" : "MomInspectionCode",
                    "bindingField" : "momMaterialId_MomMaterialId_MomInspectionCode",
                    "bindingPath" : "momMaterialId.momMaterialId_MomInspectionCode",
                    "originalId" : "06f1ec04-4512-449c-9685-415b2d31bcda",
                    "label" : "momMaterialId_MomInspectionCode"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "name" : "发放时间",
                    "id" : "992edbc9-f36c-490d-9b00-44d4052ff997",
                    "type" : {
                      "$type" : "DateTimeType",
                      "displayName" : "日期时间",
                      "name" : "DateTime"
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomDistributionTime",
                    "code" : "MomDistributionTime",
                    "bindingField" : "momMaterialId_MomMaterialId_MomDistributionTime",
                    "bindingPath" : "momMaterialId.momMaterialId_MomDistributionTime",
                    "originalId" : "992edbc9-f36c-490d-9b00-44d4052ff997",
                    "label" : "momMaterialId_MomDistributionTime"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "name" : "库存上限",
                    "id" : "ce7c241f-0637-435c-b3cf-cb3138ea9e85",
                    "type" : {
                      "$type" : "NumericType",
                      "displayName" : "数字",
                      "length" : 0,
                      "name" : "Number",
                      "precision" : 0
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomInventoryUpperLimit",
                    "code" : "MomInventoryUpperLimit",
                    "bindingField" : "momMaterialId_MomMaterialId_MomInventoryUpperLimit",
                    "bindingPath" : "momMaterialId.momMaterialId_MomInventoryUpperLimit",
                    "originalId" : "ce7c241f-0637-435c-b3cf-cb3138ea9e85",
                    "label" : "momMaterialId_MomInventoryUpperLimit"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "name" : "库存下限",
                    "id" : "27ab5bf3-bf74-4917-a04c-bafdc5a9ba61",
                    "type" : {
                      "$type" : "NumericType",
                      "displayName" : "数字",
                      "length" : 0,
                      "name" : "Number",
                      "precision" : 0
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomInventoryLowerLimit",
                    "code" : "MomInventoryLowerLimit",
                    "bindingField" : "momMaterialId_MomMaterialId_MomInventoryLowerLimit",
                    "bindingPath" : "momMaterialId.momMaterialId_MomInventoryLowerLimit",
                    "originalId" : "27ab5bf3-bf74-4917-a04c-bafdc5a9ba61",
                    "label" : "momMaterialId_MomInventoryLowerLimit"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "name" : "标准烘焙时间",
                    "id" : "5be89651-ff5d-4374-a50a-3df8aa6dde9a",
                    "type" : {
                      "$type" : "NumericType",
                      "displayName" : "数字",
                      "length" : 0,
                      "name" : "Number",
                      "precision" : 0
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomStandardBakingTime",
                    "code" : "MomStandardBakingTime",
                    "bindingField" : "momMaterialId_MomMaterialId_MomStandardBakingTime",
                    "bindingPath" : "momMaterialId.momMaterialId_MomStandardBakingTime",
                    "originalId" : "5be89651-ff5d-4374-a50a-3df8aa6dde9a",
                    "label" : "momMaterialId_MomStandardBakingTime"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "name" : "烘焙时间上限",
                    "id" : "e68a9e51-dfcb-4239-98f7-517cfdc4bc64",
                    "type" : {
                      "$type" : "NumericType",
                      "displayName" : "数字",
                      "length" : 0,
                      "name" : "Number",
                      "precision" : 0
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomBakingTimeUpperLimit",
                    "code" : "MomBakingTimeUpperLimit",
                    "bindingField" : "momMaterialId_MomMaterialId_MomBakingTimeUpperLimit",
                    "bindingPath" : "momMaterialId.momMaterialId_MomBakingTimeUpperLimit",
                    "originalId" : "e68a9e51-dfcb-4239-98f7-517cfdc4bc64",
                    "label" : "momMaterialId_MomBakingTimeUpperLimit"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "name" : "烘焙时间下限",
                    "id" : "c3a0242e-56ea-40f2-ad56-e266c71eb27f",
                    "type" : {
                      "$type" : "NumericType",
                      "displayName" : "数字",
                      "length" : 0,
                      "name" : "Number",
                      "precision" : 0
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomBakingTimeLowerLimit",
                    "code" : "MomBakingTimeLowerLimit",
                    "bindingField" : "momMaterialId_MomMaterialId_MomBakingTimeLowerLimit",
                    "bindingPath" : "momMaterialId.momMaterialId_MomBakingTimeLowerLimit",
                    "originalId" : "c3a0242e-56ea-40f2-ad56-e266c71eb27f",
                    "label" : "momMaterialId_MomBakingTimeLowerLimit"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "name" : "标准烘焙温度",
                    "id" : "d508e70f-4feb-4dfa-857d-1395b52087e1",
                    "type" : {
                      "$type" : "NumericType",
                      "displayName" : "数字",
                      "length" : 0,
                      "name" : "Number",
                      "precision" : 0
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomStandardBakingTemp",
                    "code" : "MomStandardBakingTemp",
                    "bindingField" : "momMaterialId_MomMaterialId_MomStandardBakingTemp",
                    "bindingPath" : "momMaterialId.momMaterialId_MomStandardBakingTemp",
                    "originalId" : "d508e70f-4feb-4dfa-857d-1395b52087e1",
                    "label" : "momMaterialId_MomStandardBakingTemp"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "name" : "烘焙温度上限",
                    "id" : "7671d978-6c25-4a8e-87cf-74a2e6b1705e",
                    "type" : {
                      "$type" : "NumericType",
                      "displayName" : "数字",
                      "length" : 0,
                      "name" : "Number",
                      "precision" : 0
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomUpperLimitOfBakingTemp",
                    "code" : "MomUpperLimitOfBakingTemp",
                    "bindingField" : "momMaterialId_MomMaterialId_MomUpperLimitOfBakingTemp",
                    "bindingPath" : "momMaterialId.momMaterialId_MomUpperLimitOfBakingTemp",
                    "originalId" : "7671d978-6c25-4a8e-87cf-74a2e6b1705e",
                    "label" : "momMaterialId_MomUpperLimitOfBakingTemp"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "name" : "烘焙温度下限",
                    "id" : "a4e21d82-dcae-424d-b91d-ffadf3b2d458",
                    "type" : {
                      "$type" : "NumericType",
                      "displayName" : "数字",
                      "length" : 0,
                      "name" : "Number",
                      "precision" : 0
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomLowerLimitOfBakingTemp",
                    "code" : "MomLowerLimitOfBakingTemp",
                    "bindingField" : "momMaterialId_MomMaterialId_MomLowerLimitOfBakingTemp",
                    "bindingPath" : "momMaterialId.momMaterialId_MomLowerLimitOfBakingTemp",
                    "originalId" : "a4e21d82-dcae-424d-b91d-ffadf3b2d458",
                    "label" : "momMaterialId_MomLowerLimitOfBakingTemp"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "name" : "常规最大烘焙次数",
                    "id" : "20867571-f8a9-4f42-842d-fc8e48b5823e",
                    "type" : {
                      "$type" : "NumericType",
                      "displayName" : "数字",
                      "length" : 0,
                      "name" : "Number",
                      "precision" : 0
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomRegularMaximumBakingTimes",
                    "code" : "MomRegularMaximumBakingTimes",
                    "bindingField" : "momMaterialId_MomMaterialId_MomRegularMaximumBakingTimes",
                    "bindingPath" : "momMaterialId.momMaterialId_MomRegularMaximumBakingTimes",
                    "originalId" : "20867571-f8a9-4f42-842d-fc8e48b5823e",
                    "label" : "momMaterialId_MomRegularMaximumBakingTimes"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "EnumField"
                    },
                    "name" : "是否核电",
                    "id" : "d87ca976-5203-40bf-a214-83480e687a09",
                    "type" : {
                      "$type" : "EnumType",
                      "displayName" : "枚举",
                      "name" : "Enum",
                      "enumValues" : [ {
                        "name" : "否",
                        "value" : "0"
                      }, {
                        "name" : "是",
                        "value" : "1"
                      } ],
                      "valueType" : {
                        "$type" : "StringType",
                        "displayName" : "字符串",
                        "length" : 36,
                        "name" : "String"
                      }
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomIsNuclearPower",
                    "code" : "MomIsNuclearPower",
                    "bindingField" : "momMaterialId_MomMaterialId_MomIsNuclearPower",
                    "bindingPath" : "momMaterialId.momMaterialId_MomIsNuclearPower",
                    "originalId" : "d87ca976-5203-40bf-a214-83480e687a09",
                    "label" : "momMaterialId_MomIsNuclearPower"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "name" : "核电最大烘焙次数",
                    "id" : "67ccbc80-1dee-471c-b019-76d12491c43a",
                    "type" : {
                      "$type" : "NumericType",
                      "displayName" : "数字",
                      "length" : 0,
                      "name" : "Number",
                      "precision" : 0
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomNuclearPowerMaxBakingTimes",
                    "code" : "MomNuclearPowerMaxBakingTimes",
                    "bindingField" : "momMaterialId_MomMaterialId_MomNuclearPowerMaxBakingTimes",
                    "bindingPath" : "momMaterialId.momMaterialId_MomNuclearPowerMaxBakingTimes",
                    "originalId" : "67ccbc80-1dee-471c-b019-76d12491c43a",
                    "label" : "momMaterialId_MomNuclearPowerMaxBakingTimes"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "name" : "出库时长限制",
                    "id" : "02a146eb-3584-4c77-8940-ffbab4ee142e",
                    "type" : {
                      "$type" : "NumericType",
                      "displayName" : "数字",
                      "length" : 0,
                      "name" : "Number",
                      "precision" : 0
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomOutboundTimeLimit",
                    "code" : "MomOutboundTimeLimit",
                    "bindingField" : "momMaterialId_MomMaterialId_MomOutboundTimeLimit",
                    "bindingPath" : "momMaterialId.momMaterialId_MomOutboundTimeLimit",
                    "originalId" : "02a146eb-3584-4c77-8940-ffbab4ee142e",
                    "label" : "momMaterialId_MomOutboundTimeLimit"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "EnumField"
                    },
                    "name" : "是否专用",
                    "id" : "54ef321a-870a-4252-a717-7f7c2fd0eaae",
                    "type" : {
                      "$type" : "EnumType",
                      "displayName" : "枚举",
                      "name" : "Enum",
                      "enumValues" : [ {
                        "name" : "否",
                        "value" : "0"
                      }, {
                        "name" : "是",
                        "value" : "1"
                      } ],
                      "valueType" : {
                        "$type" : "StringType",
                        "displayName" : "字符串",
                        "length" : 36,
                        "name" : "String"
                      }
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomIsSpecialUse",
                    "code" : "MomIsSpecialUse",
                    "bindingField" : "momMaterialId_MomMaterialId_MomIsSpecialUse",
                    "bindingPath" : "momMaterialId.momMaterialId_MomIsSpecialUse",
                    "originalId" : "54ef321a-870a-4252-a717-7f7c2fd0eaae",
                    "label" : "momMaterialId_MomIsSpecialUse"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "MultiTextBox"
                    },
                    "name" : "备注",
                    "id" : "27fef8f1-644a-4dc9-aa12-92f628e58e5c",
                    "type" : {
                      "$type" : "TextType",
                      "displayName" : "文本",
                      "length" : 0,
                      "name" : "Text"
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomNotes",
                    "code" : "MomNotes",
                    "bindingField" : "momMaterialId_MomMaterialId_MomNotes",
                    "bindingPath" : "momMaterialId.momMaterialId_MomNotes",
                    "originalId" : "27fef8f1-644a-4dc9-aa12-92f628e58e5c",
                    "label" : "momMaterialId_MomNotes"
                  } ],
                  "primary" : "momMaterialId",
                  "entities" : [ ],
                  "displayName" : "基础数据维护",
                  "name" : "DGMOMGLLJJCKGLJCSJWHCC90"
                },
                "path" : "MomMaterialId",
                "code" : "MomMaterialId",
                "bindingField" : "momMaterialId",
                "bindingPath" : "momMaterialId",
                "originalId" : "8445b688-61ae-4c02-bcb1-7686c227a3ef",
                "label" : "momMaterialId"
              }, {
                "$type" : "ComplexField",
                "name" : "货位id",
                "id" : "4b814154-7b67-440a-a74b-eeef17b4c074",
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
                    "name" : "货位id",
                    "id" : "8b5b88a3-097c-4876-86df-ff20ca71c498",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomGoodsAllocationId.MomGoodsAllocationId",
                    "code" : "MomGoodsAllocationId",
                    "bindingField" : "momGoodsAllocationId",
                    "bindingPath" : "momGoodsAllocationId.momGoodsAllocationId",
                    "originalId" : "8b5b88a3-097c-4876-86df-ff20ca71c498",
                    "label" : "momGoodsAllocationId"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "货位",
                    "id" : "403bf76b-b5aa-472d-8efb-b339568add59",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 99,
                      "name" : "String"
                    },
                    "path" : "MomGoodsAllocationId.MomGoodsAllocation_MomGoodsAllocation",
                    "code" : "MomGoodsAllocation",
                    "bindingField" : "momGoodsAllocationId_MomGoodsAllocation_MomGoodsAllocation",
                    "bindingPath" : "momGoodsAllocationId.momGoodsAllocation_MomGoodsAllocation",
                    "originalId" : "403bf76b-b5aa-472d-8efb-b339568add59",
                    "label" : "momGoodsAllocation_MomGoodsAllocation"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "editor" : {
                      "$type" : "MultiTextBox"
                    },
                    "name" : "备注",
                    "id" : "0c0046e9-8855-47ee-9963-88a8756c3cf9",
                    "type" : {
                      "$type" : "TextType",
                      "displayName" : "文本",
                      "length" : 0,
                      "name" : "Text"
                    },
                    "path" : "MomGoodsAllocationId.MomGoodsAllocation_MomNotes",
                    "code" : "MomNotes",
                    "bindingField" : "momGoodsAllocationId_MomGoodsAllocation_MomNotes",
                    "bindingPath" : "momGoodsAllocationId.momGoodsAllocation_MomNotes",
                    "originalId" : "0c0046e9-8855-47ee-9963-88a8756c3cf9",
                    "label" : "momGoodsAllocation_MomNotes"
                  } ],
                  "primary" : "momGoodsAllocationId",
                  "entities" : [ ],
                  "displayName" : "货位信息",
                  "name" : "DGMOMGLLJJCKGLHWXX8b5b"
                },
                "path" : "MomGoodsAllocationId",
                "code" : "MomGoodsAllocationId",
                "bindingField" : "momGoodsAllocationId",
                "bindingPath" : "momGoodsAllocationId",
                "originalId" : "4b814154-7b67-440a-a74b-eeef17b4c074",
                "label" : "momGoodsAllocationId"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "name" : "开始烘焙时间",
                "id" : "133e5e99-1333-476b-92ec-d1c848794440",
                "type" : {
                  "$type" : "DateTimeType",
                  "displayName" : "日期时间",
                  "name" : "DateTime"
                },
                "path" : "MomStartBakingTime",
                "code" : "MomStartBakingTime",
                "bindingField" : "momStartBakingTime",
                "bindingPath" : "momStartBakingTime",
                "originalId" : "133e5e99-1333-476b-92ec-d1c848794440",
                "label" : "momStartBakingTime"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "name" : "完成烘焙时间",
                "id" : "c08b1c9b-f4de-4dd2-9def-72576cbc629b",
                "type" : {
                  "$type" : "DateTimeType",
                  "displayName" : "日期时间",
                  "name" : "DateTime"
                },
                "path" : "MomEndBakingTime",
                "code" : "MomEndBakingTime",
                "bindingField" : "momEndBakingTime",
                "bindingPath" : "momEndBakingTime",
                "originalId" : "c08b1c9b-f4de-4dd2-9def-72576cbc629b",
                "label" : "momEndBakingTime"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "检验编码",
                "id" : "d0562b83-a464-44e0-bbd5-75ef78ee0b5f",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "path" : "MomInspectionCode",
                "code" : "MomInspectionCode",
                "bindingField" : "momInspectionCode",
                "bindingPath" : "momInspectionCode",
                "originalId" : "d0562b83-a464-44e0-bbd5-75ef78ee0b5f",
                "label" : "momInspectionCode"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "name" : "有效期",
                "id" : "5864f435-c0a0-44c0-a983-1b5f102ba141",
                "type" : {
                  "$type" : "DateTimeType",
                  "displayName" : "日期时间",
                  "name" : "DateTime"
                },
                "path" : "MomPeriodValidity",
                "code" : "MomPeriodValidity",
                "bindingField" : "momPeriodValidity",
                "bindingPath" : "momPeriodValidity",
                "originalId" : "5864f435-c0a0-44c0-a983-1b5f102ba141",
                "label" : "momPeriodValidity"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "NumericBox"
                },
                "name" : "实际最低温度",
                "id" : "a83c0638-79d7-4a34-a009-f06068f5722e",
                "type" : {
                  "$type" : "NumericType",
                  "displayName" : "数字",
                  "length" : 18,
                  "name" : "Number",
                  "precision" : 2
                },
                "path" : "MomActualMinTemp",
                "code" : "MomActualMinTemp",
                "bindingField" : "momActualMinTemp",
                "bindingPath" : "momActualMinTemp",
                "originalId" : "a83c0638-79d7-4a34-a009-f06068f5722e",
                "label" : "momActualMinTemp"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "NumericBox"
                },
                "name" : "实际最高温度",
                "id" : "b7b2dfa7-fc5c-48a1-8b66-a392e7520e06",
                "type" : {
                  "$type" : "NumericType",
                  "displayName" : "数字",
                  "length" : 18,
                  "name" : "Number",
                  "precision" : 2
                },
                "path" : "MomActualMaxTemp",
                "code" : "MomActualMaxTemp",
                "bindingField" : "momActualMaxTemp",
                "bindingPath" : "momActualMaxTemp",
                "originalId" : "b7b2dfa7-fc5c-48a1-8b66-a392e7520e06",
                "label" : "momActualMaxTemp"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "name" : "达到温度时间",
                "id" : "b757f627-4917-49e9-9fb0-37c08e6fef30",
                "type" : {
                  "$type" : "DateTimeType",
                  "displayName" : "日期时间",
                  "name" : "DateTime"
                },
                "path" : "MomReachTempTime",
                "code" : "MomReachTempTime",
                "bindingField" : "momReachTempTime",
                "bindingPath" : "momReachTempTime",
                "originalId" : "b757f627-4917-49e9-9fb0-37c08e6fef30",
                "label" : "momReachTempTime"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "NumericBox"
                },
                "name" : "烘焙次数",
                "id" : "9d45cc27-aaac-40f0-8236-10f21653fe87",
                "type" : {
                  "$type" : "NumericType",
                  "displayName" : "数字",
                  "length" : 0,
                  "name" : "Number",
                  "precision" : 0
                },
                "path" : "MomBakingCount",
                "code" : "MomBakingCount",
                "bindingField" : "momBakingCount",
                "bindingPath" : "momBakingCount",
                "originalId" : "9d45cc27-aaac-40f0-8236-10f21653fe87",
                "label" : "momBakingCount"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "EnumField"
                },
                "name" : "超期标识(0:未处理 1:已处理)",
                "id" : "b0ad2dfa-f479-49ca-9f46-c5c03cf00e62",
                "type" : {
                  "$type" : "EnumType",
                  "displayName" : "枚举",
                  "name" : "Enum",
                  "enumValues" : [ {
                    "name" : "未处理",
                    "value" : "0"
                  }, {
                    "name" : "已处理",
                    "value" : "1"
                  } ],
                  "valueType" : {
                    "$type" : "StringType",
                    "displayName" : "字符串",
                    "length" : 36,
                    "name" : "String"
                  }
                },
                "path" : "MomOverdueIdentification",
                "code" : "MomOverdueIdentification",
                "bindingField" : "momOverdueIdentification",
                "bindingPath" : "momOverdueIdentification",
                "originalId" : "b0ad2dfa-f479-49ca-9f46-c5c03cf00e62",
                "label" : "momOverdueIdentification"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "EnumField"
                },
                "name" : "是否可下发",
                "id" : "4e387131-20fa-451c-9533-bb5191c5a33c",
                "type" : {
                  "$type" : "EnumType",
                  "displayName" : "枚举",
                  "name" : "Enum",
                  "enumValues" : [ {
                    "name" : "否",
                    "value" : "0"
                  }, {
                    "name" : "是",
                    "value" : "1"
                  } ],
                  "valueType" : {
                    "$type" : "StringType",
                    "displayName" : "字符串",
                    "length" : 36,
                    "name" : "String"
                  }
                },
                "path" : "MomIsGrant",
                "code" : "MomIsGrant",
                "bindingField" : "momIsGrant",
                "bindingPath" : "momIsGrant",
                "originalId" : "4e387131-20fa-451c-9533-bb5191c5a33c",
                "label" : "momIsGrant"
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
                "id" : "fb250197-a0f7-459a-97af-151602379315",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 50,
                  "name" : "String"
                },
                "path" : "MomJobNumber",
                "code" : "MomJobNumber",
                "bindingField" : "momJobNumber",
                "bindingPath" : "momJobNumber",
                "originalId" : "fb250197-a0f7-459a-97af-151602379315",
                "label" : "momJobNumber"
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
                "id" : "98ccff9c-2e01-44e8-8735-cf6417f02dbb",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 50,
                  "name" : "String"
                },
                "path" : "MomPartNo",
                "code" : "MomPartNo",
                "bindingField" : "momPartNo",
                "bindingPath" : "momPartNo",
                "originalId" : "98ccff9c-2e01-44e8-8735-cf6417f02dbb",
                "label" : "momPartNo"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "EnumField"
                },
                "name" : "是否专用",
                "id" : "3a917f6c-d2d6-4930-b3c5-4ddd5a37b147",
                "type" : {
                  "$type" : "EnumType",
                  "displayName" : "枚举",
                  "name" : "Enum",
                  "enumValues" : [ {
                    "name" : "否",
                    "value" : "0"
                  }, {
                    "name" : "是",
                    "value" : "1"
                  } ],
                  "valueType" : {
                    "$type" : "StringType",
                    "displayName" : "字符串",
                    "length" : 36,
                    "name" : "String"
                  }
                },
                "path" : "MomIsSpecialUse",
                "code" : "MomIsSpecialUse",
                "bindingField" : "momIsSpecialUse",
                "bindingPath" : "momIsSpecialUse",
                "originalId" : "3a917f6c-d2d6-4930-b3c5-4ddd5a37b147",
                "label" : "momIsSpecialUse"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "name" : "更新时间",
                "id" : "8aab43e4-bf21-4ca1-8617-89265f1873e8",
                "type" : {
                  "$type" : "DateTimeType",
                  "displayName" : "日期时间",
                  "name" : "DateTime"
                },
                "path" : "MomUpdateTime",
                "code" : "MomUpdateTime",
                "bindingField" : "momUpdateTime",
                "bindingPath" : "momUpdateTime",
                "originalId" : "8aab43e4-bf21-4ca1-8617-89265f1873e8",
                "label" : "momUpdateTime"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "超期天数",
                "id" : "4911edb6-c4e4-4939-ad12-8d3000e62966",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "path" : "MomOverdueDays",
                "code" : "MomOverdueDays",
                "bindingField" : "momOverdueDays",
                "bindingPath" : "momOverdueDays",
                "originalId" : "4911edb6-c4e4-4939-ad12-8d3000e62966",
                "label" : "momOverdueDays"
              } ],
              "primary" : "id",
              "entities" : [ ],
              "displayName" : "库存明细",
              "name" : "DGMOMGLLJJCKGLKCMX"
            },
            "code" : "DGMOMGLLJJCKGLKCMX",
            "label" : "dgmomglljjckglkcmxs"
          } ],
          "sourceUri" : "api/dgmompt/dgmomgl/v1.0/QISCQTS_frm"
        } ],
        "states" : [ ],
        "contents" : [ ],
        "stateMachines" : [ {
          "id" : "QISCQTS_state_machine",
          "name" : "QIS超期推送记录_frm",
          "uri" : "30307acf-064f-4741-84df-b2ae739bc6cd",
          "code" : "QISCQTS_frm",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYBB.DGMOMGLHQYBB.Front"
        } ],
        "viewmodels" : [ {
          "id" : "root-viewmodel",
          "code" : "root-viewmodel",
          "name" : "库存明细",
          "fields" : [ ],
          "stateMachine" : "QISCQTS_state_machine",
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
          "name" : "库存明细",
          "fields" : [ {
            "type" : "Form",
            "id" : "b0ad2dfa-f479-49ca-9f46-c5c03cf00e62",
            "fieldName" : "momOverdueIdentification",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "change",
            "fieldSchema" : {
              "name" : "超期标识"
            }
          }, {
            "type" : "Form",
            "id" : "b6265993-ed95-4021-bb99-5e54723bc345",
            "fieldName" : "momWarehouseId_MomWarehouse_MomWarehouseName",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "4b0ca5cc-399c-4478-a222-95a6fbe3d378",
            "fieldName" : "momReservoirAreaId_MomReservoirAreaId_MomReservoirAreaName",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "403bf76b-b5aa-472d-8efb-b339568add59",
            "fieldName" : "momGoodsAllocationId_MomGoodsAllocation_MomGoodsAllocation",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "72523a75-ffe4-4043-a169-2995daf5cbeb",
            "fieldName" : "momMaterialId_MomMaterialId_MomMaterialName",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "4825534c-00b1-44bc-8d94-19f744f34a99",
            "fieldName" : "momMaterialId_MomMaterialId_MomMaterialCode",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "8a886b6e-4b62-4b2e-b5db-3812726f5ed5",
            "fieldName" : "momMaterialId_MomMaterialId_MomSpecifications",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "2aae92ff-7dc0-4f1b-848c-c93f66b75843",
            "fieldName" : "momMaterialId_MomMaterialId_MomMark",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "d0562b83-a464-44e0-bbd5-75ef78ee0b5f",
            "fieldName" : "momInspectionCode",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "5864f435-c0a0-44c0-a983-1b5f102ba141",
            "fieldName" : "momPeriodValidity",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "4911edb6-c4e4-4939-ad12-8d3000e62966",
            "fieldName" : "momOverdueDays",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "3012f3f4-495b-4f29-a8fa-30644dd72fe6",
            "fieldName" : "momCreateEdit_LastChangedOn",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "更新时间"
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
                  "id" : "4825534c-00b1-44bc-8d94-19f744f34a99",
                  "labelCode" : "MomMaterialId.MomMaterialId_MomMaterialCode",
                  "code" : "MomMaterialCode",
                  "name" : "物料编码",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "4825534c-00b1-44bc-8d94-19f744f34a99",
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
                  "id" : "72523a75-ffe4-4043-a169-2995daf5cbeb",
                  "labelCode" : "MomMaterialId.MomMaterialId_MomMaterialName",
                  "code" : "MomMaterialName",
                  "name" : "物料名称",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "72523a75-ffe4-4043-a169-2995daf5cbeb",
                    "controltype" : "text",
                    "require" : false
                  }
                }, {
                  "id" : "8a886b6e-4b62-4b2e-b5db-3812726f5ed5",
                  "labelCode" : "MomMaterialId.MomMaterialId_MomSpecifications",
                  "code" : "MomSpecifications",
                  "name" : "规格",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "8a886b6e-4b62-4b2e-b5db-3812726f5ed5",
                    "controltype" : "text",
                    "require" : false
                  }
                }, {
                  "id" : "2aae92ff-7dc0-4f1b-848c-c93f66b75843",
                  "labelCode" : "MomMaterialId.MomMaterialId_MomMark",
                  "code" : "MomMark",
                  "name" : "牌号",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "2aae92ff-7dc0-4f1b-848c-c93f66b75843",
                    "controltype" : "text",
                    "require" : false
                  }
                }, {
                  "id" : "d0562b83-a464-44e0-bbd5-75ef78ee0b5f",
                  "labelCode" : "MomInspectionCode",
                  "code" : "MomInspectionCode",
                  "name" : "检验编码",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "d0562b83-a464-44e0-bbd5-75ef78ee0b5f",
                    "controltype" : "text",
                    "require" : false
                  }
                }, {
                  "id" : "b6265993-ed95-4021-bb99-5e54723bc345",
                  "labelCode" : "MomWarehouseId.MomWarehouse_MomWarehouseName",
                  "code" : "MomWarehouseName",
                  "name" : "仓库名称",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "b6265993-ed95-4021-bb99-5e54723bc345",
                    "controltype" : "text",
                    "require" : false
                  }
                }, {
                  "id" : "b0ad2dfa-f479-49ca-9f46-c5c03cf00e62",
                  "labelCode" : "MomOverdueIdentification",
                  "code" : "MomOverdueIdentification",
                  "name" : "超期标识",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "b0ad2dfa-f479-49ca-9f46-c5c03cf00e62",
                    "controltype" : "dropdown",
                    "require" : false,
                    "valueType" : "1",
                    "enumValues" : [ {
                      "name" : "未处理",
                      "value" : "0"
                    }, {
                      "name" : "已处理",
                      "value" : "1"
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
                  "id" : "4825534c-00b1-44bc-8d94-19f744f34a99",
                  "labelCode" : "MomMaterialId.MomMaterialId_MomMaterialCode",
                  "code" : "MomMaterialCode",
                  "name" : "物料编码",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "4825534c-00b1-44bc-8d94-19f744f34a99",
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
                  "id" : "72523a75-ffe4-4043-a169-2995daf5cbeb",
                  "labelCode" : "MomMaterialId.MomMaterialId_MomMaterialName",
                  "code" : "MomMaterialName",
                  "name" : "物料名称",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "72523a75-ffe4-4043-a169-2995daf5cbeb",
                    "controltype" : "text",
                    "require" : false
                  }
                }, {
                  "id" : "8a886b6e-4b62-4b2e-b5db-3812726f5ed5",
                  "labelCode" : "MomMaterialId.MomMaterialId_MomSpecifications",
                  "code" : "MomSpecifications",
                  "name" : "规格",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "8a886b6e-4b62-4b2e-b5db-3812726f5ed5",
                    "controltype" : "text",
                    "require" : false
                  }
                }, {
                  "id" : "2aae92ff-7dc0-4f1b-848c-c93f66b75843",
                  "labelCode" : "MomMaterialId.MomMaterialId_MomMark",
                  "code" : "MomMark",
                  "name" : "牌号",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "2aae92ff-7dc0-4f1b-848c-c93f66b75843",
                    "controltype" : "text",
                    "require" : false
                  }
                }, {
                  "id" : "d0562b83-a464-44e0-bbd5-75ef78ee0b5f",
                  "labelCode" : "MomInspectionCode",
                  "code" : "MomInspectionCode",
                  "name" : "检验编码",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "d0562b83-a464-44e0-bbd5-75ef78ee0b5f",
                    "controltype" : "text",
                    "require" : false
                  }
                }, {
                  "id" : "b6265993-ed95-4021-bb99-5e54723bc345",
                  "labelCode" : "MomWarehouseId.MomWarehouse_MomWarehouseName",
                  "code" : "MomWarehouseName",
                  "name" : "仓库名称",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "b6265993-ed95-4021-bb99-5e54723bc345",
                    "controltype" : "text",
                    "require" : false
                  }
                }, {
                  "id" : "b0ad2dfa-f479-49ca-9f46-c5c03cf00e62",
                  "labelCode" : "MomOverdueIdentification",
                  "code" : "MomOverdueIdentification",
                  "name" : "超期标识",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "b0ad2dfa-f479-49ca-9f46-c5c03cf00e62",
                    "controltype" : "dropdown",
                    "require" : false,
                    "valueType" : "1",
                    "enumValues" : [ {
                      "name" : "未处理",
                      "value" : "0"
                    }, {
                      "name" : "已处理",
                      "value" : "1"
                    } ],
                    "className" : "",
                    "multiSelect" : false,
                    "panelHeight" : null,
                    "idField" : "value",
                    "textField" : "name",
                    "uri" : ""
                  }
                } ],
                "formId" : "QISCQTS",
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
                    "html" : "<span class=\"f-title-icon f-text-orna-manage\"><i class=\"f-icon f-icon-page-title-administer\"></i></span><h4 class=\"f-title-text\">{{'title'|lang:lang:'QIS超期推送记录'}}</h4>"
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
              "dataSource" : "dgmomglljjckglkcmxs",
              "fields" : [ {
                "id" : "momWarehouseId_MomWarehouse_MomWarehouseName_b6265993_fn3g",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "仓库名称",
                "binding" : {
                  "type" : "Form",
                  "path" : "momWarehouseId_MomWarehouse_MomWarehouseName",
                  "field" : "b6265993-ed95-4021-bb99-5e54723bc345",
                  "fullPath" : "MomWarehouseId.MomWarehouse_MomWarehouseName"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momWarehouseId.momWarehouse_MomWarehouseName",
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
                "id" : "momReservoirAreaId_MomReservoirAreaId_MomReservoirAreaName_4b0ca5cc_nbrp",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "库区名称",
                "binding" : {
                  "type" : "Form",
                  "path" : "momReservoirAreaId_MomReservoirAreaId_MomReservoirAreaName",
                  "field" : "4b0ca5cc-399c-4478-a222-95a6fbe3d378",
                  "fullPath" : "MomReservoirAreaId.MomReservoirAreaId_MomReservoirAreaName"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momReservoirAreaId.momReservoirAreaId_MomReservoirAreaName",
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
                "id" : "momGoodsAllocationId_MomGoodsAllocation_MomGoodsAllocation_403bf76b_afqh",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "货位",
                "binding" : {
                  "type" : "Form",
                  "path" : "momGoodsAllocationId_MomGoodsAllocation_MomGoodsAllocation",
                  "field" : "403bf76b-b5aa-472d-8efb-b339568add59",
                  "fullPath" : "MomGoodsAllocationId.MomGoodsAllocation_MomGoodsAllocation"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momGoodsAllocationId.momGoodsAllocation_MomGoodsAllocation",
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
                "id" : "momMaterialId_MomMaterialId_MomMaterialName_72523a75_aeuk",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "物料名称",
                "binding" : {
                  "type" : "Form",
                  "path" : "momMaterialId_MomMaterialId_MomMaterialName",
                  "field" : "72523a75-ffe4-4043-a169-2995daf5cbeb",
                  "fullPath" : "MomMaterialId.MomMaterialId_MomMaterialName"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momMaterialId.momMaterialId_MomMaterialName",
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
                "id" : "momMaterialId_MomMaterialId_MomMaterialCode_4825534c_o25x",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "物料编码",
                "binding" : {
                  "type" : "Form",
                  "path" : "momMaterialId_MomMaterialId_MomMaterialCode",
                  "field" : "4825534c-00b1-44bc-8d94-19f744f34a99",
                  "fullPath" : "MomMaterialId.MomMaterialId_MomMaterialCode"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momMaterialId.momMaterialId_MomMaterialCode",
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
                "id" : "momMaterialId_MomMaterialId_MomSpecifications_8a886b6e_uweg",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "规格",
                "binding" : {
                  "type" : "Form",
                  "path" : "momMaterialId_MomMaterialId_MomSpecifications",
                  "field" : "8a886b6e-4b62-4b2e-b5db-3812726f5ed5",
                  "fullPath" : "MomMaterialId.MomMaterialId_MomSpecifications"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momMaterialId.momMaterialId_MomSpecifications",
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
                "id" : "momMaterialId_MomMaterialId_MomMark_2aae92ff_q5az",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "牌号",
                "binding" : {
                  "type" : "Form",
                  "path" : "momMaterialId_MomMaterialId_MomMark",
                  "field" : "2aae92ff-7dc0-4f1b-848c-c93f66b75843",
                  "fullPath" : "MomMaterialId.MomMaterialId_MomMark"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momMaterialId.momMaterialId_MomMark",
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
                "id" : "momInspectionCode_d0562b83_bgbq",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "检验编码",
                "binding" : {
                  "type" : "Form",
                  "path" : "momInspectionCode",
                  "field" : "d0562b83-a464-44e0-bbd5-75ef78ee0b5f",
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
                "id" : "momPeriodValidity_5864f435_zgoc",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "有效期",
                "binding" : {
                  "type" : "Form",
                  "path" : "momPeriodValidity",
                  "field" : "5864f435-c0a0-44c0-a983-1b5f102ba141",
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
              }, {
                "id" : "momOverdueIdentification_b0ad2dfa_3sq2",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "超期标识",
                "captionTemplate" : null,
                "dataField" : "momOverdueIdentification",
                "dataType" : "enum",
                "binding" : {
                  "type" : "Form",
                  "path" : "momOverdueIdentification",
                  "field" : "b0ad2dfa-f479-49ca-9f46-c5c03cf00e62",
                  "fullPath" : "MomOverdueIdentification"
                },
                "enumData" : [ {
                  "name" : "未处理",
                  "value" : "0"
                }, {
                  "name" : "已处理",
                  "value" : "1"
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
                "id" : "momOverdueDays_4911edb6_vioz",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "超期天数",
                "binding" : {
                  "type" : "Form",
                  "path" : "momOverdueDays",
                  "field" : "4911edb6-c4e4-4939-ad12-8d3000e62966",
                  "fullPath" : "MomOverdueDays"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momOverdueDays",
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
                  "type" : "custom",
                  "customFormat" : "(value, rowData) => {\r\n    if (rowData.momPeriodValidity != null) {\r\n        let totalDays, diffDate;\r\n        let myDate1 = new Date(rowData.momPeriodValidity); //有效期\r\n        let myDate2 = new Date(); //当前时间\r\n        diffDate = myDate1.getTime() - myDate2.getTime();\r\n        if (diffDate>0){ \r\n            return '';\r\n        }\r\n        totalDays = Math.floor(diffDate / (1000 * 3600 * 24));\r\n        return Math.abs(totalDays);\r\n    }\r\n    return '';\r\n}"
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
                "id" : "momCreateEdit_LastChangedOn_3012f3f4_u2qs",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "更新时间",
                "binding" : {
                  "type" : "Form",
                  "path" : "momCreateEdit_LastChangedOn",
                  "field" : "3012f3f4-495b-4f29-a8fa-30644dd72fe6",
                  "fullPath" : "MomCreateEdit.LastChangedOn"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momCreateEdit.lastChangedOn",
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
        "projectName" : "bo-dgmomglhqybb-front",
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
        "metadataId" : "dc3ecf09-c414-4e7c-8440-d6c373b2ea56",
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
    "CreationDate" : null
  },
  "ExtendRule" : null,
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYBB/bo-dgmomglhqybb-front/metadata/components",
  "ExtendProperty" : "",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}