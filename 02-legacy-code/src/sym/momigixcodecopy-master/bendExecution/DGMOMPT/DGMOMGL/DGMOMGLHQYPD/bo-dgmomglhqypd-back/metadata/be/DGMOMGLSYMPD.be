{
  "Header" : {
    "Code" : "DGMOMGLSYMPD",
    "Type" : "GSPBusinessEntity",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYPD.DGMOMGLHQYPD.Back",
    "CertId" : null,
    "Name" : "盘点任务",
    "FileName" : "DGMOMGLSYMPD.be",
    "BizobjectID" : "ae9f1123-c4cc-495a-a600-379f0f159a2c",
    "Language" : null,
    "Extendable" : false,
    "ID" : "835543ac-6e7c-4a1f-8e6e-1b01008eb701",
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
      "ID" : "90cd86d6-dcc5-4907-b058-4cd940443de7",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLLJJCKGLHCRJK.DGMOMGLLJJCKGLHCRJK.Back",
      "Code" : "DGMOMGLLJJCKGLKCMX",
      "Name" : "库存明细",
      "Type" : "GSPBusinessEntity",
      "BizobjectID" : "2ff5ae52-f3cb-20da-81eb-5f98aa9232b1"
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
      "ID" : "c31ae4d9-8ee1-43ec-a526-09720fb3f4c9",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.Gsp.Sys.User",
      "Code" : "GspUser",
      "Name" : "用户",
      "Type" : "GSPBusinessEntity",
      "BizobjectID" : "User"
    }
  }, {
    "DependentMetadata" : {
      "ID" : "e9f11515-8d28-41c0-b152-5ae1d87826cf",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLLJJCKGLHCRJK.DGMOMGLLJJCKGLHCRJK.Back",
      "Code" : "DGMOMGLLJJCKGLSLCRK",
      "Name" : "申领出入库信息",
      "Type" : "GSPBusinessEntity",
      "BizobjectID" : "2ff5ae52-f3cb-20da-81eb-5f98aa9232b1"
    }
  }, {
    "DependentMetadata" : {
      "ID" : "6b926b2b-dc8c-450f-a320-993eb9934e0e",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYPD.DGMOMGLHQYPD.Back",
      "Code" : "DGMOMGLSYMPD.be",
      "Name" : "DGMOMGLSYMPD.be",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "ae9f1123-c4cc-495a-a600-379f0f159a2c"
    }
  } ],
  "Content" : {
    "ID" : "835543ac-6e7c-4a1f-8e6e-1b01008eb701",
    "Code" : "DGMOMGLSYMPD",
    "Name" : "盘点任务",
    "GeneratingAssembly" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYPD.DGMOMGLHQYPD.Back",
    "IsUseNamespaceConfig" : true,
    "VersionControlInfo" : {
      "VersionControlElementId" : "9ece376e-ceac-4aee-9906-27d9679522a8"
    },
    "IsSimplifyGen" : true,
    "MainObject" : {
      "ID" : "2fc8fc8c-df0f-410a-9b9d-85e7c25df64a",
      "Code" : "DGMOMGLSYMPD",
      "Name" : "盘点任务",
      "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYPD.DGMOMGLHQYPD.Back.DGMOMGLSYMPD.DGMOMGLSYMPD",
      "ContainElements" : [ {
        "ID" : "65da6363-bdf8-4001-b4eb-1282f12d7943",
        "LabelID" : "ID",
        "ChildAssociations" : [ ],
        "ColumnID" : "dcb26398-eedb-4984-b70e-be67394cc129",
        "Code" : "ID",
        "Name" : "主键",
        "MDataType" : "String",
        "Length" : 36,
        "IsRequire" : true,
        "EnableRtrim" : true
      }, {
        "ID" : "9ece376e-ceac-4aee-9906-27d9679522a8",
        "LabelID" : "Version",
        "ChildAssociations" : [ ],
        "ColumnID" : "b0698145-ae4a-4cc7-9984-adb7f6ef4264",
        "Code" : "Version",
        "Name" : "版本",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "fa83d567-306e-477a-86fd-8d4f0e832d57",
        "LabelID" : "MomTaskCode",
        "ChildAssociations" : [ ],
        "ColumnID" : "90680a72-747e-480e-80c0-34fd279b3aa4",
        "Code" : "MomTaskCode",
        "Name" : "任务编号",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "BillCodeConfig" : {
          "CanBillCode" : true,
          "CodeGenerateOccasion" : "SavingTime",
          "BillCodeName" : "盘点任务编号",
          "BillCodeID" : "b0adb90f-94f2-400a-a6f2-78c7edfe9019"
        }
      }, {
        "ID" : "0a5d96b7-bdbd-4d5c-886d-52119428adb3",
        "LabelID" : "MomWareHouseId",
        "ChildAssociations" : [ {
          "ID" : "fd34ae99-6fa2-4891-8111-4e4511852644",
          "RefElementCollection" : [ {
            "ID" : "763d0e7f-9352-4cfe-b42f-a93de0d9a161",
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
            "ID" : "33ac0406-9b03-4fdb-83b4-00546ab2d4c8",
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
            "ID" : "c0b4df49-b976-4005-ab69-7d0f2dd5c126",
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
          }, {
            "ID" : "70b77d17-e587-4cf4-a214-9a347a947d1a",
            "LabelID" : "MomWareHouseId_MomWarehouseHead",
            "ChildAssociations" : [ ],
            "ColumnID" : "347296dd-b30a-436e-beac-b61d6fc4849a",
            "Code" : "MomWarehouseHead",
            "Name" : "仓库负责人",
            "ObjectType" : "Association",
            "MDataType" : "String",
            "Length" : 100,
            "IsRefElement" : true,
            "RefElementID" : "352ce20e-6ac0-445d-8524-b08e9a7375c5",
            "EnableRtrim" : true
          }, {
            "ID" : "f07f24af-8e8e-4bcc-a93d-a440c1c3de85",
            "LabelID" : "MomWareHouseId_MomAffiliatedFactory",
            "ChildAssociations" : [ ],
            "ColumnID" : "7ee437dd-0bed-43de-b1be-2cbe508628ed",
            "Code" : "MomAffiliatedFactory",
            "Name" : "所属工厂",
            "ObjectType" : "Association",
            "MDataType" : "String",
            "Length" : 100,
            "IsRefElement" : true,
            "RefElementID" : "0ec42075-0e05-4774-b3d9-330119c68a4d",
            "EnableRtrim" : true
          }, {
            "ID" : "d921bfc3-7f8f-432d-a8d3-0ed7829c6055",
            "LabelID" : "MomWareHouseId_MomWarehouseHead_ID",
            "ChildAssociations" : [ ],
            "ColumnID" : "634b6100-feab-41e0-be8f-6f30987ac7fd",
            "Code" : "ID(MomWarehouseHead)",
            "Name" : "ID",
            "MDataType" : "String",
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "d2479c3e-5de6-4a35-9e01-0d67b926fe21",
            "EnableRtrim" : true
          }, {
            "ID" : "b7c841e2-1376-463b-ab1f-ecf96b55d5da",
            "LabelID" : "MomWareHouseId_MomWarehouseHead_Name",
            "ChildAssociations" : [ ],
            "ColumnID" : "55569631-de1d-46a5-bf27-2d9663989d58",
            "Code" : "Name(MomWarehouseHead)",
            "Name" : "名称",
            "MDataType" : "String",
            "Length" : 36,
            "IsMultiLanguage" : true,
            "IsRefElement" : true,
            "RefElementID" : "f362a867-d1b0-49d9-a4e6-61a8911862a6",
            "EnableRtrim" : true
          }, {
            "ID" : "bb2a3bdd-1245-4c33-9785-3beee9c501a8",
            "LabelID" : "MomWareHouseId_Workshopld",
            "ChildAssociations" : [ ],
            "ColumnID" : "02a5ed82-31a1-4765-a7aa-a10f31761a54",
            "Code" : "Workshopld",
            "Name" : "数据所属车间",
            "MDataType" : "String",
            "Length" : 255,
            "IsRefElement" : true,
            "RefElementID" : "b6e3acb4-1944-48a5-bdd1-d754637648fe",
            "EnableRtrim" : true
          }, {
            "ID" : "e8fd99fc-e7f7-4165-8b0f-c88baafb9a71",
            "LabelID" : "MomWareHouseId_MomAffiliatedFactory_ID",
            "ChildAssociations" : [ ],
            "ColumnID" : "d8df55d8-5d2a-447e-92bb-c9a5a52cd738",
            "Code" : "ID(MomAffiliatedFactory)",
            "Name" : "主键",
            "MDataType" : "String",
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "177c7ae8-45fd-4f11-92f9-7eda10ff3025",
            "EnableRtrim" : true
          }, {
            "ID" : "ae8a74f8-17ec-4716-9bca-b56749d3ff19",
            "LabelID" : "MomWareHouseId_MomAffiliatedFactory_MomFactoryName",
            "ChildAssociations" : [ ],
            "ColumnID" : "0addebcb-fa9e-41c7-b902-0f6ca067fa88",
            "Code" : "MomFactoryName(MomAffiliatedFactory)",
            "Name" : "工厂名称",
            "MDataType" : "String",
            "Length" : 36,
            "IsMultiLanguage" : true,
            "IsRefElement" : true,
            "RefElementID" : "89b85cfc-5132-4f81-a605-2044649842c0",
            "EnableRtrim" : true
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
            "TargetElement" : "0a5d96b7-bdbd-4d5c-886d-52119428adb3",
            "TargetElementDisplay" : ""
          } ],
          "AssoModelInfo" : {
            "MainObjCode" : "DGMOMGLLJJCKGLCKXX",
            "ModelConfigId" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLLJJCKGLJCZL.DGMOMGLLJJCKGLJCZL.Back.DGMOMGLLJJCKGLCKXX"
          }
        } ],
        "ColumnID" : "6a8a0b71-fa69-40d4-ae0a-e849bf7ca8a8",
        "Code" : "MomWareHouseId",
        "Name" : "盘点仓库",
        "ObjectType" : "Association",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "cbcfcbdf-9f6d-4f2d-b8a1-ce49d68f6431",
        "LabelID" : "MomReservoirArea",
        "ChildAssociations" : [ {
          "ID" : "af847124-3b27-4515-a8b9-a5e1dd729269",
          "RefElementCollection" : [ {
            "ID" : "62fff9aa-2f47-4663-83f0-e1baad5c4de0",
            "LabelID" : "MomReservoirArea_ID",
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
            "ID" : "52b726c9-56b1-4dc0-920f-0f73375e9799",
            "LabelID" : "MomReservoirArea_MomReservoirAreaCode",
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
            "ID" : "81500d53-528c-4072-8322-af9ebebf1a8e",
            "LabelID" : "MomReservoirArea_MomReservoirAreaName",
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
            "ID" : "56f30a6f-dfc9-4f49-baff-b35d5e8d075f",
            "LabelID" : "MomReservoirArea_MomReservoirAreaType",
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
              "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYPD.DGMOMGLHQYPD.Back.DGMOMGLSYMPD.DGMOMGLSYMPD.MomReservoirArea.MomReservoirArea_MomReservoirAreaType.0",
              "Index" : 0,
              "IsDefaultEnum" : true,
              "StringIndex" : "0",
              "Value" : "0",
              "Name" : "普通存储"
            }, {
              "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYPD.DGMOMGLHQYPD.Back.DGMOMGLSYMPD.DGMOMGLSYMPD.MomReservoirArea.MomReservoirArea_MomReservoirAreaType.1",
              "Index" : 1,
              "IsDefaultEnum" : false,
              "StringIndex" : "1",
              "Value" : "1",
              "Name" : "烘焙存储"
            }, {
              "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYPD.DGMOMGLHQYPD.Back.DGMOMGLSYMPD.DGMOMGLSYMPD.MomReservoirArea.MomReservoirArea_MomReservoirAreaType.2",
              "Index" : 2,
              "IsDefaultEnum" : false,
              "StringIndex" : "2",
              "Value" : "2",
              "Name" : "在制品存储"
            }, {
              "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYPD.DGMOMGLHQYPD.Back.DGMOMGLSYMPD.DGMOMGLSYMPD.MomReservoirArea.MomReservoirArea_MomReservoirAreaType.3",
              "Index" : 3,
              "IsDefaultEnum" : false,
              "StringIndex" : "3",
              "Value" : "3",
              "Name" : "超期检修存储"
            }, {
              "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYPD.DGMOMGLHQYPD.Back.DGMOMGLSYMPD.DGMOMGLSYMPD.MomReservoirArea.MomReservoirArea_MomReservoirAreaType.4",
              "Index" : 4,
              "IsDefaultEnum" : false,
              "StringIndex" : "4",
              "Value" : "4",
              "Name" : "报废存储"
            } ]
          }, {
            "ID" : "ca7489f9-c574-48bc-81eb-ebb67344f3be",
            "LabelID" : "MomReservoirArea_MomAssignmentGroup",
            "ChildAssociations" : [ ],
            "ColumnID" : "6442398d-24c9-4953-8b4a-1bc15b9cdd9d",
            "Code" : "MomAssignmentGroup",
            "Name" : "所属作业组",
            "ObjectType" : "Association",
            "MDataType" : "String",
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "6acc494d-98b1-4f79-a4ed-3d65e0856189",
            "EnableRtrim" : true
          }, {
            "ID" : "82b2f627-02dc-49c5-ab41-e122b7522f89",
            "LabelID" : "MomReservoirArea_MomWarehouseName_ID",
            "ChildAssociations" : [ ],
            "ColumnID" : "ad7c9477-b1af-4070-bf88-a9a411ddc97d",
            "Code" : "ID(MomWarehouseName)",
            "Name" : "主键",
            "MDataType" : "String",
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "db891357-c68a-4cb2-914f-f7617883b9b1",
            "EnableRtrim" : true
          }, {
            "ID" : "fc828141-38a5-4ddc-ace0-3f01c7d0bb19",
            "LabelID" : "MomReservoirArea_MomWarehouseName_MomWarehouseName",
            "ChildAssociations" : [ ],
            "ColumnID" : "ac703446-d974-43fa-8454-bc7885631938",
            "Code" : "MomWarehouseName(MomWarehouseName)",
            "Name" : "仓库名称",
            "MDataType" : "String",
            "Length" : 99,
            "IsRefElement" : true,
            "RefElementID" : "ce6e1cc9-2dad-4364-bc23-6567aa25dfda",
            "EnableRtrim" : true
          }, {
            "ID" : "e2199211-8801-46e3-b3c3-910b5c65f16a",
            "LabelID" : "MomReservoirArea_MomAssignmentGroup_ID",
            "ChildAssociations" : [ ],
            "ColumnID" : "45e6bbf3-99ca-4a3f-b6ee-51746ecc884a",
            "Code" : "ID(MomAssignmentGroup)",
            "Name" : "主键",
            "MDataType" : "String",
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "656356f0-41b8-40f0-b442-b7c2eac7c7f0",
            "EnableRtrim" : true
          }, {
            "ID" : "0cd6b8ac-c98d-4208-96d6-f715f86398bb",
            "LabelID" : "MomReservoirArea_MomAssignmentGroup_MomTeamName",
            "ChildAssociations" : [ ],
            "ColumnID" : "012f52ed-8296-437e-952d-f5442ce28c06",
            "Code" : "MomTeamName(MomAssignmentGroup)",
            "Name" : "班组名称",
            "MDataType" : "String",
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "85161088-4b60-4c90-8b57-1e7e99e35db6",
            "EnableRtrim" : true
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
            "TargetElement" : "cbcfcbdf-9f6d-4f2d-b8a1-ce49d68f6431",
            "TargetElementDisplay" : "盘点库区"
          } ],
          "ForeignKeyConstraintType" : 0,
          "DeleteRuleType" : 1,
          "AssoModelInfo" : {
            "MainObjCode" : "DGMOMGLLJJCKGLKQXX",
            "ModelConfigId" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLLJJCKGLJCZL.DGMOMGLLJJCKGLJCZL.Back.DGMOMGLLJJCKGLKQXX"
          }
        } ],
        "ColumnID" : "bd556303-ea39-4a0a-9a36-e2e29bf582aa",
        "Code" : "MomReservoirArea",
        "Name" : "盘点库区",
        "ObjectType" : "Association",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "e3b09323-b99f-4598-8347-4cf4eaa6b590",
        "LabelID" : "MomInventoryDetailsId",
        "ChildAssociations" : [ {
          "ID" : "119acb36-80be-4e57-a13c-45521a3cec4f",
          "RefElementCollection" : [ {
            "ID" : "0ee71475-b0cb-4232-82fa-3201a93db6a4",
            "LabelID" : "MomInventoryDetailsId_ID",
            "ChildAssociations" : [ ],
            "ColumnID" : "4fee5bc4-dccc-4e43-a59b-a08f848dab37",
            "Code" : "ID",
            "Name" : "主键",
            "MDataType" : "String",
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "3b3626ba-2bb4-4f5a-b8bf-5589001e6f89",
            "EnableRtrim" : true
          }, {
            "ID" : "c771e35b-830e-4156-84f4-4f23fcef8b07",
            "LabelID" : "MomInventoryDetailsId_MomlnOrOutBoundId",
            "ChildAssociations" : [ ],
            "ColumnID" : "78904675-9a1b-459a-90e8-31e1303c7e41",
            "Code" : "MomlnOrOutBoundId",
            "Name" : "出入库明细id",
            "ObjectType" : "Association",
            "MDataType" : "String",
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "8913084e-c6f1-4686-8df2-530168a8104a",
            "EnableRtrim" : true
          }, {
            "ID" : "c6b73342-befb-4d56-8cb4-49ad8f1e30af",
            "LabelID" : "MomInventoryDetailsId_MomAvailableStock",
            "ChildAssociations" : [ ],
            "ColumnID" : "c0198a24-6e29-459c-badd-bf87b6002a88",
            "Code" : "MomAvailableStock",
            "Name" : "可用库存",
            "MDataType" : "Decimal",
            "Length" : 18,
            "Precision" : 2,
            "IsRefElement" : true,
            "RefElementID" : "27df12a5-7fc4-4c02-bfe3-4f8fa4762423",
            "EnableRtrim" : true
          }, {
            "ID" : "c81ed0f2-3c3f-4e46-ae8c-a16ef611cfac",
            "LabelID" : "MomInventoryDetailsId_MomOutBoundQuantity",
            "ChildAssociations" : [ ],
            "ColumnID" : "00e7acd1-77f2-47c5-a45d-efa653d961d7",
            "Code" : "MomOutBoundQuantity",
            "Name" : "待出库数量",
            "MDataType" : "Decimal",
            "Length" : 18,
            "Precision" : 2,
            "IsRefElement" : true,
            "RefElementID" : "7d0ada71-f6ec-4359-b78a-45b84f853186",
            "EnableRtrim" : true
          }, {
            "ID" : "37fa7c20-56d7-40b6-9280-22c7fc1b6c58",
            "LabelID" : "MomInventoryDetailsId_MomPhysicallnventory",
            "ChildAssociations" : [ ],
            "ColumnID" : "3d80b337-e89d-49c3-9a51-4eba6ed8bca0",
            "Code" : "MomPhysicallnventory",
            "Name" : "实物库存",
            "MDataType" : "Decimal",
            "Length" : 18,
            "Precision" : 2,
            "IsRefElement" : true,
            "RefElementID" : "7dcef479-e2d5-4a48-b72f-a3f96a061b13",
            "EnableRtrim" : true
          }, {
            "ID" : "e3c41914-1e70-44db-903f-6da8bd2af5f5",
            "LabelID" : "MomInventoryDetailsId_MomCollectibleQuantity",
            "ChildAssociations" : [ ],
            "ColumnID" : "f2260e60-ed84-4ac8-b8b3-55d83d4798fa",
            "Code" : "MomCollectibleQuantity",
            "Name" : "可领用库存",
            "MDataType" : "Decimal",
            "Length" : 18,
            "Precision" : 2,
            "IsRefElement" : true,
            "RefElementID" : "3b261775-bcc4-4be5-9e7e-0cf46548818b",
            "EnableRtrim" : true
          }, {
            "ID" : "57fc48b7-c325-4ebf-8cc4-80a772d80ae9",
            "LabelID" : "MomInventoryDetailsId_MomWarehouseId",
            "ChildAssociations" : [ ],
            "ColumnID" : "4586b28f-0ae4-4261-86b6-ba2c6c7d860a",
            "Code" : "MomWarehouseId",
            "Name" : "仓库id",
            "ObjectType" : "Association",
            "MDataType" : "String",
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "d9ebc3b9-f41f-407f-80c3-65f2b13c5566",
            "EnableRtrim" : true
          }, {
            "ID" : "a618baf2-10c7-4e2c-bb36-cfa9168a400e",
            "LabelID" : "MomInventoryDetailsId_MomReservoirAreaId",
            "ChildAssociations" : [ ],
            "ColumnID" : "2f823b0a-16cb-4fa2-87c6-d1a9cf8e4df7",
            "Code" : "MomReservoirAreaId",
            "Name" : "库区id",
            "ObjectType" : "Association",
            "MDataType" : "String",
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "e8b09ae7-0566-45d2-b72c-0b0e5c3d3fbb",
            "EnableRtrim" : true
          }, {
            "ID" : "3c6ad8f3-2717-4373-a5e0-23dd9e50e1db",
            "LabelID" : "MomInventoryDetailsId_MomMaterialId",
            "ChildAssociations" : [ ],
            "ColumnID" : "a35f3427-40de-4b0f-a26c-0bae4c1488b7",
            "Code" : "MomMaterialId",
            "Name" : "物料信息id",
            "ObjectType" : "Association",
            "MDataType" : "String",
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "ff37f764-e1e7-4729-bfc7-e3494f548e72",
            "EnableRtrim" : true
          }, {
            "ID" : "71e9c31c-26db-4ef2-948c-54efd19ef228",
            "LabelID" : "MomInventoryDetailsId_MomGoodsAllocationId",
            "ChildAssociations" : [ ],
            "ColumnID" : "eb1be972-4a75-4cc1-ba0e-5a07242a60e5",
            "Code" : "MomGoodsAllocationId",
            "Name" : "货位id",
            "ObjectType" : "Association",
            "MDataType" : "String",
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "0fcc200e-29d5-41f2-9aac-d8b3d894d892",
            "EnableRtrim" : true
          }, {
            "ID" : "fb8f538e-2958-4ac7-bd64-3647713e5008",
            "LabelID" : "MomInventoryDetailsId_MomStartBakingTime",
            "ChildAssociations" : [ ],
            "ColumnID" : "2e86f11c-4f47-4d66-a38e-a29f38d1606e",
            "Code" : "MomStartBakingTime",
            "Name" : "开始烘焙时间",
            "MDataType" : "DateTime",
            "IsRefElement" : true,
            "RefElementID" : "ef310c97-fcc1-49c7-9df9-3feaf335d80f",
            "EnableRtrim" : true
          }, {
            "ID" : "cf214990-83a2-4903-bf21-12248fc5c62f",
            "LabelID" : "MomInventoryDetailsId_MomEndBakingTime",
            "ChildAssociations" : [ ],
            "ColumnID" : "d79d982f-911d-4504-a353-68d467bf28ab",
            "Code" : "MomEndBakingTime",
            "Name" : "完成烘焙时间",
            "MDataType" : "DateTime",
            "IsRefElement" : true,
            "RefElementID" : "db8dc09d-86f7-41a1-8e98-58db20f7eaae",
            "EnableRtrim" : true
          }, {
            "ID" : "31e06e71-357e-4b40-93ed-af11ea92d4b8",
            "LabelID" : "MomInventoryDetailsId_MomWarehouse_MomWarehouseName",
            "ChildAssociations" : [ ],
            "ColumnID" : "ac703446-d974-43fa-8454-bc7885631938",
            "Code" : "MomWarehouseName(MomWarehouseId)",
            "Name" : "仓库名称",
            "MDataType" : "String",
            "Length" : 100,
            "IsRefElement" : true,
            "RefElementID" : "373e4ebd-2ed0-436d-b42b-17b6041598bf",
            "EnableRtrim" : true
          }, {
            "ID" : "f51f0c58-4f81-40af-9c40-3328ab41d725",
            "LabelID" : "MomInventoryDetailsId_MomWarehouse_MomWarehouseCode",
            "ChildAssociations" : [ ],
            "ColumnID" : "53e66f80-90e2-4796-9e21-e4e631f28523",
            "Code" : "MomWarehouseCode(MomWarehouseId)",
            "Name" : "仓库编码",
            "MDataType" : "String",
            "Length" : 30,
            "IsRefElement" : true,
            "RefElementID" : "3d449c07-c9ab-45f9-b040-539e1240823a",
            "EnableRtrim" : true,
            "BillCodeConfig" : {
              "CanBillCode" : true,
              "CodeGenerateOccasion" : "SavingTime",
              "BillCodeName" : "仓库编码",
              "BillCodeID" : "dba1a21a-77c2-4526-885a-a932c42d2c69"
            }
          }, {
            "ID" : "163f3f78-3236-4084-824e-577936495129",
            "LabelID" : "MomInventoryDetailsId_MomMaterialId_MomMaterialCode",
            "ChildAssociations" : [ ],
            "ColumnID" : "b45e2ddf-ce46-4735-8f4e-ad68aaeca24e",
            "Code" : "MomMaterialCode(MomMaterialId)",
            "Name" : "物料编码",
            "MDataType" : "String",
            "Length" : 99,
            "IsRefElement" : true,
            "RefElementID" : "60f610eb-b0fa-47ca-a272-ffb59ad9aec4",
            "EnableRtrim" : true
          }, {
            "ID" : "36279286-b2b2-45ac-9910-adc99e59dfb0",
            "LabelID" : "MomInventoryDetailsId_MomMaterialId_MomMaterialName",
            "ChildAssociations" : [ ],
            "ColumnID" : "07205bd0-f991-4f6c-a8a8-f9150a7851c7",
            "Code" : "MomMaterialName(MomMaterialId)",
            "Name" : "物料名称",
            "MDataType" : "String",
            "Length" : 99,
            "IsRefElement" : true,
            "RefElementID" : "817843b3-c8db-4bed-aebc-7185a2aab1d7",
            "EnableRtrim" : true
          }, {
            "ID" : "1d4e4472-fa6f-4b49-88ac-33e2a20f69db",
            "LabelID" : "MomInventoryDetailsId_MomMaterialId_MomSpecifications",
            "ChildAssociations" : [ ],
            "ColumnID" : "322ee288-5858-4f66-8f35-d2228552c438",
            "Code" : "MomSpecifications(MomMaterialId)",
            "Name" : "规格",
            "MDataType" : "String",
            "Length" : 99,
            "IsRefElement" : true,
            "RefElementID" : "3f105a63-7f78-4e77-ad45-9d93f01fc360",
            "EnableRtrim" : true
          }, {
            "ID" : "0307bcce-8f94-469b-8d05-ec47cfc00375",
            "LabelID" : "MomInventoryDetailsId_MomMaterialId_MomMark",
            "ChildAssociations" : [ ],
            "ColumnID" : "99b24b3c-59bb-4eb7-9768-8cf1c0af2e48",
            "Code" : "MomMark(MomMaterialId)",
            "Name" : "牌号",
            "MDataType" : "String",
            "Length" : 99,
            "IsRefElement" : true,
            "RefElementID" : "30d5455e-a15a-4049-9c01-23c63107ba3a",
            "EnableRtrim" : true
          }, {
            "ID" : "28999ca8-1eb2-4535-8ead-9f525c445fa7",
            "LabelID" : "MomInventoryDetailsId_MomMaterialId_MomPeriodValidity",
            "ChildAssociations" : [ ],
            "ColumnID" : "362e593f-5efa-4106-b0b8-2510e9b24121",
            "Code" : "MomPeriodValidity(MomMaterialId)",
            "Name" : "有效期",
            "MDataType" : "DateTime",
            "IsRefElement" : true,
            "RefElementID" : "a534a53e-4628-408c-8a6a-0beb47e5f8f4",
            "EnableRtrim" : true
          }, {
            "ID" : "5c4d4e2d-db1d-4dfd-9bbe-0e9191b3b6df",
            "LabelID" : "MomInventoryDetailsId_MomMaterialId_MomUnit",
            "ChildAssociations" : [ ],
            "ColumnID" : "55454a41-cf4f-4336-a2b4-a684cb316bdd",
            "Code" : "MomUnit(MomMaterialId)",
            "Name" : "单位",
            "MDataType" : "String",
            "Length" : 255,
            "IsRefElement" : true,
            "RefElementID" : "a43394e3-aef3-4025-83b5-0790fb70b516",
            "EnableRtrim" : true
          }, {
            "ID" : "0e254f17-be83-4fce-855d-cf7ec6a53bef",
            "LabelID" : "MomInventoryDetailsId_MomMaterialId_MomQuantity",
            "ChildAssociations" : [ ],
            "ColumnID" : "96450df8-5b89-407d-aa32-8f2a444865d5",
            "Code" : "MomQuantity(MomMaterialId)",
            "Name" : "数量",
            "MDataType" : "Integer",
            "IsRefElement" : true,
            "RefElementID" : "739be3af-4afd-452d-a400-28421499712f",
            "EnableRtrim" : true
          }, {
            "ID" : "ee63c5b8-5bae-48f4-b357-caa56c295770",
            "LabelID" : "MomInventoryDetailsId_MomMaterialId_MomOverdueTime",
            "ChildAssociations" : [ ],
            "ColumnID" : "342746dc-556d-4c24-b072-ae26395da3f3",
            "Code" : "MomOverdueTime(MomMaterialId)",
            "Name" : "超期时间",
            "MDataType" : "DateTime",
            "IsRefElement" : true,
            "RefElementID" : "9084b31d-04e7-4dbe-87e3-287e2e1f77e2",
            "EnableRtrim" : true
          }, {
            "ID" : "65e4e6a4-39a1-437d-92bf-472e8d83c769",
            "LabelID" : "MomInventoryDetailsId_MomMaterialId_MomJobNumber",
            "ChildAssociations" : [ ],
            "ColumnID" : "075833f5-a3d1-409e-8de6-5c2279f42495",
            "Code" : "MomJobNumber(MomMaterialId)",
            "Name" : "工号",
            "MDataType" : "String",
            "Length" : 255,
            "IsRefElement" : true,
            "RefElementID" : "e5bae15e-b0ff-42f8-84fe-5e873d8e17cf",
            "EnableRtrim" : true
          }, {
            "ID" : "af97ab64-a81b-4a44-8b75-62ec5c5f5932",
            "LabelID" : "MomInventoryDetailsId_MomMaterialId_MomInspectionCode",
            "ChildAssociations" : [ ],
            "ColumnID" : "2dd4f5fa-011e-46bd-8d68-751d37430e86",
            "Code" : "MomInspectionCode(MomMaterialId)",
            "Name" : "检验编码",
            "MDataType" : "String",
            "Length" : 255,
            "IsRefElement" : true,
            "RefElementID" : "f2c20828-271d-457e-91ed-877658a45973",
            "EnableRtrim" : true
          }, {
            "ID" : "f6a5fda9-cdb7-4934-a1fa-5f1f48e9ab9e",
            "LabelID" : "MomInventoryDetailsId_MomMaterialId_MomDistributionTime",
            "ChildAssociations" : [ ],
            "ColumnID" : "f00f8a33-bdd3-4112-a032-c6e079801791",
            "Code" : "MomDistributionTime(MomMaterialId)",
            "Name" : "发放时间",
            "MDataType" : "DateTime",
            "IsRefElement" : true,
            "RefElementID" : "ee4481e7-a99a-495f-9840-36f1c6f5ab38",
            "EnableRtrim" : true
          }, {
            "ID" : "924634eb-8158-4300-8e21-e44fa7e3c5b7",
            "LabelID" : "MomInventoryDetailsId_MomMaterialId_MomInventoryUpperLimit",
            "ChildAssociations" : [ ],
            "ColumnID" : "4804881e-bcf8-4abf-9e0d-503d0bf5a41c",
            "Code" : "MomInventoryUpperLimit(MomMaterialId)",
            "Name" : "库存上限",
            "MDataType" : "Integer",
            "IsRefElement" : true,
            "RefElementID" : "80b4ab75-9d62-4cee-b83d-3295d3e0ec11",
            "EnableRtrim" : true
          }, {
            "ID" : "5e6cd975-27dc-4990-8373-76917ce13a17",
            "LabelID" : "MomInventoryDetailsId_MomMaterialId_MomInventoryLowerLimit",
            "ChildAssociations" : [ ],
            "ColumnID" : "389f7791-1229-4714-83b2-c1d0e4c4a3a2",
            "Code" : "MomInventoryLowerLimit(MomMaterialId)",
            "Name" : "库存下限",
            "MDataType" : "Integer",
            "IsRefElement" : true,
            "RefElementID" : "e2f982d0-73fe-47b4-8fc4-9000147a2bf1",
            "EnableRtrim" : true
          }, {
            "ID" : "1a1eb44d-33d5-4d1b-ab15-a3b56637b8d3",
            "LabelID" : "MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation",
            "ChildAssociations" : [ ],
            "ColumnID" : "9a8a3cef-86a4-4781-bdd1-4d1e7549fd2f",
            "Code" : "MomGoodsAllocation(MomGoodsAllocationId)",
            "Name" : "货位",
            "MDataType" : "String",
            "Length" : 99,
            "IsRefElement" : true,
            "RefElementID" : "3618fd87-2f9d-432e-baf7-41e836cf5b8d",
            "EnableRtrim" : true
          } ],
          "RefModelID" : "90cd86d6-dcc5-4907-b058-4cd940443de7",
          "RefModelName" : "库存明细",
          "RefModelCode" : "DGMOMGLLJJCKGLKCMX",
          "RefModelPkgName" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLLJJCKGLHCRJK.DGMOMGLLJJCKGLHCRJK.Back",
          "RefObjectID" : "2266a31d-67de-40d9-b9b2-8447243c04fb",
          "RefObjectCode" : "DGMOMGLLJJCKGLKCMX",
          "RefObjectName" : "库存明细",
          "KeyCollection" : [ {
            "RefDataModelName" : "",
            "SourceElement" : "3b3626ba-2bb4-4f5a-b8bf-5589001e6f89",
            "SourceElementDisplay" : "主键",
            "TargetElement" : "e3b09323-b99f-4598-8347-4cf4eaa6b590",
            "TargetElementDisplay" : "库存明细id"
          } ],
          "ForeignKeyConstraintType" : 0,
          "DeleteRuleType" : 1,
          "AssoModelInfo" : {
            "MainObjCode" : "DGMOMGLLJJCKGLKCMX",
            "ModelConfigId" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLLJJCKGLHCRJK.DGMOMGLLJJCKGLHCRJK.Back.DGMOMGLLJJCKGLKCMX"
          }
        } ],
        "ColumnID" : "b4395f92-d542-41c5-b760-900b1a920b26",
        "Code" : "MomInventoryDetailsId",
        "Name" : "库存明细id（已弃用）",
        "ObjectType" : "Association",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "c525f65b-c51f-4ca6-8c2e-ac31645ae527",
        "LabelID" : "MomDesignatedPeopleId",
        "ChildAssociations" : [ ],
        "ColumnID" : "6dd4062f-27be-4f8a-91d8-528dca9417b9",
        "Code" : "MomDesignatedPeopleId",
        "Name" : "指定人员id",
        "MDataType" : "String",
        "Length" : 4000,
        "EnableRtrim" : true
      }, {
        "ID" : "92b30846-2fde-46ea-a56c-9aee0f66fa6d",
        "LabelID" : "MomInventoryState",
        "ChildAssociations" : [ ],
        "ColumnID" : "582d10ae-8cb3-4899-9104-de1355fccf31",
        "Code" : "MomInventoryState",
        "Name" : "盘点状态",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYPD.DGMOMGLHQYPD.Back.DGMOMGLSYMPD.DGMOMGLSYMPD.MomInventoryState.0",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "0",
          "Value" : "0",
          "Name" : "未盘点"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYPD.DGMOMGLHQYPD.Back.DGMOMGLSYMPD.DGMOMGLSYMPD.MomInventoryState.1",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "1",
          "Value" : "1",
          "Name" : "盘点中"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYPD.DGMOMGLHQYPD.Back.DGMOMGLSYMPD.DGMOMGLSYMPD.MomInventoryState.2",
          "Index" : 2,
          "IsDefaultEnum" : false,
          "StringIndex" : "2",
          "Value" : "2",
          "Name" : "已完成"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYPD.DGMOMGLHQYPD.Back.DGMOMGLSYMPD.DGMOMGLSYMPD.MomInventoryState.3",
          "Index" : 3,
          "IsDefaultEnum" : false,
          "StringIndex" : "3",
          "Value" : "3",
          "Name" : "提交待审核"
        } ]
      }, {
        "ID" : "6c3ecd4b-b6b6-4695-9ad9-0a12d503464c",
        "LabelID" : "MomCreateEdit",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "71820861-4715-4a0f-b716-e7a2d105883c",
          "LabelID" : "MomCreateEdit_CreatedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "79efec21-81eb-47b4-a42a-e68e6c93a189",
          "Code" : "MomCreateEdit_CreatedBy",
          "Name" : "创建人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "eca0dc6f-b715-473b-aecb-ecc36acc4d2a",
          "LabelID" : "MomCreateEdit_CreatedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "a36ae9de-9f9f-412e-bb41-63f31cb1dcec",
          "Code" : "MomCreateEdit_CreatedOn",
          "Name" : "创建时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "53ca942f-10a7-41a4-ac43-ebc077e2791d",
          "LabelID" : "MomCreateEdit_LastChangedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "dde94d69-a11a-4aa5-ba9f-c02229560fab",
          "Code" : "MomCreateEdit_LastChangedBy",
          "Name" : "最后修改人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "d542ee80-206c-440d-b425-f39a669725d8",
          "LabelID" : "MomCreateEdit_LastChangedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "9391a2ce-8bbf-4a6d-aa1a-f4cbda5d840d",
          "Code" : "MomCreateEdit_LastChangedOn",
          "Name" : "最后修改时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        } ],
        "Code" : "MomCreateEdit",
        "Name" : "数据新增和更新的人和时间",
        "MDataType" : "String",
        "Length" : 36,
        "IsUdt" : true,
        "EnableRtrim" : true,
        "UdtID" : "21a5a440-523f-4558-a432-7d71b5e19dfe",
        "UdtName" : "更新信息",
        "MappingRelation" : [ {
          "eca0dc6f-b715-473b-aecb-ecc36acc4d2a" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
        }, {
          "d542ee80-206c-440d-b425-f39a669725d8" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
        }, {
          "53ca942f-10a7-41a4-ac43-ebc077e2791d" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
        }, {
          "71820861-4715-4a0f-b716-e7a2d105883c" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
        } ]
      }, {
        "ID" : "aa13184f-0fa1-471c-b270-09c5c58e0c10",
        "LabelID" : "MomDataState",
        "ChildAssociations" : [ ],
        "ColumnID" : "49af59c3-6057-4023-8eef-bb28bf942215",
        "Code" : "MomDataState",
        "Name" : "数据状态（0：有效 1：无效）",
        "MDataType" : "Boolean",
        "Length" : 1,
        "EnableRtrim" : true
      }, {
        "ID" : "e0f3c157-4e80-4c33-8a6d-227a6eeb0660",
        "LabelID" : "MomDesignatedPeopleName",
        "ChildAssociations" : [ ],
        "ColumnID" : "db7c1070-66e8-4fc1-aa2e-6dbb652c1c8d",
        "Code" : "MomDesignatedPeopleName",
        "Name" : "指定人员名称",
        "MDataType" : "String",
        "Length" : 4000,
        "EnableRtrim" : true
      } ],
      "ContainChildObjects" : [ {
        "ID" : "acabce8e-3979-4aa7-b05e-205d44bb5c58",
        "Code" : "DGMOMGLSYMPDMX",
        "Name" : "盘点任务明细",
        "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYPD.DGMOMGLHQYPD.Back.DGMOMGLSYMPD.DGMOMGLSYMPDMX",
        "ContainElements" : [ {
          "ID" : "915788f9-c50a-46f6-bc0f-ecd4e6abd9cc",
          "LabelID" : "ID",
          "ChildAssociations" : [ ],
          "ColumnID" : "21f3b362-9662-4c21-82a1-6e0a11866c5c",
          "Code" : "ID",
          "Name" : "主键",
          "MDataType" : "String",
          "Length" : 36,
          "IsRequire" : true,
          "EnableRtrim" : true
        }, {
          "ID" : "85eafddb-4074-484a-8d0f-e0c74afb3129",
          "LabelID" : "ParentID",
          "ChildAssociations" : [ ],
          "ColumnID" : "a2a82e44-d426-43ee-ae3d-a6e84531c62a",
          "Code" : "ParentID",
          "Name" : "上级对象主键",
          "MDataType" : "String",
          "Length" : 36,
          "IsRequire" : true,
          "EnableRtrim" : true
        }, {
          "ID" : "3f4c6274-7f98-4440-ad6f-2731c97a60b2",
          "LabelID" : "MomInventoryDetailsId",
          "ChildAssociations" : [ {
            "ID" : "bd64429c-b208-459c-a702-d5b2bd1edb86",
            "RefElementCollection" : [ {
              "ID" : "231f15ab-8f0c-4326-b723-6b149d21c233",
              "LabelID" : "MomInventoryDetailsId_ID",
              "ChildAssociations" : [ ],
              "ColumnID" : "4fee5bc4-dccc-4e43-a59b-a08f848dab37",
              "Code" : "ID",
              "Name" : "主键",
              "MDataType" : "String",
              "Length" : 36,
              "IsRefElement" : true,
              "RefElementID" : "3b3626ba-2bb4-4f5a-b8bf-5589001e6f89",
              "EnableRtrim" : true
            }, {
              "ID" : "2c521976-833b-488a-b670-42691749eb17",
              "LabelID" : "MomInventoryDetailsId_MomAvailableStock",
              "ChildAssociations" : [ ],
              "ColumnID" : "c0198a24-6e29-459c-badd-bf87b6002a88",
              "Code" : "MomAvailableStock",
              "Name" : "可用库存",
              "MDataType" : "Decimal",
              "Length" : 18,
              "Precision" : 2,
              "IsRefElement" : true,
              "RefElementID" : "27df12a5-7fc4-4c02-bfe3-4f8fa4762423",
              "EnableRtrim" : true
            }, {
              "ID" : "0f5afef0-824f-423f-b1e7-f58554888d68",
              "LabelID" : "MomInventoryDetailsId_MomOutBoundQuantity",
              "ChildAssociations" : [ ],
              "ColumnID" : "00e7acd1-77f2-47c5-a45d-efa653d961d7",
              "Code" : "MomOutBoundQuantity",
              "Name" : "待出库数量",
              "MDataType" : "Decimal",
              "Length" : 18,
              "Precision" : 2,
              "IsRefElement" : true,
              "RefElementID" : "7d0ada71-f6ec-4359-b78a-45b84f853186",
              "EnableRtrim" : true
            }, {
              "ID" : "b8f64363-0325-4c78-bf28-978b357e60a4",
              "LabelID" : "MomInventoryDetailsId_MomPhysicallnventory",
              "ChildAssociations" : [ ],
              "ColumnID" : "3d80b337-e89d-49c3-9a51-4eba6ed8bca0",
              "Code" : "MomPhysicallnventory",
              "Name" : "实物库存",
              "MDataType" : "Decimal",
              "Length" : 18,
              "Precision" : 2,
              "IsRefElement" : true,
              "RefElementID" : "7dcef479-e2d5-4a48-b72f-a3f96a061b13",
              "EnableRtrim" : true
            }, {
              "ID" : "d5a7f0ff-6781-4d93-9055-761d32608271",
              "LabelID" : "MomInventoryDetailsId_MomCollectibleQuantity",
              "ChildAssociations" : [ ],
              "ColumnID" : "f2260e60-ed84-4ac8-b8b3-55d83d4798fa",
              "Code" : "MomCollectibleQuantity",
              "Name" : "可领用库存",
              "MDataType" : "Decimal",
              "Length" : 18,
              "Precision" : 2,
              "IsRefElement" : true,
              "RefElementID" : "3b261775-bcc4-4be5-9e7e-0cf46548818b",
              "EnableRtrim" : true
            }, {
              "ID" : "32875a8a-5535-4188-aabb-f67e3915e7ab",
              "LabelID" : "MomInventoryDetailsId_MomWarehouseId",
              "ChildAssociations" : [ ],
              "ColumnID" : "4586b28f-0ae4-4261-86b6-ba2c6c7d860a",
              "Code" : "MomWarehouseId",
              "Name" : "仓库id",
              "ObjectType" : "Association",
              "MDataType" : "String",
              "Length" : 36,
              "IsRefElement" : true,
              "RefElementID" : "d9ebc3b9-f41f-407f-80c3-65f2b13c5566",
              "EnableRtrim" : true
            }, {
              "ID" : "b24abbae-5443-43d7-bbac-b13ab35298e8",
              "LabelID" : "MomInventoryDetailsId_MomReservoirAreaId",
              "ChildAssociations" : [ ],
              "ColumnID" : "2f823b0a-16cb-4fa2-87c6-d1a9cf8e4df7",
              "Code" : "MomReservoirAreaId",
              "Name" : "库区id",
              "ObjectType" : "Association",
              "MDataType" : "String",
              "Length" : 36,
              "IsRefElement" : true,
              "RefElementID" : "e8b09ae7-0566-45d2-b72c-0b0e5c3d3fbb",
              "EnableRtrim" : true
            }, {
              "ID" : "91cf6ef5-8b01-4d4d-a34d-bd89bfe243f1",
              "LabelID" : "MomInventoryDetailsId_MomMaterialId",
              "ChildAssociations" : [ ],
              "ColumnID" : "a35f3427-40de-4b0f-a26c-0bae4c1488b7",
              "Code" : "MomMaterialId",
              "Name" : "物料信息id",
              "ObjectType" : "Association",
              "MDataType" : "String",
              "Length" : 36,
              "IsRefElement" : true,
              "RefElementID" : "ff37f764-e1e7-4729-bfc7-e3494f548e72",
              "EnableRtrim" : true
            }, {
              "ID" : "0b4682aa-4ec5-4620-bbcb-3a5c0907bc37",
              "LabelID" : "MomInventoryDetailsId_MomGoodsAllocationId",
              "ChildAssociations" : [ ],
              "ColumnID" : "eb1be972-4a75-4cc1-ba0e-5a07242a60e5",
              "Code" : "MomGoodsAllocationId",
              "Name" : "货位id",
              "ObjectType" : "Association",
              "MDataType" : "String",
              "Length" : 36,
              "IsRefElement" : true,
              "RefElementID" : "0fcc200e-29d5-41f2-9aac-d8b3d894d892",
              "EnableRtrim" : true
            }, {
              "ID" : "5a7c6964-da9e-4a67-a566-584c665546da",
              "LabelID" : "MomInventoryDetailsId_MomStartBakingTime",
              "ChildAssociations" : [ ],
              "ColumnID" : "2e86f11c-4f47-4d66-a38e-a29f38d1606e",
              "Code" : "MomStartBakingTime",
              "Name" : "开始烘焙时间",
              "MDataType" : "DateTime",
              "IsRefElement" : true,
              "RefElementID" : "ef310c97-fcc1-49c7-9df9-3feaf335d80f",
              "EnableRtrim" : true
            }, {
              "ID" : "2e12e483-35f4-4b2f-9521-6d64f8b42a12",
              "LabelID" : "MomInventoryDetailsId_MomEndBakingTime",
              "ChildAssociations" : [ ],
              "ColumnID" : "d79d982f-911d-4504-a353-68d467bf28ab",
              "Code" : "MomEndBakingTime",
              "Name" : "完成烘焙时间",
              "MDataType" : "DateTime",
              "IsRefElement" : true,
              "RefElementID" : "db8dc09d-86f7-41a1-8e98-58db20f7eaae",
              "EnableRtrim" : true
            }, {
              "ID" : "088c4e52-cdff-48c2-b4a1-14b6dd00d4a7",
              "LabelID" : "MomInventoryDetailsId_MomInspectionCode",
              "ChildAssociations" : [ ],
              "ColumnID" : "24cf3a3c-0544-4830-a15e-a4aa83b0f9a5",
              "Code" : "MomInspectionCode",
              "Name" : "检验编码",
              "MDataType" : "String",
              "Length" : 255,
              "IsRefElement" : true,
              "RefElementID" : "60647709-70b0-470b-97ab-5b059ce03885",
              "EnableRtrim" : true
            }, {
              "ID" : "aae5d9ea-42e6-4eef-9749-fc0621cfbc3a",
              "LabelID" : "MomInventoryDetailsId_MomPeriodValidity",
              "ChildAssociations" : [ ],
              "ColumnID" : "cecf3127-c240-4b8b-93b0-0ca19e1c6b2e",
              "Code" : "MomPeriodValidity",
              "Name" : "有效期",
              "MDataType" : "DateTime",
              "IsRefElement" : true,
              "RefElementID" : "dc288be3-1c52-48a2-bca9-0e3b535fbb0c",
              "EnableRtrim" : true
            }, {
              "ID" : "ed8ff603-2da5-4714-9759-e55f3b538463",
              "LabelID" : "MomInventoryDetailsId_MomWarehouse_MomWarehouseName",
              "ChildAssociations" : [ ],
              "ColumnID" : "ac703446-d974-43fa-8454-bc7885631938",
              "Code" : "MomWarehouseName(MomWarehouseId)",
              "Name" : "仓库名称",
              "MDataType" : "String",
              "Length" : 100,
              "IsRefElement" : true,
              "RefElementID" : "373e4ebd-2ed0-436d-b42b-17b6041598bf",
              "EnableRtrim" : true
            }, {
              "ID" : "ae968de0-8321-4c8e-a243-33498b13e607",
              "LabelID" : "MomInventoryDetailsId_MomWarehouse_MomWarehouseCode",
              "ChildAssociations" : [ ],
              "ColumnID" : "53e66f80-90e2-4796-9e21-e4e631f28523",
              "Code" : "MomWarehouseCode(MomWarehouseId)",
              "Name" : "仓库编码",
              "MDataType" : "String",
              "Length" : 30,
              "IsRefElement" : true,
              "RefElementID" : "3d449c07-c9ab-45f9-b040-539e1240823a",
              "EnableRtrim" : true,
              "BillCodeConfig" : {
                "CanBillCode" : true,
                "CodeGenerateOccasion" : "SavingTime",
                "BillCodeName" : "仓库编码",
                "BillCodeID" : "dba1a21a-77c2-4526-885a-a932c42d2c69"
              }
            }, {
              "ID" : "3eb39563-5695-40d3-a119-9d7e1e52b827",
              "LabelID" : "MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName",
              "ChildAssociations" : [ ],
              "ColumnID" : "24b130c2-70a8-42d9-9edb-59c3af8dbf7d",
              "Code" : "MomReservoirAreaName(MomReservoirAreaId)",
              "Name" : "库区名称",
              "MDataType" : "String",
              "Length" : 99,
              "IsRefElement" : true,
              "RefElementID" : "aa2197c8-2365-4789-8eed-7b258822374a",
              "EnableRtrim" : true
            }, {
              "ID" : "7e4f61e7-2edc-4d74-a50f-b286e14cdcc1",
              "LabelID" : "MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaType",
              "ChildAssociations" : [ ],
              "ColumnID" : "f1d765a8-2971-49c8-be7c-5a85ec5b26a7",
              "Code" : "MomReservoirAreaType(MomReservoirAreaId)",
              "Name" : "库区类型",
              "ObjectType" : "Enum",
              "MDataType" : "String",
              "Length" : 36,
              "IsRefElement" : true,
              "RefElementID" : "c5d9ec56-404b-4c63-8c84-a86347d97dbe",
              "EnableRtrim" : true,
              "EnumIndexType" : 1,
              "ContainEnumValues" : [ {
                "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYPD.DGMOMGLHQYPD.Back.DGMOMGLSYMPD.DGMOMGLSYMPDMX.MomInventoryDetailsId.MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaType.0",
                "Index" : 0,
                "IsDefaultEnum" : true,
                "StringIndex" : "0",
                "Value" : "0",
                "Name" : "普通存储"
              }, {
                "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYPD.DGMOMGLHQYPD.Back.DGMOMGLSYMPD.DGMOMGLSYMPDMX.MomInventoryDetailsId.MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaType.1",
                "Index" : 1,
                "IsDefaultEnum" : false,
                "StringIndex" : "1",
                "Value" : "1",
                "Name" : "烘焙存储"
              }, {
                "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYPD.DGMOMGLHQYPD.Back.DGMOMGLSYMPD.DGMOMGLSYMPDMX.MomInventoryDetailsId.MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaType.2",
                "Index" : 2,
                "IsDefaultEnum" : false,
                "StringIndex" : "2",
                "Value" : "2",
                "Name" : "在制品存储"
              }, {
                "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYPD.DGMOMGLHQYPD.Back.DGMOMGLSYMPD.DGMOMGLSYMPDMX.MomInventoryDetailsId.MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaType.3",
                "Index" : 3,
                "IsDefaultEnum" : false,
                "StringIndex" : "3",
                "Value" : "3",
                "Name" : "超期检修存储"
              }, {
                "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYPD.DGMOMGLHQYPD.Back.DGMOMGLSYMPD.DGMOMGLSYMPDMX.MomInventoryDetailsId.MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaType.4",
                "Index" : 4,
                "IsDefaultEnum" : false,
                "StringIndex" : "4",
                "Value" : "4",
                "Name" : "报废存储"
              } ]
            }, {
              "ID" : "45ce0be7-f96c-4c0e-9430-c79194d976ff",
              "LabelID" : "MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaCode",
              "ChildAssociations" : [ ],
              "ColumnID" : "17a7abf3-027d-4419-83d3-7bdcfced202c",
              "Code" : "MomReservoirAreaCode(MomReservoirAreaId)",
              "Name" : "库区编码",
              "MDataType" : "String",
              "Length" : 30,
              "IsRefElement" : true,
              "RefElementID" : "127c4e51-920a-4148-b2dc-e5311b51bc8f",
              "EnableRtrim" : true,
              "BillCodeConfig" : {
                "CanBillCode" : true,
                "CodeGenerateOccasion" : "SavingTime",
                "BillCodeName" : "库区编码",
                "BillCodeID" : "b8e1ba35-4447-44b6-90d7-0d78da17e0ba"
              }
            }, {
              "ID" : "6f58fc32-44b1-455a-b97d-b61811e61357",
              "LabelID" : "MomInventoryDetailsId_MomMaterialId_MomMaterialCode",
              "ChildAssociations" : [ ],
              "ColumnID" : "b45e2ddf-ce46-4735-8f4e-ad68aaeca24e",
              "Code" : "MomMaterialCode(MomMaterialId)",
              "Name" : "物料编码",
              "MDataType" : "String",
              "Length" : 99,
              "IsRefElement" : true,
              "RefElementID" : "60f610eb-b0fa-47ca-a272-ffb59ad9aec4",
              "EnableRtrim" : true
            }, {
              "ID" : "28e7d848-0f2f-455e-9c94-4837d4bafe4a",
              "LabelID" : "MomInventoryDetailsId_MomMaterialId_MomMaterialName",
              "ChildAssociations" : [ ],
              "ColumnID" : "07205bd0-f991-4f6c-a8a8-f9150a7851c7",
              "Code" : "MomMaterialName(MomMaterialId)",
              "Name" : "物料名称",
              "MDataType" : "String",
              "Length" : 99,
              "IsRefElement" : true,
              "RefElementID" : "817843b3-c8db-4bed-aebc-7185a2aab1d7",
              "EnableRtrim" : true
            }, {
              "ID" : "ae467763-42d7-4661-8378-08d6d803cd98",
              "LabelID" : "MomInventoryDetailsId_MomMaterialId_MomSpecifications",
              "ChildAssociations" : [ ],
              "ColumnID" : "322ee288-5858-4f66-8f35-d2228552c438",
              "Code" : "MomSpecifications(MomMaterialId)",
              "Name" : "规格",
              "MDataType" : "String",
              "Length" : 99,
              "IsRefElement" : true,
              "RefElementID" : "3f105a63-7f78-4e77-ad45-9d93f01fc360",
              "EnableRtrim" : true
            }, {
              "ID" : "9bf3adf8-6d8c-4146-ba4a-31afea34da33",
              "LabelID" : "MomInventoryDetailsId_MomMaterialId_MomMark",
              "ChildAssociations" : [ ],
              "ColumnID" : "99b24b3c-59bb-4eb7-9768-8cf1c0af2e48",
              "Code" : "MomMark(MomMaterialId)",
              "Name" : "牌号",
              "MDataType" : "String",
              "Length" : 99,
              "IsRefElement" : true,
              "RefElementID" : "30d5455e-a15a-4049-9c01-23c63107ba3a",
              "EnableRtrim" : true
            }, {
              "ID" : "54828002-97b1-4cfa-b378-10c6a6b48b53",
              "LabelID" : "MomInventoryDetailsId_MomMaterialId_MomPeriodValidity",
              "ChildAssociations" : [ ],
              "ColumnID" : "362e593f-5efa-4106-b0b8-2510e9b24121",
              "Code" : "MomPeriodValidity(MomMaterialId)",
              "Name" : "有效期",
              "MDataType" : "DateTime",
              "IsRefElement" : true,
              "RefElementID" : "a534a53e-4628-408c-8a6a-0beb47e5f8f4",
              "EnableRtrim" : true
            }, {
              "ID" : "6e58f5bd-c29b-4f84-a1c9-49b7093be174",
              "LabelID" : "MomInventoryDetailsId_MomMaterialId_MomUnit",
              "ChildAssociations" : [ ],
              "ColumnID" : "55454a41-cf4f-4336-a2b4-a684cb316bdd",
              "Code" : "MomUnit(MomMaterialId)",
              "Name" : "单位",
              "MDataType" : "String",
              "Length" : 255,
              "IsRefElement" : true,
              "RefElementID" : "a43394e3-aef3-4025-83b5-0790fb70b516",
              "EnableRtrim" : true
            }, {
              "ID" : "1636058f-c4db-43c1-9edc-0949a6b5318e",
              "LabelID" : "MomInventoryDetailsId_MomMaterialId_MomQuantity",
              "ChildAssociations" : [ ],
              "ColumnID" : "96450df8-5b89-407d-aa32-8f2a444865d5",
              "Code" : "MomQuantity(MomMaterialId)",
              "Name" : "数量",
              "MDataType" : "Integer",
              "IsRefElement" : true,
              "RefElementID" : "739be3af-4afd-452d-a400-28421499712f",
              "EnableRtrim" : true
            }, {
              "ID" : "5d5d2a71-740c-4264-8722-06f0725864fa",
              "LabelID" : "MomInventoryDetailsId_MomMaterialId_MomOverdueTime",
              "ChildAssociations" : [ ],
              "ColumnID" : "342746dc-556d-4c24-b072-ae26395da3f3",
              "Code" : "MomOverdueTime(MomMaterialId)",
              "Name" : "超期时间",
              "MDataType" : "DateTime",
              "IsRefElement" : true,
              "RefElementID" : "9084b31d-04e7-4dbe-87e3-287e2e1f77e2",
              "EnableRtrim" : true
            }, {
              "ID" : "727ae181-7571-4d7f-934b-a7f3d0a6871b",
              "LabelID" : "MomInventoryDetailsId_MomMaterialId_MomJobNumber",
              "ChildAssociations" : [ ],
              "ColumnID" : "075833f5-a3d1-409e-8de6-5c2279f42495",
              "Code" : "MomJobNumber(MomMaterialId)",
              "Name" : "工号",
              "MDataType" : "String",
              "Length" : 255,
              "IsRefElement" : true,
              "RefElementID" : "e5bae15e-b0ff-42f8-84fe-5e873d8e17cf",
              "EnableRtrim" : true
            }, {
              "ID" : "0091bd9d-2769-44d1-84b6-2b62bdbf7877",
              "LabelID" : "MomInventoryDetailsId_MomMaterialId_MomInspectionCode",
              "ChildAssociations" : [ ],
              "ColumnID" : "2dd4f5fa-011e-46bd-8d68-751d37430e86",
              "Code" : "MomInspectionCode(MomMaterialId)",
              "Name" : "检验编码",
              "MDataType" : "String",
              "Length" : 255,
              "IsRefElement" : true,
              "RefElementID" : "f2c20828-271d-457e-91ed-877658a45973",
              "EnableRtrim" : true
            }, {
              "ID" : "ac54ce43-3d14-4f65-aa16-346739e5e2d2",
              "LabelID" : "MomInventoryDetailsId_MomMaterialId_MomDistributionTime",
              "ChildAssociations" : [ ],
              "ColumnID" : "f00f8a33-bdd3-4112-a032-c6e079801791",
              "Code" : "MomDistributionTime(MomMaterialId)",
              "Name" : "发放时间",
              "MDataType" : "DateTime",
              "IsRefElement" : true,
              "RefElementID" : "ee4481e7-a99a-495f-9840-36f1c6f5ab38",
              "EnableRtrim" : true
            }, {
              "ID" : "dc2b30e1-57c6-41af-a866-3922dca78cc1",
              "LabelID" : "MomInventoryDetailsId_MomMaterialId_MomInventoryUpperLimit",
              "ChildAssociations" : [ ],
              "ColumnID" : "4804881e-bcf8-4abf-9e0d-503d0bf5a41c",
              "Code" : "MomInventoryUpperLimit(MomMaterialId)",
              "Name" : "库存上限",
              "MDataType" : "Integer",
              "IsRefElement" : true,
              "RefElementID" : "80b4ab75-9d62-4cee-b83d-3295d3e0ec11",
              "EnableRtrim" : true
            }, {
              "ID" : "a7a43bc4-05fe-4277-aa7a-9a1b4f165290",
              "LabelID" : "MomInventoryDetailsId_MomMaterialId_MomInventoryLowerLimit",
              "ChildAssociations" : [ ],
              "ColumnID" : "389f7791-1229-4714-83b2-c1d0e4c4a3a2",
              "Code" : "MomInventoryLowerLimit(MomMaterialId)",
              "Name" : "库存下限",
              "MDataType" : "Integer",
              "IsRefElement" : true,
              "RefElementID" : "e2f982d0-73fe-47b4-8fc4-9000147a2bf1",
              "EnableRtrim" : true
            }, {
              "ID" : "41da039b-1813-4a2a-ab88-67a93c8be4bd",
              "LabelID" : "MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation",
              "ChildAssociations" : [ ],
              "ColumnID" : "9a8a3cef-86a4-4781-bdd1-4d1e7549fd2f",
              "Code" : "MomGoodsAllocation(MomGoodsAllocationId)",
              "Name" : "货位",
              "MDataType" : "String",
              "Length" : 99,
              "IsRefElement" : true,
              "RefElementID" : "3618fd87-2f9d-432e-baf7-41e836cf5b8d",
              "EnableRtrim" : true
            } ],
            "RefModelID" : "90cd86d6-dcc5-4907-b058-4cd940443de7",
            "RefModelName" : "库存明细",
            "RefModelCode" : "DGMOMGLLJJCKGLKCMX",
            "RefModelPkgName" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLLJJCKGLHCRJK.DGMOMGLLJJCKGLHCRJK.Back",
            "RefObjectID" : "2266a31d-67de-40d9-b9b2-8447243c04fb",
            "RefObjectCode" : "DGMOMGLLJJCKGLKCMX",
            "RefObjectName" : "库存明细",
            "KeyCollection" : [ {
              "RefDataModelName" : "",
              "SourceElement" : "3b3626ba-2bb4-4f5a-b8bf-5589001e6f89",
              "SourceElementDisplay" : "主键",
              "TargetElement" : "3f4c6274-7f98-4440-ad6f-2731c97a60b2",
              "TargetElementDisplay" : ""
            } ],
            "ForeignKeyConstraintType" : 0,
            "DeleteRuleType" : 1,
            "AssoModelInfo" : {
              "MainObjCode" : "DGMOMGLLJJCKGLKCMX",
              "ModelConfigId" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLLJJCKGLHCRJK.DGMOMGLLJJCKGLHCRJK.Back.DGMOMGLLJJCKGLKCMX"
            }
          } ],
          "ColumnID" : "69692ef7-984d-47eb-8657-71b88934e931",
          "Code" : "MomInventoryDetailsId",
          "Name" : "库存明细id",
          "ObjectType" : "Association",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "28bcd15a-dc71-486a-8bc8-3eb717c08b64",
          "LabelID" : "MomInventoryNumber",
          "ChildAssociations" : [ ],
          "ColumnID" : "055d3462-e559-45e5-af3e-3f77552c4e76",
          "Code" : "MomInventoryNumber",
          "Name" : "盘点数量",
          "MDataType" : "Decimal",
          "Length" : 18,
          "Precision" : 2,
          "EnableRtrim" : true
        }, {
          "ID" : "ff959eca-3e69-4ae3-b66c-6e5d2a1bba6e",
          "LabelID" : "MomEmployeeId",
          "ChildAssociations" : [ {
            "ID" : "2ad34c58-c381-4670-a19a-f9a7f5625cd2",
            "RefElementCollection" : [ {
              "ID" : "730552cd-5ae0-4514-b23b-b7f06824e883",
              "LabelID" : "MomEmployeeId_ID",
              "ChildAssociations" : [ ],
              "ColumnID" : "634b6100-feab-41e0-be8f-6f30987ac7fd",
              "Code" : "ID",
              "Name" : "ID",
              "MDataType" : "String",
              "Length" : 36,
              "IsRefElement" : true,
              "RefElementID" : "82e52824-f8e1-46a1-841f-0f65582eafac",
              "EnableRtrim" : true
            }, {
              "ID" : "c082c3cd-f46f-4bf9-9e65-137d36593958",
              "LabelID" : "MomEmployeeId_Code",
              "ChildAssociations" : [ ],
              "ColumnID" : "3c737876-3ae5-4018-960e-b9337a0afb94",
              "Code" : "Code",
              "Name" : "编号",
              "MDataType" : "String",
              "Length" : 36,
              "IsRefElement" : true,
              "RefElementID" : "9d25e0d7-0fb7-435f-a2de-438d371b97e4",
              "EnableRtrim" : true
            }, {
              "ID" : "6d7a7803-5a26-4a1c-888a-090a2950f8ab",
              "LabelID" : "MomEmployeeId_Name",
              "ChildAssociations" : [ ],
              "ColumnID" : "55569631-de1d-46a5-bf27-2d9663989d58",
              "Code" : "Name",
              "Name" : "名称",
              "MDataType" : "String",
              "Length" : 36,
              "IsMultiLanguage" : true,
              "IsRefElement" : true,
              "RefElementID" : "94fd1572-613c-4973-bf79-12e33c16a9ec",
              "EnableRtrim" : true
            } ],
            "RefModelID" : "c31ae4d9-8ee1-43ec-a526-09720fb3f4c9",
            "RefModelName" : "用户",
            "RefModelCode" : "GspUser",
            "RefModelPkgName" : "Inspur.GS.Gsp.Sys.User",
            "RefObjectID" : "c8b9b61f-fc8b-4d5f-921b-4f56a3b00a08",
            "RefObjectCode" : "GspUser",
            "RefObjectName" : "用户",
            "KeyCollection" : [ {
              "RefDataModelName" : "",
              "SourceElement" : "82e52824-f8e1-46a1-841f-0f65582eafac",
              "SourceElementDisplay" : "ID",
              "TargetElement" : "ff959eca-3e69-4ae3-b66c-6e5d2a1bba6e",
              "TargetElementDisplay" : "操作人员"
            } ],
            "AssoModelInfo" : {
              "MainObjCode" : "GspUser",
              "ModelConfigId" : "GspUser"
            }
          } ],
          "ColumnID" : "32466699-74cc-4677-aeb0-402c17cb2e57",
          "Code" : "MomEmployeeId",
          "Name" : "操作人员",
          "ObjectType" : "Association",
          "MDataType" : "String",
          "DefaultValue" : "{\"expr\":\"DefaultFunction.GetSessionValue(\\\"UserId\\\")\",\"sexpr\":\"\"}",
          "DefaultValueType" : 1,
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "22b2618d-abfa-44b9-bcb2-df3ea4a34e0a",
          "LabelID" : "MomInventoryTime",
          "ChildAssociations" : [ ],
          "ColumnID" : "d225f125-b39c-430b-b9f1-35eb57be7a67",
          "Code" : "MomInventoryTime",
          "Name" : "盘点时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "96c964a9-8e31-4883-857b-9fdfb46b87c0",
          "LabelID" : "MomCreateEdit",
          "ChildAssociations" : [ ],
          "ChildElements" : [ {
            "ID" : "19ec40d3-8828-4773-b3af-55743dfd2bca",
            "LabelID" : "MomCreateEdit_CreatedBy",
            "I18nResourceInfoPrefix" : "",
            "ChildAssociations" : [ ],
            "ColumnID" : "b0a7a7b7-8347-43f0-89a2-da47878bb6ce",
            "Code" : "MomCreateEdit_CreatedBy",
            "Name" : "创建人",
            "MDataType" : "String",
            "Length" : 256,
            "EnableRtrim" : true
          }, {
            "ID" : "9a3ec5cd-1dab-4e5b-b494-dee05ffb45bb",
            "LabelID" : "MomCreateEdit_CreatedOn",
            "I18nResourceInfoPrefix" : "",
            "ChildAssociations" : [ ],
            "ColumnID" : "91ebe6bb-d7ac-49b4-864a-694d5877e110",
            "Code" : "MomCreateEdit_CreatedOn",
            "Name" : "创建时间",
            "MDataType" : "DateTime",
            "EnableRtrim" : true
          }, {
            "ID" : "d0114fc1-4c3d-44c2-8ddc-4548803b7ef8",
            "LabelID" : "MomCreateEdit_LastChangedBy",
            "I18nResourceInfoPrefix" : "",
            "ChildAssociations" : [ ],
            "ColumnID" : "f7cb911b-24a1-4ffd-b38a-8f7e91d1811b",
            "Code" : "MomCreateEdit_LastChangedBy",
            "Name" : "最后修改人",
            "MDataType" : "String",
            "Length" : 256,
            "EnableRtrim" : true
          }, {
            "ID" : "039825ca-feaa-4352-8667-c44a8f22438e",
            "LabelID" : "MomCreateEdit_LastChangedOn",
            "I18nResourceInfoPrefix" : "",
            "ChildAssociations" : [ ],
            "ColumnID" : "68691d9c-9d17-4b42-8880-9c81fe7ceba3",
            "Code" : "MomCreateEdit_LastChangedOn",
            "Name" : "最后修改时间",
            "MDataType" : "DateTime",
            "EnableRtrim" : true
          } ],
          "Code" : "MomCreateEdit",
          "Name" : "数据新增和更新的人和时间",
          "MDataType" : "String",
          "Length" : 36,
          "IsUdt" : true,
          "EnableRtrim" : true,
          "UdtID" : "21a5a440-523f-4558-a432-7d71b5e19dfe",
          "UdtName" : "更新信息",
          "MappingRelation" : [ {
            "039825ca-feaa-4352-8667-c44a8f22438e" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
          }, {
            "19ec40d3-8828-4773-b3af-55743dfd2bca" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
          }, {
            "9a3ec5cd-1dab-4e5b-b494-dee05ffb45bb" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
          }, {
            "d0114fc1-4c3d-44c2-8ddc-4548803b7ef8" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
          } ]
        }, {
          "ID" : "f36b8d56-19e8-40ef-9c98-2b10374b6cd1",
          "LabelID" : "MomDataState",
          "ChildAssociations" : [ ],
          "ColumnID" : "06b68458-f39d-41bb-88e8-51ae90c5f2ee",
          "Code" : "MomDataState",
          "Name" : "数据状态（0：有效 1：无效）",
          "MDataType" : "Boolean",
          "Length" : 1,
          "EnableRtrim" : true
        }, {
          "ID" : "434235a9-e5e5-41ac-b6f6-2473cb332507",
          "LabelID" : "MomSLCRKMX",
          "ChildAssociations" : [ {
            "ID" : "e9f863cc-e8c7-4a6c-9785-380282d5b44e",
            "RefElementCollection" : [ {
              "ID" : "12455ca0-affa-4d5a-b3b1-e0258112ce41",
              "LabelID" : "MomSLCRKMX_ID",
              "ChildAssociations" : [ ],
              "ColumnID" : "7d13a3c8-f4c2-4ac4-aa53-3c8c3f82481a",
              "Code" : "ID",
              "Name" : "主键",
              "MDataType" : "String",
              "Length" : 36,
              "IsRefElement" : true,
              "RefElementID" : "903a54fd-bda7-47bc-82fd-ecc6a5d35b1b",
              "EnableRtrim" : true
            }, {
              "ID" : "a105f18a-1217-48b0-a8e9-44cb4870dbbf",
              "LabelID" : "MomSLCRKMX_ParentID",
              "ChildAssociations" : [ ],
              "ColumnID" : "17bdd2e3-f6c0-4882-8edc-4386d0d95d0c",
              "Code" : "ParentID",
              "Name" : "上级对象主键",
              "MDataType" : "String",
              "Length" : 36,
              "IsRefElement" : true,
              "RefElementID" : "973a522f-9a2f-442d-980b-e5b4b3c03d43",
              "EnableRtrim" : true
            }, {
              "ID" : "a2fb495e-39cf-40dd-81ae-0032a0f8cf15",
              "LabelID" : "MomSLCRKMX_MomMaterialId",
              "ChildAssociations" : [ ],
              "ColumnID" : "fb05c4ef-a099-40eb-815a-504163c496e8",
              "Code" : "MomMaterialId",
              "Name" : "物料id",
              "ObjectType" : "Association",
              "MDataType" : "String",
              "Length" : 36,
              "IsRefElement" : true,
              "RefElementID" : "8dce39e1-1ec5-4145-aea4-22e588ae9443",
              "EnableRtrim" : true
            }, {
              "ID" : "635642d6-d077-4988-a0b1-b5dd6901992f",
              "LabelID" : "MomSLCRKMX_MomQuantity",
              "ChildAssociations" : [ ],
              "ColumnID" : "a34caeda-b56e-417e-b865-c0c4c1e8fac5",
              "Code" : "MomQuantity",
              "Name" : "出入库数量",
              "MDataType" : "Integer",
              "IsRefElement" : true,
              "RefElementID" : "d65d962f-87ab-4307-9abf-846f190e3194",
              "EnableRtrim" : true
            }, {
              "ID" : "b5e9ec08-23f4-4df8-9db1-fd5e31521eea",
              "LabelID" : "MomSLCRKMX_MomGoodsAllocation",
              "ChildAssociations" : [ ],
              "ColumnID" : "1ab0fb21-874a-4cb2-bc32-226a6cc5beb4",
              "Code" : "MomGoodsAllocation",
              "Name" : "出入库货位",
              "ObjectType" : "Association",
              "MDataType" : "String",
              "Length" : 36,
              "IsRefElement" : true,
              "RefElementID" : "a5749cc9-c740-419b-9a2a-2929f9bf91ff",
              "EnableRtrim" : true
            }, {
              "ID" : "58724af2-b82b-43ff-a2b1-9b80ad3b8344",
              "LabelID" : "MomSLCRKMX_MomWorkOrderRemarks",
              "ChildAssociations" : [ ],
              "ColumnID" : "4ecfc8cd-670c-459b-ba26-005e07c700b4",
              "Code" : "MomWorkOrderRemarks",
              "Name" : "备注",
              "MDataType" : "String",
              "Length" : 4000,
              "IsRefElement" : true,
              "RefElementID" : "0fed91f0-26ab-4af3-9564-b03b245f1a32",
              "EnableRtrim" : true
            }, {
              "ID" : "2015b532-8f8b-4b13-afe2-84863f4d5284",
              "LabelID" : "MomSLCRKMX_MomAvailableStock",
              "ChildAssociations" : [ ],
              "ColumnID" : "2c68948f-1de5-42e6-a75d-7a756025926d",
              "Code" : "MomAvailableStock",
              "Name" : "可用库存",
              "MDataType" : "Integer",
              "IsRefElement" : true,
              "RefElementID" : "75187e2d-e583-4436-ad60-c7e65e70776c",
              "EnableRtrim" : true
            }, {
              "ID" : "45f6895c-cb62-401f-b6b8-b3fca3bd95f1",
              "LabelID" : "MomSLCRKMX_MomReservoirArea",
              "ChildAssociations" : [ ],
              "ColumnID" : "6975cbfa-f12e-4502-b58f-d8ae1f6be9e4",
              "Code" : "MomReservoirArea",
              "Name" : "出入库货区",
              "ObjectType" : "Association",
              "MDataType" : "String",
              "Length" : 36,
              "IsRefElement" : true,
              "RefElementID" : "e43d691c-fb6d-48d0-a6a1-ae06c83759d1",
              "EnableRtrim" : true
            } ],
            "RefModelID" : "e9f11515-8d28-41c0-b152-5ae1d87826cf",
            "RefModelName" : "申领出入库信息",
            "RefModelCode" : "DGMOMGLLJJCKGLSLCRK",
            "RefModelPkgName" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLLJJCKGLHCRJK.DGMOMGLLJJCKGLHCRJK.Back",
            "RefObjectID" : "cdf212d2-f82e-4a07-a66a-090a6f1a27c1",
            "RefObjectCode" : "LJSLCRKMX",
            "RefObjectName" : "申领出入库明细",
            "KeyCollection" : [ {
              "RefDataModelName" : "",
              "SourceElement" : "903a54fd-bda7-47bc-82fd-ecc6a5d35b1b",
              "SourceElementDisplay" : "主键",
              "TargetElement" : "434235a9-e5e5-41ac-b6f6-2473cb332507",
              "TargetElementDisplay" : "申领出入库信息"
            } ],
            "AssoModelInfo" : {
              "MainObjCode" : "DGMOMGLLJJCKGLSLCRK",
              "ModelConfigId" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLLJJCKGLHCRJK.DGMOMGLLJJCKGLHCRJK.Back.DGMOMGLLJJCKGLSLCRK"
            }
          } ],
          "ColumnID" : "66d6f291-f99f-40d2-88db-411fe090072c",
          "Code" : "MomSLCRKMX",
          "Name" : "申领出入库信息",
          "ObjectType" : "Association",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "1554b099-5206-4d90-9df1-f2198aecc8bb",
          "LabelID" : "ProfitLossFigures",
          "ChildAssociations" : [ ],
          "ColumnID" : "1b8b7cc5-fb9e-455d-bc2a-f67974ff95c9",
          "Code" : "ProfitLossFigures",
          "Name" : "盈亏数",
          "MDataType" : "Decimal",
          "Length" : 18,
          "Precision" : 2,
          "EnableRtrim" : true
        }, {
          "ID" : "3882688c-9205-4b62-afee-88e4aed8898f",
          "LabelID" : "MomPhysicalInventory",
          "ChildAssociations" : [ ],
          "ColumnID" : "5232ff70-80b4-48f5-a60a-52052272a009",
          "Code" : "MomPhysicalInventory",
          "Name" : "实物库存",
          "MDataType" : "Decimal",
          "Length" : 18,
          "Precision" : 2,
          "EnableRtrim" : true
        } ],
        "RefObjectName" : "5bc1bd6b-d47e-406d-9245-3b3dbfae5942",
        "ObjectType" : 1,
        "LogicDeleteControlInfo" : {
          "EnableLogicDelete" : true,
          "LogicDeleteControlElementId" : "f36b8d56-19e8-40ef-9c98-2b10374b6cd1"
        },
        "ColumnGenerateID" : {
          "ColumnParameters" : [ ],
          "ElementID" : "915788f9-c50a-46f6-bc0f-ecd4e6abd9cc",
          "GenerateType" : "Guid"
        },
        "BelongModelID" : "835543ac-6e7c-4a1f-8e6e-1b01008eb701",
        "Keys" : [ {
          "RefDataModelName" : "",
          "SourceElement" : "85eafddb-4074-484a-8d0f-e0c74afb3129",
          "SourceElementDisplay" : "上级对象主键",
          "TargetElement" : "65da6363-bdf8-4001-b4eb-1282f12d7943",
          "TargetElementDisplay" : "主键"
        } ],
        "ParentObjectID" : "2fc8fc8c-df0f-410a-9b9d-85e7c25df64a"
      } ],
      "RefObjectName" : "a3906578-39b0-4202-9288-28badf966ce3",
      "LogicDeleteControlInfo" : {
        "EnableLogicDelete" : true,
        "LogicDeleteControlElementId" : "aa13184f-0fa1-471c-b270-09c5c58e0c10"
      },
      "ColumnGenerateID" : {
        "ColumnParameters" : [ ],
        "ElementID" : "65da6363-bdf8-4001-b4eb-1282f12d7943",
        "GenerateType" : "Guid"
      },
      "BelongModelID" : "835543ac-6e7c-4a1f-8e6e-1b01008eb701"
    },
    "Variables" : {
      "ID" : "9c354215-cfd1-488c-bace-02020adeef2e",
      "Code" : "DGMOMGLSYMPDVariable",
      "Name" : "盘点任务变量",
      "I18nResourceInfoPrefix" : ""
    },
    "ComponentAssemblyName" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYPD.DGMOMGLHQYPD.Back"
  },
  "ExtendRule" : null,
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYPD/bo-dgmomglhqypd-back/metadata/be",
  "ExtendProperty" : "{\"enableEntryBills\":false}",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}