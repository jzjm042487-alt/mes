{
  "Header" : {
    "Code" : "OverdueQuerySYM",
    "Type" : "Form",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYBB.DGMOMGLHQYBB.Front",
    "CertId" : null,
    "Name" : "超期查询列表",
    "FileName" : "OverdueQuerySYM.frm",
    "BizobjectID" : "85e5e692-2f81-612c-a10f-c23e0612172b",
    "Language" : null,
    "Extendable" : false,
    "ID" : "3daf2214-ad7a-47f7-880a-3170bdf8e459",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "1fa1363a-e42f-4b37-89a6-9720eead9a04",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYBB.DGMOMGLHQYBB.Front",
      "Code" : "OverdueQuerySYM.frm",
      "Name" : "OverdueQuerySYM.frm",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "85e5e692-2f81-612c-a10f-c23e0612172b"
    }
  } ],
  "Content" : {
    "code" : null,
    "name" : null,
    "Id" : "3daf2214-ad7a-47f7-880a-3170bdf8e459",
    "Contents" : {
      "module" : {
        "id" : "OverdueQuerySYM",
        "code" : "OverdueQuerySYM",
        "name" : "超期查询列表",
        "caption" : "超期查询列表",
        "type" : "Module",
        "creator" : "sym",
        "creationDate" : "2023-11-23T03:22:26.009Z",
        "updateVersion" : "191104",
        "showTitle" : true,
        "bootstrap" : "list-template",
        "templateId" : "list-template",
        "schemas" : [ {
          "eapiId" : "71c319d7-8c3b-4a13-8f82-73aa0cec48c2",
          "eapiCode" : "OverdueQuerySYM_frm",
          "eapiName" : "超期查询列表_frm",
          "eapiNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYBB.DGMOMGLHQYBB.Front",
          "voPath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYBB/bo-dgmomglhqybb-front/metadata/components",
          "voNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYBB.DGMOMGLHQYBB.Front",
          "sourceUri" : "api/dgmompt/dgmomgl/v1.0/OverdueQuerySYM_frm",
          "entities" : [ {
            "name" : "库存明细",
            "id" : "ff8690e6-e91f-41d3-8b97-6b228aa88e49",
            "type" : {
              "$type" : "EntityType",
              "entities" : [ ],
              "fields" : [ {
                "$type" : "SimpleField",
                "readonly" : false,
                "multiLanguage" : false,
                "require" : true,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "主键",
                "id" : "3cb47a60-a3a5-417b-8c1c-9a56ae37df33",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "ID",
                "code" : "ID",
                "originalId" : "3cb47a60-a3a5-417b-8c1c-9a56ae37df33",
                "label" : "id",
                "bindingField" : "id",
                "bindingPath" : "id"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "name" : "版本",
                "id" : "bd8dd52f-132f-4f8b-9e56-2b2dfb192d09",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                },
                "path" : "Version",
                "code" : "Version",
                "originalId" : "bd8dd52f-132f-4f8b-9e56-2b2dfb192d09",
                "label" : "version",
                "bindingField" : "version",
                "bindingPath" : "version"
              }, {
                "$type" : "ComplexField",
                "name" : "出入库明细id",
                "id" : "48f2c1b4-ce9d-4acc-b04f-1daaefefa626",
                "type" : {
                  "$type" : "EntityType",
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
                    "name" : "出入库明细id",
                    "id" : "cf0d3123-0b5f-4efd-8014-0d668ca63227",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomlnOrOutBoundId.MomlnOrOutBoundId",
                    "code" : "MomlnOrOutBoundId",
                    "originalId" : "cf0d3123-0b5f-4efd-8014-0d668ca63227",
                    "label" : "momlnOrOutBoundId",
                    "bindingField" : "momlnOrOutBoundId",
                    "bindingPath" : "momlnOrOutBoundId.momlnOrOutBoundId"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "物料编码",
                    "id" : "c268e472-8ada-4e12-b22a-e37cad841b80",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 99,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomlnOrOutBoundId.MomlnOrOutBoundld_MomMaterialId_MomMaterialCode",
                    "code" : "MomMaterialCode(MomMaterialId)",
                    "originalId" : "c268e472-8ada-4e12-b22a-e37cad841b80",
                    "label" : "momlnOrOutBoundld_MomMaterialId_MomMaterialCode",
                    "bindingField" : "momlnOrOutBoundId_MomlnOrOutBoundld_MomMaterialId_MomMaterialCode",
                    "bindingPath" : "momlnOrOutBoundId.momlnOrOutBoundld_MomMaterialId_MomMaterialCode"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "物料名称",
                    "id" : "a490885b-aef0-4400-8f75-9525ef407454",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 99,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomlnOrOutBoundId.MomlnOrOutBoundld_MomMaterialId_MomMaterialName",
                    "code" : "MomMaterialName(MomMaterialId)",
                    "originalId" : "a490885b-aef0-4400-8f75-9525ef407454",
                    "label" : "momlnOrOutBoundld_MomMaterialId_MomMaterialName",
                    "bindingField" : "momlnOrOutBoundId_MomlnOrOutBoundld_MomMaterialId_MomMaterialName",
                    "bindingPath" : "momlnOrOutBoundId.momlnOrOutBoundld_MomMaterialId_MomMaterialName"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "牌号",
                    "id" : "b2acd705-6d71-4e21-b287-05bf8ecfeacb",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 99,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomlnOrOutBoundId.MomlnOrOutBoundld_MomMaterialId_MomMark",
                    "code" : "MomMark(MomMaterialId)",
                    "originalId" : "b2acd705-6d71-4e21-b287-05bf8ecfeacb",
                    "label" : "momlnOrOutBoundld_MomMaterialId_MomMark",
                    "bindingField" : "momlnOrOutBoundId_MomlnOrOutBoundld_MomMaterialId_MomMark",
                    "bindingPath" : "momlnOrOutBoundId.momlnOrOutBoundld_MomMaterialId_MomMark"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "规格",
                    "id" : "3c04db15-aac0-454b-a1e1-1a6f5c1908b1",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 99,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomlnOrOutBoundId.MomlnOrOutBoundld_MomMaterialId_MomSpecifications",
                    "code" : "MomSpecifications(MomMaterialId)",
                    "originalId" : "3c04db15-aac0-454b-a1e1-1a6f5c1908b1",
                    "label" : "momlnOrOutBoundld_MomMaterialId_MomSpecifications",
                    "bindingField" : "momlnOrOutBoundId_MomlnOrOutBoundld_MomMaterialId_MomSpecifications",
                    "bindingPath" : "momlnOrOutBoundId.momlnOrOutBoundld_MomMaterialId_MomSpecifications"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "EnumField"
                    },
                    "name" : "是否专用",
                    "id" : "9904a819-b4c3-4e13-9831-e7ae9e27215e",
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
                    "code" : "MomIsSpecialUse(MomMaterialId)",
                    "originalId" : "9904a819-b4c3-4e13-9831-e7ae9e27215e",
                    "label" : "momlnOrOutBoundld_MomMaterialId_MomIsSpecialUse",
                    "bindingField" : "momlnOrOutBoundId_MomlnOrOutBoundld_MomMaterialId_MomIsSpecialUse",
                    "bindingPath" : "momlnOrOutBoundId.momlnOrOutBoundld_MomMaterialId_MomIsSpecialUse"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "单位",
                    "id" : "a1d9f00b-f4b2-45d1-b3cd-91a5f4693766",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomlnOrOutBoundId.MomlnOrOutBoundld_MomMaterialId_MomUnit",
                    "code" : "MomUnit(MomMaterialId)",
                    "originalId" : "a1d9f00b-f4b2-45d1-b3cd-91a5f4693766",
                    "label" : "momlnOrOutBoundld_MomMaterialId_MomUnit",
                    "bindingField" : "momlnOrOutBoundId_MomlnOrOutBoundld_MomMaterialId_MomUnit",
                    "bindingPath" : "momlnOrOutBoundId.momlnOrOutBoundld_MomMaterialId_MomUnit"
                  } ],
                  "primary" : "momlnOrOutBoundId",
                  "name" : "DGMOMGLLJJCKGLSLCRKCf0d",
                  "displayName" : "申领出入库信息"
                },
                "path" : "MomlnOrOutBoundId",
                "code" : "MomlnOrOutBoundId",
                "originalId" : "48f2c1b4-ce9d-4acc-b04f-1daaefefa626",
                "label" : "momlnOrOutBoundId",
                "bindingField" : "momlnOrOutBoundId",
                "bindingPath" : "momlnOrOutBoundId"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "NumericBox"
                },
                "name" : "可用库存",
                "id" : "b746866d-39c6-4c24-a4e9-dd42e6bed4a1",
                "type" : {
                  "$type" : "NumericType",
                  "length" : 18,
                  "name" : "Number",
                  "displayName" : "数字",
                  "precision" : 2
                },
                "path" : "MomAvailableStock",
                "code" : "MomAvailableStock",
                "originalId" : "b746866d-39c6-4c24-a4e9-dd42e6bed4a1",
                "label" : "momAvailableStock",
                "bindingField" : "momAvailableStock",
                "bindingPath" : "momAvailableStock"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "NumericBox"
                },
                "name" : "待出库数量",
                "id" : "e4ed3b72-caaa-45e4-8b78-69bc91adb42c",
                "type" : {
                  "$type" : "NumericType",
                  "length" : 18,
                  "name" : "Number",
                  "displayName" : "数字",
                  "precision" : 2
                },
                "path" : "MomOutBoundQuantity",
                "code" : "MomOutBoundQuantity",
                "originalId" : "e4ed3b72-caaa-45e4-8b78-69bc91adb42c",
                "label" : "momOutBoundQuantity",
                "bindingField" : "momOutBoundQuantity",
                "bindingPath" : "momOutBoundQuantity"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "NumericBox"
                },
                "name" : "实物库存",
                "id" : "3a39e77d-2bc5-432d-ad2c-5c0451cb0438",
                "type" : {
                  "$type" : "NumericType",
                  "length" : 18,
                  "name" : "Number",
                  "displayName" : "数字",
                  "precision" : 2
                },
                "path" : "MomPhysicallnventory",
                "code" : "MomPhysicallnventory",
                "originalId" : "3a39e77d-2bc5-432d-ad2c-5c0451cb0438",
                "label" : "momPhysicallnventory",
                "bindingField" : "momPhysicallnventory",
                "bindingPath" : "momPhysicallnventory"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "NumericBox"
                },
                "name" : "可领用库存",
                "id" : "ff0b3536-d9cb-44f0-b071-d5a1aedde689",
                "type" : {
                  "$type" : "NumericType",
                  "length" : 18,
                  "name" : "Number",
                  "displayName" : "数字",
                  "precision" : 2
                },
                "path" : "MomCollectibleQuantity",
                "code" : "MomCollectibleQuantity",
                "originalId" : "ff0b3536-d9cb-44f0-b071-d5a1aedde689",
                "label" : "momCollectibleQuantity",
                "bindingField" : "momCollectibleQuantity",
                "bindingPath" : "momCollectibleQuantity"
              }, {
                "$type" : "ComplexField",
                "name" : "数据新增和更新的人和时间",
                "id" : "287d1da4-9b37-4dff-aef9-37263c817871",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "AdministrativeInfo287d",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "创建人",
                    "id" : "287d1da4-cbd0-415b-b9b5-2dd85c02e3d8",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 256,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCreateEdit.CreatedBy",
                    "code" : "CreatedBy",
                    "originalId" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8",
                    "label" : "createdBy",
                    "bindingField" : "momCreateEdit_CreatedBy",
                    "bindingPath" : "momCreateEdit.createdBy"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "name" : "创建时间",
                    "id" : "287d1da4-1961-459e-8e08-c613ea144d1c",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomCreateEdit.CreatedOn",
                    "code" : "CreatedOn",
                    "originalId" : "c4b07f76-1961-459e-8e08-c613ea144d1c",
                    "label" : "createdOn",
                    "bindingField" : "momCreateEdit_CreatedOn",
                    "bindingPath" : "momCreateEdit.createdOn"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "最后修改人",
                    "id" : "287d1da4-db7d-4441-a911-2d11ca7e8a44",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 256,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCreateEdit.LastChangedBy",
                    "code" : "LastChangedBy",
                    "originalId" : "980fa808-db7d-4441-a911-2d11ca7e8a44",
                    "label" : "lastChangedBy",
                    "bindingField" : "momCreateEdit_LastChangedBy",
                    "bindingPath" : "momCreateEdit.lastChangedBy"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "name" : "最后修改时间",
                    "id" : "287d1da4-495b-4f29-a8fa-30644dd72fe6",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomCreateEdit.LastChangedOn",
                    "code" : "LastChangedOn",
                    "originalId" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6",
                    "label" : "lastChangedOn",
                    "bindingField" : "momCreateEdit_LastChangedOn",
                    "bindingPath" : "momCreateEdit.lastChangedOn"
                  } ],
                  "displayName" : "更新信息"
                },
                "path" : "MomCreateEdit",
                "code" : "MomCreateEdit",
                "originalId" : "287d1da4-9b37-4dff-aef9-37263c817871",
                "label" : "momCreateEdit",
                "bindingField" : "momCreateEdit",
                "bindingPath" : "momCreateEdit"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "是否弃用(0:否，1: 是)",
                "id" : "b147a6e5-2a91-45a1-8163-afdf0d6e8ae8",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomlsAbandon",
                "code" : "MomlsAbandon",
                "originalId" : "b147a6e5-2a91-45a1-8163-afdf0d6e8ae8",
                "label" : "momlsAbandon",
                "bindingField" : "momlsAbandon",
                "bindingPath" : "momlsAbandon"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "CheckBox"
                },
                "name" : "数据状态(0:有效，1:无效)",
                "id" : "972806b4-4092-4eb2-b0dc-72ec54f10751",
                "type" : {
                  "$type" : "BooleanType",
                  "name" : "Boolean",
                  "displayName" : "布尔"
                },
                "path" : "MomDataState",
                "code" : "MomDataState",
                "originalId" : "972806b4-4092-4eb2-b0dc-72ec54f10751",
                "label" : "momDataState",
                "bindingField" : "momDataState",
                "bindingPath" : "momDataState"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "数据所属车间",
                "id" : "59d973b3-8c6e-49a0-9028-e5215b37023b",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "Workshopld",
                "code" : "Workshopld",
                "originalId" : "59d973b3-8c6e-49a0-9028-e5215b37023b",
                "label" : "workshopld",
                "bindingField" : "workshopld",
                "bindingPath" : "workshopld"
              }, {
                "$type" : "ComplexField",
                "name" : "仓库id",
                "id" : "2e6b6537-5f1d-40a0-a489-75bd0cf848e8",
                "type" : {
                  "$type" : "EntityType",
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
                    "name" : "仓库id",
                    "id" : "f990b703-8368-4675-a009-c1c9e052174e",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWarehouseId.MomWarehouseId",
                    "code" : "MomWarehouseId",
                    "originalId" : "f990b703-8368-4675-a009-c1c9e052174e",
                    "label" : "momWarehouseId",
                    "bindingField" : "momWarehouseId",
                    "bindingPath" : "momWarehouseId.momWarehouseId"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "仓库名称",
                    "id" : "b83f5767-52da-4cd9-9ccd-b86a0b85e1cf",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 100,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWarehouseId.MomWarehouse_MomWarehouseName",
                    "code" : "MomWarehouseName",
                    "originalId" : "b83f5767-52da-4cd9-9ccd-b86a0b85e1cf",
                    "label" : "momWarehouse_MomWarehouseName",
                    "bindingField" : "momWarehouseId_MomWarehouse_MomWarehouseName",
                    "bindingPath" : "momWarehouseId.momWarehouse_MomWarehouseName"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "仓库编码",
                    "id" : "076e429f-4b62-484f-961d-9bcbb038829d",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 30,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWarehouseId.MomWarehouse_MomWarehouseCode",
                    "code" : "MomWarehouseCode",
                    "originalId" : "076e429f-4b62-484f-961d-9bcbb038829d",
                    "label" : "momWarehouse_MomWarehouseCode",
                    "bindingField" : "momWarehouseId_MomWarehouse_MomWarehouseCode",
                    "bindingPath" : "momWarehouseId.momWarehouse_MomWarehouseCode"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "仓库负责人",
                    "id" : "01e5441b-1095-4e4c-a9cf-abb95d166068",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 100,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWarehouseId.MomWarehouse_MomWarehouseHead",
                    "code" : "MomWarehouseHead",
                    "originalId" : "01e5441b-1095-4e4c-a9cf-abb95d166068",
                    "label" : "momWarehouse_MomWarehouseHead",
                    "bindingField" : "momWarehouseId_MomWarehouse_MomWarehouseHead",
                    "bindingPath" : "momWarehouseId.momWarehouse_MomWarehouseHead"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "所属工厂",
                    "id" : "36602fb3-6d65-4a5d-891b-2b6670629e5f",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 100,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWarehouseId.MomWarehouse_MomAffiliatedFactory",
                    "code" : "MomAffiliatedFactory",
                    "originalId" : "36602fb3-6d65-4a5d-891b-2b6670629e5f",
                    "label" : "momWarehouse_MomAffiliatedFactory",
                    "bindingField" : "momWarehouseId_MomWarehouse_MomAffiliatedFactory",
                    "bindingPath" : "momWarehouseId.momWarehouse_MomAffiliatedFactory"
                  } ],
                  "primary" : "momWarehouseId",
                  "name" : "DGMOMGLLJJCKGLCKXXF990",
                  "displayName" : "仓库信息"
                },
                "path" : "MomWarehouseId",
                "code" : "MomWarehouseId",
                "originalId" : "2e6b6537-5f1d-40a0-a489-75bd0cf848e8",
                "label" : "momWarehouseId",
                "bindingField" : "momWarehouseId",
                "bindingPath" : "momWarehouseId"
              }, {
                "$type" : "ComplexField",
                "name" : "库区id",
                "id" : "3e09ed45-8887-4fa6-b229-cc4ddbfa3d75",
                "type" : {
                  "$type" : "EntityType",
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
                    "name" : "库区id",
                    "id" : "927b8e43-bbf5-44c7-b26d-0db3d279f4c0",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomReservoirAreaId.MomReservoirAreaId",
                    "code" : "MomReservoirAreaId",
                    "originalId" : "927b8e43-bbf5-44c7-b26d-0db3d279f4c0",
                    "label" : "momReservoirAreaId",
                    "bindingField" : "momReservoirAreaId",
                    "bindingPath" : "momReservoirAreaId.momReservoirAreaId"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "库区编码",
                    "id" : "14ac898a-57a9-4fa7-b449-f2cc4933126f",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 30,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomReservoirAreaId.MomReservoirArea_MomReservoirAreaCode",
                    "code" : "MomReservoirAreaCode",
                    "originalId" : "14ac898a-57a9-4fa7-b449-f2cc4933126f",
                    "label" : "momReservoirArea_MomReservoirAreaCode",
                    "bindingField" : "momReservoirAreaId_MomReservoirArea_MomReservoirAreaCode",
                    "bindingPath" : "momReservoirAreaId.momReservoirArea_MomReservoirAreaCode"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "库区名称",
                    "id" : "b0a10987-fc22-42e9-8d40-ba6e0d6c2307",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 99,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomReservoirAreaId.MomReservoirArea_MomReservoirAreaName",
                    "code" : "MomReservoirAreaName",
                    "originalId" : "b0a10987-fc22-42e9-8d40-ba6e0d6c2307",
                    "label" : "momReservoirArea_MomReservoirAreaName",
                    "bindingField" : "momReservoirAreaId_MomReservoirArea_MomReservoirAreaName",
                    "bindingPath" : "momReservoirAreaId.momReservoirArea_MomReservoirAreaName"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "EnumField"
                    },
                    "name" : "库区类型",
                    "id" : "b3c7d8c4-4ff7-409c-a96d-6c4d2df6d227",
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
                    "path" : "MomReservoirAreaId.MomReservoirArea_MomReservoirAreaType",
                    "code" : "MomReservoirAreaType",
                    "originalId" : "b3c7d8c4-4ff7-409c-a96d-6c4d2df6d227",
                    "label" : "momReservoirArea_MomReservoirAreaType",
                    "bindingField" : "momReservoirAreaId_MomReservoirArea_MomReservoirAreaType",
                    "bindingPath" : "momReservoirAreaId.momReservoirArea_MomReservoirAreaType"
                  } ],
                  "primary" : "momReservoirAreaId",
                  "name" : "DGMOMGLLJJCKGLKQXX927b",
                  "displayName" : "库区信息"
                },
                "path" : "MomReservoirAreaId",
                "code" : "MomReservoirAreaId",
                "originalId" : "3e09ed45-8887-4fa6-b229-cc4ddbfa3d75",
                "label" : "momReservoirAreaId",
                "bindingField" : "momReservoirAreaId",
                "bindingPath" : "momReservoirAreaId"
              }, {
                "$type" : "ComplexField",
                "name" : "物料信息id",
                "id" : "a9a21d9e-8225-46a4-82e4-f97e83d6730b",
                "type" : {
                  "$type" : "EntityType",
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
                    "name" : "物料信息id",
                    "id" : "cc90cf0f-3662-484b-b794-ff9677b15c8e",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomMaterialId.MomMaterialId",
                    "code" : "MomMaterialId",
                    "originalId" : "cc90cf0f-3662-484b-b794-ff9677b15c8e",
                    "label" : "momMaterialId",
                    "bindingField" : "momMaterialId",
                    "bindingPath" : "momMaterialId.momMaterialId"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "物料编码",
                    "id" : "2eb6b3a3-c25a-4eda-9522-ac16427a4d08",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 99,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomMaterialCode",
                    "code" : "MomMaterialCode",
                    "originalId" : "2eb6b3a3-c25a-4eda-9522-ac16427a4d08",
                    "label" : "momMaterialId_MomMaterialCode",
                    "bindingField" : "momMaterialId_MomMaterialId_MomMaterialCode",
                    "bindingPath" : "momMaterialId.momMaterialId_MomMaterialCode"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "物料名称",
                    "id" : "cf183cf0-224e-476e-8c4b-117f04f18c18",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 99,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomMaterialName",
                    "code" : "MomMaterialName",
                    "originalId" : "cf183cf0-224e-476e-8c4b-117f04f18c18",
                    "label" : "momMaterialId_MomMaterialName",
                    "bindingField" : "momMaterialId_MomMaterialId_MomMaterialName",
                    "bindingPath" : "momMaterialId.momMaterialId_MomMaterialName"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "规格",
                    "id" : "afdcd068-f9fe-426c-b775-0d1f88782641",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 99,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomSpecifications",
                    "code" : "MomSpecifications",
                    "originalId" : "afdcd068-f9fe-426c-b775-0d1f88782641",
                    "label" : "momMaterialId_MomSpecifications",
                    "bindingField" : "momMaterialId_MomMaterialId_MomSpecifications",
                    "bindingPath" : "momMaterialId.momMaterialId_MomSpecifications"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "牌号",
                    "id" : "a0ef7ce2-af8a-4e3a-95ef-5acc0b0341ac",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 99,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomMark",
                    "code" : "MomMark",
                    "originalId" : "a0ef7ce2-af8a-4e3a-95ef-5acc0b0341ac",
                    "label" : "momMaterialId_MomMark",
                    "bindingField" : "momMaterialId_MomMaterialId_MomMark",
                    "bindingPath" : "momMaterialId.momMaterialId_MomMark"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "name" : "有效期",
                    "id" : "86d9ed93-d929-4bdb-8d67-211e68f339c8",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomPeriodValidity",
                    "code" : "MomPeriodValidity",
                    "originalId" : "86d9ed93-d929-4bdb-8d67-211e68f339c8",
                    "label" : "momMaterialId_MomPeriodValidity",
                    "bindingField" : "momMaterialId_MomMaterialId_MomPeriodValidity",
                    "bindingPath" : "momMaterialId.momMaterialId_MomPeriodValidity"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "单位",
                    "id" : "94707e23-10f8-4497-8b4a-ffec0ebad6b5",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomUnit",
                    "code" : "MomUnit",
                    "originalId" : "94707e23-10f8-4497-8b4a-ffec0ebad6b5",
                    "label" : "momMaterialId_MomUnit",
                    "bindingField" : "momMaterialId_MomMaterialId_MomUnit",
                    "bindingPath" : "momMaterialId.momMaterialId_MomUnit"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "name" : "数量",
                    "id" : "30dcb768-008f-4985-bb5e-e434cd50ecbc",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 0,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 0
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomQuantity",
                    "code" : "MomQuantity",
                    "originalId" : "30dcb768-008f-4985-bb5e-e434cd50ecbc",
                    "label" : "momMaterialId_MomQuantity",
                    "bindingField" : "momMaterialId_MomMaterialId_MomQuantity",
                    "bindingPath" : "momMaterialId.momMaterialId_MomQuantity"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "name" : "超期时间",
                    "id" : "ee35763f-76fa-49ff-aba3-1ef18cdfadd9",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomOverdueTime",
                    "code" : "MomOverdueTime",
                    "originalId" : "ee35763f-76fa-49ff-aba3-1ef18cdfadd9",
                    "label" : "momMaterialId_MomOverdueTime",
                    "bindingField" : "momMaterialId_MomMaterialId_MomOverdueTime",
                    "bindingPath" : "momMaterialId.momMaterialId_MomOverdueTime"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "工号",
                    "id" : "069dd88a-573a-45b2-b0b9-e30dbc3704b2",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomJobNumber",
                    "code" : "MomJobNumber",
                    "originalId" : "069dd88a-573a-45b2-b0b9-e30dbc3704b2",
                    "label" : "momMaterialId_MomJobNumber",
                    "bindingField" : "momMaterialId_MomMaterialId_MomJobNumber",
                    "bindingPath" : "momMaterialId.momMaterialId_MomJobNumber"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "检验编码",
                    "id" : "f6472909-2de1-44ee-8857-0360fe8f77c6",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomInspectionCode",
                    "code" : "MomInspectionCode",
                    "originalId" : "f6472909-2de1-44ee-8857-0360fe8f77c6",
                    "label" : "momMaterialId_MomInspectionCode",
                    "bindingField" : "momMaterialId_MomMaterialId_MomInspectionCode",
                    "bindingPath" : "momMaterialId.momMaterialId_MomInspectionCode"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "name" : "发放时间",
                    "id" : "d04ec318-ad9a-4324-999a-a785f9cce56b",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomDistributionTime",
                    "code" : "MomDistributionTime",
                    "originalId" : "d04ec318-ad9a-4324-999a-a785f9cce56b",
                    "label" : "momMaterialId_MomDistributionTime",
                    "bindingField" : "momMaterialId_MomMaterialId_MomDistributionTime",
                    "bindingPath" : "momMaterialId.momMaterialId_MomDistributionTime"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "name" : "库存上限",
                    "id" : "2ea8ab8b-a08d-4496-bf36-4549b89b5a81",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 0,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 0
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomInventoryUpperLimit",
                    "code" : "MomInventoryUpperLimit",
                    "originalId" : "2ea8ab8b-a08d-4496-bf36-4549b89b5a81",
                    "label" : "momMaterialId_MomInventoryUpperLimit",
                    "bindingField" : "momMaterialId_MomMaterialId_MomInventoryUpperLimit",
                    "bindingPath" : "momMaterialId.momMaterialId_MomInventoryUpperLimit"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "name" : "库存下限",
                    "id" : "eb9ee664-9b97-480f-8714-a3fd0d012bc2",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 0,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 0
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomInventoryLowerLimit",
                    "code" : "MomInventoryLowerLimit",
                    "originalId" : "eb9ee664-9b97-480f-8714-a3fd0d012bc2",
                    "label" : "momMaterialId_MomInventoryLowerLimit",
                    "bindingField" : "momMaterialId_MomMaterialId_MomInventoryLowerLimit",
                    "bindingPath" : "momMaterialId.momMaterialId_MomInventoryLowerLimit"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "name" : "标准烘焙时间",
                    "id" : "16e9dca5-07e7-47d2-a7fc-e8a684679cbd",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 0,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 0
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomStandardBakingTime",
                    "code" : "MomStandardBakingTime",
                    "originalId" : "16e9dca5-07e7-47d2-a7fc-e8a684679cbd",
                    "label" : "momMaterialId_MomStandardBakingTime",
                    "bindingField" : "momMaterialId_MomMaterialId_MomStandardBakingTime",
                    "bindingPath" : "momMaterialId.momMaterialId_MomStandardBakingTime"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "name" : "烘焙时间上限",
                    "id" : "8f33130f-1324-41ae-a7fd-c5e0bd871629",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 0,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 0
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomBakingTimeUpperLimit",
                    "code" : "MomBakingTimeUpperLimit",
                    "originalId" : "8f33130f-1324-41ae-a7fd-c5e0bd871629",
                    "label" : "momMaterialId_MomBakingTimeUpperLimit",
                    "bindingField" : "momMaterialId_MomMaterialId_MomBakingTimeUpperLimit",
                    "bindingPath" : "momMaterialId.momMaterialId_MomBakingTimeUpperLimit"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "name" : "烘焙时间下限",
                    "id" : "1caf24ca-4ebd-4b56-b302-8b41ec8588d9",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 0,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 0
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomBakingTimeLowerLimit",
                    "code" : "MomBakingTimeLowerLimit",
                    "originalId" : "1caf24ca-4ebd-4b56-b302-8b41ec8588d9",
                    "label" : "momMaterialId_MomBakingTimeLowerLimit",
                    "bindingField" : "momMaterialId_MomMaterialId_MomBakingTimeLowerLimit",
                    "bindingPath" : "momMaterialId.momMaterialId_MomBakingTimeLowerLimit"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "name" : "标准烘焙温度",
                    "id" : "74dca8d5-1848-4328-b8eb-87d24f6ab344",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 0,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 0
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomStandardBakingTemp",
                    "code" : "MomStandardBakingTemp",
                    "originalId" : "74dca8d5-1848-4328-b8eb-87d24f6ab344",
                    "label" : "momMaterialId_MomStandardBakingTemp",
                    "bindingField" : "momMaterialId_MomMaterialId_MomStandardBakingTemp",
                    "bindingPath" : "momMaterialId.momMaterialId_MomStandardBakingTemp"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "name" : "烘焙温度上限",
                    "id" : "4ab62a45-7ce8-4aa7-9b9f-c66825becbb3",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 0,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 0
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomUpperLimitOfBakingTemp",
                    "code" : "MomUpperLimitOfBakingTemp",
                    "originalId" : "4ab62a45-7ce8-4aa7-9b9f-c66825becbb3",
                    "label" : "momMaterialId_MomUpperLimitOfBakingTemp",
                    "bindingField" : "momMaterialId_MomMaterialId_MomUpperLimitOfBakingTemp",
                    "bindingPath" : "momMaterialId.momMaterialId_MomUpperLimitOfBakingTemp"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "name" : "烘焙温度下限",
                    "id" : "4d2ded8a-5594-4983-80d5-a4f6ec0eb810",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 0,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 0
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomLowerLimitOfBakingTemp",
                    "code" : "MomLowerLimitOfBakingTemp",
                    "originalId" : "4d2ded8a-5594-4983-80d5-a4f6ec0eb810",
                    "label" : "momMaterialId_MomLowerLimitOfBakingTemp",
                    "bindingField" : "momMaterialId_MomMaterialId_MomLowerLimitOfBakingTemp",
                    "bindingPath" : "momMaterialId.momMaterialId_MomLowerLimitOfBakingTemp"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "name" : "常规最大烘焙次数",
                    "id" : "f45872c8-b2b7-4faf-95e1-dc80e3d65370",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 0,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 0
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomRegularMaximumBakingTimes",
                    "code" : "MomRegularMaximumBakingTimes",
                    "originalId" : "f45872c8-b2b7-4faf-95e1-dc80e3d65370",
                    "label" : "momMaterialId_MomRegularMaximumBakingTimes",
                    "bindingField" : "momMaterialId_MomMaterialId_MomRegularMaximumBakingTimes",
                    "bindingPath" : "momMaterialId.momMaterialId_MomRegularMaximumBakingTimes"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "EnumField"
                    },
                    "name" : "是否核电",
                    "id" : "5b172a92-84fe-48e2-8bff-ae23be702051",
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
                    "code" : "MomIsNuclearPower",
                    "originalId" : "5b172a92-84fe-48e2-8bff-ae23be702051",
                    "label" : "momMaterialId_MomIsNuclearPower",
                    "bindingField" : "momMaterialId_MomMaterialId_MomIsNuclearPower",
                    "bindingPath" : "momMaterialId.momMaterialId_MomIsNuclearPower"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "name" : "核电最大烘焙次数",
                    "id" : "41253a71-7c1a-4f7d-ba8e-7e7f08c50741",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 0,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 0
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomNuclearPowerMaxBakingTimes",
                    "code" : "MomNuclearPowerMaxBakingTimes",
                    "originalId" : "41253a71-7c1a-4f7d-ba8e-7e7f08c50741",
                    "label" : "momMaterialId_MomNuclearPowerMaxBakingTimes",
                    "bindingField" : "momMaterialId_MomMaterialId_MomNuclearPowerMaxBakingTimes",
                    "bindingPath" : "momMaterialId.momMaterialId_MomNuclearPowerMaxBakingTimes"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "name" : "出库时长限制",
                    "id" : "4b251805-d897-4666-aa00-6b73956849b5",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 0,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 0
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomOutboundTimeLimit",
                    "code" : "MomOutboundTimeLimit",
                    "originalId" : "4b251805-d897-4666-aa00-6b73956849b5",
                    "label" : "momMaterialId_MomOutboundTimeLimit",
                    "bindingField" : "momMaterialId_MomMaterialId_MomOutboundTimeLimit",
                    "bindingPath" : "momMaterialId.momMaterialId_MomOutboundTimeLimit"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "EnumField"
                    },
                    "name" : "是否专用",
                    "id" : "613d952d-5163-4f08-8c07-29b7ea31fd98",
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
                    "code" : "MomIsSpecialUse",
                    "originalId" : "613d952d-5163-4f08-8c07-29b7ea31fd98",
                    "label" : "momMaterialId_MomIsSpecialUse",
                    "bindingField" : "momMaterialId_MomMaterialId_MomIsSpecialUse",
                    "bindingPath" : "momMaterialId.momMaterialId_MomIsSpecialUse"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "MultiTextBox"
                    },
                    "name" : "备注",
                    "id" : "794ed7e1-a5b7-4a88-af95-730500f83bf8",
                    "type" : {
                      "$type" : "TextType",
                      "length" : 0,
                      "name" : "Text",
                      "displayName" : "文本"
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomNotes",
                    "code" : "MomNotes",
                    "originalId" : "794ed7e1-a5b7-4a88-af95-730500f83bf8",
                    "label" : "momMaterialId_MomNotes",
                    "bindingField" : "momMaterialId_MomMaterialId_MomNotes",
                    "bindingPath" : "momMaterialId.momMaterialId_MomNotes"
                  } ],
                  "primary" : "momMaterialId",
                  "name" : "DGMOMGLLJJCKGLJCSJWHCC90",
                  "displayName" : "基础数据维护"
                },
                "path" : "MomMaterialId",
                "code" : "MomMaterialId",
                "originalId" : "a9a21d9e-8225-46a4-82e4-f97e83d6730b",
                "label" : "momMaterialId",
                "bindingField" : "momMaterialId",
                "bindingPath" : "momMaterialId"
              }, {
                "$type" : "ComplexField",
                "name" : "货位id",
                "id" : "d86a0916-57cf-41a3-954b-fd45e218c1ee",
                "type" : {
                  "$type" : "EntityType",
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
                    "name" : "货位id",
                    "id" : "8b5b88a3-097c-4876-86df-ff20ca71c498",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomGoodsAllocationId.MomGoodsAllocationId",
                    "code" : "MomGoodsAllocationId",
                    "originalId" : "8b5b88a3-097c-4876-86df-ff20ca71c498",
                    "label" : "momGoodsAllocationId",
                    "bindingField" : "momGoodsAllocationId",
                    "bindingPath" : "momGoodsAllocationId.momGoodsAllocationId"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "name" : "货位",
                    "id" : "fff7b72b-ec18-46f4-a8c6-58bcd3530503",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 99,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomGoodsAllocationId.MomGoodsAllocation_MomGoodsAllocation",
                    "code" : "MomGoodsAllocation",
                    "originalId" : "fff7b72b-ec18-46f4-a8c6-58bcd3530503",
                    "label" : "momGoodsAllocation_MomGoodsAllocation",
                    "bindingField" : "momGoodsAllocationId_MomGoodsAllocation_MomGoodsAllocation",
                    "bindingPath" : "momGoodsAllocationId.momGoodsAllocation_MomGoodsAllocation"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "MultiTextBox"
                    },
                    "name" : "备注",
                    "id" : "1bc34a35-bd34-4e52-bd75-44626d652453",
                    "type" : {
                      "$type" : "TextType",
                      "length" : 0,
                      "name" : "Text",
                      "displayName" : "文本"
                    },
                    "path" : "MomGoodsAllocationId.MomGoodsAllocation_MomNotes",
                    "code" : "MomNotes",
                    "originalId" : "1bc34a35-bd34-4e52-bd75-44626d652453",
                    "label" : "momGoodsAllocation_MomNotes",
                    "bindingField" : "momGoodsAllocationId_MomGoodsAllocation_MomNotes",
                    "bindingPath" : "momGoodsAllocationId.momGoodsAllocation_MomNotes"
                  } ],
                  "primary" : "momGoodsAllocationId",
                  "name" : "DGMOMGLLJJCKGLHWXX8b5b",
                  "displayName" : "货位信息"
                },
                "path" : "MomGoodsAllocationId",
                "code" : "MomGoodsAllocationId",
                "originalId" : "d86a0916-57cf-41a3-954b-fd45e218c1ee",
                "label" : "momGoodsAllocationId",
                "bindingField" : "momGoodsAllocationId",
                "bindingPath" : "momGoodsAllocationId"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "name" : "开始烘焙时间",
                "id" : "d93f5dad-1510-4f18-b7cc-7eeb7d4ff1bc",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                },
                "path" : "MomStartBakingTime",
                "code" : "MomStartBakingTime",
                "originalId" : "d93f5dad-1510-4f18-b7cc-7eeb7d4ff1bc",
                "label" : "momStartBakingTime",
                "bindingField" : "momStartBakingTime",
                "bindingPath" : "momStartBakingTime"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "name" : "完成烘焙时间",
                "id" : "13f1c77c-58d1-45ad-9c1c-eb7f2ea2ecf0",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                },
                "path" : "MomEndBakingTime",
                "code" : "MomEndBakingTime",
                "originalId" : "13f1c77c-58d1-45ad-9c1c-eb7f2ea2ecf0",
                "label" : "momEndBakingTime",
                "bindingField" : "momEndBakingTime",
                "bindingPath" : "momEndBakingTime"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "检验编码",
                "id" : "1a11aee7-ad53-4a61-9561-108d03f3b583",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomInspectionCode",
                "code" : "MomInspectionCode",
                "originalId" : "1a11aee7-ad53-4a61-9561-108d03f3b583",
                "label" : "momInspectionCode",
                "bindingField" : "momInspectionCode",
                "bindingPath" : "momInspectionCode"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "name" : "有效期",
                "id" : "3dba0d6c-414f-4160-b908-d29293443112",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                },
                "path" : "MomPeriodValidity",
                "code" : "MomPeriodValidity",
                "originalId" : "3dba0d6c-414f-4160-b908-d29293443112",
                "label" : "momPeriodValidity",
                "bindingField" : "momPeriodValidity",
                "bindingPath" : "momPeriodValidity"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "超期天数",
                "id" : "494ffca1-fef4-48f8-9233-e1b7f6865a6e",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomOverdueDays",
                "code" : "MomOverdueDays",
                "originalId" : "494ffca1-fef4-48f8-9233-e1b7f6865a6e",
                "label" : "momOverdueDays",
                "bindingField" : "momOverdueDays",
                "bindingPath" : "momOverdueDays"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "NumericBox"
                },
                "require" : false,
                "readonly" : false,
                "multiLanguage" : false,
                "name" : "烘焙次数",
                "id" : "e8d958f1-6747-472f-8606-f2bd4fbfb3db",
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
                "originalId" : "e8d958f1-6747-472f-8606-f2bd4fbfb3db",
                "bindingField" : "momBakingCount",
                "bindingPath" : "momBakingCount"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "EnumField"
                },
                "require" : false,
                "name" : "超期标识(0:未处理 1:已处理)",
                "id" : "66668b04-8aa6-4262-8ea2-939bf223ac18",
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
                    "name" : "未处理",
                    "value" : "0"
                  }, {
                    "name" : "已处理",
                    "value" : "1"
                  } ]
                },
                "path" : "MomOverdueIdentification",
                "code" : "MomOverdueIdentification",
                "originalId" : "66668b04-8aa6-4262-8ea2-939bf223ac18",
                "label" : "momOverdueIdentification",
                "bindingField" : "momOverdueIdentification",
                "bindingPath" : "momOverdueIdentification"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "require" : false,
                "name" : "备用字段1",
                "id" : "80965f17-2afd-43ae-817b-1810807ef2b1",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "path" : "MomBy1",
                "code" : "MomBy1",
                "label" : "momBy1",
                "originalId" : "80965f17-2afd-43ae-817b-1810807ef2b1",
                "bindingField" : "momBy1",
                "bindingPath" : "momBy1"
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
                "name" : "更新时间",
                "id" : "712ce480-3dd0-4006-85b7-92feb55e0ff6",
                "type" : {
                  "$type" : "DateTimeType",
                  "displayName" : "日期时间",
                  "name" : "DateTime"
                },
                "path" : "MomUpdateTime",
                "code" : "MomUpdateTime",
                "label" : "momUpdateTime",
                "originalId" : "712ce480-3dd0-4006-85b7-92feb55e0ff6",
                "bindingField" : "momUpdateTime",
                "bindingPath" : "momUpdateTime"
              } ],
              "primary" : "id",
              "name" : "DGMOMGLLJJCKGLKCMX",
              "displayName" : "库存明细"
            },
            "code" : "DGMOMGLLJJCKGLKCMX",
            "label" : "dgmomglljjckglkcmxs"
          } ],
          "name" : "超期查询列表_frm",
          "id" : "0b1343c1-1358-475a-b7d7-509e9343cf35",
          "code" : "OverdueQuerySYM_frm",
          "variables" : [ ],
          "sourceType" : "vo",
          "extendProperties" : {
            "enableStdTimeFormat" : true
          }
        } ],
        "states" : [ ],
        "contents" : [ ],
        "stateMachines" : [ {
          "id" : "OverdueQuerySYM_state_machine",
          "name" : "超期查询列表_frm",
          "uri" : "4d4474dd-aff2-4b87-9be4-1d6fd3358754",
          "code" : "OverdueQuerySYM_frm",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYBB.DGMOMGLHQYBB.Front"
        } ],
        "viewmodels" : [ {
          "id" : "root-viewmodel",
          "code" : "root-viewmodel",
          "name" : "库存明细",
          "fields" : [ ],
          "stateMachine" : "OverdueQuerySYM_state_machine",
          "serviceRefs" : [ ],
          "commands" : [ {
            "id" : "279090c9-553d-4936-b1ab-c485ec7e92fc",
            "code" : "Load1",
            "name" : "加载列表数据",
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
            "cmpId" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "d61e870d-464e-4f68-9a70-2dd1da750c59",
            "code" : "Add1",
            "name" : "新增一条数据",
            "params" : [ {
              "name" : "transitionAction",
              "shownName" : "状态机动作",
              "value" : "Create",
              "defaultValue" : null
            } ],
            "handlerName" : "Add",
            "cmpId" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "dd1a68e5-f404-4c07-81ab-77e3cb545c4f",
            "code" : "Edit1",
            "name" : "编辑当前数据",
            "params" : [ {
              "name" : "transitionAction",
              "shownName" : "状态机动作",
              "value" : "Edit",
              "defaultValue" : null
            } ],
            "handlerName" : "Edit",
            "cmpId" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "05da19e1-247e-4d03-bad7-48ce024ef5c3",
            "code" : "Save1",
            "name" : "保存变更",
            "params" : [ {
              "name" : "transitionAction",
              "shownName" : "状态机动作",
              "value" : "Save"
            }, {
              "name" : "commandName",
              "shownName" : "保存后回调方法",
              "value" : ""
            }, {
              "name" : "frameId",
              "shownName" : "目标组件",
              "value" : ""
            }, {
              "name" : "successMsg",
              "shownName" : "保存成功提示信息",
              "value" : ""
            } ],
            "handlerName" : "Save",
            "cmpId" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "c011b77d-5baf-49be-b35a-19e89d69134f",
            "code" : "Cancel1",
            "name" : "取消变更",
            "params" : [ {
              "name" : "transitionAction",
              "shownName" : "状态机动作",
              "value" : "Cancel",
              "defaultValue" : null
            }, {
              "name" : "loadCmdName",
              "shownName" : "取消后回调方法",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "loadCmdFrameId",
              "shownName" : "目标组件",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "Cancel",
            "cmpId" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "9a011b2d-27e3-4e8f-b86d-46c58e5abffe",
            "code" : "Remove1",
            "name" : "删除当前数据",
            "params" : [ {
              "name" : "id",
              "shownName" : "待删除数据的标识",
              "value" : "{DATA~/#{data-grid-component}/id}",
              "defaultValue" : null
            }, {
              "name" : "ifSave",
              "shownName" : "是否保存",
              "value" : "{STATEMACHINE~/renderStates/canEdit}",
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
            "cmpId" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "9d8a82ee-6d28-40d7-8a86-825f00a9d971",
            "code" : "rootviewmodelFilter1",
            "name" : "过滤并加载数据1",
            "params" : [ {
              "name" : "filter",
              "shownName" : "过滤条件",
              "value" : "{UISTATE~/root-component/originalFilterConditionList}",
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
            "id" : "26ad6359-4a14-4409-aa5b-481b5feac335",
            "code" : "rootviewmodeltoolBarItemClick1",
            "name" : "保存点击事件1",
            "params" : [ {
              "name" : "mainid",
              "shownName" : "mainid",
              "value" : "{DATA~/#{root-component}/id}"
            } ],
            "handlerName" : "toolBarItemClick",
            "cmpId" : "d5e226c1-0988-4389-b43e-c2d05b214bf6",
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "ea0316e0-a1c0-42e9-b08c-4a3cd63bae4d",
            "code" : "toolBarItemClick2",
            "name" : "超期标识点击事件2",
            "params" : [ ],
            "handlerName" : "toolBarItemClick2",
            "cmpId" : "d5e226c1-0988-4389-b43e-c2d05b214bf6",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          } ],
          "states" : [ {
            "id" : "33d7c400-870b-44e1-8cdd-d94e521362e8",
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
            "id" : "3a39e77d-2bc5-432d-ad2c-5c0451cb0438",
            "fieldName" : "momPhysicallnventory",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "b83f5767-52da-4cd9-9ccd-b86a0b85e1cf",
            "fieldName" : "momWarehouseId_MomWarehouse_MomWarehouseName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "2eb6b3a3-c25a-4eda-9522-ac16427a4d08",
            "fieldName" : "momMaterialId_MomMaterialId_MomMaterialCode",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "cf183cf0-224e-476e-8c4b-117f04f18c18",
            "fieldName" : "momMaterialId_MomMaterialId_MomMaterialName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "afdcd068-f9fe-426c-b775-0d1f88782641",
            "fieldName" : "momMaterialId_MomMaterialId_MomSpecifications",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "a0ef7ce2-af8a-4e3a-95ef-5acc0b0341ac",
            "fieldName" : "momMaterialId_MomMaterialId_MomMark",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "1a11aee7-ad53-4a61-9561-108d03f3b583",
            "fieldName" : "momInspectionCode",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "3dba0d6c-414f-4160-b908-d29293443112",
            "fieldName" : "momPeriodValidity",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "494ffca1-fef4-48f8-9233-e1b7f6865a6e",
            "fieldName" : "momOverdueDays",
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
            "id" : "b0a10987-fc22-42e9-8d40-ba6e0d6c2307",
            "fieldName" : "momReservoirAreaId_MomReservoirArea_MomReservoirAreaName",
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
            "id" : "fff7b72b-ec18-46f4-a8c6-58bcd3530503",
            "fieldName" : "momGoodsAllocationId_MomGoodsAllocation_MomGoodsAllocation",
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
            "id" : "66668b04-8aa6-4262-8ea2-939bf223ac18",
            "fieldName" : "momOverdueIdentification",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "change",
            "fieldSchema" : {
              "name" : "超期标识"
            }
          } ],
          "serviceRefs" : [ ],
          "commands" : [ {
            "id" : "cc60a94a-68e9-43b2-9252-95e057e1279a",
            "code" : "ChangePage1",
            "name" : "切换页码",
            "params" : [ {
              "name" : "loadCommandName",
              "shownName" : "切换页面后回调方法",
              "value" : "Load1"
            }, {
              "name" : "loadCommandFrameId",
              "shownName" : "目标组件",
              "value" : "#{root-component}"
            } ],
            "handlerName" : "ChangePage",
            "cmpId" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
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
          "enableValidation" : true,
          "allowEmpty" : true
        } ],
        "components" : [ {
          "id" : "root-component",
          "type" : "Component",
          "componentType" : "Frame",
          "viewModel" : "root-viewmodel",
          "onInit" : "Load1",
          "contents" : [ {
            "id" : "root-layout",
            "type" : "ContentContainer",
            "appearance" : {
              "class" : "f-page f-page-is-managelist f-page-has-scheme"
            },
            "size" : null,
            "contents" : [ {
              "id" : "query-scheme-container-p6n2",
              "type" : "Section",
              "appearance" : {
                "class" : "f-section-scheme f-section-in-managelist"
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
              "enableAccordion" : false,
              "accordionMode" : "default",
              "showHeader" : false,
              "headerTemplate" : "",
              "titleTemplate" : "",
              "extendedHeaderAreaTemplate" : "",
              "toolbarTemplate" : "",
              "extendedAreaTemplate" : "",
              "contents" : [ {
                "id" : "query-scheme-p6n2",
                "type" : "QueryScheme",
                "fieldConfigs" : [ {
                  "id" : "2eb6b3a3-c25a-4eda-9522-ac16427a4d08",
                  "labelCode" : "MomMaterialId.MomMaterialId_MomMaterialCode",
                  "code" : "MomMaterialCode",
                  "name" : "物料编码",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "2eb6b3a3-c25a-4eda-9522-ac16427a4d08",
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
                  "id" : "cf183cf0-224e-476e-8c4b-117f04f18c18",
                  "labelCode" : "MomMaterialId.MomMaterialId_MomMaterialName",
                  "code" : "MomMaterialName",
                  "name" : "物料名称",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "cf183cf0-224e-476e-8c4b-117f04f18c18",
                    "controltype" : "text",
                    "require" : false
                  }
                }, {
                  "id" : "afdcd068-f9fe-426c-b775-0d1f88782641",
                  "labelCode" : "MomMaterialId.MomMaterialId_MomSpecifications",
                  "code" : "MomSpecifications",
                  "name" : "规格",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "afdcd068-f9fe-426c-b775-0d1f88782641",
                    "controltype" : "text",
                    "require" : false
                  }
                }, {
                  "id" : "a0ef7ce2-af8a-4e3a-95ef-5acc0b0341ac",
                  "labelCode" : "MomMaterialId.MomMaterialId_MomMark",
                  "code" : "MomMark",
                  "name" : "牌号",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "a0ef7ce2-af8a-4e3a-95ef-5acc0b0341ac",
                    "controltype" : "text",
                    "require" : false
                  }
                }, {
                  "id" : "1a11aee7-ad53-4a61-9561-108d03f3b583",
                  "labelCode" : "MomInspectionCode",
                  "code" : "MomInspectionCode",
                  "name" : "检验编码",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "1a11aee7-ad53-4a61-9561-108d03f3b583",
                    "controltype" : "text",
                    "require" : false
                  }
                }, {
                  "id" : "b83f5767-52da-4cd9-9ccd-b86a0b85e1cf",
                  "labelCode" : "MomWarehouseId.MomWarehouse_MomWarehouseName",
                  "code" : "MomWarehouseName",
                  "name" : "仓库名称",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "b83f5767-52da-4cd9-9ccd-b86a0b85e1cf",
                    "controltype" : "text",
                    "require" : false
                  }
                }, {
                  "id" : "66668b04-8aa6-4262-8ea2-939bf223ac18",
                  "labelCode" : "MomOverdueIdentification",
                  "code" : "MomOverdueIdentification",
                  "name" : "超期标识",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "66668b04-8aa6-4262-8ea2-939bf223ac18",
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
                  "id" : "2eb6b3a3-c25a-4eda-9522-ac16427a4d08",
                  "labelCode" : "MomMaterialId.MomMaterialId_MomMaterialCode",
                  "code" : "MomMaterialCode",
                  "name" : "物料编码",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "2eb6b3a3-c25a-4eda-9522-ac16427a4d08",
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
                  "id" : "cf183cf0-224e-476e-8c4b-117f04f18c18",
                  "labelCode" : "MomMaterialId.MomMaterialId_MomMaterialName",
                  "code" : "MomMaterialName",
                  "name" : "物料名称",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "cf183cf0-224e-476e-8c4b-117f04f18c18",
                    "controltype" : "text",
                    "require" : false
                  }
                }, {
                  "id" : "afdcd068-f9fe-426c-b775-0d1f88782641",
                  "labelCode" : "MomMaterialId.MomMaterialId_MomSpecifications",
                  "code" : "MomSpecifications",
                  "name" : "规格",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "afdcd068-f9fe-426c-b775-0d1f88782641",
                    "controltype" : "text",
                    "require" : false
                  }
                }, {
                  "id" : "a0ef7ce2-af8a-4e3a-95ef-5acc0b0341ac",
                  "labelCode" : "MomMaterialId.MomMaterialId_MomMark",
                  "code" : "MomMark",
                  "name" : "牌号",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "a0ef7ce2-af8a-4e3a-95ef-5acc0b0341ac",
                    "controltype" : "text",
                    "require" : false
                  }
                }, {
                  "id" : "1a11aee7-ad53-4a61-9561-108d03f3b583",
                  "labelCode" : "MomInspectionCode",
                  "code" : "MomInspectionCode",
                  "name" : "检验编码",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "1a11aee7-ad53-4a61-9561-108d03f3b583",
                    "controltype" : "text",
                    "require" : false
                  }
                }, {
                  "id" : "b83f5767-52da-4cd9-9ccd-b86a0b85e1cf",
                  "labelCode" : "MomWarehouseId.MomWarehouse_MomWarehouseName",
                  "code" : "MomWarehouseName",
                  "name" : "仓库名称",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "b83f5767-52da-4cd9-9ccd-b86a0b85e1cf",
                    "controltype" : "text",
                    "require" : false
                  }
                }, {
                  "id" : "66668b04-8aa6-4262-8ea2-939bf223ac18",
                  "labelCode" : "MomOverdueIdentification",
                  "code" : "MomOverdueIdentification",
                  "name" : "超期标识",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "66668b04-8aa6-4262-8ea2-939bf223ac18",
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
                "formId" : "OverdueQuerySYM",
                "isDisabled" : false,
                "presetQuerySolutionName" : "默认筛选方案",
                "isControlInline" : true,
                "visible" : true,
                "onQuery" : "rootviewmodelFilter1",
                "binding" : null,
                "enableInitQuery" : false,
                "showCompleteLabel" : false,
                "expanded" : true,
                "enableHistory" : false,
                "filterText" : "筛选"
              } ],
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
                    "html" : "<span class=\"f-title-icon f-text-orna-manage\"><i class=\"f-icon f-icon-page-title-administer\"></i></span><h4 class=\"f-title-text\">{{'title'|lang:lang:'超期查询列表'}}</h4>"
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
                    "id" : "toolBarItem-sdn2",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : "!viewModel.stateMachine['canEdit']",
                    "text" : "编辑",
                    "items" : [ ],
                    "visible" : true,
                    "click" : "Edit1",
                    "usageMode" : "button",
                    "modalConfig" : null
                  }, {
                    "id" : "button-save",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : "!viewModel.stateMachine['canSave']",
                    "text" : "保存",
                    "visible" : true,
                    "click" : "rootviewmodeltoolBarItemClick1",
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null
                  }, {
                    "id" : "button-cancel",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : "!viewModel.stateMachine['canCancel']",
                    "text" : "取消",
                    "visible" : false,
                    "click" : "Cancel1",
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
                  }, {
                    "id" : "toolBarItem-adij",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : false,
                    "text" : "超期标识",
                    "items" : [ ],
                    "visible" : true,
                    "click" : "toolBarItemClick2",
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
            "enableAccordion" : "true",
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
                "id" : "momWarehouseId_MomWarehouse_MomWarehouseName_b83f5767_qd4e",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "仓库名称",
                "captionTemplate" : null,
                "dataField" : "momWarehouseId.momWarehouse_MomWarehouseName",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momWarehouseId_MomWarehouse_MomWarehouseName",
                  "field" : "b83f5767-52da-4cd9-9ccd-b86a0b85e1cf",
                  "fullPath" : "MomWarehouseId.MomWarehouse_MomWarehouseName"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momWarehouseId_MomWarehouse_MomWarehouseName_b83f5767_fh1v",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "仓库名称",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momWarehouseId_MomWarehouse_MomWarehouseName",
                    "field" : "b83f5767-52da-4cd9-9ccd-b86a0b85e1cf"
                  },
                  "readonly" : false,
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "format" : null,
                  "validation" : null,
                  "value" : null,
                  "maxLength" : 100,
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
                  "path" : "momWarehouseId.momWarehouse_MomWarehouseName",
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
                "id" : "momReservoirAreaId_MomReservoirArea_MomReservoirAreaName_b0a10987_vtqr",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "库区名称",
                "binding" : {
                  "type" : "Form",
                  "path" : "momReservoirAreaId_MomReservoirArea_MomReservoirAreaName",
                  "field" : "b0a10987-fc22-42e9-8d40-ba6e0d6c2307",
                  "fullPath" : "MomReservoirAreaId.MomReservoirArea_MomReservoirAreaName"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : true,
                "dataField" : "momReservoirAreaId.momReservoirArea_MomReservoirAreaName",
                "dataType" : "string",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momReservoirAreaId_MomReservoirArea_MomReservoirAreaName_b0a10987_zo2c",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "库区名称",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momReservoirAreaId_MomReservoirArea_MomReservoirAreaName",
                    "field" : "b0a10987-fc22-42e9-8d40-ba6e0d6c2307",
                    "fullPath" : "MomReservoirAreaId.MomReservoirArea_MomReservoirAreaName"
                  },
                  "require" : false,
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
                  "path" : "momReservoirAreaId.momReservoirArea_MomReservoirAreaName",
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
                "id" : "momGoodsAllocationId_MomGoodsAllocation_MomGoodsAllocation_fff7b72b_f3t3",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "货位",
                "binding" : {
                  "type" : "Form",
                  "path" : "momGoodsAllocationId_MomGoodsAllocation_MomGoodsAllocation",
                  "field" : "fff7b72b-ec18-46f4-a8c6-58bcd3530503",
                  "fullPath" : "MomGoodsAllocationId.MomGoodsAllocation_MomGoodsAllocation"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : true,
                "dataField" : "momGoodsAllocationId.momGoodsAllocation_MomGoodsAllocation",
                "dataType" : "string",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momGoodsAllocationId_MomGoodsAllocation_MomGoodsAllocation_fff7b72b_jyug",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "货位",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momGoodsAllocationId_MomGoodsAllocation_MomGoodsAllocation",
                    "field" : "fff7b72b-ec18-46f4-a8c6-58bcd3530503",
                    "fullPath" : "MomGoodsAllocationId.MomGoodsAllocation_MomGoodsAllocation"
                  },
                  "require" : false,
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
                  "path" : "momGoodsAllocationId.momGoodsAllocation_MomGoodsAllocation",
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
                "id" : "momMaterialId_MomMaterialId_MomMaterialName_cf183cf0_22wb",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "物料名称",
                "captionTemplate" : null,
                "dataField" : "momMaterialId.momMaterialId_MomMaterialName",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momMaterialId_MomMaterialId_MomMaterialName",
                  "field" : "cf183cf0-224e-476e-8c4b-117f04f18c18",
                  "fullPath" : "MomMaterialId.MomMaterialId_MomMaterialName"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momMaterialId_MomMaterialId_MomMaterialName_cf183cf0_43zy",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "物料名称",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momMaterialId_MomMaterialId_MomMaterialName",
                    "field" : "cf183cf0-224e-476e-8c4b-117f04f18c18"
                  },
                  "readonly" : false,
                  "require" : false,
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
                  "path" : "momMaterialId.momMaterialId_MomMaterialName",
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
                "id" : "momMaterialId_MomMaterialId_MomMaterialCode_2eb6b3a3_vcbn",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "物料编码",
                "captionTemplate" : null,
                "dataField" : "momMaterialId.momMaterialId_MomMaterialCode",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momMaterialId_MomMaterialId_MomMaterialCode",
                  "field" : "2eb6b3a3-c25a-4eda-9522-ac16427a4d08",
                  "fullPath" : "MomMaterialId.MomMaterialId_MomMaterialCode"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momMaterialId_MomMaterialId_MomMaterialCode_2eb6b3a3_fuah",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "物料编码",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momMaterialId_MomMaterialId_MomMaterialCode",
                    "field" : "2eb6b3a3-c25a-4eda-9522-ac16427a4d08"
                  },
                  "readonly" : false,
                  "require" : false,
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
                  "path" : "momMaterialId.momMaterialId_MomMaterialCode",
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
                "id" : "momMaterialId_MomMaterialId_MomMark_a0ef7ce2_ngcx",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "牌号",
                "captionTemplate" : null,
                "dataField" : "momMaterialId.momMaterialId_MomMark",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momMaterialId_MomMaterialId_MomMark",
                  "field" : "a0ef7ce2-af8a-4e3a-95ef-5acc0b0341ac",
                  "fullPath" : "MomMaterialId.MomMaterialId_MomMark"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momMaterialId_MomMaterialId_MomMark_a0ef7ce2_aszm",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "牌号",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momMaterialId_MomMaterialId_MomMark",
                    "field" : "a0ef7ce2-af8a-4e3a-95ef-5acc0b0341ac"
                  },
                  "readonly" : false,
                  "require" : false,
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
                  "path" : "momMaterialId.momMaterialId_MomMark",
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
                "id" : "momMaterialId_MomMaterialId_MomSpecifications_afdcd068_pwja",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "规格",
                "captionTemplate" : null,
                "dataField" : "momMaterialId.momMaterialId_MomSpecifications",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momMaterialId_MomMaterialId_MomSpecifications",
                  "field" : "afdcd068-f9fe-426c-b775-0d1f88782641",
                  "fullPath" : "MomMaterialId.MomMaterialId_MomSpecifications"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momMaterialId_MomMaterialId_MomSpecifications_afdcd068_yz1e",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "规格",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momMaterialId_MomMaterialId_MomSpecifications",
                    "field" : "afdcd068-f9fe-426c-b775-0d1f88782641"
                  },
                  "readonly" : false,
                  "require" : false,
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
                  "path" : "momMaterialId.momMaterialId_MomSpecifications",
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
                "id" : "momInspectionCode_1a11aee7_7uno",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "检验编码",
                "captionTemplate" : null,
                "dataField" : "momInspectionCode",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momInspectionCode",
                  "field" : "1a11aee7-ad53-4a61-9561-108d03f3b583",
                  "fullPath" : "MomInspectionCode"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momInspectionCode_1a11aee7_h46f",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "检验编码",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momInspectionCode",
                    "field" : "1a11aee7-ad53-4a61-9561-108d03f3b583"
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
                  "path" : "momInspectionCode",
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
                "id" : "momPhysicallnventory_3a39e77d_wxfx",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "实物库存",
                "captionTemplate" : null,
                "dataField" : "momPhysicallnventory",
                "dataType" : "number",
                "binding" : {
                  "type" : "Form",
                  "path" : "momPhysicallnventory",
                  "field" : "3a39e77d-2bc5-432d-ad2c-5c0451cb0438",
                  "fullPath" : "MomPhysicallnventory"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momPhysicallnventory_3a39e77d_p675",
                  "type" : "NumericBox",
                  "titleSourceType" : "static",
                  "title" : "实物库存",
                  "controlSource" : "Farris",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momPhysicallnventory",
                    "field" : "3a39e77d-2bc5-432d-ad2c-5c0451cb0438"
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
                  "path" : "momPhysicallnventory",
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
                "readonly" : true,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : ""
              }, {
                "id" : "momPeriodValidity_3dba0d6c_4one",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "有效期",
                "captionTemplate" : null,
                "dataField" : "momPeriodValidity",
                "dataType" : "datetime",
                "binding" : {
                  "type" : "Form",
                  "path" : "momPeriodValidity",
                  "field" : "3dba0d6c-414f-4160-b908-d29293443112",
                  "fullPath" : "MomPeriodValidity"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momPeriodValidity_3dba0d6c_ac1p",
                  "type" : "DateBox",
                  "titleSourceType" : "static",
                  "title" : "有效期",
                  "controlSource" : "Farris",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momPeriodValidity",
                    "field" : "3dba0d6c-414f-4160-b908-d29293443112"
                  },
                  "readonly" : false,
                  "require" : false,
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
                  "path" : "momPeriodValidity",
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
                "id" : "momOverdueDays_494ffca1_i61t",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "超期天数",
                "binding" : {
                  "type" : "Form",
                  "path" : "momOverdueDays",
                  "field" : "494ffca1-fef4-48f8-9233-e1b7f6865a6e",
                  "fullPath" : "MomOverdueDays"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : true,
                "dataField" : "momOverdueDays",
                "dataType" : "string",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momOverdueDays_494ffca1_5f9q",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "超期天数",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momOverdueDays",
                    "field" : "494ffca1-fef4-48f8-9233-e1b7f6865a6e",
                    "fullPath" : "MomOverdueDays"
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
                  "path" : "momOverdueDays",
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
                "id" : "momOverdueIdentification_66668b04_19s1",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "超期标识",
                "binding" : {
                  "type" : "Form",
                  "path" : "momOverdueIdentification",
                  "field" : "66668b04-8aa6-4262-8ea2-939bf223ac18",
                  "fullPath" : "MomOverdueIdentification"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momOverdueIdentification",
                "dataType" : "enum",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momOverdueIdentification_66668b04_qu49",
                  "type" : "EnumField",
                  "titleSourceType" : "static",
                  "title" : "超期标识",
                  "controlSource" : "Farris",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momOverdueIdentification",
                    "field" : "66668b04-8aa6-4262-8ea2-939bf223ac18",
                    "fullPath" : "MomOverdueIdentification"
                  },
                  "placeHolder" : "",
                  "require" : false,
                  "disable" : false,
                  "enumData" : [ {
                    "name" : "未处理",
                    "value" : "0"
                  }, {
                    "name" : "已处理",
                    "value" : "1"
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
                  "editable" : true,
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
                  "path" : "momOverdueIdentification",
                  "readonly" : false,
                  "updateOn" : "change",
                  "fieldValueChanging" : "",
                  "fieldValueChanged" : ""
                },
                "draggable" : false,
                "frozen" : "none",
                "sortable" : true,
                "enumData" : [ {
                  "name" : "未处理",
                  "value" : "0"
                }, {
                  "name" : "已处理",
                  "value" : "1"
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
                "styler" : "",
                "localization" : false,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : ""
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
              "onSelectionChange" : "",
              "fieldEditable" : true,
              "appendRow" : null,
              "disable" : false,
              "fitColumns" : true,
              "autoFitColumns" : false,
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
              "editable" : "viewModel.stateMachine['editable']",
              "pagination" : true,
              "lockPagination" : "viewModel.stateMachine&&viewModel.stateMachine['editable']",
              "showPageSize" : false,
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
              "virtualized" : false,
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
          "id" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
          "path" : "/projects/packages/Inspur.GS.Gsp.Web.WebCmp/webcmd",
          "name" : "EditableListController.webcmd",
          "refedHandlers" : [ {
            "host" : "279090c9-553d-4936-b1ab-c485ec7e92fc",
            "handler" : "Load"
          }, {
            "host" : "d61e870d-464e-4f68-9a70-2dd1da750c59",
            "handler" : "Add"
          }, {
            "host" : "dd1a68e5-f404-4c07-81ab-77e3cb545c4f",
            "handler" : "Edit"
          }, {
            "host" : "05da19e1-247e-4d03-bad7-48ce024ef5c3",
            "handler" : "Save"
          }, {
            "host" : "c011b77d-5baf-49be-b35a-19e89d69134f",
            "handler" : "Cancel"
          }, {
            "host" : "9a011b2d-27e3-4e8f-b86d-46c58e5abffe",
            "handler" : "Remove"
          }, {
            "host" : "cc60a94a-68e9-43b2-9252-95e057e1279a",
            "handler" : "ChangePage"
          } ],
          "code" : "EditableListController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        }, {
          "id" : "54bddc89-5f7e-4b91-9c45-80dd6606cfe9",
          "path" : "igix/Web/WebCmp/bo-webcmp/metadata/webcmd/data-commands",
          "name" : "LoadCommands.webcmd",
          "refedHandlers" : [ {
            "host" : "9d8a82ee-6d28-40d7-8a86-825f00a9d971",
            "handler" : "Filter"
          } ],
          "code" : "LoadCommands",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        }, {
          "id" : "d5e226c1-0988-4389-b43e-c2d05b214bf6",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLHQYBB/bo-dgmomglhqybb-front/metadata/components",
          "name" : "OverdueQuerySYM_frm_Controller.webcmd",
          "refedHandlers" : [ {
            "host" : "26ad6359-4a14-4409-aa5b-481b5feac335",
            "handler" : "toolBarItemClick"
          }, {
            "host" : "199e5949-6d54-426e-b531-665d3fafef1f",
            "handler" : "toolBarItemClick"
          }, {
            "host" : "e302edb7-27ea-4051-bfb6-213c24c57747",
            "handler" : "toolBarItemClick"
          }, {
            "host" : "ea0316e0-a1c0-42e9-b08c-4a3cd63bae4d",
            "handler" : "toolBarItemClick2"
          } ],
          "code" : "OverdueQuerySYM_frm_Controller",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYBB.DGMOMGLHQYBB.Front"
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
        "metadataId" : "3daf2214-ad7a-47f7-880a-3170bdf8e459",
        "actions" : [ {
          "sourceComponent" : {
            "id" : "query-scheme-p6n2",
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
                "id" : "9d8a82ee-6d28-40d7-8a86-825f00a9d971",
                "label" : "rootviewmodelFilter1",
                "name" : "过滤并加载数据1",
                "handlerName" : "Filter",
                "params" : [ {
                  "name" : "filter",
                  "shownName" : "过滤条件",
                  "value" : "{UISTATE~/root-component/originalFilterConditionList}",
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
                "id" : "d61e870d-464e-4f68-9a70-2dd1da750c59",
                "label" : "Add1",
                "name" : "新增一条数据",
                "handlerName" : "Add",
                "params" : [ {
                  "name" : "transitionAction",
                  "shownName" : "状态机动作",
                  "value" : "Create",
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
            "id" : "toolBarItem-sdn2",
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
                "id" : "dd1a68e5-f404-4c07-81ab-77e3cb545c4f",
                "label" : "Edit1",
                "name" : "编辑当前数据",
                "handlerName" : "Edit",
                "params" : [ {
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
                "id" : "26ad6359-4a14-4409-aa5b-481b5feac335",
                "label" : "rootviewmodeltoolBarItemClick1",
                "name" : "保存点击事件1",
                "handlerName" : "toolBarItemClick",
                "params" : [ {
                  "name" : "mainid",
                  "shownName" : "mainid",
                  "value" : "{DATA~/#{root-component}/id}"
                } ],
                "cmpId" : "d5e226c1-0988-4389-b43e-c2d05b214bf6",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "d5e226c1-0988-4389-b43e-c2d05b214bf6",
                "label" : "OverdueQuerySYM_frm_Controller",
                "name" : "超期查询列表_frm_Controller"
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
                "id" : "c011b77d-5baf-49be-b35a-19e89d69134f",
                "label" : "Cancel1",
                "name" : "取消变更",
                "handlerName" : "Cancel",
                "params" : [ {
                  "name" : "transitionAction",
                  "shownName" : "状态机动作",
                  "value" : "Cancel",
                  "defaultValue" : null
                }, {
                  "name" : "loadCmdName",
                  "shownName" : "取消后回调方法",
                  "value" : "",
                  "defaultValue" : null
                }, {
                  "name" : "loadCmdFrameId",
                  "shownName" : "目标组件",
                  "value" : "",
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
                "id" : "9a011b2d-27e3-4e8f-b86d-46c58e5abffe",
                "label" : "Remove1",
                "name" : "删除当前数据",
                "handlerName" : "Remove",
                "params" : [ {
                  "name" : "id",
                  "shownName" : "待删除数据的标识",
                  "value" : "{DATA~/#{data-grid-component}/id}",
                  "defaultValue" : null
                }, {
                  "name" : "ifSave",
                  "shownName" : "是否保存",
                  "value" : "{STATEMACHINE~/renderStates/canEdit}",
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
            "id" : "toolBarItem-adij",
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
                "id" : "ea0316e0-a1c0-42e9-b08c-4a3cd63bae4d",
                "label" : "toolBarItemClick2",
                "name" : "超期标识点击事件2",
                "handlerName" : "toolBarItemClick2",
                "params" : [ ],
                "cmpId" : "d5e226c1-0988-4389-b43e-c2d05b214bf6",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "d5e226c1-0988-4389-b43e-c2d05b214bf6",
                "label" : "OverdueQuerySYM_frm_Controller",
                "name" : "超期查询列表_frm_Controller"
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
                "id" : "279090c9-553d-4936-b1ab-c485ec7e92fc",
                "label" : "Load1",
                "name" : "加载列表数据",
                "handlerName" : "Load",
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
                "id" : "cc60a94a-68e9-43b2-9252-95e057e1279a",
                "label" : "ChangePage1",
                "name" : "切换页码",
                "handlerName" : "ChangePage",
                "params" : [ {
                  "name" : "loadCommandName",
                  "shownName" : "切换页面后回调方法",
                  "value" : "Load1"
                }, {
                  "name" : "loadCommandFrameId",
                  "shownName" : "目标组件",
                  "value" : "#{root-component}"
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
                "id" : "cc60a94a-68e9-43b2-9252-95e057e1279a",
                "label" : "ChangePage1",
                "name" : "切换页码",
                "handlerName" : "ChangePage",
                "params" : [ {
                  "name" : "loadCommandName",
                  "shownName" : "切换页面后回调方法",
                  "value" : "Load1"
                }, {
                  "name" : "loadCommandFrameId",
                  "shownName" : "目标组件",
                  "value" : "#{root-component}"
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
        } ]
      },
      "options" : {
        "enableTextArea" : true,
        "renderMode" : "compile",
        "enableDeleteSourceCode" : true,
        "changeSetPolicy" : "valid",
        "enableServerSideChangeDetection" : true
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