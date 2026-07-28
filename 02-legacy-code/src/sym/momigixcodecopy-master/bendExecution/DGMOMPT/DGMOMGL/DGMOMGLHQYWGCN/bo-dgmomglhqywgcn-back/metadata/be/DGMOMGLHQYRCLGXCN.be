{
  "Header" : {
    "Code" : "DGMOMGLHQYRCLGXCN",
    "Type" : "GSPBusinessEntity",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGCN.DGMOMGLHQYWGCN.Back",
    "CertId" : null,
    "Name" : "热处理工序产能",
    "FileName" : "DGMOMGLHQYRCLGXCN.be",
    "BizobjectID" : "65859c32-879c-69c2-aecc-6333311d58f8",
    "Language" : null,
    "Extendable" : false,
    "ID" : "0b9e7fa3-1815-4b5d-ae67-594537c40b73",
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
      "ID" : "f014688a-02c0-4896-9eb9-2e8461051972",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGCN.DGMOMGLHQYWGCN.Back",
      "Code" : "DGMOMGLHQYRCLGXCN.be",
      "Name" : "DGMOMGLHQYRCLGXCN.be",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "65859c32-879c-69c2-aecc-6333311d58f8"
    }
  } ],
  "Content" : {
    "ID" : "0b9e7fa3-1815-4b5d-ae67-594537c40b73",
    "Code" : "DGMOMGLHQYRCLGXCN",
    "Name" : "热处理工序产能",
    "GeneratingAssembly" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGCN.DGMOMGLHQYWGCN.Back",
    "IsUseNamespaceConfig" : true,
    "VersionControlInfo" : {
      "VersionControlElementId" : "36984b26-f189-4bbc-96aa-81b908d384d3"
    },
    "IsSimplifyGen" : true,
    "MainObject" : {
      "ID" : "7d4e402b-bb78-4e1f-b247-c8e3f2ba285c",
      "Code" : "DGMOMGLHQYRCLGXCN",
      "Name" : "热处理工序产能",
      "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGCN.DGMOMGLHQYWGCN.Back.DGMOMGLHQYRCLGXCN.DGMOMGLHQYRCLGXCN",
      "ContainElements" : [ {
        "ID" : "3ee1abe9-2ea8-441c-ad9a-93dd83a5903d",
        "LabelID" : "ID",
        "ChildAssociations" : [ ],
        "ColumnID" : "c47b1f86-abc3-4d60-af9f-81d4879758db",
        "Code" : "ID",
        "Name" : "主键",
        "MDataType" : "String",
        "Length" : 36,
        "IsRequire" : true,
        "EnableRtrim" : true
      }, {
        "ID" : "36984b26-f189-4bbc-96aa-81b908d384d3",
        "LabelID" : "Version",
        "ChildAssociations" : [ ],
        "ColumnID" : "a2212d4d-516f-4df9-bb3b-2b49806a4e49",
        "Code" : "Version",
        "Name" : "版本",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "f962658f-d83e-4502-bab7-57f89e4c445c",
        "LabelID" : "MomMaterialnew",
        "ChildAssociations" : [ {
          "ID" : "5ac48a8e-dec3-4190-aa09-a8e6c503b281",
          "RefElementCollection" : [ {
            "ID" : "513b4023-fbdb-442e-ba8a-4b7f9716b9a0",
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
            "ID" : "f3a89d82-cebd-4e3f-82b3-74bac9523860",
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
            "TargetElement" : "f962658f-d83e-4502-bab7-57f89e4c445c",
            "TargetElementDisplay" : ""
          } ],
          "AssoModelInfo" : {
            "MainObjCode" : "DGMOMGLHQYCZGL",
            "ModelConfigId" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYCZGL.DGMOMGLHQYCZGL.Back.DGMOMGLHQYCZGL"
          }
        } ],
        "ColumnID" : "dff2a506-f0e3-4083-9c8b-916d9bfce5fc",
        "Code" : "MomMaterialnew",
        "Name" : "材质",
        "ObjectType" : "Association",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "a177f2ea-669e-4307-82fa-1c2f4118339c",
        "LabelID" : "MomLowerLimitWallThickness",
        "ChildAssociations" : [ ],
        "ColumnID" : "839e4d4e-0e06-4df2-ba50-62ff1832fbde",
        "Code" : "MomLowerLimitWallThickness",
        "Name" : "壁厚下限值",
        "MDataType" : "Decimal",
        "Length" : 18,
        "Precision" : 2,
        "EnableRtrim" : true
      }, {
        "ID" : "794bedc7-53ef-493e-81d9-a3d0dd852da7",
        "LabelID" : "MomUpperLimitWallThickness",
        "ChildAssociations" : [ ],
        "ColumnID" : "7385656d-3aa6-4501-8617-917fb4a67e8f",
        "Code" : "MomUpperLimitWallThickness",
        "Name" : "壁厚上限值",
        "MDataType" : "Decimal",
        "Length" : 18,
        "Precision" : 2,
        "EnableRtrim" : true
      }, {
        "ID" : "ed102e3c-fa4d-4fe0-b178-f3be275603b7",
        "LabelID" : "MomLowerLimitOperator",
        "ChildAssociations" : [ ],
        "ColumnID" : "36386b28-b049-4082-acda-1c1d8ed2eeac",
        "Code" : "MomLowerLimitOperator",
        "Name" : "壁厚下限值比较符",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGCN.DGMOMGLHQYWGCN.Back.DGMOMGLHQYRCLGXCN.DGMOMGLHQYRCLGXCN.MomLowerLimitOperator.0",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "0",
          "Value" : "0",
          "Name" : ">"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGCN.DGMOMGLHQYWGCN.Back.DGMOMGLHQYRCLGXCN.DGMOMGLHQYRCLGXCN.MomLowerLimitOperator.1",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "1",
          "Value" : "1",
          "Name" : "≥"
        } ]
      }, {
        "ID" : "9c4b8413-960a-4fd9-ba51-1d5b6018bece",
        "LabelID" : "MomUpperLimitOperator",
        "ChildAssociations" : [ ],
        "ColumnID" : "f60c62aa-ea9c-44cc-b75c-f8454fc9ffdc",
        "Code" : "MomUpperLimitOperator",
        "Name" : "壁厚上限值比较符",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGCN.DGMOMGLHQYWGCN.Back.DGMOMGLHQYRCLGXCN.DGMOMGLHQYRCLGXCN.MomUpperLimitOperator.0",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "0",
          "Value" : "0",
          "Name" : "<"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGCN.DGMOMGLHQYWGCN.Back.DGMOMGLHQYRCLGXCN.DGMOMGLHQYRCLGXCN.MomUpperLimitOperator.1",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "1",
          "Value" : "1",
          "Name" : "≤"
        } ]
      }, {
        "ID" : "51714ac5-98a8-4c1c-bca0-8bbb6a648f8f",
        "LabelID" : "MomHotPressureScreenNo",
        "ChildAssociations" : [ ],
        "ColumnID" : "73d9c1d9-58d1-4bc6-9e08-8c38d1276a1c",
        "Code" : "MomHotPressureScreenNo",
        "Name" : "每日可热处理屏数",
        "MDataType" : "String",
        "Length" : 3600,
        "EnableRtrim" : true
      }, {
        "ID" : "091c30c0-6ac3-4508-9953-1d4e8584d938",
        "LabelID" : "MomCreateEdit",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "93cbb584-77af-41b0-94a6-b022380bd01b",
          "LabelID" : "MomCreateEdit_CreatedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "34ec4f1f-a816-4ab3-a351-6cb3993c0a03",
          "Code" : "MomCreateEdit_CreatedBy",
          "Name" : "创建人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "dbce4491-f7ae-4534-a29c-02b56c0859bd",
          "LabelID" : "MomCreateEdit_CreatedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "d9291532-087c-48c5-b255-ac3586022473",
          "Code" : "MomCreateEdit_CreatedOn",
          "Name" : "创建时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "fe835b3d-9596-48ad-892f-7f857343a3a3",
          "LabelID" : "MomCreateEdit_LastChangedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "45eccdbb-9409-4da9-a38b-6189d225f6bf",
          "Code" : "MomCreateEdit_LastChangedBy",
          "Name" : "最后修改人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "28aad172-5c6b-4cf9-b62e-ef258bda0821",
          "LabelID" : "MomCreateEdit_LastChangedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "75bd49f6-fc4f-4a11-ba9d-adb08d2a6f3c",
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
          "dbce4491-f7ae-4534-a29c-02b56c0859bd" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
        }, {
          "28aad172-5c6b-4cf9-b62e-ef258bda0821" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
        }, {
          "93cbb584-77af-41b0-94a6-b022380bd01b" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
        }, {
          "fe835b3d-9596-48ad-892f-7f857343a3a3" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
        } ]
      }, {
        "ID" : "95993c0b-a241-45d2-83ee-0959a2b0f00c",
        "LabelID" : "MomDataState",
        "ChildAssociations" : [ ],
        "ColumnID" : "7f7be7ba-d966-4195-b7d5-9f96e0e8afe3",
        "Code" : "MomDataState",
        "Name" : "数据状态(0:有效，1:无效)",
        "MDataType" : "Boolean",
        "Length" : 1,
        "EnableRtrim" : true
      } ],
      "RefObjectName" : "b7f32d54-b7a4-4ba8-b921-4874fdaef683",
      "LogicDeleteControlInfo" : {
        "EnableLogicDelete" : true,
        "LogicDeleteControlElementId" : "95993c0b-a241-45d2-83ee-0959a2b0f00c"
      },
      "ColumnGenerateID" : {
        "ColumnParameters" : [ ],
        "ElementID" : "3ee1abe9-2ea8-441c-ad9a-93dd83a5903d",
        "GenerateType" : "Guid"
      },
      "BelongModelID" : "0b9e7fa3-1815-4b5d-ae67-594537c40b73"
    },
    "Variables" : {
      "ID" : "3bc19273-463a-4d45-9298-8a17b1532687",
      "Code" : "DGMOMGLHQYRCLGXCNVariable",
      "Name" : "热处理工序产能变量",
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