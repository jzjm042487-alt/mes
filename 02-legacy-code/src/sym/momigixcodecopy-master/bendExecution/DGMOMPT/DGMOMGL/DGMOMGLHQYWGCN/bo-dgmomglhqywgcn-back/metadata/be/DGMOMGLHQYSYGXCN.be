{
  "Header" : {
    "Code" : "DGMOMGLHQYSYGXCN",
    "Type" : "GSPBusinessEntity",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGCN.DGMOMGLHQYWGCN.Back",
    "CertId" : null,
    "Name" : "水压工序产能",
    "FileName" : "DGMOMGLHQYSYGXCN.be",
    "BizobjectID" : "65859c32-879c-69c2-aecc-6333311d58f8",
    "Language" : null,
    "Extendable" : false,
    "ID" : "9a60e450-3826-4325-aa4e-0a8fa9261e52",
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
      "ID" : "1ff624da-a99e-4c7d-873d-123a95b9e783",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGCN.DGMOMGLHQYWGCN.Back",
      "Code" : "DGMOMGLHQYSYGXCN.be",
      "Name" : "DGMOMGLHQYSYGXCN.be",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "65859c32-879c-69c2-aecc-6333311d58f8"
    }
  } ],
  "Content" : {
    "ID" : "9a60e450-3826-4325-aa4e-0a8fa9261e52",
    "Code" : "DGMOMGLHQYSYGXCN",
    "Name" : "水压工序产能",
    "GeneratingAssembly" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGCN.DGMOMGLHQYWGCN.Back",
    "IsUseNamespaceConfig" : true,
    "VersionControlInfo" : {
      "VersionControlElementId" : "f6da17d4-d70c-44f2-a33f-637d581f4dbb"
    },
    "IsSimplifyGen" : true,
    "MainObject" : {
      "ID" : "a3111544-2327-4d9d-a928-ae5f39213c05",
      "Code" : "DGMOMGLHQYSYGXCN",
      "Name" : "水压工序产能",
      "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGCN.DGMOMGLHQYWGCN.Back.DGMOMGLHQYSYGXCN.DGMOMGLHQYSYGXCN",
      "ContainElements" : [ {
        "ID" : "6de10943-31f9-44b5-bf6d-cf25485f0f68",
        "LabelID" : "ID",
        "ChildAssociations" : [ ],
        "ColumnID" : "9a711a42-1b9a-439e-93a1-e159b48b9201",
        "Code" : "ID",
        "Name" : "主键",
        "MDataType" : "String",
        "Length" : 36,
        "IsRequire" : true,
        "EnableRtrim" : true
      }, {
        "ID" : "f6da17d4-d70c-44f2-a33f-637d581f4dbb",
        "LabelID" : "Version",
        "ChildAssociations" : [ ],
        "ColumnID" : "062a3152-fdab-43a8-9a17-dc4b623274b0",
        "Code" : "Version",
        "Name" : "版本",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "5bc68542-887a-4c4d-98bd-40634fc74fa7",
        "LabelID" : "MomMaterialnew",
        "ChildAssociations" : [ {
          "ID" : "b6104432-b8b7-49ab-ab2e-489a75ac8bc7",
          "RefElementCollection" : [ {
            "ID" : "793b7964-980f-438e-9dd8-0c7933fcae9f",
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
            "ID" : "6062d1a9-b46e-4594-a0ed-85f3cdf9d7c7",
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
            "TargetElement" : "5bc68542-887a-4c4d-98bd-40634fc74fa7",
            "TargetElementDisplay" : ""
          } ],
          "AssoModelInfo" : {
            "MainObjCode" : "DGMOMGLHQYCZGL",
            "ModelConfigId" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYCZGL.DGMOMGLHQYCZGL.Back.DGMOMGLHQYCZGL"
          }
        } ],
        "ColumnID" : "c86b0b6f-f909-4744-96cc-ff3c9bc51fe5",
        "Code" : "MomMaterialnew",
        "Name" : "材质",
        "ObjectType" : "Association",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "53d1e73a-4f5d-4b4f-a92d-7783410ae4b9",
        "LabelID" : "MomLowerLimitWallThickness",
        "ChildAssociations" : [ ],
        "ColumnID" : "dad7593a-81ad-4236-9a9d-34c2f081dcfd",
        "Code" : "MomLowerLimitWallThickness",
        "Name" : "壁厚下限值",
        "MDataType" : "Decimal",
        "Length" : 18,
        "Precision" : 2,
        "EnableRtrim" : true
      }, {
        "ID" : "c632ee73-57e0-44a5-8a81-42b5f1c3f781",
        "LabelID" : "MomUpperLimitWallThickness",
        "ChildAssociations" : [ ],
        "ColumnID" : "8b78a9a1-3051-439f-889d-e06e7461df54",
        "Code" : "MomUpperLimitWallThickness",
        "Name" : "壁厚上限值",
        "MDataType" : "Decimal",
        "Length" : 18,
        "Precision" : 2,
        "EnableRtrim" : true
      }, {
        "ID" : "93171fb1-c3d8-472d-af61-6be3016a1877",
        "LabelID" : "MomLowerLimitOperator",
        "ChildAssociations" : [ ],
        "ColumnID" : "f228127c-2260-4653-af9d-81148dfe2a65",
        "Code" : "MomLowerLimitOperator",
        "Name" : "壁厚下限值比较符",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGCN.DGMOMGLHQYWGCN.Back.DGMOMGLHQYSYGXCN.DGMOMGLHQYSYGXCN.MomLowerLimitOperator.0",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "0",
          "Value" : "0",
          "Name" : ">"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGCN.DGMOMGLHQYWGCN.Back.DGMOMGLHQYSYGXCN.DGMOMGLHQYSYGXCN.MomLowerLimitOperator.1",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "1",
          "Value" : "1",
          "Name" : "≥"
        } ]
      }, {
        "ID" : "15c36d7d-88c2-4e0c-b469-6a6886926e0f",
        "LabelID" : "MomUpperLimitOperator",
        "ChildAssociations" : [ ],
        "ColumnID" : "a5524e0f-d660-44a6-90f3-7cff6e3bc1d1",
        "Code" : "MomUpperLimitOperator",
        "Name" : "壁厚上限值比较符",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGCN.DGMOMGLHQYWGCN.Back.DGMOMGLHQYSYGXCN.DGMOMGLHQYSYGXCN.MomUpperLimitOperator.0",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "0",
          "Value" : "0",
          "Name" : "<"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGCN.DGMOMGLHQYWGCN.Back.DGMOMGLHQYSYGXCN.DGMOMGLHQYSYGXCN.MomUpperLimitOperator.1",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "1",
          "Value" : "1",
          "Name" : "≤"
        } ]
      }, {
        "ID" : "46c13367-81d4-4972-a26e-56256ec26e0c",
        "LabelID" : "MomWaterPressureScreenNo",
        "ChildAssociations" : [ ],
        "ColumnID" : "e2f20f7d-1388-4a8b-9c2f-8e8f594f0e2f",
        "Code" : "MomWaterPressureScreenNo",
        "Name" : "每日可水压屏数",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "f99886a6-6779-45cf-b423-3e75499a1fb3",
        "LabelID" : "MomCreateEdit",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "d2e099a5-8932-4c6f-b5b5-414d27b29851",
          "LabelID" : "MomCreateEdit_CreatedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "3c863b92-b2a1-4997-ab9e-5ceac97717e8",
          "Code" : "MomCreateEdit_CreatedBy",
          "Name" : "创建人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "8823c6cf-70b2-46f4-beb3-a59a18061779",
          "LabelID" : "MomCreateEdit_CreatedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "b18d4cf2-9b8f-4b48-b1c3-c8ea8a63e695",
          "Code" : "MomCreateEdit_CreatedOn",
          "Name" : "创建时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "9e933392-9556-4d01-8746-8b94f242080b",
          "LabelID" : "MomCreateEdit_LastChangedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "b455822f-0b5b-4ca6-a551-4537269c1df3",
          "Code" : "MomCreateEdit_LastChangedBy",
          "Name" : "最后修改人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "68152017-aaf5-4d62-8d0b-ac5d84ef423a",
          "LabelID" : "MomCreateEdit_LastChangedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "0a461118-32ae-4fad-8225-8e72989b9d22",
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
          "68152017-aaf5-4d62-8d0b-ac5d84ef423a" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
        }, {
          "8823c6cf-70b2-46f4-beb3-a59a18061779" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
        }, {
          "d2e099a5-8932-4c6f-b5b5-414d27b29851" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
        }, {
          "9e933392-9556-4d01-8746-8b94f242080b" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
        } ]
      }, {
        "ID" : "ee7e4a39-ca9a-48dd-8a5e-cb30a8412084",
        "LabelID" : "MomDataState",
        "ChildAssociations" : [ ],
        "ColumnID" : "842470be-3039-460f-aca6-3eeae810ebac",
        "Code" : "MomDataState",
        "Name" : "数据状态(0:有效，1:无效)",
        "MDataType" : "Boolean",
        "Length" : 1,
        "EnableRtrim" : true
      } ],
      "RefObjectName" : "a06b0cfd-1d19-464b-9f01-2351fae8a4bc",
      "LogicDeleteControlInfo" : {
        "EnableLogicDelete" : true,
        "LogicDeleteControlElementId" : "ee7e4a39-ca9a-48dd-8a5e-cb30a8412084"
      },
      "ColumnGenerateID" : {
        "ColumnParameters" : [ ],
        "ElementID" : "6de10943-31f9-44b5-bf6d-cf25485f0f68",
        "GenerateType" : "Guid"
      },
      "BelongModelID" : "9a60e450-3826-4325-aa4e-0a8fa9261e52"
    },
    "Variables" : {
      "ID" : "2604f987-a4fe-4893-9483-1d0e8574ff97",
      "Code" : "DGMOMGLHQYSYGXCNVariable",
      "Name" : "水压工序产能变量",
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