{
  "Header" : {
    "Code" : "DGMOMGLHQYYBGXCN",
    "Type" : "GSPBusinessEntity",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGCN.DGMOMGLHQYWGCN.Back",
    "CertId" : null,
    "Name" : "油包工序产能",
    "FileName" : "DGMOMGLHQYYBGXCN.be",
    "BizobjectID" : "65859c32-879c-69c2-aecc-6333311d58f8",
    "Language" : null,
    "Extendable" : false,
    "ID" : "5aa4dddf-efdd-4333-94f7-f216b8628fa1",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "fffe22d5-f1ce-43d5-be98-e8fb5d4164d5",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYCZGL.DGMOMGLHQYCZGL.Back",
      "Code" : "DGMOMGLHQYCZGL",
      "Name" : "材质管理",
      "Type" : "GSPBusinessEntity",
      "BizobjectID" : "7537d44a-c3b7-86bb-8dbe-7d812c3a728b"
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
      "ID" : "74d0b31e-ff37-4471-bd8b-253a31bdc7d1",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGCN.DGMOMGLHQYWGCN.Back",
      "Code" : "DGMOMGLHQYYBGXCN.be",
      "Name" : "DGMOMGLHQYYBGXCN.be",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "65859c32-879c-69c2-aecc-6333311d58f8"
    }
  } ],
  "Content" : {
    "ID" : "5aa4dddf-efdd-4333-94f7-f216b8628fa1",
    "Code" : "DGMOMGLHQYYBGXCN",
    "Name" : "油包工序产能",
    "GeneratingAssembly" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGCN.DGMOMGLHQYWGCN.Back",
    "IsUseNamespaceConfig" : true,
    "VersionControlInfo" : {
      "VersionControlElementId" : "5f353d44-daac-4596-9017-0a2ae39c3138"
    },
    "IsSimplifyGen" : true,
    "MainObject" : {
      "ID" : "978a3b5b-dc60-4f6f-a0f5-756f06125237",
      "Code" : "DGMOMGLHQYYBGXCN",
      "Name" : "油包工序产能",
      "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGCN.DGMOMGLHQYWGCN.Back.DGMOMGLHQYYBGXCN.DGMOMGLHQYYBGXCN",
      "ContainElements" : [ {
        "ID" : "3219f3ae-1447-491c-9c01-8a6e39b5d1d6",
        "LabelID" : "ID",
        "ChildAssociations" : [ ],
        "ColumnID" : "0fb86c79-03e4-4025-b881-cf462dcb0ebb",
        "Code" : "ID",
        "Name" : "主键",
        "MDataType" : "String",
        "Length" : 36,
        "IsRequire" : true,
        "EnableRtrim" : true
      }, {
        "ID" : "5f353d44-daac-4596-9017-0a2ae39c3138",
        "LabelID" : "Version",
        "ChildAssociations" : [ ],
        "ColumnID" : "d11e0355-0d5b-4b54-a251-ce607ce4ce8a",
        "Code" : "Version",
        "Name" : "版本",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "cc88a533-c983-4c71-9be5-8c61eface2c8",
        "LabelID" : "MomMaterialnew",
        "ChildAssociations" : [ {
          "ID" : "bb3fa5a8-61eb-440e-9c66-30c10c744a4d",
          "RefElementCollection" : [ {
            "ID" : "4729b106-a3d6-4389-929c-a6b12a44552e",
            "LabelID" : "MomMaterialnew_ID",
            "ChildAssociations" : [ ],
            "ColumnID" : "ce9bf35e-2bcd-450d-b337-1aa3455ca029",
            "Code" : "ID",
            "Name" : "主键",
            "MDataType" : "String",
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "b75987d7-2730-45b8-8208-9dd3dff91298",
            "EnableRtrim" : true
          }, {
            "ID" : "f515e621-ae46-4978-8a06-3c18716c55e8",
            "LabelID" : "MomMaterialnew_MomMaterialQuality",
            "ChildAssociations" : [ ],
            "ColumnID" : "4c030e77-1429-499c-b329-2f80e020a307",
            "Code" : "MomMaterialQuality",
            "Name" : "材质",
            "MDataType" : "String",
            "Length" : 255,
            "IsRefElement" : true,
            "RefElementID" : "f4069653-b16a-4bbf-a1a5-84e11c011be9",
            "EnableRtrim" : true
          } ],
          "RefModelID" : "fffe22d5-f1ce-43d5-be98-e8fb5d4164d5",
          "RefModelName" : "材质管理",
          "RefModelCode" : "DGMOMGLHQYCZGL",
          "RefModelPkgName" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYCZGL.DGMOMGLHQYCZGL.Back",
          "RefObjectID" : "b1b003da-a48f-4b75-9508-0f5a8e426b9c",
          "RefObjectCode" : "DGMOMGLHQYCZGL",
          "RefObjectName" : "材质管理",
          "KeyCollection" : [ {
            "RefDataModelName" : "",
            "SourceElement" : "b75987d7-2730-45b8-8208-9dd3dff91298",
            "SourceElementDisplay" : "主键",
            "TargetElement" : "cc88a533-c983-4c71-9be5-8c61eface2c8",
            "TargetElementDisplay" : ""
          } ],
          "AssoModelInfo" : {
            "MainObjCode" : "DGMOMGLHQYCZGL",
            "ModelConfigId" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYCZGL.DGMOMGLHQYCZGL.Back.DGMOMGLHQYCZGL"
          }
        } ],
        "ColumnID" : "a6393ca6-278a-484c-b185-d9c068706f09",
        "Code" : "MomMaterialnew",
        "Name" : "材质",
        "ObjectType" : "Association",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "cd02ed73-4bf5-4531-bdf1-8a09faf76ccb",
        "LabelID" : "MomLowerLimitWallThickness",
        "ChildAssociations" : [ ],
        "ColumnID" : "3a736447-6843-4e6f-9853-270f963a88fe",
        "Code" : "MomLowerLimitWallThickness",
        "Name" : "壁厚下限值",
        "MDataType" : "Decimal",
        "Length" : 18,
        "Precision" : 2,
        "EnableRtrim" : true
      }, {
        "ID" : "2d5e6189-03e8-4bda-86e4-e4f2589edac1",
        "LabelID" : "MomUpperLimitWallThickness",
        "ChildAssociations" : [ ],
        "ColumnID" : "10555d7a-0a3e-49da-9c72-939b9d1e12c0",
        "Code" : "MomUpperLimitWallThickness",
        "Name" : "壁厚上限值",
        "MDataType" : "Decimal",
        "Length" : 18,
        "Precision" : 2,
        "EnableRtrim" : true
      }, {
        "ID" : "d60b9b1b-98d7-48a8-a3e8-1b974ebbf222",
        "LabelID" : "MomLowerLimitOperator",
        "ChildAssociations" : [ ],
        "ColumnID" : "136676c3-3efd-4707-8be8-6e0041a0695d",
        "Code" : "MomLowerLimitOperator",
        "Name" : "壁厚下限值比较符",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGCN.DGMOMGLHQYWGCN.Back.DGMOMGLHQYYBGXCN.DGMOMGLHQYYBGXCN.MomLowerLimitOperator.0",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "0",
          "Value" : "0",
          "Name" : ">"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGCN.DGMOMGLHQYWGCN.Back.DGMOMGLHQYYBGXCN.DGMOMGLHQYYBGXCN.MomLowerLimitOperator.1",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "1",
          "Value" : "1",
          "Name" : "≥"
        } ]
      }, {
        "ID" : "d8a1569f-d6b6-4d43-bc59-5a04896dd1d0",
        "LabelID" : "MomUpperLimitOperator",
        "ChildAssociations" : [ ],
        "ColumnID" : "208aa7a6-c7eb-496f-bc44-ec809cc0df3e",
        "Code" : "MomUpperLimitOperator",
        "Name" : "壁厚上限值比较符",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGCN.DGMOMGLHQYWGCN.Back.DGMOMGLHQYYBGXCN.DGMOMGLHQYYBGXCN.MomUpperLimitOperator.0",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "0",
          "Value" : "0",
          "Name" : "<"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGCN.DGMOMGLHQYWGCN.Back.DGMOMGLHQYYBGXCN.DGMOMGLHQYYBGXCN.MomUpperLimitOperator.1",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "1",
          "Value" : "1",
          "Name" : "≤"
        } ]
      }, {
        "ID" : "a9df3435-543a-4d17-8d3f-68287fcb4e72",
        "LabelID" : "MomOilPressureScreenNo",
        "ChildAssociations" : [ ],
        "ColumnID" : "98cf0efb-817f-40b3-a051-79831c25e3eb",
        "Code" : "MomOilPressureScreenNo",
        "Name" : "每日可油包屏数",
        "MDataType" : "String",
        "Length" : 3600,
        "EnableRtrim" : true
      }, {
        "ID" : "58660813-7fd0-4f5e-ab84-9a0261b93a1b",
        "LabelID" : "MomCreateEdit",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "2ee56764-309c-435e-a988-865f81cfbb14",
          "LabelID" : "MomCreateEdit_CreatedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "039956a2-1e41-4fb1-b7fc-ae30b417bcec",
          "Code" : "MomCreateEdit_CreatedBy",
          "Name" : "创建人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "5706a2e2-4131-490a-a9bf-a2ddc05b690e",
          "LabelID" : "MomCreateEdit_CreatedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "7d795c59-7086-48ed-8dca-59197c9f1193",
          "Code" : "MomCreateEdit_CreatedOn",
          "Name" : "创建时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "e8a5ff23-bf06-48c7-b2ad-e028565dc931",
          "LabelID" : "MomCreateEdit_LastChangedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "70893132-ad04-4b2d-b91f-af9713626204",
          "Code" : "MomCreateEdit_LastChangedBy",
          "Name" : "最后修改人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "a804a187-6020-453e-8adc-77e2270bd163",
          "LabelID" : "MomCreateEdit_LastChangedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "b919db4a-5c93-4655-ad48-d81ef7b68024",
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
          "2ee56764-309c-435e-a988-865f81cfbb14" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
        }, {
          "5706a2e2-4131-490a-a9bf-a2ddc05b690e" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
        }, {
          "e8a5ff23-bf06-48c7-b2ad-e028565dc931" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
        }, {
          "a804a187-6020-453e-8adc-77e2270bd163" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
        } ]
      }, {
        "ID" : "24ded5a2-7523-4489-bc45-2e33536fb9f1",
        "LabelID" : "MomDataState",
        "ChildAssociations" : [ ],
        "ColumnID" : "26c6dc6e-1bc8-4aab-bb3a-40e12557973d",
        "Code" : "MomDataState",
        "Name" : "数据状态(0:有效，1:无效)",
        "MDataType" : "Boolean",
        "Length" : 1,
        "EnableRtrim" : true
      } ],
      "RefObjectName" : "d3db0777-34b9-4f5c-acb5-fd3df6e301a9",
      "LogicDeleteControlInfo" : {
        "EnableLogicDelete" : true,
        "LogicDeleteControlElementId" : "24ded5a2-7523-4489-bc45-2e33536fb9f1"
      },
      "ColumnGenerateID" : {
        "ColumnParameters" : [ ],
        "ElementID" : "3219f3ae-1447-491c-9c01-8a6e39b5d1d6",
        "GenerateType" : "Guid"
      },
      "BelongModelID" : "5aa4dddf-efdd-4333-94f7-f216b8628fa1"
    },
    "Variables" : {
      "ID" : "177f0dc6-f292-4974-8438-94a7b2b2c243",
      "Code" : "DGMOMGLHQYYBGXCNVariable",
      "Name" : "油包工序产能变量",
      "I18nResourceInfoPrefix" : ""
    },
    "ComponentAssemblyName" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGCN.DGMOMGLHQYWGCN.Back"
  },
  "ExtendRule" : null,
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYWGCN/bo-dgmomglhqywgcn-back/metadata/be",
  "ExtendProperty" : "{\"enableEntryBills\":false}",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}