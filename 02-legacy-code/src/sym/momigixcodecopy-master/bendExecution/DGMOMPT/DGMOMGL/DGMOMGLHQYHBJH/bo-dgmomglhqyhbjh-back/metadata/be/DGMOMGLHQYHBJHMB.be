{
  "Header" : {
    "Code" : "DGMOMGLHQYHBJHMB",
    "Type" : "GSPBusinessEntity",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHBJH.DGMOMGLHQYHBJH.Back",
    "CertId" : null,
    "Name" : "烘焙计划模板",
    "FileName" : "DGMOMGLHQYHBJHMB.be",
    "BizobjectID" : "729a2816-3d1f-6da3-8177-869f7b92cb05",
    "Language" : null,
    "Extendable" : false,
    "ID" : "80ed7051-a32a-4545-a0c7-ee5d0d9818fd",
    "IsTranslating" : false
  },
  "Refs" : [ {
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
      "ID" : "62bfc28d-e441-4dd6-86ab-2b98235f15d9",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHBJH.DGMOMGLHQYHBJH.Back",
      "Code" : "DGMOMGLHQYHBJHMB.be",
      "Name" : "DGMOMGLHQYHBJHMB.be",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "729a2816-3d1f-6da3-8177-869f7b92cb05"
    }
  } ],
  "Content" : {
    "ID" : "80ed7051-a32a-4545-a0c7-ee5d0d9818fd",
    "Code" : "DGMOMGLHQYHBJHMB",
    "Name" : "烘焙计划模板",
    "GeneratingAssembly" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHBJH.DGMOMGLHQYHBJH.Back",
    "IsUseNamespaceConfig" : true,
    "VersionControlInfo" : {
      "VersionControlElementId" : "acedb50d-be5c-4144-8a2d-c629887e19a2"
    },
    "IsSimplifyGen" : true,
    "MainObject" : {
      "ID" : "fa6353c4-6725-4edd-93e6-b2b1bd154d6c",
      "Code" : "DGMOMGLHQYHBJHMB",
      "Name" : "烘焙计划模板",
      "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHBJH.DGMOMGLHQYHBJH.Back.DGMOMGLHQYHBJHMB.DGMOMGLHQYHBJHMB",
      "ContainElements" : [ {
        "ID" : "b0424688-6f8d-4b4d-8083-e72dd3c67b1b",
        "LabelID" : "ID",
        "ChildAssociations" : [ ],
        "ColumnID" : "7e280847-84f8-47d0-8fbf-b41b023771c7",
        "Code" : "ID",
        "Name" : "主键",
        "MDataType" : "String",
        "Length" : 36,
        "IsRequire" : true,
        "EnableRtrim" : true
      }, {
        "ID" : "acedb50d-be5c-4144-8a2d-c629887e19a2",
        "LabelID" : "Version",
        "ChildAssociations" : [ ],
        "ColumnID" : "4d0554da-86e9-453d-911c-e349e1926c06",
        "Code" : "Version",
        "Name" : "版本",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "bc956089-3b88-4ae9-9c45-442819891d9d",
        "LabelID" : "MomWareHouseId",
        "ChildAssociations" : [ {
          "ID" : "0f7a1e66-fcba-4690-9d3b-e8f394555de2",
          "RefElementCollection" : [ {
            "ID" : "218c3300-c37f-4bef-b4a2-51c3bc7b85a8",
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
            "ID" : "cd3ecc6b-054f-42ba-a25f-9d4588740233",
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
            "ID" : "8769711d-d0b9-469e-848b-7866e47fc814",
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
            "TargetElement" : "bc956089-3b88-4ae9-9c45-442819891d9d",
            "TargetElementDisplay" : "仓库id"
          } ],
          "AssoModelInfo" : {
            "MainObjCode" : "DGMOMGLLJJCKGLCKXX",
            "ModelConfigId" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLLJJCKGLJCZL.DGMOMGLLJJCKGLJCZL.Back.DGMOMGLLJJCKGLCKXX"
          }
        } ],
        "ColumnID" : "5c3fb567-380e-4920-b03b-165a3f292a1a",
        "Code" : "MomWareHouseId",
        "Name" : "仓库id",
        "ObjectType" : "Association",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "46f06226-4a12-4e5f-af7c-790977435c5b",
        "LabelID" : "MomTemplateName",
        "ChildAssociations" : [ ],
        "ColumnID" : "83980892-1dc1-4f69-8300-52fce8a9e3d8",
        "Code" : "MomTemplateName",
        "Name" : "模板名称",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "04738552-366a-4a9c-ae1f-5e1f1f65ba80",
        "LabelID" : "MomCreateEdit",
        "ChildAssociations" : [ ],
        "ColumnID" : "51d2f2df-f876-4a37-8bf1-a4db54cb61d4",
        "Code" : "MomCreateEdit",
        "Name" : "数据新增和更新的人和时间",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "12944ff7-3270-4eea-92d0-12043a9e8a56",
        "LabelID" : "MomDataState",
        "ChildAssociations" : [ ],
        "ColumnID" : "ed1bdff6-5eb7-4a25-8475-511d03db07cc",
        "Code" : "MomDataState",
        "Name" : "数据状态(0:有效，1:无效)",
        "MDataType" : "Boolean",
        "Length" : 1,
        "EnableRtrim" : true
      } ],
      "ContainChildObjects" : [ {
        "ID" : "bc4e327b-b551-430b-9282-1d7b7684e4d2",
        "Code" : "DGMOMGLHQYHBJHMBMX",
        "Name" : "烘焙计划模板明细",
        "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHBJH.DGMOMGLHQYHBJH.Back.DGMOMGLHQYHBJHMB.DGMOMGLHQYHBJHMBMX",
        "ContainElements" : [ {
          "ID" : "ad4aff8a-faa1-4f4b-8625-538afe0e7182",
          "LabelID" : "ID",
          "ChildAssociations" : [ ],
          "ColumnID" : "6ca24dfc-5176-4f22-8049-9d5fdfad9783",
          "Code" : "ID",
          "Name" : "主键",
          "MDataType" : "String",
          "Length" : 36,
          "IsRequire" : true,
          "EnableRtrim" : true
        }, {
          "ID" : "bdffd8a1-749c-4ca9-a2c3-a005c2819122",
          "LabelID" : "ParentID",
          "ChildAssociations" : [ ],
          "ColumnID" : "bc648137-bbec-4bf7-83c3-9c5a49d9721f",
          "Code" : "ParentID",
          "Name" : "上级对象主键",
          "MDataType" : "String",
          "Length" : 36,
          "IsRequire" : true,
          "EnableRtrim" : true
        }, {
          "ID" : "07757b8d-f181-4678-980f-af0bcc68687f",
          "LabelID" : "MomMaterialId",
          "ChildAssociations" : [ {
            "ID" : "6e1d456f-3c01-4d2e-aad0-4852c5462f20",
            "RefElementCollection" : [ {
              "ID" : "3a583838-7908-4048-8da0-300c6d3e780d",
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
              "ID" : "1b458c2f-3189-4784-871b-7c8dd6ddc8d4",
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
              "ID" : "fef7ded4-b8a7-472e-9285-850c81608d48",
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
              "ID" : "d4267159-11f2-4a12-8499-334f4bc36c15",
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
              "ID" : "c2ac678f-7ef9-4773-9892-4b4f2422f0ae",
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
            }, {
              "ID" : "d0a117cc-95ea-4999-aa62-0bbc8c129ca7",
              "LabelID" : "MomMaterialId_MomUnit",
              "ChildAssociations" : [ ],
              "ColumnID" : "55454a41-cf4f-4336-a2b4-a684cb316bdd",
              "Code" : "MomUnit",
              "Name" : "单位",
              "MDataType" : "String",
              "Length" : 255,
              "IsRefElement" : true,
              "RefElementID" : "d7a8ab78-9bba-42cf-bb57-13e7ca5adb2a",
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
              "TargetElement" : "07757b8d-f181-4678-980f-af0bcc68687f",
              "TargetElementDisplay" : "物料id"
            } ],
            "AssoModelInfo" : {
              "MainObjCode" : "DGMOMGLLJJCKGLJCSJWH",
              "ModelConfigId" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLLJJCKGLHCRJK.DGMOMGLLJJCKGLHCRJK.Back.DGMOMGLLJJCKGLJCSJWH"
            }
          } ],
          "ColumnID" : "db1668fe-a979-4b02-8ece-a16f7689f366",
          "Code" : "MomMaterialId",
          "Name" : "物料id",
          "ObjectType" : "Association",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "b85d9cba-a67a-40c2-a2f5-677e7a4794a2",
          "LabelID" : "MomSafetyStock",
          "ChildAssociations" : [ ],
          "ColumnID" : "ec3661df-d269-415f-8b5c-e077c7723826",
          "Code" : "MomSafetyStock",
          "Name" : "安全库存",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "3352bf15-4a6b-4070-9051-97457e178294",
          "LabelID" : "MomCreateEdit",
          "ChildAssociations" : [ ],
          "ColumnID" : "70024bbd-8c16-4f69-a690-4886ff0fe1fd",
          "Code" : "MomCreateEdit",
          "Name" : "数据新增和更新的人和时间",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "30642e4c-8e0f-4f6e-b0f3-b73326cf1f03",
          "LabelID" : "MomDataState",
          "ChildAssociations" : [ ],
          "ColumnID" : "3a10778e-8e7c-4c70-9f08-1c246af73038",
          "Code" : "MomDataState",
          "Name" : "数据状态(0:有效，1:无效)",
          "MDataType" : "Boolean",
          "Length" : 1,
          "EnableRtrim" : true
        } ],
        "RefObjectName" : "fcf5e3b9-5906-4f39-9475-460d4f9c92a4",
        "ObjectType" : 1,
        "LogicDeleteControlInfo" : {
          "EnableLogicDelete" : true,
          "LogicDeleteControlElementId" : "30642e4c-8e0f-4f6e-b0f3-b73326cf1f03"
        },
        "ColumnGenerateID" : {
          "ColumnParameters" : [ ],
          "ElementID" : "ad4aff8a-faa1-4f4b-8625-538afe0e7182",
          "GenerateType" : "Guid"
        },
        "BelongModelID" : "80ed7051-a32a-4545-a0c7-ee5d0d9818fd",
        "Keys" : [ {
          "RefDataModelName" : "",
          "SourceElement" : "bdffd8a1-749c-4ca9-a2c3-a005c2819122",
          "SourceElementDisplay" : "上级对象主键",
          "TargetElement" : "b0424688-6f8d-4b4d-8083-e72dd3c67b1b",
          "TargetElementDisplay" : "主键"
        } ],
        "ParentObjectID" : "fa6353c4-6725-4edd-93e6-b2b1bd154d6c"
      } ],
      "RefObjectName" : "5fab3e16-38ed-4e1d-8195-2289c712a326",
      "LogicDeleteControlInfo" : {
        "EnableLogicDelete" : true,
        "LogicDeleteControlElementId" : "12944ff7-3270-4eea-92d0-12043a9e8a56"
      },
      "ColumnGenerateID" : {
        "ColumnParameters" : [ ],
        "ElementID" : "b0424688-6f8d-4b4d-8083-e72dd3c67b1b",
        "GenerateType" : "Guid"
      },
      "ContainConstraints" : [ {
        "ID" : "d1287388-d17a-49e7-9237-00b9d858f62f",
        "Code" : "check",
        "Name" : "校验",
        "ConstraintMessage" : "同一仓库下不能有相同的模板！",
        "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHBJH.DGMOMGLHQYHBJH.Back.DGMOMGLHQYHBJHMB.DGMOMGLHQYHBJHMB.check",
        "ElementList" : [ {
          "ID" : "bc956089-3b88-4ae9-9c45-442819891d9d",
          "LabelID" : "MomWareHouseId",
          "ChildAssociations" : [ {
            "ID" : "0f7a1e66-fcba-4690-9d3b-e8f394555de2",
            "RefElementCollection" : [ {
              "ID" : "218c3300-c37f-4bef-b4a2-51c3bc7b85a8",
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
              "ID" : "cd3ecc6b-054f-42ba-a25f-9d4588740233",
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
              "ID" : "8769711d-d0b9-469e-848b-7866e47fc814",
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
              "TargetElement" : "bc956089-3b88-4ae9-9c45-442819891d9d",
              "TargetElementDisplay" : "仓库id"
            } ],
            "AssoModelInfo" : {
              "MainObjCode" : "DGMOMGLLJJCKGLCKXX",
              "ModelConfigId" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLLJJCKGLJCZL.DGMOMGLLJJCKGLJCZL.Back.DGMOMGLLJJCKGLCKXX"
            }
          } ],
          "ColumnID" : "5c3fb567-380e-4920-b03b-165a3f292a1a",
          "Code" : "MomWareHouseId",
          "Name" : "仓库id",
          "ObjectType" : "Association",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "46f06226-4a12-4e5f-af7c-790977435c5b",
          "LabelID" : "MomTemplateName",
          "ChildAssociations" : [ ],
          "ColumnID" : "83980892-1dc1-4f69-8300-52fce8a9e3d8",
          "Code" : "MomTemplateName",
          "Name" : "模板名称",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "12944ff7-3270-4eea-92d0-12043a9e8a56",
          "LabelID" : "MomDataState",
          "ChildAssociations" : [ ],
          "ColumnID" : "ed1bdff6-5eb7-4a25-8475-511d03db07cc",
          "Code" : "MomDataState",
          "Name" : "数据状态(0:有效，1:无效)",
          "MDataType" : "Boolean",
          "Length" : 1,
          "EnableRtrim" : true
        } ]
      } ],
      "BelongModelID" : "80ed7051-a32a-4545-a0c7-ee5d0d9818fd"
    },
    "Variables" : {
      "ID" : "acca6a0c-97fe-4582-92cd-6c563856fc20",
      "Code" : "DGMOMGLHQYHBJHMBVariable",
      "Name" : "烘焙计划模板变量",
      "I18nResourceInfoPrefix" : ""
    },
    "ComponentAssemblyName" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHBJH.DGMOMGLHQYHBJH.Back"
  },
  "ExtendRule" : null,
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYHBJH/bo-dgmomglhqyhbjh-back/metadata/be",
  "ExtendProperty" : "{\"enableEntryBills\":false}",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}