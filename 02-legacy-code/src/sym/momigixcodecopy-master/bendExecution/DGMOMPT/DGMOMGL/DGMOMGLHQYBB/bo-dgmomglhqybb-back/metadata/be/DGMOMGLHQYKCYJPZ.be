{
  "Header" : {
    "Code" : "DGMOMGLHQYKCYJPZ",
    "Type" : "GSPBusinessEntity",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYBB.DGMOMGLHQYBB.Back",
    "CertId" : null,
    "Name" : "103库存预警配置表",
    "FileName" : "DGMOMGLHQYKCYJPZ.be",
    "BizobjectID" : "85e5e692-2f81-612c-a10f-c23e0612172b",
    "Language" : null,
    "Extendable" : false,
    "ID" : "68ff0dcb-991b-4ab1-9a9c-89d0ded24666",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "746dabd6-d7bc-4068-ae03-85124b5d74ba",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLLJJCKGLHCRJK.DGMOMGLLJJCKGLHCRJK.Back",
      "Code" : "DGMOMGLLJJCKGLJCSJWH",
      "Name" : "基础数据维护",
      "Type" : "GSPBusinessEntity",
      "BizobjectID" : "2ff5ae52-f3cb-20da-81eb-5f98aa9232b1"
    }
  }, {
    "DependentMetadata" : {
      "ID" : "e4f0b07e-1ded-4d38-8c3c-aec5464fec52",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLLJJCKGLJCZL.DGMOMGLLJJCKGLJCZL.Back",
      "Code" : "DGMOMGLLJJCKGLCKXX",
      "Name" : "仓库信息",
      "Type" : "GSPBusinessEntity",
      "BizobjectID" : "5d6eb637-e87c-e72a-9f95-75ba3001a6fd"
    }
  }, {
    "DependentMetadata" : {
      "ID" : "4c2d0492-c75e-466d-a796-e5917e2b3208",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYBB.DGMOMGLHQYBB.Back",
      "Code" : "DGMOMGLHQYKCYJPZ.be",
      "Name" : "DGMOMGLHQYKCYJPZ.be",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "85e5e692-2f81-612c-a10f-c23e0612172b"
    }
  } ],
  "Content" : {
    "ID" : "68ff0dcb-991b-4ab1-9a9c-89d0ded24666",
    "Code" : "DGMOMGLHQYKCYJPZ",
    "Name" : "103库存预警配置表",
    "GeneratingAssembly" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYBB.DGMOMGLHQYBB.Back",
    "IsUseNamespaceConfig" : true,
    "VersionControlInfo" : {
      "VersionControlElementId" : "74247772-3789-4ea1-8c4e-198603812cda"
    },
    "IsSimplifyGen" : true,
    "MainObject" : {
      "ID" : "daf72f13-5389-4334-ae25-69400f6cff8b",
      "Code" : "DGMOMGLHQYKCYJPZ",
      "Name" : "103库存预警配置表",
      "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYBB.DGMOMGLHQYBB.Back.DGMOMGLHQYKCYJPZ.DGMOMGLHQYKCYJPZ",
      "ContainElements" : [ {
        "ID" : "6966e0ef-366e-4987-8040-9d7aee7c1abb",
        "LabelID" : "ID",
        "ChildAssociations" : [ ],
        "ColumnID" : "13a1406b-b490-49db-a582-85b47bb3cca2",
        "Code" : "ID",
        "Name" : "主键",
        "MDataType" : "String",
        "Length" : 36,
        "IsRequire" : true,
        "EnableRtrim" : true
      }, {
        "ID" : "74247772-3789-4ea1-8c4e-198603812cda",
        "LabelID" : "Version",
        "ChildAssociations" : [ ],
        "ColumnID" : "2ec54103-13d0-4163-b544-2dce6bbb31fd",
        "Code" : "Version",
        "Name" : "版本",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "733e3eb5-0162-4284-b5b8-aac5f0f88bf0",
        "LabelID" : "MomMaterialId",
        "ChildAssociations" : [ {
          "ID" : "558b90fa-bcfe-4e42-9478-0e8485f46127",
          "RefElementCollection" : [ {
            "ID" : "08da20f8-9254-4cb4-9c34-21d59f74d1bd",
            "LabelID" : "MomMaterialId_ID",
            "ChildAssociations" : [ ],
            "ColumnID" : "e1271c31-ecd1-40b4-b6ab-1c7bb49680bb",
            "Code" : "ID",
            "Name" : "主键",
            "MDataType" : "String",
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "64cff19b-4a60-4d4c-b20f-7565011880c7",
            "EnableRtrim" : true
          }, {
            "ID" : "67e8f759-8d44-4ea6-b792-c2135dda0f82",
            "LabelID" : "MomMaterialId_MomMaterialCode",
            "ChildAssociations" : [ ],
            "ColumnID" : "b45e2ddf-ce46-4735-8f4e-ad68aaeca24e",
            "Code" : "MomMaterialCode",
            "Name" : "物料编码",
            "MDataType" : "String",
            "Length" : 99,
            "IsRefElement" : true,
            "RefElementID" : "9363d0ee-5108-4194-82c7-3ef76212475e",
            "EnableRtrim" : true
          }, {
            "ID" : "da0a6f92-a197-4d8a-8982-95dddf4ca083",
            "LabelID" : "MomMaterialId_MomMaterialName",
            "ChildAssociations" : [ ],
            "ColumnID" : "07205bd0-f991-4f6c-a8a8-f9150a7851c7",
            "Code" : "MomMaterialName",
            "Name" : "物料名称",
            "MDataType" : "String",
            "Length" : 99,
            "IsRefElement" : true,
            "RefElementID" : "58a47b48-0e59-4f18-8c16-cca56447b85b",
            "EnableRtrim" : true
          }, {
            "ID" : "664b2b89-21bd-4abd-a2ef-982b2029aa6c",
            "LabelID" : "MomMaterialId_MomMark",
            "ChildAssociations" : [ ],
            "ColumnID" : "99b24b3c-59bb-4eb7-9768-8cf1c0af2e48",
            "Code" : "MomMark",
            "Name" : "牌号",
            "MDataType" : "String",
            "Length" : 99,
            "IsRefElement" : true,
            "RefElementID" : "681f6566-9729-4522-b44e-1f592896c9be",
            "EnableRtrim" : true
          }, {
            "ID" : "1a6985a9-de89-4d45-842b-cf4083b68f25",
            "LabelID" : "MomMaterialId_MomSpecifications",
            "ChildAssociations" : [ ],
            "ColumnID" : "322ee288-5858-4f66-8f35-d2228552c438",
            "Code" : "MomSpecifications",
            "Name" : "规格",
            "MDataType" : "String",
            "Length" : 99,
            "IsRefElement" : true,
            "RefElementID" : "be295015-ba25-4ec7-a387-97a61d5cbd7c",
            "EnableRtrim" : true
          } ],
          "RefModelID" : "746dabd6-d7bc-4068-ae03-85124b5d74ba",
          "RefModelName" : "基础数据维护",
          "RefModelCode" : "DGMOMGLLJJCKGLJCSJWH",
          "RefModelPkgName" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLLJJCKGLHCRJK.DGMOMGLLJJCKGLHCRJK.Back",
          "RefObjectID" : "4c62089f-eac7-47c8-9854-4c4a3216f372",
          "RefObjectCode" : "DGMOMGLLJJCKGLJCSJWH",
          "RefObjectName" : "基础数据维护",
          "KeyCollection" : [ {
            "RefDataModelName" : "",
            "SourceElement" : "64cff19b-4a60-4d4c-b20f-7565011880c7",
            "SourceElementDisplay" : "主键",
            "TargetElement" : "733e3eb5-0162-4284-b5b8-aac5f0f88bf0",
            "TargetElementDisplay" : "物料id"
          } ],
          "AssoModelInfo" : {
            "MainObjCode" : "DGMOMGLLJJCKGLJCSJWH",
            "ModelConfigId" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLLJJCKGLHCRJK.DGMOMGLLJJCKGLHCRJK.Back.DGMOMGLLJJCKGLJCSJWH"
          }
        } ],
        "ColumnID" : "b8f248c2-f941-4d96-8c5b-2509dd41ff04",
        "Code" : "MomMaterialId",
        "Name" : "物料id",
        "ObjectType" : "Association",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "9b65de50-926d-46ea-a972-81966598255f",
        "LabelID" : "MomWareHouseId",
        "ChildAssociations" : [ {
          "ID" : "d4d5c163-207b-4671-82a0-835639f6da58",
          "RefElementCollection" : [ {
            "ID" : "d5cd6e76-a7e5-45ca-94f5-e844f346c5af",
            "LabelID" : "MomWareHouseId_ID",
            "ChildAssociations" : [ ],
            "ColumnID" : "ad7c9477-b1af-4070-bf88-a9a411ddc97d",
            "Code" : "ID",
            "Name" : "主键",
            "MDataType" : "String",
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "94735054-8d31-47bd-8194-622c57a9f325",
            "EnableRtrim" : true
          }, {
            "ID" : "3a44356b-4169-4958-b002-8b0bba000298",
            "LabelID" : "MomWareHouseId_MomWarehouseName",
            "ChildAssociations" : [ ],
            "ColumnID" : "ac703446-d974-43fa-8454-bc7885631938",
            "Code" : "MomWarehouseName",
            "Name" : "仓库名称",
            "MDataType" : "String",
            "Length" : 100,
            "IsRefElement" : true,
            "RefElementID" : "1d9825ba-c3f9-4f7f-bf86-f5fb34f33463",
            "EnableRtrim" : true
          }, {
            "ID" : "2169a7db-8bf0-49ec-80fe-03b16e56c02b",
            "LabelID" : "MomWareHouseId_MomWarehouseCode",
            "ChildAssociations" : [ ],
            "ColumnID" : "53e66f80-90e2-4796-9e21-e4e631f28523",
            "Code" : "MomWarehouseCode",
            "Name" : "仓库编码",
            "MDataType" : "String",
            "Length" : 30,
            "IsRefElement" : true,
            "RefElementID" : "9c20acb4-25f1-4ef5-b266-d95467118e99",
            "EnableRtrim" : true,
            "BillCodeConfig" : {
              "CanBillCode" : true,
              "CodeGenerateOccasion" : "SavingTime",
              "BillCodeName" : "仓库编码",
              "BillCodeID" : "dba1a21a-77c2-4526-885a-a932c42d2c69"
            }
          } ],
          "RefModelID" : "e4f0b07e-1ded-4d38-8c3c-aec5464fec52",
          "RefModelName" : "仓库信息",
          "RefModelCode" : "DGMOMGLLJJCKGLCKXX",
          "RefModelPkgName" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLLJJCKGLJCZL.DGMOMGLLJJCKGLJCZL.Back",
          "RefObjectID" : "61a15848-f098-4480-91f9-c30e0d454a49",
          "RefObjectCode" : "DGMOMGLLJJCKGLCKXX",
          "RefObjectName" : "仓库信息",
          "KeyCollection" : [ {
            "RefDataModelName" : "",
            "SourceElement" : "94735054-8d31-47bd-8194-622c57a9f325",
            "SourceElementDisplay" : "主键",
            "TargetElement" : "9b65de50-926d-46ea-a972-81966598255f",
            "TargetElementDisplay" : "仓库id"
          } ],
          "AssoModelInfo" : {
            "MainObjCode" : "DGMOMGLLJJCKGLCKXX",
            "ModelConfigId" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLLJJCKGLJCZL.DGMOMGLLJJCKGLJCZL.Back.DGMOMGLLJJCKGLCKXX"
          }
        } ],
        "ColumnID" : "3776d129-39bd-46c6-83b3-900ee7a14845",
        "Code" : "MomWareHouseId",
        "Name" : "仓库id",
        "ObjectType" : "Association",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "c48d365b-1ba2-4649-a909-37b31b41f41c",
        "LabelID" : "MomInventoryUpperLimit",
        "ChildAssociations" : [ ],
        "ColumnID" : "d063652d-5615-4b10-b849-fd45f58928e1",
        "Code" : "MomInventoryUpperLimit",
        "Name" : "库存上限",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "6ff88f2e-8d43-4f6b-b04f-dc8886f68198",
        "LabelID" : "MomInventoryLowerLimit",
        "ChildAssociations" : [ ],
        "ColumnID" : "84621671-e1b3-4d66-bd04-b5ab21fa9520",
        "Code" : "MomInventoryLowerLimit",
        "Name" : "库存下限",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "1eeb21b9-dc0d-4152-b720-400c09256aad",
        "LabelID" : "MomDataState",
        "ChildAssociations" : [ ],
        "ColumnID" : "ef2f6f35-af9a-4b17-a712-2c2e3123ac4a",
        "Code" : "MomDataState",
        "Name" : "数据状态",
        "MDataType" : "Boolean",
        "Length" : 1,
        "EnableRtrim" : true
      }, {
        "ID" : "341e872f-45ac-4968-99c4-9244f7b56e77",
        "LabelID" : "MomCreateEdit",
        "ChildAssociations" : [ ],
        "ColumnID" : "7495513f-6548-4a9b-8997-26055691bf11",
        "Code" : "MomCreateEdit",
        "Name" : "数据新增和更新的人和时间",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "b50f23a3-8889-4056-af64-d83246283a6d",
        "LabelID" : "MomConfigurationState",
        "ChildAssociations" : [ ],
        "ColumnID" : "5733d682-2dcd-42f5-8201-6b806dbe1f50",
        "Code" : "MomConfigurationState",
        "Name" : "配置状态",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYBB.DGMOMGLHQYBB.Back.DGMOMGLHQYKCYJPZ.DGMOMGLHQYKCYJPZ.MomConfigurationState.0",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "0",
          "Value" : "0",
          "Name" : "未配置"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYBB.DGMOMGLHQYBB.Back.DGMOMGLHQYKCYJPZ.DGMOMGLHQYKCYJPZ.MomConfigurationState.1",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "1",
          "Value" : "1",
          "Name" : "已配置"
        } ]
      } ],
      "RefObjectName" : "109d0a61-428b-47ff-9a49-2b638501fa39",
      "LogicDeleteControlInfo" : {
        "EnableLogicDelete" : true,
        "LogicDeleteControlElementId" : "1eeb21b9-dc0d-4152-b720-400c09256aad"
      },
      "ColumnGenerateID" : {
        "ColumnParameters" : [ ],
        "ElementID" : "6966e0ef-366e-4987-8040-9d7aee7c1abb",
        "GenerateType" : "Guid"
      },
      "BelongModelID" : "68ff0dcb-991b-4ab1-9a9c-89d0ded24666"
    },
    "Variables" : {
      "ID" : "20b4cfbe-fb3a-463d-9bc0-8dc824059c5f",
      "Code" : "DGMOMGLHQYKCYJPZVariable",
      "Name" : "103库存预警配置表变量",
      "I18nResourceInfoPrefix" : ""
    },
    "ComponentAssemblyName" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYBB.DGMOMGLHQYBB.Back"
  },
  "ExtendRule" : null,
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYBB/bo-dgmomglhqybb-back/metadata/be",
  "ExtendProperty" : "{\"enableEntryBills\":false}",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}