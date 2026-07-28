{
  "Header" : {
    "Code" : "DGMOMGLSYMHJGL",
    "Type" : "GSPBusinessEntity",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJGL.DGMOMGLHQYHJGL.Back",
    "CertId" : null,
    "Name" : "烘机管理",
    "FileName" : "DGMOMGLSYMHJGL.be",
    "BizobjectID" : "d2e69a37-1128-6b10-905c-746c72bd103a",
    "Language" : null,
    "Extendable" : false,
    "ID" : "cc20122f-bf7c-4be9-8773-c98af8288d9f",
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
      "ID" : "781d662d-9364-467c-ad8d-663c4b108d9f",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJGL.DGMOMGLHQYHJGL.Back",
      "Code" : "DGMOMGLSYMHJGL.be",
      "Name" : "DGMOMGLSYMHJGL.be",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "d2e69a37-1128-6b10-905c-746c72bd103a"
    }
  } ],
  "Content" : {
    "ID" : "cc20122f-bf7c-4be9-8773-c98af8288d9f",
    "Code" : "DGMOMGLSYMHJGL",
    "Name" : "烘机管理",
    "GeneratingAssembly" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJGL.DGMOMGLHQYHJGL.Back",
    "IsUseNamespaceConfig" : true,
    "VersionControlInfo" : {
      "VersionControlElementId" : "814b32fa-42ad-4cbe-8166-be8cb7f08c3e"
    },
    "IsSimplifyGen" : true,
    "MainObject" : {
      "ID" : "da497cd6-8598-4ff3-a9d1-4e15e557724e",
      "Code" : "DGMOMGLSYMHJGL",
      "Name" : "烘机管理",
      "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJGL.DGMOMGLHQYHJGL.Back.DGMOMGLSYMHJGL.DGMOMGLSYMHJGL",
      "ContainElements" : [ {
        "ID" : "226f1534-6df6-4670-9f7e-5cb1f064dd35",
        "LabelID" : "ID",
        "ChildAssociations" : [ ],
        "ColumnID" : "2323919d-f559-4e92-b3fc-87d755ab110d",
        "Code" : "ID",
        "Name" : "主键",
        "MDataType" : "String",
        "Length" : 36,
        "IsRequire" : true,
        "EnableRtrim" : true
      }, {
        "ID" : "814b32fa-42ad-4cbe-8166-be8cb7f08c3e",
        "LabelID" : "Version",
        "ChildAssociations" : [ ],
        "ColumnID" : "5c42e4c2-56ed-436a-95c9-e9db0bfdd890",
        "Code" : "Version",
        "Name" : "版本",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "5941d632-5176-4851-8f45-1b6b400ff83b",
        "LabelID" : "MomDryingMachineNumber",
        "ChildAssociations" : [ ],
        "ColumnID" : "787075e0-39bb-47b4-b0a5-f25273c494f2",
        "Code" : "MomDryingMachineNumber",
        "Name" : "烘机编号",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "96d4ed71-0e05-4b69-b4ae-d75688ab6648",
        "LabelID" : "MomDryingMachineName",
        "ChildAssociations" : [ ],
        "ColumnID" : "82812163-55c1-4fec-813d-53aa537bdef9",
        "Code" : "MomDryingMachineName",
        "Name" : "烘机名称",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "66f6acd1-e1e6-4b68-8a18-2f42a51afb23",
        "LabelID" : "MomDryingMachineType",
        "ChildAssociations" : [ ],
        "ColumnID" : "1ea3c5b2-81c3-4ae9-b435-b24b8d7e83f5",
        "Code" : "MomDryingMachineType",
        "Name" : "烘机类型",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJGL.DGMOMGLHQYHJGL.Back.DGMOMGLSYMHJGL.DGMOMGLSYMHJGL.MomDryingMachineType.0",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "0",
          "Value" : "0",
          "Name" : "常规"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJGL.DGMOMGLHQYHJGL.Back.DGMOMGLSYMHJGL.DGMOMGLSYMHJGL.MomDryingMachineType.1",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "1",
          "Value" : "1",
          "Name" : "核电"
        } ]
      }, {
        "ID" : "7e05456d-9008-44ae-b618-63524374b9cc",
        "LabelID" : "MomDryingMachineStatus",
        "ChildAssociations" : [ ],
        "ColumnID" : "ca908900-2d49-431d-a6c9-becc7bade59f",
        "Code" : "MomDryingMachineStatus",
        "Name" : "烘机状态（0：空闲中 1：烘焙中 2：保温中 3：维修中 4：暂停中 5:装炉中）",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJGL.DGMOMGLHQYHJGL.Back.DGMOMGLSYMHJGL.DGMOMGLSYMHJGL.MomDryingMachineStatus.0",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "0",
          "Value" : "0",
          "Name" : "空闲中"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJGL.DGMOMGLHQYHJGL.Back.DGMOMGLSYMHJGL.DGMOMGLSYMHJGL.MomDryingMachineStatus.1",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "1",
          "Value" : "1",
          "Name" : "烘焙中"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJGL.DGMOMGLHQYHJGL.Back.DGMOMGLSYMHJGL.DGMOMGLSYMHJGL.MomDryingMachineStatus.2",
          "Index" : 2,
          "IsDefaultEnum" : false,
          "StringIndex" : "2",
          "Value" : "2",
          "Name" : "保温中"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJGL.DGMOMGLHQYHJGL.Back.DGMOMGLSYMHJGL.DGMOMGLSYMHJGL.MomDryingMachineStatus.3",
          "Index" : 3,
          "IsDefaultEnum" : false,
          "StringIndex" : "3",
          "Value" : "3",
          "Name" : "维修中"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJGL.DGMOMGLHQYHJGL.Back.DGMOMGLSYMHJGL.DGMOMGLSYMHJGL.MomDryingMachineStatus.4",
          "Index" : 4,
          "IsDefaultEnum" : false,
          "StringIndex" : "4",
          "Value" : "4",
          "Name" : "暂停中"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJGL.DGMOMGLHQYHJGL.Back.DGMOMGLSYMHJGL.DGMOMGLSYMHJGL.MomDryingMachineStatus.5",
          "Index" : 5,
          "IsDefaultEnum" : false,
          "StringIndex" : "5",
          "Value" : "5",
          "Name" : "装炉中"
        } ]
      }, {
        "ID" : "2ddc3492-ae6e-46d2-8202-badb78732292",
        "LabelID" : "MomWarehouseId",
        "ChildAssociations" : [ {
          "ID" : "01db009c-0019-414d-94fe-fdddc2c85f99",
          "RefElementCollection" : [ {
            "ID" : "5c81f0b1-fbc3-42c4-b4b0-3b8bb1e80543",
            "LabelID" : "MomWarehouseId_ID",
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
            "ID" : "d002d135-4b7e-4f37-925a-d006921a61ee",
            "LabelID" : "MomWarehouseId_MomWarehouseName",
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
            "ID" : "5cd2fad1-7274-4851-b8a7-3b84021bf0e9",
            "LabelID" : "MomWarehouseId_MomWarehouseCode",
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
            "ID" : "4079ff39-83a5-47c7-a3d4-0bf850ff45d2",
            "LabelID" : "MomWarehouseId_MomWarehouseHead",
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
            "ID" : "bedfb003-eed2-4d1e-9213-e646b7b8c2b9",
            "LabelID" : "MomWarehouseId_MomAffiliatedFactory",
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
            "ID" : "b429459a-ff93-4c37-b917-c447b534b05c",
            "LabelID" : "MomWarehouseId_Workshopld",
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
            "ID" : "253e16f2-4575-4a25-a1a4-4cfb739853f1",
            "LabelID" : "MomWarehouseId_MomWarehouseHead_ID",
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
            "ID" : "93b284a7-8483-4f93-8629-c1b8dfcd3c72",
            "LabelID" : "MomWarehouseId_MomWarehouseHead_Name",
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
            "ID" : "1dde3e70-6f7b-4b25-a199-c84723bf96ac",
            "LabelID" : "MomWarehouseId_MomAffiliatedFactory_ID",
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
            "ID" : "f1b8e36e-03ad-45ce-bc03-830ed4be3233",
            "LabelID" : "MomWarehouseId_MomAffiliatedFactory_MomFactoryName",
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
            "TargetElement" : "2ddc3492-ae6e-46d2-8202-badb78732292",
            "TargetElementDisplay" : "所属仓库"
          } ],
          "AssoModelInfo" : {
            "MainObjCode" : "DGMOMGLLJJCKGLCKXX",
            "ModelConfigId" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLLJJCKGLJCZL.DGMOMGLLJJCKGLJCZL.Back.DGMOMGLLJJCKGLCKXX"
          }
        } ],
        "ColumnID" : "030078a0-9451-437c-b872-2db690a01841",
        "Code" : "MomWarehouseId",
        "Name" : "所属仓库",
        "ObjectType" : "Association",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "dd213015-d399-4991-86a1-714c819cc1eb",
        "LabelID" : "MomReservoirAreaId",
        "ChildAssociations" : [ {
          "ID" : "7ed02505-a262-4cf6-84ba-a12fa7e0a514",
          "RefElementCollection" : [ {
            "ID" : "c7a3e5bb-486d-4bc8-a2f2-e98cdb3d579e",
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
            "ID" : "b87ba246-fa1d-4155-8348-d0ac57591110",
            "LabelID" : "MomReservoirAreaId_MomWarehouseName",
            "ChildAssociations" : [ ],
            "ColumnID" : "38de5881-91c2-4e59-b00a-825eebe0dc26",
            "Code" : "MomWarehouseName",
            "Name" : "仓库名称",
            "ObjectType" : "Association",
            "MDataType" : "String",
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "2341e4f3-637a-4655-a021-d8e814fbaac7",
            "EnableRtrim" : true
          }, {
            "ID" : "c63095c6-49df-44ff-9c95-2a5bff011f64",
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
            "ID" : "f4b55803-e19f-4fde-938b-76c5e0ccf21b",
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
            "ID" : "dbdc1503-3ba7-4279-aae3-ceb1d6b18dac",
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
              "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJGL.DGMOMGLHQYHJGL.Back.DGMOMGLSYMHJGL.DGMOMGLSYMHJGL.MomReservoirAreaId.MomReservoirAreaId_MomReservoirAreaType.0",
              "Index" : 0,
              "IsDefaultEnum" : true,
              "StringIndex" : "0",
              "Value" : "0",
              "Name" : "普通存储"
            }, {
              "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJGL.DGMOMGLHQYHJGL.Back.DGMOMGLSYMHJGL.DGMOMGLSYMHJGL.MomReservoirAreaId.MomReservoirAreaId_MomReservoirAreaType.1",
              "Index" : 1,
              "IsDefaultEnum" : false,
              "StringIndex" : "1",
              "Value" : "1",
              "Name" : "烘焙存储"
            }, {
              "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJGL.DGMOMGLHQYHJGL.Back.DGMOMGLSYMHJGL.DGMOMGLSYMHJGL.MomReservoirAreaId.MomReservoirAreaId_MomReservoirAreaType.2",
              "Index" : 2,
              "IsDefaultEnum" : false,
              "StringIndex" : "2",
              "Value" : "2",
              "Name" : "在制品存储"
            }, {
              "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJGL.DGMOMGLHQYHJGL.Back.DGMOMGLSYMHJGL.DGMOMGLSYMHJGL.MomReservoirAreaId.MomReservoirAreaId_MomReservoirAreaType.3",
              "Index" : 3,
              "IsDefaultEnum" : false,
              "StringIndex" : "3",
              "Value" : "3",
              "Name" : "超期检修存储"
            }, {
              "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJGL.DGMOMGLHQYHJGL.Back.DGMOMGLSYMHJGL.DGMOMGLSYMHJGL.MomReservoirAreaId.MomReservoirAreaId_MomReservoirAreaType.4",
              "Index" : 4,
              "IsDefaultEnum" : false,
              "StringIndex" : "4",
              "Value" : "4",
              "Name" : "报废存储"
            } ]
          }, {
            "ID" : "ef072071-8a1f-4266-ba3b-e2a47f85bd18",
            "LabelID" : "MomReservoirAreaId_MomAssignmentGroup",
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
            "ID" : "6aa9aec5-65ec-435e-a5af-3727ea20c030",
            "LabelID" : "MomReservoirAreaId_Workshopld",
            "ChildAssociations" : [ ],
            "ColumnID" : "e895d542-00bd-4a65-b0cf-b8fb2992b500",
            "Code" : "Workshopld",
            "Name" : "数据所属车间",
            "MDataType" : "String",
            "Length" : 255,
            "IsRefElement" : true,
            "RefElementID" : "fb8966f9-d934-47de-a899-03dee83e9b4c",
            "EnableRtrim" : true
          }, {
            "ID" : "646c0698-42b8-42ab-bc60-9a479fcb91c0",
            "LabelID" : "MomReservoirAreaId_MomWarehouseName_ID",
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
            "ID" : "5bf0e79e-c75d-4f09-9795-ea53bda3c58b",
            "LabelID" : "MomReservoirAreaId_MomWarehouseName_MomWarehouseName",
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
            "ID" : "cc1dc315-8c34-4d63-a4c9-728ba1bcd965",
            "LabelID" : "MomReservoirAreaId_MomAssignmentGroup_ID",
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
            "ID" : "7fbaf1a3-82b2-43a7-a73b-7cfc2fa8c523",
            "LabelID" : "MomReservoirAreaId_MomAssignmentGroup_MomTeamName",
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
            "TargetElement" : "dd213015-d399-4991-86a1-714c819cc1eb",
            "TargetElementDisplay" : "所属库区"
          } ],
          "ForeignKeyConstraintType" : 0,
          "DeleteRuleType" : 1,
          "AssoModelInfo" : {
            "MainObjCode" : "DGMOMGLLJJCKGLKQXX",
            "ModelConfigId" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLLJJCKGLJCZL.DGMOMGLLJJCKGLJCZL.Back.DGMOMGLLJJCKGLKQXX"
          }
        } ],
        "ColumnID" : "061bf957-cb26-43b4-a70e-44df16484c24",
        "Code" : "MomReservoirAreaId",
        "Name" : "所属库区",
        "ObjectType" : "Association",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "a390762b-52fd-4721-8f35-d3852479e0e8",
        "LabelID" : "MomNotes",
        "ChildAssociations" : [ ],
        "ColumnID" : "b4db3936-e111-4e1a-9243-1baf2880e4b9",
        "Code" : "MomNotes",
        "Name" : "备注",
        "MDataType" : "Text",
        "EnableRtrim" : true
      }, {
        "ID" : "07bc927e-7996-4fbc-b70f-228b6d62686f",
        "LabelID" : "MomCreateEdit",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "360f1e3f-38f9-425b-a42b-c36449747cb9",
          "LabelID" : "MomCreateEdit_CreatedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "73bb532d-9041-4e9b-a351-f23740af402b",
          "Code" : "MomCreateEdit_CreatedBy",
          "Name" : "创建人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "2e8eb99a-c079-4f75-8eba-b08053edd6c7",
          "LabelID" : "MomCreateEdit_CreatedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "5e815556-e073-494f-9fe4-7eef574350e5",
          "Code" : "MomCreateEdit_CreatedOn",
          "Name" : "创建时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "d59e8a29-26f4-4190-a836-fe6150bb08ec",
          "LabelID" : "MomCreateEdit_LastChangedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "ca49c20e-ec4b-4659-a6e4-eab0eaab937d",
          "Code" : "MomCreateEdit_LastChangedBy",
          "Name" : "最后修改人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "f0de29fa-7e0c-471b-8523-5f6af25f83c5",
          "LabelID" : "MomCreateEdit_LastChangedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "4e50bbcf-4e8b-4fda-be87-338ed964e3a4",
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
          "d59e8a29-26f4-4190-a836-fe6150bb08ec" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
        }, {
          "360f1e3f-38f9-425b-a42b-c36449747cb9" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
        }, {
          "f0de29fa-7e0c-471b-8523-5f6af25f83c5" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
        }, {
          "2e8eb99a-c079-4f75-8eba-b08053edd6c7" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
        } ]
      }, {
        "ID" : "0e1c7888-d854-43cd-b047-959f66c93197",
        "LabelID" : "MomDataState",
        "ChildAssociations" : [ ],
        "ColumnID" : "1a1ca58c-1c13-4fb5-bae4-108fceafc61b",
        "Code" : "MomDataState",
        "Name" : "数据状态(0:有效，1:无效)",
        "MDataType" : "Boolean",
        "Length" : 1,
        "EnableRtrim" : true
      } ],
      "RefObjectName" : "7c6fb7f8-337c-43f6-9dd7-5d59c8bc6396",
      "LogicDeleteControlInfo" : {
        "EnableLogicDelete" : true,
        "LogicDeleteControlElementId" : "0e1c7888-d854-43cd-b047-959f66c93197"
      },
      "ColumnGenerateID" : {
        "ColumnParameters" : [ ],
        "ElementID" : "226f1534-6df6-4670-9f7e-5cb1f064dd35",
        "GenerateType" : "Guid"
      },
      "ContainConstraints" : [ {
        "ID" : "b4a4f77b-12d2-4dd0-803f-8370ca88bcf2",
        "Code" : "ckkq",
        "Name" : "仓库库区",
        "ConstraintMessage" : "同一仓库库区下只能有一个烘机!",
        "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJGL.DGMOMGLHQYHJGL.Back.DGMOMGLSYMHJGL.DGMOMGLSYMHJGL.ckkq",
        "ElementList" : [ {
          "ID" : "2ddc3492-ae6e-46d2-8202-badb78732292",
          "LabelID" : "MomWarehouseId",
          "ChildAssociations" : [ {
            "ID" : "01db009c-0019-414d-94fe-fdddc2c85f99",
            "RefElementCollection" : [ {
              "ID" : "5c81f0b1-fbc3-42c4-b4b0-3b8bb1e80543",
              "LabelID" : "MomWarehouseId_ID",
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
              "ID" : "d002d135-4b7e-4f37-925a-d006921a61ee",
              "LabelID" : "MomWarehouseId_MomWarehouseName",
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
              "ID" : "5cd2fad1-7274-4851-b8a7-3b84021bf0e9",
              "LabelID" : "MomWarehouseId_MomWarehouseCode",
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
              "ID" : "4079ff39-83a5-47c7-a3d4-0bf850ff45d2",
              "LabelID" : "MomWarehouseId_MomWarehouseHead",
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
              "ID" : "bedfb003-eed2-4d1e-9213-e646b7b8c2b9",
              "LabelID" : "MomWarehouseId_MomAffiliatedFactory",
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
              "ID" : "b429459a-ff93-4c37-b917-c447b534b05c",
              "LabelID" : "MomWarehouseId_Workshopld",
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
              "ID" : "253e16f2-4575-4a25-a1a4-4cfb739853f1",
              "LabelID" : "MomWarehouseId_MomWarehouseHead_ID",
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
              "ID" : "93b284a7-8483-4f93-8629-c1b8dfcd3c72",
              "LabelID" : "MomWarehouseId_MomWarehouseHead_Name",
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
              "ID" : "1dde3e70-6f7b-4b25-a199-c84723bf96ac",
              "LabelID" : "MomWarehouseId_MomAffiliatedFactory_ID",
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
              "ID" : "f1b8e36e-03ad-45ce-bc03-830ed4be3233",
              "LabelID" : "MomWarehouseId_MomAffiliatedFactory_MomFactoryName",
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
              "TargetElement" : "2ddc3492-ae6e-46d2-8202-badb78732292",
              "TargetElementDisplay" : "所属仓库"
            } ],
            "AssoModelInfo" : {
              "MainObjCode" : "DGMOMGLLJJCKGLCKXX",
              "ModelConfigId" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLLJJCKGLJCZL.DGMOMGLLJJCKGLJCZL.Back.DGMOMGLLJJCKGLCKXX"
            }
          } ],
          "ColumnID" : "030078a0-9451-437c-b872-2db690a01841",
          "Code" : "MomWarehouseId",
          "Name" : "所属仓库",
          "ObjectType" : "Association",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "dd213015-d399-4991-86a1-714c819cc1eb",
          "LabelID" : "MomReservoirAreaId",
          "ChildAssociations" : [ {
            "ID" : "7ed02505-a262-4cf6-84ba-a12fa7e0a514",
            "RefElementCollection" : [ {
              "ID" : "c7a3e5bb-486d-4bc8-a2f2-e98cdb3d579e",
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
              "ID" : "b87ba246-fa1d-4155-8348-d0ac57591110",
              "LabelID" : "MomReservoirAreaId_MomWarehouseName",
              "ChildAssociations" : [ ],
              "ColumnID" : "38de5881-91c2-4e59-b00a-825eebe0dc26",
              "Code" : "MomWarehouseName",
              "Name" : "仓库名称",
              "ObjectType" : "Association",
              "MDataType" : "String",
              "Length" : 36,
              "IsRefElement" : true,
              "RefElementID" : "2341e4f3-637a-4655-a021-d8e814fbaac7",
              "EnableRtrim" : true
            }, {
              "ID" : "c63095c6-49df-44ff-9c95-2a5bff011f64",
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
              "ID" : "f4b55803-e19f-4fde-938b-76c5e0ccf21b",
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
              "ID" : "dbdc1503-3ba7-4279-aae3-ceb1d6b18dac",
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
                "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJGL.DGMOMGLHQYHJGL.Back.DGMOMGLSYMHJGL.DGMOMGLSYMHJGL.MomReservoirAreaId.MomReservoirAreaId_MomReservoirAreaType.0",
                "Index" : 0,
                "IsDefaultEnum" : true,
                "StringIndex" : "0",
                "Value" : "0",
                "Name" : "普通存储"
              }, {
                "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJGL.DGMOMGLHQYHJGL.Back.DGMOMGLSYMHJGL.DGMOMGLSYMHJGL.MomReservoirAreaId.MomReservoirAreaId_MomReservoirAreaType.1",
                "Index" : 1,
                "IsDefaultEnum" : false,
                "StringIndex" : "1",
                "Value" : "1",
                "Name" : "烘焙存储"
              }, {
                "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJGL.DGMOMGLHQYHJGL.Back.DGMOMGLSYMHJGL.DGMOMGLSYMHJGL.MomReservoirAreaId.MomReservoirAreaId_MomReservoirAreaType.2",
                "Index" : 2,
                "IsDefaultEnum" : false,
                "StringIndex" : "2",
                "Value" : "2",
                "Name" : "在制品存储"
              }, {
                "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJGL.DGMOMGLHQYHJGL.Back.DGMOMGLSYMHJGL.DGMOMGLSYMHJGL.MomReservoirAreaId.MomReservoirAreaId_MomReservoirAreaType.3",
                "Index" : 3,
                "IsDefaultEnum" : false,
                "StringIndex" : "3",
                "Value" : "3",
                "Name" : "超期检修存储"
              }, {
                "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJGL.DGMOMGLHQYHJGL.Back.DGMOMGLSYMHJGL.DGMOMGLSYMHJGL.MomReservoirAreaId.MomReservoirAreaId_MomReservoirAreaType.4",
                "Index" : 4,
                "IsDefaultEnum" : false,
                "StringIndex" : "4",
                "Value" : "4",
                "Name" : "报废存储"
              } ]
            }, {
              "ID" : "ef072071-8a1f-4266-ba3b-e2a47f85bd18",
              "LabelID" : "MomReservoirAreaId_MomAssignmentGroup",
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
              "ID" : "6aa9aec5-65ec-435e-a5af-3727ea20c030",
              "LabelID" : "MomReservoirAreaId_Workshopld",
              "ChildAssociations" : [ ],
              "ColumnID" : "e895d542-00bd-4a65-b0cf-b8fb2992b500",
              "Code" : "Workshopld",
              "Name" : "数据所属车间",
              "MDataType" : "String",
              "Length" : 255,
              "IsRefElement" : true,
              "RefElementID" : "fb8966f9-d934-47de-a899-03dee83e9b4c",
              "EnableRtrim" : true
            }, {
              "ID" : "646c0698-42b8-42ab-bc60-9a479fcb91c0",
              "LabelID" : "MomReservoirAreaId_MomWarehouseName_ID",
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
              "ID" : "5bf0e79e-c75d-4f09-9795-ea53bda3c58b",
              "LabelID" : "MomReservoirAreaId_MomWarehouseName_MomWarehouseName",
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
              "ID" : "cc1dc315-8c34-4d63-a4c9-728ba1bcd965",
              "LabelID" : "MomReservoirAreaId_MomAssignmentGroup_ID",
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
              "ID" : "7fbaf1a3-82b2-43a7-a73b-7cfc2fa8c523",
              "LabelID" : "MomReservoirAreaId_MomAssignmentGroup_MomTeamName",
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
              "TargetElement" : "dd213015-d399-4991-86a1-714c819cc1eb",
              "TargetElementDisplay" : "所属库区"
            } ],
            "ForeignKeyConstraintType" : 0,
            "DeleteRuleType" : 1,
            "AssoModelInfo" : {
              "MainObjCode" : "DGMOMGLLJJCKGLKQXX",
              "ModelConfigId" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLLJJCKGLJCZL.DGMOMGLLJJCKGLJCZL.Back.DGMOMGLLJJCKGLKQXX"
            }
          } ],
          "ColumnID" : "061bf957-cb26-43b4-a70e-44df16484c24",
          "Code" : "MomReservoirAreaId",
          "Name" : "所属库区",
          "ObjectType" : "Association",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "0e1c7888-d854-43cd-b047-959f66c93197",
          "LabelID" : "MomDataState",
          "ChildAssociations" : [ ],
          "ColumnID" : "1a1ca58c-1c13-4fb5-bae4-108fceafc61b",
          "Code" : "MomDataState",
          "Name" : "数据状态(0:有效，1:无效)",
          "MDataType" : "Boolean",
          "Length" : 1,
          "EnableRtrim" : true
        } ]
      } ],
      "BelongModelID" : "cc20122f-bf7c-4be9-8773-c98af8288d9f"
    },
    "Variables" : {
      "ID" : "41e03b18-f0f6-488f-b04a-03d3e10541d6",
      "Code" : "DGMOMGLSYMHJGLVariable",
      "Name" : "烘机管理变量",
      "I18nResourceInfoPrefix" : ""
    },
    "ComponentAssemblyName" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJGL.DGMOMGLHQYHJGL.Back"
  },
  "ExtendRule" : null,
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYHJGL/bo-dgmomglhqyhjgl-back/metadata/be",
  "ExtendProperty" : "{\"enableEntryBills\":false}",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}