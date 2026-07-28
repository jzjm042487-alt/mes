{
  "Header" : {
    "Code" : "DGMOMGLSYMGJGZCRKMXB",
    "Type" : "GSPBusinessEntity",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.gjgz.gjgz.Back",
    "CertId" : null,
    "Name" : "工具工装出入库明细表",
    "FileName" : "DGMOMGLSYMGJGZCRKMXB.be",
    "BizobjectID" : "f4b65009-e10c-f902-8b42-0e336d36c074",
    "Language" : null,
    "Extendable" : false,
    "NameLanguage" : null,
    "ID" : "e12949dc-e43c-4d9f-aa07-af5b55d0aa60",
    "IsTranslating" : false
  },
  "Refs" : [ {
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
      "ID" : "79094fba-be2c-4f5f-ba64-6d73f6992b3b",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.gjgz.gjgz.Back",
      "Code" : "DGMOMGLSYMGJGZKCB",
      "Name" : "工具工装库存表",
      "Type" : "GSPBusinessEntity",
      "BizobjectID" : "f4b65009-e10c-f902-8b42-0e336d36c074"
    }
  }, {
    "DependentMetadata" : {
      "ID" : "1b516d49-ef2c-47eb-9688-0ea7f2c45598",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.gjgz.gjgz.Back",
      "Code" : "DGMOMGLSYMGJGZCRKMXB.be",
      "Name" : "DGMOMGLSYMGJGZCRKMXB.be",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "f4b65009-e10c-f902-8b42-0e336d36c074"
    }
  } ],
  "Content" : {
    "ID" : "e12949dc-e43c-4d9f-aa07-af5b55d0aa60",
    "Code" : "DGMOMGLSYMGJGZCRKMXB",
    "Name" : "工具工装出入库明细表",
    "GeneratingAssembly" : "Inspur.GS.DGMOMPT.DGMOMGL.gjgz.gjgz.Back",
    "JavaGeneratingAssembly" : "com.inspur.gs.dgmompt.dgmomgl.gjgz.gjgz.back",
    "IsUseNamespaceConfig" : true,
    "VersionControlInfo" : {
      "VersionControlElementId" : "329df29c-14be-4a79-b867-dd2542fd271b"
    },
    "IsSimplifyGen" : true,
    "MainObject" : {
      "ID" : "45d33338-1273-4681-b2ac-ee440826ad84",
      "Code" : "DGMOMGLSYMGJGZCRKMXB",
      "Name" : "工具工装出入库明细表",
      "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.gjgz.gjgz.Back.DGMOMGLSYMGJGZCRKMXB.DGMOMGLSYMGJGZCRKMXB",
      "ContainElements" : [ {
        "ID" : "ee6bfc71-45bd-424d-ba3c-7c2ac482a4e2",
        "LabelID" : "ID",
        "ChildAssociations" : [ ],
        "ColumnID" : "a5088cb2-6be1-4de7-b6f1-9ee2ab1f82ab",
        "Code" : "ID",
        "Name" : "主键",
        "MDataType" : "String",
        "Length" : 36,
        "IsRequire" : true,
        "EnableRtrim" : true
      }, {
        "ID" : "329df29c-14be-4a79-b867-dd2542fd271b",
        "LabelID" : "Version",
        "ChildAssociations" : [ ],
        "ColumnID" : "ccd8d30a-f38e-430c-982f-6693f119d344",
        "Code" : "Version",
        "Name" : "版本",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "a82acc7c-922f-444a-a840-ae4ce7abdd40",
        "LabelID" : "MomToolinaId",
        "ChildAssociations" : [ {
          "ID" : "2a61086f-33ca-422e-b456-b5ec1d831f76",
          "RefElementCollection" : [ {
            "ID" : "faa3995d-8772-4e57-bcc4-3869596503a0",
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
            "ID" : "7fc59037-78a2-4ed6-ac9d-544cdf5a2fa5",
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
            "ID" : "eb470ca5-46a2-430b-a71a-f118a378c347",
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
            "ID" : "ee90e513-7db4-417e-acb2-57a702ee4d26",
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
            "ID" : "000b8386-7383-430a-8a9b-27a3324c293d",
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
            "ID" : "56993373-f67f-4bd8-902c-1e1a0879f10f",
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
            "ID" : "bac2866c-c9bf-46cd-9374-9fa4c5df8fff",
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
            "TargetElement" : "a82acc7c-922f-444a-a840-ae4ce7abdd40",
            "TargetElementDisplay" : "基础数据ID"
          } ],
          "DeleteRuleType" : 1,
          "AssoModelInfo" : {
            "MainObjCode" : "DGMOMGLSYMGJGZJCXXB",
            "ModelConfigId" : "Inspur.GS.DGMOMPT.DGMOMGL.gjgz.gjgz.Back.DGMOMGLSYMGJGZJCXXB"
          }
        } ],
        "ColumnID" : "86d3fd7b-55d4-4d87-b2ae-b6990c1913f6",
        "Code" : "MomToolinaId",
        "Name" : "基础数据ID",
        "ObjectType" : "Association",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "ae0288d5-30a0-49a2-9677-3107bb78c6e0",
        "LabelID" : "MomNumber",
        "ChildAssociations" : [ ],
        "ColumnID" : "d88ec8ba-eea8-4e72-92c9-4ffc17e6fd2a",
        "Code" : "MomNumber",
        "Name" : "数量",
        "MDataType" : "Decimal",
        "Length" : 18,
        "Precision" : 2,
        "EnableRtrim" : true
      }, {
        "ID" : "4f5c0a6e-ee3f-4901-9611-3d04aa804810",
        "LabelID" : "MomReservoirAreaId",
        "ChildAssociations" : [ {
          "ID" : "3cab085b-2906-4c97-b5f8-81ec5f21433f",
          "RefElementCollection" : [ {
            "ID" : "e6976f82-40e5-4681-8231-74fa567a75d5",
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
            "ID" : "0eec399c-7c4f-4925-880a-46ee3b52a3d1",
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
            "ID" : "d68b9447-55ff-4da8-80bd-5fd797cf4b2c",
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
            "ID" : "6d7f5731-0794-4906-a997-86ba2f45c3de",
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
              "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.gjgz.gjgz.Back.DGMOMGLSYMGJGZCRKMXB.DGMOMGLSYMGJGZCRKMXB.MomReservoirAreaId.MomReservoirAreaId_MomReservoirAreaType.0",
              "Index" : 0,
              "IsDefaultEnum" : true,
              "StringIndex" : "0",
              "Value" : "0",
              "Name" : "普通存储"
            }, {
              "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.gjgz.gjgz.Back.DGMOMGLSYMGJGZCRKMXB.DGMOMGLSYMGJGZCRKMXB.MomReservoirAreaId.MomReservoirAreaId_MomReservoirAreaType.1",
              "Index" : 1,
              "IsDefaultEnum" : false,
              "StringIndex" : "1",
              "Value" : "1",
              "Name" : "烘焙存储"
            }, {
              "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.gjgz.gjgz.Back.DGMOMGLSYMGJGZCRKMXB.DGMOMGLSYMGJGZCRKMXB.MomReservoirAreaId.MomReservoirAreaId_MomReservoirAreaType.2",
              "Index" : 2,
              "IsDefaultEnum" : false,
              "StringIndex" : "2",
              "Value" : "2",
              "Name" : "在制品存储"
            }, {
              "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.gjgz.gjgz.Back.DGMOMGLSYMGJGZCRKMXB.DGMOMGLSYMGJGZCRKMXB.MomReservoirAreaId.MomReservoirAreaId_MomReservoirAreaType.3",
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
            "TargetElement" : "4f5c0a6e-ee3f-4901-9611-3d04aa804810",
            "TargetElementDisplay" : "库区id"
          } ],
          "DeleteRuleType" : 1,
          "AssoModelInfo" : {
            "MainObjCode" : "DGMOMGLLJJCKGLKQXX",
            "ModelConfigId" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLLJJCKGLJCZL.DGMOMGLLJJCKGLJCZL.Back.DGMOMGLLJJCKGLKQXX"
          }
        } ],
        "ColumnID" : "72f04b86-a1dc-4753-86b3-3a15ab5016f8",
        "Code" : "MomReservoirAreaId",
        "Name" : "库区ID",
        "ObjectType" : "Association",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "df982d56-1d7e-4bda-b6ea-469c7dda2a24",
        "LabelID" : "MomGoodSalLocationId",
        "ChildAssociations" : [ {
          "ID" : "cce4b12d-b02f-47da-aa0a-e03fce754f89",
          "RefElementCollection" : [ {
            "ID" : "e42b3aa0-d517-4f82-bb74-fd7890a455b3",
            "LabelID" : "MomGoodsalLocationId_ID",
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
            "ID" : "8b83ab8f-541f-4ac0-8fb4-1711b4a52410",
            "LabelID" : "MomGoodsalLocationId_MomGoodsAllocation",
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
            "TargetElement" : "df982d56-1d7e-4bda-b6ea-469c7dda2a24",
            "TargetElementDisplay" : "货位ID"
          } ],
          "DeleteRuleType" : 1,
          "AssoModelInfo" : {
            "MainObjCode" : "DGMOMGLLJJCKGLHWXX",
            "ModelConfigId" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLLJJCKGLJCZL.DGMOMGLLJJCKGLJCZL.Back.DGMOMGLLJJCKGLHWXX"
          }
        } ],
        "ColumnID" : "deac077e-f87b-4cc4-99f9-7892606d14d0",
        "Code" : "MomGoodSalLocationId",
        "Name" : "货位ID",
        "ObjectType" : "Association",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "833f5807-7719-4c18-be93-8478280e1693",
        "LabelID" : "MomLendReturnNumber",
        "ChildAssociations" : [ ],
        "ColumnID" : "a4037001-8841-4381-b1ad-8f0f1452b23b",
        "Code" : "MomLendReturnNumber",
        "Name" : "借出还回数",
        "MDataType" : "Decimal",
        "Length" : 18,
        "Precision" : 2,
        "EnableRtrim" : true
      }, {
        "ID" : "d02058b2-99d7-4133-8a48-3a23c6af6cd1",
        "LabelID" : "MomReturnTime",
        "ChildAssociations" : [ ],
        "ColumnID" : "b758eb75-fc94-4368-a2f2-16ec7829e555",
        "Code" : "MomReturnTime",
        "Name" : "预计还回时间",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "a412ba90-e444-49a5-88ce-159e8d405340",
        "LabelID" : "MomScrapQuantity",
        "ChildAssociations" : [ ],
        "ColumnID" : "7c3b0a81-8e8c-424f-bf12-2b77867d078a",
        "Code" : "MomScrapQuantity",
        "Name" : "报废数量",
        "MDataType" : "Decimal",
        "Length" : 18,
        "Precision" : 2,
        "EnableRtrim" : true
      }, {
        "ID" : "797d5cad-6753-4e3d-937e-9e901a0df0a5",
        "LabelID" : "MomNotes",
        "ChildAssociations" : [ ],
        "ColumnID" : "cd6e66b9-697f-45ac-a878-37b92613be8c",
        "Code" : "MomNotes",
        "Name" : "备注",
        "MDataType" : "String",
        "Length" : 1000,
        "EnableRtrim" : true
      }, {
        "ID" : "7d2a7b21-6ed7-46f5-bf0a-17d6bdc50ee8",
        "LabelID" : "MomDataState",
        "ChildAssociations" : [ ],
        "ColumnID" : "29054a95-d6a7-4713-9f68-eb82af961b32",
        "Code" : "MomDataState",
        "Name" : "数据状态（0：有效 1：无效）",
        "MDataType" : "Boolean",
        "Length" : 1,
        "EnableRtrim" : true
      }, {
        "ID" : "9e27ab67-e236-4495-b605-55a33f5d8672",
        "LabelID" : "MomCreateEdit",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "4307e600-504c-4da8-832e-ebe76742063b",
          "LabelID" : "MomCreateEdit_CreatedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "20e0afab-93bc-4542-a4fa-adb6e9fc9c14",
          "Code" : "MomCreateEdit_CreatedBy",
          "Name" : "创建人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "f65b0ec3-3c24-43bc-a2e7-ba784fb56d9b",
          "LabelID" : "MomCreateEdit_CreatedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "2fde2779-fa5d-4cf6-bee9-55cb87fcef66",
          "Code" : "MomCreateEdit_CreatedOn",
          "Name" : "创建时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "053e1fe8-f8ce-4e08-934f-b77b10f536c0",
          "LabelID" : "MomCreateEdit_LastChangedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "9c7a1816-ab1b-4187-97fb-4731781ee909",
          "Code" : "MomCreateEdit_LastChangedBy",
          "Name" : "最后修改人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "7bc4f970-df7e-4b7a-bee9-f3a466d23af3",
          "LabelID" : "MomCreateEdit_LastChangedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "32efa153-12db-4f40-9a97-e2ae199f10b0",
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
          "f65b0ec3-3c24-43bc-a2e7-ba784fb56d9b" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
        }, {
          "7bc4f970-df7e-4b7a-bee9-f3a466d23af3" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
        }, {
          "4307e600-504c-4da8-832e-ebe76742063b" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
        }, {
          "053e1fe8-f8ce-4e08-934f-b77b10f536c0" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
        } ]
      }, {
        "ID" : "21d39b66-6e4c-4d6a-86c6-a6a6d711307d",
        "LabelID" : "MomScrapTime",
        "ChildAssociations" : [ ],
        "ColumnID" : "dcdd11d8-03b2-498e-8059-4d587bfb8efd",
        "Code" : "MomScrapTime",
        "Name" : "报废时间",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "7172a1b8-9bf0-4ff2-911f-7303bb458291",
        "LabelID" : "MomGJKCId",
        "ChildAssociations" : [ {
          "ID" : "a0e41035-ea67-4cb8-a482-cac1c409c2fd",
          "RefElementCollection" : [ {
            "ID" : "880af1c2-421b-4dcf-866b-cb65abb71278",
            "LabelID" : "MomGJKCId_MomPhysicalInventory",
            "ChildAssociations" : [ ],
            "ColumnID" : "a867b40d-27ae-4504-9128-d8611322473b",
            "Code" : "MomPhysicalInventory",
            "Name" : "实物库存",
            "MDataType" : "Decimal",
            "Length" : 18,
            "Precision" : 2,
            "IsRefElement" : true,
            "RefElementID" : "c8c7bf9a-982b-470e-a7b4-832cfccad764",
            "EnableRtrim" : true
          }, {
            "ID" : "f62448f5-239f-4ae9-b7c9-a27ac50eb0d0",
            "LabelID" : "MomGJKCId_ID",
            "ChildAssociations" : [ ],
            "ColumnID" : "1e0842c2-ffca-4dc0-867b-4ff5ab6cd32f",
            "Code" : "ID",
            "Name" : "主键",
            "MDataType" : "String",
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "03f50bd6-d460-459f-85c1-e6f1b3a3db88",
            "EnableRtrim" : true
          } ],
          "RefModelID" : "79094fba-be2c-4f5f-ba64-6d73f6992b3b",
          "RefModelName" : "工具工装库存表",
          "RefModelCode" : "DGMOMGLSYMGJGZKCB",
          "RefObjectID" : "481d1fb8-3fff-47a0-911b-7b28cbd9be74",
          "RefObjectCode" : "DGMOMGLSYMGJGZKCB",
          "RefObjectName" : "工具工装库存表",
          "KeyCollection" : [ {
            "RefDataModelName" : "",
            "SourceElement" : "03f50bd6-d460-459f-85c1-e6f1b3a3db88",
            "SourceElementDisplay" : "主键",
            "TargetElement" : "7172a1b8-9bf0-4ff2-911f-7303bb458291",
            "TargetElementDisplay" : "工具库存表ID"
          } ],
          "DeleteRuleType" : 1,
          "AssoModelInfo" : {
            "MainObjCode" : "DGMOMGLSYMGJGZKCB",
            "ModelConfigId" : "Inspur.GS.DGMOMPT.DGMOMGL.gjgz.gjgz.Back.DGMOMGLSYMGJGZKCB"
          }
        } ],
        "ColumnID" : "2eb51570-ef98-4f56-ba94-35fe0eae63cd",
        "Code" : "MomGJKCId",
        "Name" : "工具库存表ID",
        "ObjectType" : "Association",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "5f74da36-e01c-44b9-a381-ea858fefa248",
        "LabelID" : "ParentID",
        "ChildAssociations" : [ ],
        "ColumnID" : "be3cfd42-76d2-4785-b78a-a04b54125424",
        "Code" : "ParentID",
        "Name" : "工具工装出入库主表ID",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "cbc12c93-4e66-43e9-a6e6-40f3a1f92df4",
        "LabelID" : "MomDistributionStatus",
        "ChildAssociations" : [ ],
        "ColumnID" : "d35d8479-3ffe-4936-88e3-3d9a34a81a4e",
        "Code" : "MomDistributionStatus",
        "Name" : "发放状态",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.gjgz.gjgz.Back.DGMOMGLSYMGJGZCRKMXB.DGMOMGLSYMGJGZCRKMXB.MomDistributionStatus.0",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "0",
          "Value" : "0",
          "Name" : "未发放"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.gjgz.gjgz.Back.DGMOMGLSYMGJGZCRKMXB.DGMOMGLSYMGJGZCRKMXB.MomDistributionStatus.1",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "1",
          "Value" : "1",
          "Name" : "部分发放"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.gjgz.gjgz.Back.DGMOMGLSYMGJGZCRKMXB.DGMOMGLSYMGJGZCRKMXB.MomDistributionStatus.2",
          "Index" : 2,
          "IsDefaultEnum" : false,
          "StringIndex" : "2",
          "Value" : "2",
          "Name" : "已发放"
        } ]
      }, {
        "ID" : "a46626e8-cb8c-4cf7-aea8-d79a662dcfc8",
        "LabelID" : "MomDistributionNumber",
        "ChildAssociations" : [ ],
        "ColumnID" : "fbbfe92e-f2ee-4b5f-a6b5-34bd358afd30",
        "Code" : "MomDistributionNumber",
        "Name" : "发放数量",
        "MDataType" : "Decimal",
        "Length" : 18,
        "Precision" : 2,
        "EnableRtrim" : true
      }, {
        "ID" : "ff5de910-d5a5-4ddb-8903-3432237ad7f9",
        "LabelID" : "MomApplicationReason",
        "ChildAssociations" : [ ],
        "ColumnID" : "a2608307-4077-4b0a-84d0-ad85b82705bf",
        "Code" : "MomApplicationReason",
        "Name" : "申领原因",
        "MDataType" : "String",
        "Length" : 1000,
        "EnableRtrim" : true
      }, {
        "ID" : "0a0a24ed-3105-453d-a4f6-fc8edf238278",
        "LabelID" : "MomAssignmentGroup",
        "ChildAssociations" : [ ],
        "ColumnID" : "55cfbc7d-7ee7-4eaf-9e88-cd1cd250ce62",
        "Code" : "MomAssignmentGroup",
        "Name" : "申领班组（出库班组）",
        "MDataType" : "String",
        "Length" : 100,
        "EnableRtrim" : true
      }, {
        "ID" : "428a098f-8ebb-44a0-bd7e-9e241d527a2e",
        "LabelID" : "MomApplicant",
        "ChildAssociations" : [ ],
        "ColumnID" : "a3956646-603b-445e-a2e9-d7805cabdd1c",
        "Code" : "MomApplicant",
        "Name" : "申请人（出库人员）",
        "MDataType" : "String",
        "Length" : 100,
        "EnableRtrim" : true
      }, {
        "ID" : "ec317835-5054-48f2-8108-fbb5cebfceb7",
        "LabelID" : "MomReplaceReturnState",
        "ChildAssociations" : [ ],
        "ColumnID" : "aee3c6d0-076b-4096-bfa3-23eb3f6c0844",
        "Code" : "MomReplaceReturnState",
        "Name" : "更换还回状态",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.gjgz.gjgz.Back.DGMOMGLSYMGJGZCRKMXB.DGMOMGLSYMGJGZCRKMXB.MomReplaceReturnState.0",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "0",
          "Value" : "0",
          "Name" : "待归还"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.gjgz.gjgz.Back.DGMOMGLSYMGJGZCRKMXB.DGMOMGLSYMGJGZCRKMXB.MomReplaceReturnState.1",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "1",
          "Value" : "1",
          "Name" : "部分归还"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.gjgz.gjgz.Back.DGMOMGLSYMGJGZCRKMXB.DGMOMGLSYMGJGZCRKMXB.MomReplaceReturnState.2",
          "Index" : 2,
          "IsDefaultEnum" : false,
          "StringIndex" : "2",
          "Value" : "2",
          "Name" : "已归还"
        } ]
      }, {
        "ID" : "87a413ef-2fe7-46b1-acc7-d7b648aee496",
        "LabelID" : "MomReplaceNumber",
        "ChildAssociations" : [ ],
        "ColumnID" : "5151f4d5-cf00-4d98-9be2-56eb1ed24313",
        "Code" : "MomReplaceNumber",
        "Name" : "已更换数量",
        "MDataType" : "Decimal",
        "Length" : 18,
        "Precision" : 2,
        "EnableRtrim" : true
      }, {
        "ID" : "09e4c653-7bb1-4cc8-aeb1-7a7c601a5de2",
        "LabelID" : "MomGJKCMXId",
        "ChildAssociations" : [ ],
        "ColumnID" : "6a802515-d2d7-447f-8afe-cb73e3673715",
        "Code" : "MomGJKCMXId",
        "Name" : "工具工装库存明细id",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "946588c1-0d08-439c-be23-a6da4a25cecb",
        "LabelID" : "MomActualFFKcMxId",
        "ChildAssociations" : [ ],
        "ColumnID" : "771062ee-f444-404b-a4ba-12a936ab9c9a",
        "Code" : "MomActualFFKcMxId",
        "Name" : "实际发放的库存明细id",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "2637d0c1-4bab-4fea-9c7a-b6354beb909a",
        "LabelID" : "MomBorrowingStatus",
        "ChildAssociations" : [ ],
        "ColumnID" : "2d3433a5-8fd9-49c7-bfe3-5b909e97f6d0",
        "Code" : "MomBorrowingStatus",
        "Name" : "借用状态",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.gjgz.gjgz.Back.DGMOMGLSYMGJGZCRKMXB.DGMOMGLSYMGJGZCRKMXB.MomBorrowingStatus.0",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "0",
          "Value" : "0",
          "Name" : " "
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.gjgz.gjgz.Back.DGMOMGLSYMGJGZCRKMXB.DGMOMGLSYMGJGZCRKMXB.MomBorrowingStatus.1",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "1",
          "Value" : "1",
          "Name" : "长借"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.gjgz.gjgz.Back.DGMOMGLSYMGJGZCRKMXB.DGMOMGLSYMGJGZCRKMXB.MomBorrowingStatus.2",
          "Index" : 2,
          "IsDefaultEnum" : false,
          "StringIndex" : "2",
          "Value" : "2",
          "Name" : "临借"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.gjgz.gjgz.Back.DGMOMGLSYMGJGZCRKMXB.DGMOMGLSYMGJGZCRKMXB.MomBorrowingStatus.3",
          "Index" : 3,
          "IsDefaultEnum" : false,
          "StringIndex" : "3",
          "Value" : "3",
          "Name" : "续借"
        } ]
      }, {
        "ID" : "1f28d568-ce52-4ed0-8179-cf06bcc9e895",
        "LabelID" : "MomIsSendMsg",
        "ChildAssociations" : [ ],
        "ColumnID" : "d84124d0-3bed-410f-811c-9e32c35cbb8f",
        "Code" : "MomIsSendMsg",
        "Name" : "是否发送消息给申请人和经手人",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      } ],
      "RefObjectName" : "793dc370-f213-4408-8e1e-217aacba6e72",
      "LogicDeleteControlInfo" : {
        "EnableLogicDelete" : true,
        "LogicDeleteControlElementId" : "7d2a7b21-6ed7-46f5-bf0a-17d6bdc50ee8"
      },
      "ColumnGenerateID" : {
        "ColumnParameters" : [ ],
        "ElementID" : "ee6bfc71-45bd-424d-ba3c-7c2ac482a4e2",
        "GenerateType" : "Guid"
      },
      "BelongModelID" : "e12949dc-e43c-4d9f-aa07-af5b55d0aa60"
    },
    "Variables" : {
      "ID" : "8c3d919f-35ee-4a08-8f53-5074a8a85043",
      "Code" : "DGMOMGLSYMGJGZCRKMXBVariable",
      "Name" : "工具工装出入库明细表变量",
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