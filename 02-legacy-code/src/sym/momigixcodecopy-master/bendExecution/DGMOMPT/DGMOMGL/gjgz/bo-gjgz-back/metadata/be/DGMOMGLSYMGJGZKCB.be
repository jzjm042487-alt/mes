{
  "Header" : {
    "Code" : "DGMOMGLSYMGJGZKCB",
    "Type" : "GSPBusinessEntity",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.gjgz.gjgz.Back",
    "CertId" : null,
    "Name" : "工具工装库存表",
    "FileName" : "DGMOMGLSYMGJGZKCB.be",
    "BizobjectID" : "f4b65009-e10c-f902-8b42-0e336d36c074",
    "Language" : null,
    "Extendable" : false,
    "NameLanguage" : null,
    "ID" : "79094fba-be2c-4f5f-ba64-6d73f6992b3b",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "e64dc412-7970-4a23-9b98-f7f30e63c036",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLLJJCKGLJCZL.DGMOMGLLJJCKGLJCZL.Back",
      "Code" : "DGMOMGLLJJCKGLKQXX",
      "Name" : "库区信息",
      "Type" : "GSPBusinessEntity",
      "BizobjectID" : "5d6eb637-e87c-e72a-9f95-75ba3001a6fd"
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
      "ID" : "871e6a5f-ecb2-43e8-9972-5ec6cfd62e6a",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLLJJCKGLJCZL.DGMOMGLLJJCKGLJCZL.Back",
      "Code" : "DGMOMGLLJJCKGLHWXX",
      "Name" : "货位信息",
      "Type" : "GSPBusinessEntity",
      "BizobjectID" : "5d6eb637-e87c-e72a-9f95-75ba3001a6fd"
    }
  }, {
    "DependentMetadata" : {
      "ID" : "21a5a440-523f-4558-a432-7d71b5e19dfe",
      "CertId" : null,
      "NameSpace" : "Inspur.Gsp.Common.CommonUdt",
      "Code" : "UpdateInformation",
      "Name" : "更新信息",
      "Type" : "UnifiedDataType",
      "BizobjectID" : "CommonUdt"
    }
  }, {
    "DependentMetadata" : {
      "ID" : "0e2ccb7f-31e7-4f8c-9ef2-36c1a809bd68",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.gjgz.gjgz.Back",
      "Code" : "DGMOMGLSYMGJGZJCXXB",
      "Name" : "工具工装基础信息表",
      "Type" : "GSPBusinessEntity",
      "BizobjectID" : "f4b65009-e10c-f902-8b42-0e336d36c074"
    }
  }, {
    "DependentMetadata" : {
      "ID" : "5961c3e7-fbb1-44dc-8b91-03ac1b8c92c9",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.gjgz.gjgz.Back",
      "Code" : "DGMOMGLSYMGJGZKCB.be",
      "Name" : "DGMOMGLSYMGJGZKCB.be",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "f4b65009-e10c-f902-8b42-0e336d36c074"
    }
  } ],
  "Content" : {
    "ID" : "79094fba-be2c-4f5f-ba64-6d73f6992b3b",
    "Code" : "DGMOMGLSYMGJGZKCB",
    "Name" : "工具工装库存表",
    "GeneratingAssembly" : "Inspur.GS.DGMOMPT.DGMOMGL.gjgz.gjgz.Back",
    "JavaGeneratingAssembly" : "com.inspur.gs.dgmompt.dgmomgl.gjgz.gjgz.back",
    "IsUseNamespaceConfig" : true,
    "VersionControlInfo" : {
      "VersionControlElementId" : "d775e431-2928-4d30-9358-59e09081d5c7"
    },
    "IsSimplifyGen" : true,
    "MainObject" : {
      "ID" : "481d1fb8-3fff-47a0-911b-7b28cbd9be74",
      "Code" : "DGMOMGLSYMGJGZKCB",
      "Name" : "工具工装库存表",
      "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.gjgz.gjgz.Back.DGMOMGLSYMGJGZKCB.DGMOMGLSYMGJGZKCB",
      "ContainElements" : [ {
        "ID" : "03f50bd6-d460-459f-85c1-e6f1b3a3db88",
        "LabelID" : "ID",
        "ChildAssociations" : [ ],
        "ColumnID" : "1e0842c2-ffca-4dc0-867b-4ff5ab6cd32f",
        "Code" : "ID",
        "Name" : "主键",
        "MDataType" : "String",
        "Length" : 36,
        "IsRequire" : true,
        "EnableRtrim" : true
      }, {
        "ID" : "d775e431-2928-4d30-9358-59e09081d5c7",
        "LabelID" : "Version",
        "ChildAssociations" : [ ],
        "ColumnID" : "770db044-e4b9-41fa-86fa-7fb133d35b77",
        "Code" : "Version",
        "Name" : "版本",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "c8c7bf9a-982b-470e-a7b4-832cfccad764",
        "LabelID" : "MomPhysicalInventory",
        "ChildAssociations" : [ ],
        "ColumnID" : "a867b40d-27ae-4504-9128-d8611322473b",
        "Code" : "MomPhysicalInventory",
        "Name" : "实物库存",
        "MDataType" : "Decimal",
        "Length" : 18,
        "Precision" : 2,
        "EnableRtrim" : true
      }, {
        "ID" : "ef21725d-1925-40c0-8c0f-8bebff860a6d",
        "LabelID" : "MomReservoirAreaId",
        "ChildAssociations" : [ {
          "ID" : "7b2e2a24-1fd0-4a24-8a7c-317416988ac2",
          "RefElementCollection" : [ {
            "ID" : "938d410a-d9da-4cf2-8f42-bd68d1442939",
            "LabelID" : "MomReservoirAreaId_ID",
            "ChildAssociations" : [ ],
            "ColumnID" : "39d6e165-6772-4c2b-9b1f-f6ccb6eb4bd8",
            "Code" : "ID",
            "Name" : "主键",
            "MDataType" : "String",
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "26c8011e-dde7-4b45-a13b-315550eecaae",
            "EnableRtrim" : true
          }, {
            "ID" : "67846813-5bbd-4ed7-abd7-2160a0d9081e",
            "LabelID" : "MomReservoirAreaId_MomReservoirAreaCode",
            "ChildAssociations" : [ ],
            "ColumnID" : "17a7abf3-027d-4419-83d3-7bdcfced202c",
            "Code" : "MomReservoirAreaCode",
            "Name" : "库区编码",
            "MDataType" : "String",
            "Length" : 30,
            "IsRefElement" : true,
            "RefElementID" : "1dea72a3-2118-4050-9590-9eefc3cc10b7",
            "EnableRtrim" : true,
            "BillCodeConfig" : {
              "CanBillCode" : true,
              "CodeGenerateOccasion" : "SavingTime",
              "BillCodeName" : "库区编码",
              "BillCodeID" : "b8e1ba35-4447-44b6-90d7-0d78da17e0ba"
            }
          }, {
            "ID" : "901cfd3b-d038-4d9b-948b-795c3dbf5581",
            "LabelID" : "MomReservoirAreaId_MomReservoirAreaName",
            "ChildAssociations" : [ ],
            "ColumnID" : "24b130c2-70a8-42d9-9edb-59c3af8dbf7d",
            "Code" : "MomReservoirAreaName",
            "Name" : "库区名称",
            "MDataType" : "String",
            "Length" : 99,
            "IsRefElement" : true,
            "RefElementID" : "6f842ac1-7934-446b-bf1a-7489b53c8985",
            "EnableRtrim" : true
          }, {
            "ID" : "567226a0-3dd4-4563-bd93-55440a5bf605",
            "LabelID" : "MomReservoirAreaId_MomReservoirAreaType",
            "ChildAssociations" : [ ],
            "ColumnID" : "f1d765a8-2971-49c8-be7c-5a85ec5b26a7",
            "Code" : "MomReservoirAreaType",
            "Name" : "库区类型",
            "ObjectType" : "Enum",
            "MDataType" : "String",
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "b77dffbf-91b7-42b0-a4e6-04deebae9963",
            "EnableRtrim" : true,
            "EnumIndexType" : 1,
            "ContainEnumValues" : [ {
              "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.gjgz.gjgz.Back.DGMOMGLSYMGJGZKCB.DGMOMGLSYMGJGZKCB.MomReservoirAreaId.MomReservoirAreaId_MomReservoirAreaType.0",
              "Index" : 0,
              "IsDefaultEnum" : true,
              "StringIndex" : "0",
              "Value" : "0",
              "Name" : "普通存储"
            }, {
              "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.gjgz.gjgz.Back.DGMOMGLSYMGJGZKCB.DGMOMGLSYMGJGZKCB.MomReservoirAreaId.MomReservoirAreaId_MomReservoirAreaType.1",
              "Index" : 1,
              "IsDefaultEnum" : false,
              "StringIndex" : "1",
              "Value" : "1",
              "Name" : "烘焙存储"
            }, {
              "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.gjgz.gjgz.Back.DGMOMGLSYMGJGZKCB.DGMOMGLSYMGJGZKCB.MomReservoirAreaId.MomReservoirAreaId_MomReservoirAreaType.2",
              "Index" : 2,
              "IsDefaultEnum" : false,
              "StringIndex" : "2",
              "Value" : "2",
              "Name" : "在制品存储"
            }, {
              "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.gjgz.gjgz.Back.DGMOMGLSYMGJGZKCB.DGMOMGLSYMGJGZKCB.MomReservoirAreaId.MomReservoirAreaId_MomReservoirAreaType.3",
              "Index" : 3,
              "IsDefaultEnum" : false,
              "StringIndex" : "3",
              "Value" : "3",
              "Name" : "超期检修存储"
            } ]
          } ],
          "RefModelID" : "e64dc412-7970-4a23-9b98-f7f30e63c036",
          "RefModelName" : "库区信息",
          "RefModelCode" : "DGMOMGLLJJCKGLKQXX",
          "RefModelPkgName" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLLJJCKGLJCZL.DGMOMGLLJJCKGLJCZL.Back",
          "RefObjectID" : "e1189055-18d0-4b43-bb99-60ca81d14ece",
          "RefObjectCode" : "DGMOMGLLJJCKGLKQXX",
          "RefObjectName" : "库区信息",
          "KeyCollection" : [ {
            "RefDataModelName" : "",
            "SourceElement" : "26c8011e-dde7-4b45-a13b-315550eecaae",
            "SourceElementDisplay" : "主键",
            "TargetElement" : "ef21725d-1925-40c0-8c0f-8bebff860a6d",
            "TargetElementDisplay" : "库区id"
          } ],
          "DeleteRuleType" : 1,
          "AssoModelInfo" : {
            "MainObjCode" : "DGMOMGLLJJCKGLKQXX",
            "ModelConfigId" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLLJJCKGLJCZL.DGMOMGLLJJCKGLJCZL.Back.DGMOMGLLJJCKGLKQXX"
          }
        } ],
        "ColumnID" : "833d9e12-ad68-4f7e-b836-11e329549e5d",
        "Code" : "MomReservoirAreaId",
        "Name" : "库区id",
        "ObjectType" : "Association",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "3065e761-9bdd-46b1-b4b7-600e6d2373b8",
        "LabelID" : "MomWareHouseId",
        "ChildAssociations" : [ {
          "ID" : "fe3f9b39-f281-4ad1-9e58-34143320cdf1",
          "RefElementCollection" : [ {
            "ID" : "1415cbfd-e1bd-4664-91cd-38a8979281e8",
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
            "ID" : "569708ab-90cd-4cc1-aa3d-c634365b9dae",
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
            "ID" : "e86a5f0a-396f-4cca-a519-cde07c93c2a9",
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
            "TargetElement" : "3065e761-9bdd-46b1-b4b7-600e6d2373b8",
            "TargetElementDisplay" : "仓库id"
          } ],
          "DeleteRuleType" : 1,
          "AssoModelInfo" : {
            "MainObjCode" : "DGMOMGLLJJCKGLCKXX",
            "ModelConfigId" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLLJJCKGLJCZL.DGMOMGLLJJCKGLJCZL.Back.DGMOMGLLJJCKGLCKXX"
          }
        } ],
        "ColumnID" : "47f8eb5f-b423-491e-9d5e-c99bd2294ee5",
        "Code" : "MomWareHouseId",
        "Name" : "仓库id",
        "ObjectType" : "Association",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "b6de4f14-70e8-4b9e-8ff2-8071f49e5b8a",
        "LabelID" : "MomGoodSalLocationId",
        "ChildAssociations" : [ {
          "ID" : "6a5284ed-9f66-4507-b68b-1c1347ce7427",
          "RefElementCollection" : [ {
            "ID" : "d0f9dd1a-cf61-4069-8ff8-e6af1bbdfbd7",
            "LabelID" : "MomGoodSalLocationId_ID",
            "ChildAssociations" : [ ],
            "ColumnID" : "97036b2e-5ce5-4fcb-ac8a-6d31eceeac89",
            "Code" : "ID",
            "Name" : "主键",
            "MDataType" : "String",
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "beb41162-fe07-433a-a20e-4f25e5592844",
            "EnableRtrim" : true
          }, {
            "ID" : "a1e5f037-1dbb-4913-b6e3-153687f0e06d",
            "LabelID" : "MomGoodSalLocationId_MomGoodsAllocation",
            "ChildAssociations" : [ ],
            "ColumnID" : "9a8a3cef-86a4-4781-bdd1-4d1e7549fd2f",
            "Code" : "MomGoodsAllocation",
            "Name" : "货位",
            "MDataType" : "String",
            "Length" : 99,
            "IsRefElement" : true,
            "RefElementID" : "85f96a8e-76ef-4aee-afe5-fbb8e614fc52",
            "EnableRtrim" : true
          } ],
          "RefModelID" : "871e6a5f-ecb2-43e8-9972-5ec6cfd62e6a",
          "RefModelName" : "货位信息",
          "RefModelCode" : "DGMOMGLLJJCKGLHWXX",
          "RefModelPkgName" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLLJJCKGLJCZL.DGMOMGLLJJCKGLJCZL.Back",
          "RefObjectID" : "3d192bf9-d4f7-4744-b9fa-28344587b7b4",
          "RefObjectCode" : "DGMOMGLLJJCKGLHWXX",
          "RefObjectName" : "货位信息",
          "KeyCollection" : [ {
            "RefDataModelName" : "",
            "SourceElement" : "beb41162-fe07-433a-a20e-4f25e5592844",
            "SourceElementDisplay" : "主键",
            "TargetElement" : "b6de4f14-70e8-4b9e-8ff2-8071f49e5b8a",
            "TargetElementDisplay" : "货位id"
          } ],
          "DeleteRuleType" : 1,
          "AssoModelInfo" : {
            "MainObjCode" : "DGMOMGLLJJCKGLHWXX",
            "ModelConfigId" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLLJJCKGLJCZL.DGMOMGLLJJCKGLJCZL.Back.DGMOMGLLJJCKGLHWXX"
          }
        } ],
        "ColumnID" : "c2b67592-2579-40b3-974e-758790014ff8",
        "Code" : "MomGoodSalLocationId",
        "Name" : "货位id",
        "ObjectType" : "Association",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "6a6c9a10-49f4-454e-aea8-c866dbf26734",
        "LabelID" : "MomDataState",
        "ChildAssociations" : [ ],
        "ColumnID" : "5cc3226a-204d-4f3e-9675-470805b950f0",
        "Code" : "MomDataState",
        "Name" : "数据状态(0:有效，1:无效)",
        "MDataType" : "Boolean",
        "Length" : 1,
        "EnableRtrim" : true
      }, {
        "ID" : "b97f6895-2191-4f0c-9ac4-f0928e1d103b",
        "LabelID" : "MomCreateEdit",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "273bfa8a-3b1a-4226-82a1-654af151d44e",
          "LabelID" : "MomCreateEdit_CreatedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "13666308-3b66-46fd-b554-de24089ae7d9",
          "Code" : "MomCreateEdit_CreatedBy",
          "Name" : "创建人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "dfbf7f5d-1514-4c54-94c4-2509af030820",
          "LabelID" : "MomCreateEdit_CreatedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "d5bf1fab-a0d4-4c2d-b108-8ad4644afae4",
          "Code" : "MomCreateEdit_CreatedOn",
          "Name" : "创建时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "c76eaea4-9a1b-4e42-a42d-261b4fc01221",
          "LabelID" : "MomCreateEdit_LastChangedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "a5000e90-fca7-4692-8aa8-95c28cabbef5",
          "Code" : "MomCreateEdit_LastChangedBy",
          "Name" : "最后修改人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "397c2a80-787e-4273-8345-05cd4d86fb40",
          "LabelID" : "MomCreateEdit_LastChangedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "3a4e718e-9ec8-4f07-9a11-4c9a53576a7b",
          "Code" : "MomCreateEdit_LastChangedOn",
          "Name" : "最后修改时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        } ],
        "Code" : "MomCreateEdit",
        "Name" : "更新信息",
        "MDataType" : "String",
        "Length" : 36,
        "IsUdt" : true,
        "EnableRtrim" : true,
        "UdtID" : "21a5a440-523f-4558-a432-7d71b5e19dfe",
        "UdtName" : "更新信息",
        "MappingRelation" : [ {
          "397c2a80-787e-4273-8345-05cd4d86fb40" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
        }, {
          "273bfa8a-3b1a-4226-82a1-654af151d44e" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
        }, {
          "c76eaea4-9a1b-4e42-a42d-261b4fc01221" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
        }, {
          "dfbf7f5d-1514-4c54-94c4-2509af030820" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
        } ]
      }, {
        "ID" : "56582343-28ab-4daa-b25c-5e2660b8d185",
        "LabelID" : "MomToolinaId",
        "ChildAssociations" : [ {
          "ID" : "e50fc967-b062-4b4d-8719-fb0325c6ed5a",
          "RefElementCollection" : [ {
            "ID" : "20211b53-8686-44e3-8ade-522681da6d4f",
            "LabelID" : "MomToolinaId_ID",
            "ChildAssociations" : [ ],
            "ColumnID" : "ff4dd6a3-730d-4e08-a522-b1a0dc73d2e3",
            "Code" : "ID",
            "Name" : "主键",
            "MDataType" : "String",
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "7c89a493-a100-4a02-a1f2-12645d48cb29",
            "EnableRtrim" : true
          }, {
            "ID" : "c2788d98-99e3-4b0c-8242-186086d00919",
            "LabelID" : "MomToolinaId_MomMaterialName",
            "ChildAssociations" : [ ],
            "ColumnID" : "81deb3de-9999-4b43-bc9f-7d46ef5b0030",
            "Code" : "MomMaterialName",
            "Name" : "物料名称",
            "MDataType" : "String",
            "Length" : 100,
            "IsRefElement" : true,
            "RefElementID" : "4d9e7d08-412d-4b63-aad3-c848d3cf38fa",
            "EnableRtrim" : true
          }, {
            "ID" : "52fcc5b2-f118-435c-b92b-dab876cf9e6b",
            "LabelID" : "MomToolinaId_MomMaterialType",
            "ChildAssociations" : [ ],
            "ColumnID" : "96e10509-121d-4991-8d3b-d0692c37b4e0",
            "Code" : "MomMaterialType",
            "Name" : "物料类型",
            "MDataType" : "String",
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "e528b403-ec3c-4272-8d66-7de7dd82ac67",
            "EnableRtrim" : true
          }, {
            "ID" : "ac00ef5e-d4c8-44b2-b5ae-912b77f251af",
            "LabelID" : "MomToolinaId_MomModelNumber",
            "ChildAssociations" : [ ],
            "ColumnID" : "e6c7f02a-e7cb-4a20-9f80-be768e96b64a",
            "Code" : "MomModelNumber",
            "Name" : "型号",
            "MDataType" : "String",
            "Length" : 100,
            "IsRefElement" : true,
            "RefElementID" : "2c7614b7-4404-4000-a2c5-4480602fa7fb",
            "EnableRtrim" : true
          }, {
            "ID" : "1da88359-4393-4534-bde8-459a06360702",
            "LabelID" : "MomToolinaId_MomSpecification",
            "ChildAssociations" : [ ],
            "ColumnID" : "cd010bbe-46d3-4e11-8295-c1d1132cfbdb",
            "Code" : "MomSpecification",
            "Name" : "规格",
            "MDataType" : "String",
            "Length" : 100,
            "IsRefElement" : true,
            "RefElementID" : "ae5e7354-8c74-458e-9098-98c4d0971e16",
            "EnableRtrim" : true
          }, {
            "ID" : "52cb4aa2-7177-42d1-a2a3-b54eecb43965",
            "LabelID" : "MomToolinaId_MomType",
            "ChildAssociations" : [ ],
            "ColumnID" : "2f768cad-0cec-4430-968e-9f09b342f689",
            "Code" : "MomType",
            "Name" : "分类",
            "MDataType" : "String",
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "ec6e2e6e-a926-41af-89ad-ea167ad50f39",
            "EnableRtrim" : true
          }, {
            "ID" : "8b9eb9d1-af87-4638-aa99-2b92fabcaf77",
            "LabelID" : "MomToolinaId_MomUnit",
            "ChildAssociations" : [ ],
            "ColumnID" : "ef16221d-2e7e-462c-9cde-3fded9be0d53",
            "Code" : "MomUnit",
            "Name" : "单位",
            "MDataType" : "String",
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "1d6b03be-e6d5-4e05-8990-dca4aee239ff",
            "EnableRtrim" : true
          }, {
            "ID" : "9f21c7b9-acf2-49da-8b0b-cee0e397de5f",
            "LabelID" : "MomToolinaId_MomRemark",
            "ChildAssociations" : [ ],
            "ColumnID" : "476570a7-7bae-4a56-918b-c1ece5ec6c8d",
            "Code" : "MomRemark",
            "Name" : "备注",
            "MDataType" : "String",
            "Length" : 1000,
            "IsRefElement" : true,
            "RefElementID" : "572366ea-6a55-491a-96ca-92cab1771769",
            "EnableRtrim" : true
          }, {
            "ID" : "191e7c4d-5e73-422c-a2fd-ee2a847515e8",
            "LabelID" : "MomToolinaId_MomMaterialCode",
            "ChildAssociations" : [ ],
            "ColumnID" : "9b1ebe78-a15d-4d6d-ac33-4139454f36cc",
            "Code" : "MomMaterialCode",
            "Name" : "物料编码/图号",
            "MDataType" : "String",
            "Length" : 100,
            "IsRefElement" : true,
            "RefElementID" : "dd2ca3d3-438a-44c9-bf6d-bd3383c13093",
            "EnableRtrim" : true
          } ],
          "RefModelID" : "0e2ccb7f-31e7-4f8c-9ef2-36c1a809bd68",
          "RefModelName" : "工具工装基础信息表",
          "RefModelCode" : "DGMOMGLSYMGJGZJCXXB",
          "RefObjectID" : "c28fec20-c2c0-4879-8d91-d774040f5e7f",
          "RefObjectCode" : "DGMOMGLSYMGJGZJCXXB",
          "RefObjectName" : "工具工装基础信息表",
          "KeyCollection" : [ {
            "RefDataModelName" : "",
            "SourceElement" : "7c89a493-a100-4a02-a1f2-12645d48cb29",
            "SourceElementDisplay" : "主键",
            "TargetElement" : "56582343-28ab-4daa-b25c-5e2660b8d185",
            "TargetElementDisplay" : "基础数据ID"
          } ],
          "DeleteRuleType" : 1,
          "AssoModelInfo" : {
            "MainObjCode" : "DGMOMGLSYMGJGZJCXXB",
            "ModelConfigId" : "Inspur.GS.DGMOMPT.DGMOMGL.gjgz.gjgz.Back.DGMOMGLSYMGJGZJCXXB"
          }
        } ],
        "ColumnID" : "fd137da5-5dd4-4885-a9ed-15eec09147f4",
        "Code" : "MomToolinaId",
        "Name" : "基础数据ID",
        "ObjectType" : "Association",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "4620753f-4a35-4b73-96d9-a995de1838ff",
        "LabelID" : "MomWorkShopId",
        "ChildAssociations" : [ ],
        "ColumnID" : "088918ef-63b2-4e24-909f-6059e74e99fe",
        "Code" : "MomWorkShopId",
        "Name" : "所属车间ID",
        "MDataType" : "String",
        "Length" : 100,
        "EnableRtrim" : true
      }, {
        "ID" : "618938d4-0bca-4bed-9b97-80df4a47a62b",
        "LabelID" : "MomInventoryAlert",
        "ChildAssociations" : [ ],
        "ColumnID" : "c788781f-aeaf-4ab0-bd4d-cca3c5e5eba5",
        "Code" : "MomInventoryAlert",
        "Name" : "库存预警值",
        "MDataType" : "Decimal",
        "Length" : 18,
        "Precision" : 2,
        "EnableRtrim" : true
      } ],
      "ContainChildObjects" : [ {
        "ID" : "125d6c3e-eaca-4896-99a6-f29cad0b67e8",
        "Code" : "DGMOMGLSYMGJGZKCMXB",
        "Name" : "工具工装库存明细表",
        "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.gjgz.gjgz.Back.DGMOMGLSYMGJGZKCB.DGMOMGLSYMGJGZKCMXB",
        "ContainElements" : [ {
          "ID" : "db302aa6-9c28-44b1-8c38-5cb7186767db",
          "LabelID" : "ID",
          "ChildAssociations" : [ ],
          "ColumnID" : "bb3665af-376b-47b9-a803-9cab1270298c",
          "Code" : "ID",
          "Name" : "主键",
          "MDataType" : "String",
          "Length" : 36,
          "IsRequire" : true,
          "EnableRtrim" : true
        }, {
          "ID" : "514090a2-379e-4a6c-a0d8-7a1744d40bbd",
          "LabelID" : "ParentID",
          "ChildAssociations" : [ ],
          "ColumnID" : "0fa06ab9-4883-45c7-ad46-b9227979cba1",
          "Code" : "ParentID",
          "Name" : "上级对象主键",
          "MDataType" : "String",
          "Length" : 36,
          "IsRequire" : true,
          "EnableRtrim" : true
        }, {
          "ID" : "13c7d5b0-43d5-47c2-b8e2-319d193b5c8d",
          "LabelID" : "MomDataState",
          "ChildAssociations" : [ ],
          "ColumnID" : "d397e8b1-bf04-4d36-8186-8ce8fa8b2bf4",
          "Code" : "MomDataState",
          "Name" : "数据状态(0:有效，1:无效)",
          "MDataType" : "Boolean",
          "Length" : 1,
          "EnableRtrim" : true
        }, {
          "ID" : "f907702f-e497-46d8-884f-91e8552de77a",
          "LabelID" : "MomUniqueNumber",
          "ChildAssociations" : [ ],
          "ColumnID" : "688d4251-db7a-4b32-84a6-7e0409b79474",
          "Code" : "MomUniqueNumber",
          "Name" : "唯一编号",
          "MDataType" : "String",
          "Length" : 100,
          "EnableRtrim" : true
        }, {
          "ID" : "f9f8a69b-be8f-4361-a151-c766dc5929f4",
          "LabelID" : "MomNumber",
          "ChildAssociations" : [ ],
          "ColumnID" : "12a92a64-444d-4426-af34-46e7f08a13e4",
          "Code" : "MomNumber",
          "Name" : "数量",
          "MDataType" : "Decimal",
          "Length" : 18,
          "Precision" : 2,
          "EnableRtrim" : true
        }, {
          "ID" : "505fa1e5-954f-49cf-a49b-885e0f2a1b69",
          "LabelID" : "MomLendingStatus",
          "ChildAssociations" : [ ],
          "ColumnID" : "ee9d7542-6e18-4bff-ac6c-3d709adf6ab1",
          "Code" : "MomLendingStatus",
          "Name" : "借出状态",
          "ObjectType" : "Enum",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true,
          "EnumIndexType" : 1,
          "ContainEnumValues" : [ {
            "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.gjgz.gjgz.Back.DGMOMGLSYMGJGZKCB.DGMOMGLSYMGJGZKCMXB.MomLendingStatus.0",
            "Index" : 0,
            "IsDefaultEnum" : true,
            "StringIndex" : "0",
            "Value" : "0",
            "Name" : "已借出"
          }, {
            "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.gjgz.gjgz.Back.DGMOMGLSYMGJGZKCB.DGMOMGLSYMGJGZKCMXB.MomLendingStatus.1",
            "Index" : 1,
            "IsDefaultEnum" : false,
            "StringIndex" : "1",
            "Value" : "1",
            "Name" : "待借出"
          } ]
        }, {
          "ID" : "b12d004e-2754-497e-8a14-8cd8e924255c",
          "LabelID" : "MomIsScrapped",
          "ChildAssociations" : [ ],
          "ColumnID" : "eba3dcea-0c33-4dcf-a892-04233964dbb1",
          "Code" : "MomIsScrapped",
          "Name" : "是否报废",
          "ObjectType" : "Enum",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true,
          "EnumIndexType" : 1,
          "ContainEnumValues" : [ {
            "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.gjgz.gjgz.Back.DGMOMGLSYMGJGZKCB.DGMOMGLSYMGJGZKCMXB.MomIsScrapped.0",
            "Index" : 0,
            "IsDefaultEnum" : true,
            "StringIndex" : "0",
            "Value" : "0",
            "Name" : "否"
          }, {
            "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.gjgz.gjgz.Back.DGMOMGLSYMGJGZKCB.DGMOMGLSYMGJGZKCMXB.MomIsScrapped.1",
            "Index" : 1,
            "IsDefaultEnum" : false,
            "StringIndex" : "1",
            "Value" : "1",
            "Name" : "是"
          } ]
        }, {
          "ID" : "4a8bb836-5ae4-4ecb-a2f1-36d6c6dcf8e3",
          "LabelID" : "MomCrkMxId",
          "ChildAssociations" : [ ],
          "ColumnID" : "1a114774-9432-4f2c-a8f3-6b9dbbaba71c",
          "Code" : "MomCrkMxId",
          "Name" : "发放记录的出入库明细Id",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "42fc7f83-e030-4133-ab84-4a06bb10af14",
          "LabelID" : "VerificationDate",
          "ChildAssociations" : [ ],
          "ColumnID" : "1f6fe4e8-3564-4963-9645-1315e0b93b5a",
          "Code" : "VerificationDate",
          "Name" : "检定日期",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "e6619f2e-3088-4119-acbc-864b639c0de9",
          "LabelID" : "ValidityPeriod",
          "ChildAssociations" : [ ],
          "ColumnID" : "757f2c76-9e5c-4bf2-a043-048ba93df02e",
          "Code" : "ValidityPeriod",
          "Name" : "有效期",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "d55e73ad-a4da-4967-9e5a-0029098679ef",
          "LabelID" : "MomNotes",
          "ChildAssociations" : [ ],
          "ColumnID" : "d6d172fd-8945-41a1-a6e4-9cd6b715ab01",
          "Code" : "MomNotes",
          "Name" : "备注",
          "MDataType" : "String",
          "Length" : 500,
          "EnableRtrim" : true
        }, {
          "ID" : "4254333b-bf9f-4ebc-8515-b122beda6fe0",
          "LabelID" : "IsSentForInspection",
          "ChildAssociations" : [ ],
          "ColumnID" : "8b5eb9a7-f5f1-4bf3-ae85-7a2fafa30ad0",
          "Code" : "IsSentForInspection",
          "Name" : "是否已送检",
          "ObjectType" : "Enum",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true,
          "EnumIndexType" : 1,
          "ContainEnumValues" : [ {
            "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.gjgz.gjgz.Back.DGMOMGLSYMGJGZKCB.DGMOMGLSYMGJGZKCMXB.IsSentForInspection.0",
            "Index" : 0,
            "IsDefaultEnum" : true,
            "StringIndex" : "0",
            "Value" : "0",
            "Name" : "未送检"
          }, {
            "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.gjgz.gjgz.Back.DGMOMGLSYMGJGZKCB.DGMOMGLSYMGJGZKCMXB.IsSentForInspection.1",
            "Index" : 1,
            "IsDefaultEnum" : false,
            "StringIndex" : "1",
            "Value" : "1",
            "Name" : "已送检"
          } ]
        } ],
        "RefObjectName" : "d36a0307-0a99-4933-9990-722b8bc5af03",
        "ObjectType" : 1,
        "LogicDeleteControlInfo" : {
          "EnableLogicDelete" : true,
          "LogicDeleteControlElementId" : "13c7d5b0-43d5-47c2-b8e2-319d193b5c8d"
        },
        "ColumnGenerateID" : {
          "ColumnParameters" : [ ],
          "ElementID" : "db302aa6-9c28-44b1-8c38-5cb7186767db",
          "GenerateType" : "Guid"
        },
        "BelongModelID" : "79094fba-be2c-4f5f-ba64-6d73f6992b3b",
        "Keys" : [ {
          "RefDataModelName" : "",
          "SourceElement" : "514090a2-379e-4a6c-a0d8-7a1744d40bbd",
          "SourceElementDisplay" : "上级对象主键",
          "TargetElement" : "03f50bd6-d460-459f-85c1-e6f1b3a3db88",
          "TargetElementDisplay" : "主键"
        } ],
        "ParentObjectID" : "481d1fb8-3fff-47a0-911b-7b28cbd9be74"
      } ],
      "RefObjectName" : "6d96a1ad-6275-46c1-ab08-8fb5a79d3c50",
      "LogicDeleteControlInfo" : {
        "EnableLogicDelete" : true,
        "LogicDeleteControlElementId" : "6a6c9a10-49f4-454e-aea8-c866dbf26734"
      },
      "ColumnGenerateID" : {
        "ColumnParameters" : [ ],
        "ElementID" : "03f50bd6-d460-459f-85c1-e6f1b3a3db88",
        "GenerateType" : "Guid"
      },
      "BelongModelID" : "79094fba-be2c-4f5f-ba64-6d73f6992b3b"
    },
    "Variables" : {
      "ID" : "0d54d62c-be63-4a57-8f8b-1cf532abdad2",
      "Code" : "DGMOMGLSYMGJGZKCBVariable",
      "Name" : "工具工装库存表变量",
      "I18nResourceInfoPrefix" : ""
    },
    "ComponentAssemblyName" : "Inspur.GS.DGMOMPT.DGMOMGL.gjgz.gjgz.Back"
  },
  "ExtendRule" : null,
  "RelativePath" : "DGMOMPT/DGMOMGL/gjgz/bo-gjgz-back/metadata/be",
  "ExtendProperty" : "{\"enableEntryBills\":false}",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}