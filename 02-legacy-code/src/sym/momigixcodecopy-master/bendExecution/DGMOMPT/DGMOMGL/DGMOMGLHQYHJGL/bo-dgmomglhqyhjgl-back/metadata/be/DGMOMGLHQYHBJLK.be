{
  "Header" : {
    "Code" : "DGMOMGLHQYHBJLK",
    "Type" : "GSPBusinessEntity",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJGL.DGMOMGLHQYHJGL.Back",
    "CertId" : null,
    "Name" : "烘焙记录卡",
    "FileName" : "DGMOMGLHQYHBJLK.be",
    "BizobjectID" : "d2e69a37-1128-6b10-905c-746c72bd103a",
    "Language" : null,
    "Extendable" : false,
    "ID" : "2bc4bd0b-ed14-48a3-b98e-e2111759d20a",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "cc20122f-bf7c-4be9-8773-c98af8288d9f",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJGL.DGMOMGLHQYHJGL.Back",
      "Code" : "DGMOMGLSYMHJGL",
      "Name" : "烘机管理",
      "Type" : "GSPBusinessEntity",
      "BizobjectID" : "d2e69a37-1128-6b10-905c-746c72bd103a"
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
      "ID" : "86556c85-6d85-4656-a29e-ba4cb142166e",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.MigrationTaskSym.MigrationTaskSym.Back",
      "Code" : "DGMOMGLYKRW",
      "Name" : "移库任务",
      "Type" : "GSPBusinessEntity",
      "BizobjectID" : "6d3bc01f-3c68-0824-996b-04057ccea6bd"
    }
  }, {
    "DependentMetadata" : {
      "ID" : "ccbc5ca9-0a53-41df-a59a-3d196c0ede2a",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJGL.DGMOMGLHQYHJGL.Back",
      "Code" : "DGMOMGLHQYHBJLK.be",
      "Name" : "DGMOMGLHQYHBJLK.be",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "d2e69a37-1128-6b10-905c-746c72bd103a"
    }
  } ],
  "Content" : {
    "ID" : "2bc4bd0b-ed14-48a3-b98e-e2111759d20a",
    "Code" : "DGMOMGLHQYHBJLK",
    "Name" : "烘焙记录卡",
    "GeneratingAssembly" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJGL.DGMOMGLHQYHJGL.Back",
    "IsUseNamespaceConfig" : true,
    "VersionControlInfo" : {
      "VersionControlElementId" : "133ab822-8b9c-41d9-940a-945c0d252932"
    },
    "IsSimplifyGen" : true,
    "MainObject" : {
      "ID" : "85e32e50-b99d-4f35-ad4b-7253fc23202a",
      "Code" : "DGMOMGLHQYHBJLK",
      "Name" : "烘焙记录卡",
      "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJGL.DGMOMGLHQYHJGL.Back.DGMOMGLHQYHBJLK.DGMOMGLHQYHBJLK",
      "ContainElements" : [ {
        "ID" : "84f59302-d04a-4e6d-a6de-edb8f1e42890",
        "LabelID" : "ID",
        "ChildAssociations" : [ ],
        "ColumnID" : "a5fa893a-0903-4f25-b740-6e9bbb7376d8",
        "Code" : "ID",
        "Name" : "主键",
        "MDataType" : "String",
        "Length" : 36,
        "IsRequire" : true,
        "EnableRtrim" : true
      }, {
        "ID" : "133ab822-8b9c-41d9-940a-945c0d252932",
        "LabelID" : "Version",
        "ChildAssociations" : [ ],
        "ColumnID" : "74a1bfee-bef1-45e1-9a07-2fff7c2feaf3",
        "Code" : "Version",
        "Name" : "版本",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "bfa8f707-12d4-450a-88bd-03cc32ce4e21",
        "LabelID" : "MomHJGLId",
        "ChildAssociations" : [ {
          "ID" : "1a02c1b9-0ab2-4ad8-8be3-50186469859f",
          "RefElementCollection" : [ {
            "ID" : "b8caa694-7e20-4268-9364-b42a8a86933c",
            "LabelID" : "MomHJGLId_ID",
            "ChildAssociations" : [ ],
            "ColumnID" : "2323919d-f559-4e92-b3fc-87d755ab110d",
            "Code" : "ID",
            "Name" : "主键",
            "MDataType" : "String",
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "226f1534-6df6-4670-9f7e-5cb1f064dd35",
            "EnableRtrim" : true
          }, {
            "ID" : "3a37d065-6813-41c5-9e76-a18776f7922f",
            "LabelID" : "MomHJGLId_MomDryingMachineNumber",
            "ChildAssociations" : [ ],
            "ColumnID" : "787075e0-39bb-47b4-b0a5-f25273c494f2",
            "Code" : "MomDryingMachineNumber",
            "Name" : "烘机编号",
            "MDataType" : "String",
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "5941d632-5176-4851-8f45-1b6b400ff83b",
            "EnableRtrim" : true
          }, {
            "ID" : "82c681b8-4916-459b-aef9-56c151852b5d",
            "LabelID" : "MomHJGLId_MomDryingMachineName",
            "ChildAssociations" : [ ],
            "ColumnID" : "82812163-55c1-4fec-813d-53aa537bdef9",
            "Code" : "MomDryingMachineName",
            "Name" : "烘机名称",
            "MDataType" : "String",
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "96d4ed71-0e05-4b69-b4ae-d75688ab6648",
            "EnableRtrim" : true
          }, {
            "ID" : "5e6a0b30-fd06-451c-beaa-d146fb499bbc",
            "LabelID" : "MomHJGLId_MomDryingMachineType",
            "ChildAssociations" : [ ],
            "ColumnID" : "1ea3c5b2-81c3-4ae9-b435-b24b8d7e83f5",
            "Code" : "MomDryingMachineType",
            "Name" : "烘机类型",
            "ObjectType" : "Enum",
            "MDataType" : "String",
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "66f6acd1-e1e6-4b68-8a18-2f42a51afb23",
            "EnableRtrim" : true,
            "EnumIndexType" : 1,
            "ContainEnumValues" : [ {
              "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJGL.DGMOMGLHQYHJGL.Back.DGMOMGLHQYHBJLK.DGMOMGLHQYHBJLK.MomHJGLId.MomHJGLId_MomDryingMachineType.0",
              "Index" : 0,
              "IsDefaultEnum" : true,
              "StringIndex" : "0",
              "Value" : "0",
              "Name" : "常规"
            }, {
              "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJGL.DGMOMGLHQYHJGL.Back.DGMOMGLHQYHBJLK.DGMOMGLHQYHBJLK.MomHJGLId.MomHJGLId_MomDryingMachineType.1",
              "Index" : 1,
              "IsDefaultEnum" : false,
              "StringIndex" : "1",
              "Value" : "1",
              "Name" : "核电"
            } ]
          }, {
            "ID" : "107c8179-0c33-4c0b-964f-c4f2638d79b7",
            "LabelID" : "MomHJGLId_MomDryingMachineStatus",
            "ChildAssociations" : [ ],
            "ColumnID" : "ca908900-2d49-431d-a6c9-becc7bade59f",
            "Code" : "MomDryingMachineStatus",
            "Name" : "烘机状态（0：空闲中 1：烘焙中 2：保温中 3：维修中 4：暂停中 5:装炉中）",
            "ObjectType" : "Enum",
            "MDataType" : "String",
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "7e05456d-9008-44ae-b618-63524374b9cc",
            "EnableRtrim" : true,
            "EnumIndexType" : 1,
            "ContainEnumValues" : [ {
              "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJGL.DGMOMGLHQYHJGL.Back.DGMOMGLHQYHBJLK.DGMOMGLHQYHBJLK.MomHJGLId.MomHJGLId_MomDryingMachineStatus.0",
              "Index" : 0,
              "IsDefaultEnum" : true,
              "StringIndex" : "0",
              "Value" : "0",
              "Name" : "空闲中"
            }, {
              "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJGL.DGMOMGLHQYHJGL.Back.DGMOMGLHQYHBJLK.DGMOMGLHQYHBJLK.MomHJGLId.MomHJGLId_MomDryingMachineStatus.1",
              "Index" : 1,
              "IsDefaultEnum" : false,
              "StringIndex" : "1",
              "Value" : "1",
              "Name" : "烘焙中"
            }, {
              "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJGL.DGMOMGLHQYHJGL.Back.DGMOMGLHQYHBJLK.DGMOMGLHQYHBJLK.MomHJGLId.MomHJGLId_MomDryingMachineStatus.2",
              "Index" : 2,
              "IsDefaultEnum" : false,
              "StringIndex" : "2",
              "Value" : "2",
              "Name" : "保温中"
            }, {
              "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJGL.DGMOMGLHQYHJGL.Back.DGMOMGLHQYHBJLK.DGMOMGLHQYHBJLK.MomHJGLId.MomHJGLId_MomDryingMachineStatus.3",
              "Index" : 3,
              "IsDefaultEnum" : false,
              "StringIndex" : "3",
              "Value" : "3",
              "Name" : "维修中"
            }, {
              "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJGL.DGMOMGLHQYHJGL.Back.DGMOMGLHQYHBJLK.DGMOMGLHQYHBJLK.MomHJGLId.MomHJGLId_MomDryingMachineStatus.4",
              "Index" : 4,
              "IsDefaultEnum" : false,
              "StringIndex" : "4",
              "Value" : "4",
              "Name" : "暂停中"
            }, {
              "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJGL.DGMOMGLHQYHJGL.Back.DGMOMGLHQYHBJLK.DGMOMGLHQYHBJLK.MomHJGLId.MomHJGLId_MomDryingMachineStatus.5",
              "Index" : 5,
              "IsDefaultEnum" : false,
              "StringIndex" : "5",
              "Value" : "5",
              "Name" : "装炉中"
            } ]
          } ],
          "RefModelID" : "cc20122f-bf7c-4be9-8773-c98af8288d9f",
          "RefModelName" : "烘机管理",
          "RefModelCode" : "DGMOMGLSYMHJGL",
          "RefObjectID" : "da497cd6-8598-4ff3-a9d1-4e15e557724e",
          "RefObjectCode" : "DGMOMGLSYMHJGL",
          "RefObjectName" : "烘机管理",
          "KeyCollection" : [ {
            "RefDataModelName" : "",
            "SourceElement" : "226f1534-6df6-4670-9f7e-5cb1f064dd35",
            "SourceElementDisplay" : "主键",
            "TargetElement" : "bfa8f707-12d4-450a-88bd-03cc32ce4e21",
            "TargetElementDisplay" : "烘机管理id"
          } ],
          "ForeignKeyConstraintType" : 0,
          "DeleteRuleType" : 1,
          "AssoModelInfo" : {
            "MainObjCode" : "DGMOMGLSYMHJGL",
            "ModelConfigId" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJGL.DGMOMGLHQYHJGL.Back.DGMOMGLSYMHJGL"
          }
        } ],
        "ColumnID" : "1fc8b3e2-e44c-48a4-9c2e-dbc00ecf1570",
        "Code" : "MomHJGLId",
        "Name" : "烘机管理id",
        "ObjectType" : "Association",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "c5a4a988-8daa-4f4a-80d8-69b3a6e713aa",
        "LabelID" : "MomInventoryId",
        "ChildAssociations" : [ {
          "ID" : "794967ec-b0df-4fab-bd7e-30c0987e1d06",
          "RefElementCollection" : [ {
            "ID" : "2e4bf903-0451-4b96-a266-56b5daa96068",
            "LabelID" : "MomInventoryId_ID",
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
            "ID" : "869e556f-33e5-4e79-911f-a81c788eee2f",
            "LabelID" : "MomInventoryId_MomPhysicallnventory",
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
            "ID" : "f6dfea42-b014-419d-888c-de9427da8d3a",
            "LabelID" : "MomInventoryId_MomMaterialId",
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
            "ID" : "be2f4724-b872-47be-a2f9-ca20755c161f",
            "LabelID" : "MomInventoryId_MomGoodsAllocationId",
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
            "ID" : "9f23fce4-87a9-4458-bf71-2d05d16a3f2b",
            "LabelID" : "MomInventoryId_MomStartBakingTime",
            "ChildAssociations" : [ ],
            "ColumnID" : "2e86f11c-4f47-4d66-a38e-a29f38d1606e",
            "Code" : "MomStartBakingTime",
            "Name" : "开始烘焙时间",
            "MDataType" : "DateTime",
            "IsRefElement" : true,
            "RefElementID" : "ef310c97-fcc1-49c7-9df9-3feaf335d80f",
            "EnableRtrim" : true
          }, {
            "ID" : "df8c6f6e-e3ca-4d32-84f3-59d215f2ada8",
            "LabelID" : "MomInventoryId_MomEndBakingTime",
            "ChildAssociations" : [ ],
            "ColumnID" : "d79d982f-911d-4504-a353-68d467bf28ab",
            "Code" : "MomEndBakingTime",
            "Name" : "完成烘焙时间",
            "MDataType" : "DateTime",
            "IsRefElement" : true,
            "RefElementID" : "db8dc09d-86f7-41a1-8e98-58db20f7eaae",
            "EnableRtrim" : true
          }, {
            "ID" : "3b961dc0-08ce-4199-8fa5-aff5b3e8365a",
            "LabelID" : "MomInventoryId_MomInspectionCode",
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
            "ID" : "0f64ee89-92cb-4fc3-a1da-83056eb42bec",
            "LabelID" : "MomInventoryId_MomPeriodValidity",
            "ChildAssociations" : [ ],
            "ColumnID" : "cecf3127-c240-4b8b-93b0-0ca19e1c6b2e",
            "Code" : "MomPeriodValidity",
            "Name" : "有效期",
            "MDataType" : "DateTime",
            "IsRefElement" : true,
            "RefElementID" : "dc288be3-1c52-48a2-bca9-0e3b535fbb0c",
            "EnableRtrim" : true
          }, {
            "ID" : "5a0320d9-5140-47d5-bf48-df7220bf3b7c",
            "LabelID" : "MomInventoryId_MomActualMinTemp",
            "ChildAssociations" : [ ],
            "ColumnID" : "130c6af8-5fdc-4034-bd8f-e2aebc5711d6",
            "Code" : "MomActualMinTemp",
            "Name" : "实际最低温度",
            "MDataType" : "Decimal",
            "Length" : 18,
            "Precision" : 2,
            "IsRefElement" : true,
            "RefElementID" : "4aeb0a3d-6242-41d0-ba60-9201fa929bda",
            "EnableRtrim" : true
          }, {
            "ID" : "d0cf007e-7218-40e4-8c5d-2bb12807630b",
            "LabelID" : "MomInventoryId_MomActualMaxTemp",
            "ChildAssociations" : [ ],
            "ColumnID" : "91433d1a-6fb0-4cd2-80ab-8604aaaa60b7",
            "Code" : "MomActualMaxTemp",
            "Name" : "实际最高温度",
            "MDataType" : "Decimal",
            "Length" : 18,
            "Precision" : 2,
            "IsRefElement" : true,
            "RefElementID" : "026bed10-59d6-4ff3-bfe1-ed38eba146f7",
            "EnableRtrim" : true
          }, {
            "ID" : "7de9b8e9-e38a-4c3c-af15-a5bf0cb2cda4",
            "LabelID" : "MomInventoryId_MomReachTempTime",
            "ChildAssociations" : [ ],
            "ColumnID" : "0ebc3b02-fe54-4a6b-91f7-7996f6d28bf1",
            "Code" : "MomReachTempTime",
            "Name" : "达到温度时间",
            "MDataType" : "DateTime",
            "IsRefElement" : true,
            "RefElementID" : "13efa90f-940d-4e7c-ae64-04015be8386b",
            "EnableRtrim" : true
          }, {
            "ID" : "15b1eca7-3d4d-4069-abb3-691830405ecf",
            "LabelID" : "MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMaterialCode",
            "ChildAssociations" : [ ],
            "ColumnID" : "b45e2ddf-ce46-4735-8f4e-ad68aaeca24e",
            "Code" : "MomMaterialCode(MomMaterialId)(MomlnOrOutBoundId)",
            "Name" : "物料编码",
            "MDataType" : "String",
            "Length" : 99,
            "IsRefElement" : true,
            "RefElementID" : "f2f64801-903c-40d7-bde9-b9918778367f",
            "EnableRtrim" : true
          }, {
            "ID" : "c5c9af80-ca54-4c8a-9c62-95545c7736a4",
            "LabelID" : "MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMaterialName",
            "ChildAssociations" : [ ],
            "ColumnID" : "07205bd0-f991-4f6c-a8a8-f9150a7851c7",
            "Code" : "MomMaterialName(MomMaterialId)(MomlnOrOutBoundId)",
            "Name" : "物料名称",
            "MDataType" : "String",
            "Length" : 99,
            "IsRefElement" : true,
            "RefElementID" : "c9934144-f97b-430d-a817-49fbe19dd7c9",
            "EnableRtrim" : true
          }, {
            "ID" : "5659183c-f2ec-4224-bd17-dda65b459905",
            "LabelID" : "MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMark",
            "ChildAssociations" : [ ],
            "ColumnID" : "99b24b3c-59bb-4eb7-9768-8cf1c0af2e48",
            "Code" : "MomMark(MomMaterialId)(MomlnOrOutBoundId)",
            "Name" : "牌号",
            "MDataType" : "String",
            "Length" : 99,
            "IsRefElement" : true,
            "RefElementID" : "bf858049-5512-49b4-9dc6-b253e1ded302",
            "EnableRtrim" : true
          }, {
            "ID" : "b129bd31-9e3a-4dec-af83-42379abfed43",
            "LabelID" : "MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomSpecifications",
            "ChildAssociations" : [ ],
            "ColumnID" : "322ee288-5858-4f66-8f35-d2228552c438",
            "Code" : "MomSpecifications(MomMaterialId)(MomlnOrOutBoundId)",
            "Name" : "规格",
            "MDataType" : "String",
            "Length" : 99,
            "IsRefElement" : true,
            "RefElementID" : "15d63fb4-f655-492d-84ed-6a3ca20f8a72",
            "EnableRtrim" : true
          }, {
            "ID" : "307ff1e0-5480-4664-bb39-38ccea57e03e",
            "LabelID" : "MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomUnit",
            "ChildAssociations" : [ ],
            "ColumnID" : "55454a41-cf4f-4336-a2b4-a684cb316bdd",
            "Code" : "MomUnit(MomMaterialId)(MomlnOrOutBoundId)",
            "Name" : "单位",
            "MDataType" : "String",
            "Length" : 255,
            "IsRefElement" : true,
            "RefElementID" : "1e0ce46b-8bff-43f4-822b-c01a9fb9983d",
            "EnableRtrim" : true
          }, {
            "ID" : "52fab689-ee56-4ed9-b5e8-194bf239485d",
            "LabelID" : "MomInventoryId_MomMaterialId_MomMaterialCode",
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
            "ID" : "22a20d1c-4d0f-410f-82e3-bd4989d46ff2",
            "LabelID" : "MomInventoryId_MomMaterialId_MomMaterialName",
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
            "ID" : "236690eb-f623-4412-8d43-92d5548015b3",
            "LabelID" : "MomInventoryId_MomMaterialId_MomSpecifications",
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
            "ID" : "418c24fa-5e5f-4743-a718-fe0495a2793a",
            "LabelID" : "MomInventoryId_MomMaterialId_MomMark",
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
            "ID" : "69487ce7-69de-49fb-b105-fdd9e406e1bd",
            "LabelID" : "MomInventoryId_MomMaterialId_MomPeriodValidity",
            "ChildAssociations" : [ ],
            "ColumnID" : "362e593f-5efa-4106-b0b8-2510e9b24121",
            "Code" : "MomPeriodValidity(MomMaterialId)",
            "Name" : "有效期",
            "MDataType" : "DateTime",
            "IsRefElement" : true,
            "RefElementID" : "a534a53e-4628-408c-8a6a-0beb47e5f8f4",
            "EnableRtrim" : true
          }, {
            "ID" : "56d844dd-c761-4191-8d58-55cd766ce6c7",
            "LabelID" : "MomInventoryId_MomMaterialId_MomUnit",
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
            "ID" : "25dc49da-43d9-4faa-b337-9a7cd1dd0a0b",
            "LabelID" : "MomInventoryId_MomGoodsAllocation_MomGoodsAllocation",
            "ChildAssociations" : [ ],
            "ColumnID" : "9a8a3cef-86a4-4781-bdd1-4d1e7549fd2f",
            "Code" : "MomGoodsAllocation(MomGoodsAllocationId)",
            "Name" : "货位",
            "MDataType" : "String",
            "Length" : 99,
            "IsRefElement" : true,
            "RefElementID" : "3618fd87-2f9d-432e-baf7-41e836cf5b8d",
            "EnableRtrim" : true
          }, {
            "ID" : "65b9da71-c98d-45d4-89c0-9ee2ae30680d",
            "LabelID" : "MomInventoryId_MomBakingCount",
            "ChildAssociations" : [ ],
            "ColumnID" : "28ee15d8-0d55-4c41-950c-ad040599dd94",
            "Code" : "MomBakingCount",
            "Name" : "烘焙次数",
            "MDataType" : "Integer",
            "IsRefElement" : true,
            "RefElementID" : "88153937-ac33-44ac-a6e6-3e855af82289",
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
            "TargetElement" : "c5a4a988-8daa-4f4a-80d8-69b3a6e713aa",
            "TargetElementDisplay" : "库存明细id"
          } ],
          "ForeignKeyConstraintType" : 0,
          "DeleteRuleType" : 1,
          "AssoModelInfo" : {
            "MainObjCode" : "DGMOMGLLJJCKGLKCMX",
            "ModelConfigId" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLLJJCKGLHCRJK.DGMOMGLLJJCKGLHCRJK.Back.DGMOMGLLJJCKGLKCMX"
          }
        } ],
        "ColumnID" : "15128fb2-841e-4589-8c2b-a48489bfedd9",
        "Code" : "MomInventoryId",
        "Name" : "库存明细id",
        "ObjectType" : "Association",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "18e62345-d5d3-4908-b7c3-8dbc37b12a9d",
        "LabelID" : "MomEmployeeId",
        "ChildAssociations" : [ {
          "ID" : "6f2af5fd-76a0-4c14-b4aa-9dffedec5b38",
          "RefElementCollection" : [ {
            "ID" : "4338e4c5-36aa-4e59-96e0-7970e96f8363",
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
            "ID" : "26dc7c97-21af-49d7-a95e-ac4fb5e966de",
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
            "ID" : "6250c2e8-d8d5-4d7b-8672-5241aa45fe5a",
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
            "TargetElement" : "18e62345-d5d3-4908-b7c3-8dbc37b12a9d",
            "TargetElementDisplay" : "操作人"
          } ],
          "ForeignKeyConstraintType" : 0,
          "DeleteRuleType" : 1,
          "AssoModelInfo" : {
            "MainObjCode" : "GspUser",
            "ModelConfigId" : "GspUser"
          }
        } ],
        "ColumnID" : "57f9d456-d1ef-4aaa-8b85-4f0db2cce6a5",
        "Code" : "MomEmployeeId",
        "Name" : "操作人",
        "ObjectType" : "Association",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "fdf59b94-9e85-420b-9c62-60e8eabe6c1b",
        "LabelID" : "MomCreateEdit",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "dde8c25c-cd04-4b56-a1e7-4ca7dc1dce92",
          "LabelID" : "MomCreateEdit_CreatedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "cbf90cbd-1c03-4ed3-8c2c-ea3c7745d268",
          "Code" : "MomCreateEdit_CreatedBy",
          "Name" : "创建人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "1e9c7842-64d5-4357-8df1-c0289f8bda81",
          "LabelID" : "MomCreateEdit_CreatedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "fbf2027c-93c2-4582-8204-eff71ccef70c",
          "Code" : "MomCreateEdit_CreatedOn",
          "Name" : "创建时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "403bc0fc-8e77-487c-aa29-c2eada008bed",
          "LabelID" : "MomCreateEdit_LastChangedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "1a239efc-6db6-4da5-93e4-8ab68bf50f07",
          "Code" : "MomCreateEdit_LastChangedBy",
          "Name" : "最后修改人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "69ef9ba6-7016-455b-ab2a-fb8ca1c88b38",
          "LabelID" : "MomCreateEdit_LastChangedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "1c097681-64ee-44ee-a56a-8f81d7b0b352",
          "Code" : "MomCreateEdit_LastChangedOn",
          "Name" : "最后修改时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        } ],
        "ColumnID" : "546290cb-c318-4e67-b2d0-30fbcec603b4",
        "Code" : "MomCreateEdit",
        "Name" : "数据新增和更新的人和时间",
        "MDataType" : "String",
        "Length" : 36,
        "IsUdt" : true,
        "EnableRtrim" : true,
        "UdtID" : "21a5a440-523f-4558-a432-7d71b5e19dfe",
        "UdtName" : "更新信息",
        "MappingRelation" : [ {
          "69ef9ba6-7016-455b-ab2a-fb8ca1c88b38" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
        }, {
          "dde8c25c-cd04-4b56-a1e7-4ca7dc1dce92" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
        }, {
          "1e9c7842-64d5-4357-8df1-c0289f8bda81" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
        }, {
          "403bc0fc-8e77-487c-aa29-c2eada008bed" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
        } ]
      }, {
        "ID" : "6b57e5df-f535-41e6-b765-2e5bc9982c66",
        "LabelID" : "MomDataState",
        "ChildAssociations" : [ ],
        "ColumnID" : "e927b200-35c8-4317-8522-eeeb13bb04d1",
        "Code" : "MomDataState",
        "Name" : "数据状态(0:有效，1:无效)",
        "MDataType" : "Boolean",
        "Length" : 1,
        "EnableRtrim" : true
      }, {
        "ID" : "2c1b6509-40a8-4360-8557-49b83ba0165d",
        "LabelID" : "MomMigrationTaskId",
        "ChildAssociations" : [ {
          "ID" : "6b44afb3-4f0d-4c95-aee6-bf2f913a8348",
          "RefElementCollection" : [ {
            "ID" : "404b4e6d-7941-40d3-a687-1f9e3d8d8ede",
            "LabelID" : "MomMigrationTaskId_ID",
            "ChildAssociations" : [ ],
            "ColumnID" : "37d2f1ba-473c-4376-a0ba-bf03371710e7",
            "Code" : "ID",
            "Name" : "主键",
            "MDataType" : "String",
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "57c5b876-0ef2-41f5-9be8-82a7c310e74d",
            "EnableRtrim" : true
          }, {
            "ID" : "e4b5bd62-7525-4bf7-8449-e8faa51870a3",
            "LabelID" : "MomMigrationTaskId_MomExecutionStatus",
            "ChildAssociations" : [ ],
            "ColumnID" : "16d49f12-1585-4de2-89a3-6625d09e735d",
            "Code" : "MomExecutionStatus",
            "Name" : "执行状态 (0: 未开始 1：执行中 2：已完成）",
            "ObjectType" : "Enum",
            "MDataType" : "String",
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "23addd63-bd62-401c-9ddd-01b24dab8eec",
            "EnableRtrim" : true,
            "EnumIndexType" : 1,
            "ContainEnumValues" : [ {
              "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJGL.DGMOMGLHQYHJGL.Back.DGMOMGLHQYHBJLK.DGMOMGLHQYHBJLK.MomMigrationTaskId.MomMigrationTaskId_MomExecutionStatus.0",
              "Index" : 0,
              "IsDefaultEnum" : true,
              "StringIndex" : "0",
              "Value" : "0",
              "Name" : "未开始"
            }, {
              "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJGL.DGMOMGLHQYHJGL.Back.DGMOMGLHQYHBJLK.DGMOMGLHQYHBJLK.MomMigrationTaskId.MomMigrationTaskId_MomExecutionStatus.1",
              "Index" : 1,
              "IsDefaultEnum" : false,
              "StringIndex" : "1",
              "Value" : "1",
              "Name" : "执行中"
            }, {
              "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJGL.DGMOMGLHQYHJGL.Back.DGMOMGLHQYHBJLK.DGMOMGLHQYHBJLK.MomMigrationTaskId.MomMigrationTaskId_MomExecutionStatus.2",
              "Index" : 2,
              "IsDefaultEnum" : false,
              "StringIndex" : "2",
              "Value" : "2",
              "Name" : "已完成"
            } ]
          }, {
            "ID" : "f5b30eb0-cbfa-44a9-b1b8-28023cfbb3e4",
            "LabelID" : "MomMigrationTaskId_MomTansferTime",
            "ChildAssociations" : [ ],
            "ColumnID" : "ea7aa53e-498a-4bf2-838d-612e77d17c43",
            "Code" : "MomTansferTime",
            "Name" : "移库时间",
            "MDataType" : "DateTime",
            "DefaultValue" : "{\"expr\":\"DefaultFunction.FormatDate(\\\"yyyy-MM-dd HH:mm:ss\\\")\",\"sexpr\":\"\"}",
            "DefaultValueType" : 1,
            "IsRefElement" : true,
            "RefElementID" : "c8a8d1e8-de28-4510-9d9e-b1918b8b64c0",
            "EnableRtrim" : true
          }, {
            "ID" : "37882e1f-4c85-4c37-91fb-d9b404c23c49",
            "LabelID" : "MomMigrationTaskId_MomTaskTime",
            "ChildAssociations" : [ ],
            "ColumnID" : "3e30504c-a7ec-4c04-86c2-ab927ff042b7",
            "Code" : "MomTaskTime",
            "Name" : "任务时间",
            "MDataType" : "DateTime",
            "DefaultValue" : "{\"expr\":\"DefaultFunction.GetSessionValue(\\\"CurrentDateTime\\\")\",\"sexpr\":\"\"}",
            "DefaultValueType" : 1,
            "IsRefElement" : true,
            "RefElementID" : "e6b00338-ceec-4665-ad77-a310291c9ca3",
            "EnableRtrim" : true
          }, {
            "ID" : "e0c49062-cb55-4a8d-8898-5e8d833a9232",
            "LabelID" : "MomMigrationTaskId_MomEmployeeld",
            "ChildAssociations" : [ ],
            "ColumnID" : "8ec8b9f5-82c0-4f26-bf28-bfc96629378b",
            "Code" : "MomEmployeeld",
            "Name" : "申请人",
            "ObjectType" : "Association",
            "MDataType" : "String",
            "DefaultValue" : "{\"expr\":\"DefaultFunction.GetSessionValue(\\\"UserId\\\")\",\"sexpr\":\"\"}",
            "DefaultValueType" : 1,
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "48a4b9c7-3620-4513-ab5e-7b185c22dcce",
            "EnableRtrim" : true
          }, {
            "ID" : "68f6d0f2-9b67-4746-b7c4-4957d397abea",
            "LabelID" : "MomMigrationTaskId_MomGenerationMethod",
            "ChildAssociations" : [ ],
            "ColumnID" : "04a3e487-80f4-45a1-ae76-83c6dd74555e",
            "Code" : "MomGenerationMethod",
            "Name" : "生成方式 (0: 手动生成 1：自动生成）",
            "ObjectType" : "Enum",
            "MDataType" : "String",
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "d1c98dde-298f-4369-8010-36802fe9a0c4",
            "EnableRtrim" : true,
            "EnumIndexType" : 1,
            "ContainEnumValues" : [ {
              "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJGL.DGMOMGLHQYHJGL.Back.DGMOMGLHQYHBJLK.DGMOMGLHQYHBJLK.MomMigrationTaskId.MomMigrationTaskId_MomGenerationMethod.0",
              "Index" : 0,
              "IsDefaultEnum" : true,
              "StringIndex" : "0",
              "Value" : "0",
              "Name" : "手动生成"
            }, {
              "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJGL.DGMOMGLHQYHJGL.Back.DGMOMGLHQYHBJLK.DGMOMGLHQYHBJLK.MomMigrationTaskId.MomMigrationTaskId_MomGenerationMethod.1",
              "Index" : 1,
              "IsDefaultEnum" : false,
              "StringIndex" : "1",
              "Value" : "1",
              "Name" : "自动生成"
            } ]
          }, {
            "ID" : "effdb3c9-caba-4218-a1d0-917a8397abb0",
            "LabelID" : "MomMigrationTaskId_MomTaskNumber",
            "ChildAssociations" : [ ],
            "ColumnID" : "324270fb-db46-414d-8301-a8b42be34966",
            "Code" : "MomTaskNumber",
            "Name" : "任务编号",
            "MDataType" : "String",
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "903afac5-2f6e-45a3-b80a-54a3be5961e1",
            "EnableRtrim" : true,
            "BillCodeConfig" : {
              "CanBillCode" : true,
              "CodeGenerateOccasion" : "SavingTime",
              "BillCodeName" : "移库任务",
              "BillCodeID" : "946fcf51-90c9-4c33-ac09-3cb72ce7011d"
            }
          }, {
            "ID" : "e882ae2a-4ebf-44b9-b7f6-bfab5ecbaeaf",
            "LabelID" : "MomMigrationTaskId_MomWarehouseId",
            "ChildAssociations" : [ ],
            "ColumnID" : "160890e7-ded4-4872-9e80-46d95fe6ec45",
            "Code" : "MomWarehouseId",
            "Name" : "作业仓库",
            "ObjectType" : "Association",
            "MDataType" : "String",
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "5f449e0a-1626-4342-9b8b-b1072b8b5d15",
            "EnableRtrim" : true
          }, {
            "ID" : "ed046220-b72e-4de3-a051-1aa51bd957ed",
            "LabelID" : "MomMigrationTaskId_MomBakingTime",
            "ChildAssociations" : [ ],
            "ColumnID" : "f0830cb4-27b8-446f-b397-dc87c20fa1d7",
            "Code" : "MomBakingTime",
            "Name" : "烘焙时间",
            "MDataType" : "String",
            "Length" : 255,
            "IsRefElement" : true,
            "RefElementID" : "90c0f8ce-1e5e-4cf2-a9c8-b8e1b4d58d67",
            "EnableRtrim" : true
          }, {
            "ID" : "5288f34a-90cb-48b5-ab66-d1f7aaa90be5",
            "LabelID" : "MomMigrationTaskId_MomBakingTemperature",
            "ChildAssociations" : [ ],
            "ColumnID" : "48f7864f-7ffe-4fc8-ace3-91db374590d6",
            "Code" : "MomBakingTemperature",
            "Name" : "烘焙温度",
            "MDataType" : "String",
            "Length" : 255,
            "IsRefElement" : true,
            "RefElementID" : "3db74549-b47b-48a1-9bef-b5eee3a4c163",
            "EnableRtrim" : true
          }, {
            "ID" : "0328dc9d-b1c1-4f96-b147-1fb802ae1278",
            "LabelID" : "MomMigrationTaskId_MomSumBakingVolume",
            "ChildAssociations" : [ ],
            "ColumnID" : "68a8520d-6b1a-49f4-957a-b0db15c647d3",
            "Code" : "MomSumBakingVolume",
            "Name" : "总烘焙量",
            "MDataType" : "Decimal",
            "Length" : 18,
            "Precision" : 2,
            "IsRefElement" : true,
            "RefElementID" : "3436e450-b559-4a85-bc15-fbf59758de82",
            "EnableRtrim" : true
          }, {
            "ID" : "1aa0bd73-0894-40b4-ae89-f9dbe84f4bdc",
            "LabelID" : "MomMigrationTaskId_MomWaitBakingVolume",
            "ChildAssociations" : [ ],
            "ColumnID" : "9a57bf81-2f6c-4f09-a78d-8393f3a9d155",
            "Code" : "MomWaitBakingVolume",
            "Name" : "待烘焙量",
            "MDataType" : "Decimal",
            "Length" : 18,
            "Precision" : 2,
            "IsRefElement" : true,
            "RefElementID" : "7dd97d5f-ecb8-4fb4-b5a2-d9ec61e90168",
            "EnableRtrim" : true
          }, {
            "ID" : "b3e5fdd0-c298-4a6c-9545-7032b8e25e5a",
            "LabelID" : "MomMigrationTaskId_MomBakingDetails",
            "ChildAssociations" : [ ],
            "ColumnID" : "03f415af-57b2-41a1-b554-359364839e14",
            "Code" : "MomBakingDetails",
            "Name" : "烘焙明细",
            "MDataType" : "String",
            "Length" : 500,
            "IsRefElement" : true,
            "RefElementID" : "54f65604-a54c-4f64-99b5-af5419746078",
            "EnableRtrim" : true
          } ],
          "RefModelID" : "86556c85-6d85-4656-a29e-ba4cb142166e",
          "RefModelName" : "移库任务",
          "RefModelCode" : "DGMOMGLYKRW",
          "RefModelPkgName" : "Inspur.GS.DGMOMPT.DGMOMGL.MigrationTaskSym.MigrationTaskSym.Back",
          "RefObjectID" : "f5a85ddb-222e-498c-a879-efca532d593a",
          "RefObjectCode" : "DGMOMGLYKRW",
          "RefObjectName" : "移库任务",
          "KeyCollection" : [ {
            "RefDataModelName" : "",
            "SourceElement" : "57c5b876-0ef2-41f5-9be8-82a7c310e74d",
            "SourceElementDisplay" : "主键",
            "TargetElement" : "2c1b6509-40a8-4360-8557-49b83ba0165d",
            "TargetElementDisplay" : "移库任务主表Id"
          } ],
          "ForeignKeyConstraintType" : 0,
          "DeleteRuleType" : 1,
          "AssoModelInfo" : {
            "MainObjCode" : "DGMOMGLYKRW",
            "ModelConfigId" : "Inspur.GS.DGMOMPT.DGMOMGL.MigrationTaskSym.MigrationTaskSym.Back.DGMOMGLYKRW"
          }
        } ],
        "ColumnID" : "e573c6a0-4216-4b14-ac7a-a9ae2af63bcd",
        "Code" : "MomMigrationTaskId",
        "Name" : "移库任务主表Id",
        "ObjectType" : "Association",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "97e5d1d0-5a9d-4717-91bf-a92e13691479",
        "LabelID" : "MomBakingStatus",
        "ChildAssociations" : [ ],
        "ColumnID" : "f6c049ff-764f-4c7c-85b7-aaa32763b5d1",
        "Code" : "MomBakingStatus",
        "Name" : "烘焙状态（郭老板，烘焙执行app用）",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJGL.DGMOMGLHQYHJGL.Back.DGMOMGLHQYHBJLK.DGMOMGLHQYHBJLK.MomBakingStatus.0",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "0",
          "Value" : "0",
          "Name" : "待烘焙"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJGL.DGMOMGLHQYHJGL.Back.DGMOMGLHQYHBJLK.DGMOMGLHQYHBJLK.MomBakingStatus.1",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "1",
          "Value" : "1",
          "Name" : "烘焙中"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJGL.DGMOMGLHQYHJGL.Back.DGMOMGLHQYHBJLK.DGMOMGLHQYHBJLK.MomBakingStatus.2",
          "Index" : 2,
          "IsDefaultEnum" : false,
          "StringIndex" : "2",
          "Value" : "2",
          "Name" : "停炉中"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJGL.DGMOMGLHQYHJGL.Back.DGMOMGLHQYHBJLK.DGMOMGLHQYHBJLK.MomBakingStatus.3",
          "Index" : 3,
          "IsDefaultEnum" : false,
          "StringIndex" : "3",
          "Value" : "3",
          "Name" : "保温中"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJGL.DGMOMGLHQYHJGL.Back.DGMOMGLHQYHBJLK.DGMOMGLHQYHBJLK.MomBakingStatus.4",
          "Index" : 4,
          "IsDefaultEnum" : false,
          "StringIndex" : "4",
          "Value" : "4",
          "Name" : "已结束"
        } ]
      }, {
        "ID" : "5a41efa7-042e-4d90-b640-980ba313803d",
        "LabelID" : "MomBakingStartTime",
        "ChildAssociations" : [ ],
        "ColumnID" : "1169406e-f160-451b-a050-63c4b9fa0954",
        "Code" : "MomBakingStartTime",
        "Name" : "烘焙开始时间（郭老板，烘焙执行app用）",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "2eee3309-87eb-4e72-85bd-44db5c74d159",
        "LabelID" : "MomBakingEndTime",
        "ChildAssociations" : [ ],
        "ColumnID" : "2eb2df38-e651-412f-8f8a-04c4d5d98e78",
        "Code" : "MomBakingEndTime",
        "Name" : "烘焙结束时间（郭老板，烘焙执行app用）",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "7d9aefa7-c399-437c-b00c-2140870a27f5",
        "LabelID" : "MomBWStartTime",
        "ChildAssociations" : [ ],
        "ColumnID" : "f984d2f1-d9d3-4294-8ac5-c2497071b83e",
        "Code" : "MomBWStartTime",
        "Name" : "保温开始时间（郭老板，烘焙执行app用）",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "441a05ff-1575-42df-8b89-bb3f0c43fe7a",
        "LabelID" : "MomMaxBWTime",
        "ChildAssociations" : [ ],
        "ColumnID" : "1c3266a1-b25d-42da-94a9-f34856f01b7e",
        "Code" : "MomMaxBWTime",
        "Name" : "最大保温时间（郭老板，烘焙执行app用）",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "948d07e6-b4c9-49b5-9fbd-2fb62392167b",
        "LabelID" : "MomMaxFurnacesNum",
        "ChildAssociations" : [ ],
        "ColumnID" : "da0a7ac6-4d05-48b6-8715-f1f0ff2f1bb7",
        "Code" : "MomMaxFurnacesNum",
        "Name" : "最大装炉量（郭老板，烘焙执行app用）",
        "MDataType" : "Decimal",
        "Length" : 18,
        "Precision" : 2,
        "EnableRtrim" : true
      }, {
        "ID" : "28ba9541-5e3a-43de-85f9-f43c757f5fa2",
        "LabelID" : "MomActualFurnacesNum",
        "ChildAssociations" : [ ],
        "ColumnID" : "20ad2b8a-e700-4d52-acb5-67c4f5411640",
        "Code" : "MomActualFurnacesNum",
        "Name" : "实际装炉量（郭老板，烘焙执行app用）",
        "MDataType" : "Decimal",
        "Length" : 18,
        "Precision" : 2,
        "EnableRtrim" : true
      }, {
        "ID" : "e182e966-2393-42f4-a7fe-a14298e2771f",
        "LabelID" : "MomType",
        "ChildAssociations" : [ ],
        "ColumnID" : "6511a92d-aca0-4d99-b711-c3b9e1f17c10",
        "Code" : "MomType",
        "Name" : "数据区分（列表过滤用-----正常烘焙）",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "699fdeef-ed29-4ea2-a2a4-231320355716",
        "LabelID" : "MomBakingNumber",
        "ChildAssociations" : [ ],
        "ColumnID" : "f95d751f-eb1b-43a5-8dda-bd85b9549617",
        "Code" : "MomBakingNumber",
        "Name" : "烘焙数量",
        "MDataType" : "Decimal",
        "Length" : 18,
        "Precision" : 2,
        "EnableRtrim" : true
      }, {
        "ID" : "371f78d4-0397-4f1c-8cf8-3eae2c465930",
        "LabelID" : "MomBakingCount",
        "ChildAssociations" : [ ],
        "ColumnID" : "e3e8276b-92bb-470c-bfa3-2ca758e16067",
        "Code" : "MomBakingCount",
        "Name" : "烘焙次数",
        "MDataType" : "Decimal",
        "Length" : 18,
        "Precision" : 2,
        "EnableRtrim" : true
      }, {
        "ID" : "4420dfa1-ea50-4ad9-8ec0-94db6e7861f1",
        "LabelID" : "MomInspectionCode",
        "ChildAssociations" : [ ],
        "ColumnID" : "5bfd834f-6959-4d54-8a4a-1c21c45a6677",
        "Code" : "MomInspectionCode",
        "Name" : "检验编码",
        "MDataType" : "String",
        "Length" : 100,
        "EnableRtrim" : true
      } ],
      "RefObjectName" : "596106ba-2366-4621-8977-20857d32511a",
      "LogicDeleteControlInfo" : {
        "EnableLogicDelete" : true,
        "LogicDeleteControlElementId" : "6b57e5df-f535-41e6-b765-2e5bc9982c66"
      },
      "ColumnGenerateID" : {
        "ColumnParameters" : [ ],
        "ElementID" : "84f59302-d04a-4e6d-a6de-edb8f1e42890",
        "GenerateType" : "Guid"
      },
      "BelongModelID" : "2bc4bd0b-ed14-48a3-b98e-e2111759d20a"
    },
    "Variables" : {
      "ID" : "d0e9b769-1fdd-4c41-be5c-3deb6cdb4adf",
      "Code" : "DGMOMGLHQYHBJLKVariable",
      "Name" : "烘焙记录卡变量",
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