{
  "Header" : {
    "Code" : "DGMOMGLSYMSYTQQ",
    "Type" : "GSPBusinessEntity",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMGXTQQ.DGMOMGLSYMGXTQQ.Back",
    "CertId" : null,
    "Name" : "水压工序提前期",
    "FileName" : "DGMOMGLSYMSYTQQ.be",
    "BizobjectID" : "67ea7515-dd9d-6934-9d9f-fa30c4fa4694",
    "Language" : null,
    "Extendable" : false,
    "ID" : "120570b6-a545-43b4-82eb-bafe592c2171",
    "IsTranslating" : false
  },
  "Refs" : [ {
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
      "ID" : "1e653a67-1ff0-4e80-bf91-e344ca11a8bc",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMGXTQQ.DGMOMGLSYMGXTQQ.Back",
      "Code" : "DGMOMGLSYMSYTQQ.be",
      "Name" : "DGMOMGLSYMSYTQQ.be",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "67ea7515-dd9d-6934-9d9f-fa30c4fa4694"
    }
  } ],
  "Content" : {
    "ID" : "120570b6-a545-43b4-82eb-bafe592c2171",
    "Code" : "DGMOMGLSYMSYTQQ",
    "Name" : "水压工序提前期",
    "GeneratingAssembly" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMGXTQQ.DGMOMGLSYMGXTQQ.Back",
    "IsUseNamespaceConfig" : true,
    "VersionControlInfo" : {
      "VersionControlElementId" : "354a9622-dbbc-43dd-8f9b-78dff60ef2da"
    },
    "IsSimplifyGen" : true,
    "MainObject" : {
      "ID" : "13f2dff5-3eca-43c6-9240-7aa56863965a",
      "Code" : "DGMOMGLSYMSYTQQ",
      "Name" : "水压工序提前期",
      "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMGXTQQ.DGMOMGLSYMGXTQQ.Back.DGMOMGLSYMSYTQQ.DGMOMGLSYMSYTQQ",
      "ContainElements" : [ {
        "ID" : "a07d4d8f-2bce-4dee-87b5-5cd7906902ba",
        "LabelID" : "ID",
        "ChildAssociations" : [ ],
        "ColumnID" : "6b103bfa-5cd4-4b4d-a65c-6b8230bdd472",
        "Code" : "ID",
        "Name" : "主键",
        "MDataType" : "String",
        "Length" : 36,
        "IsRequire" : true,
        "EnableRtrim" : true
      }, {
        "ID" : "354a9622-dbbc-43dd-8f9b-78dff60ef2da",
        "LabelID" : "Version",
        "ChildAssociations" : [ ],
        "ColumnID" : "8cf7f061-abc7-41ac-bd19-6ce387d90cfd",
        "Code" : "Version",
        "Name" : "版本",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "0a9a032f-3ccd-4f04-9f54-e06bef20bd01",
        "LabelID" : "MomMaterialnew",
        "ChildAssociations" : [ ],
        "ColumnID" : "a94ae276-a071-4809-b0bf-154b15d72dac",
        "Code" : "MomMaterialnew",
        "Name" : "材质",
        "MDataType" : "String",
        "Length" : 3600,
        "EnableRtrim" : true
      }, {
        "ID" : "ca7580b6-85b6-4148-bc9e-b6f756cd0783",
        "LabelID" : "MomUpperLimitWallThickness",
        "ChildAssociations" : [ ],
        "ColumnID" : "ba88dae4-22c6-47a7-803f-0ef369804a8f",
        "Code" : "MomUpperLimitWallThickness",
        "Name" : "壁厚上限值",
        "MDataType" : "Decimal",
        "Length" : 18,
        "Precision" : 2,
        "EnableRtrim" : true
      }, {
        "ID" : "f91263df-c7b1-439f-82b6-6700d26588ae",
        "LabelID" : "MomLowerLimitWallThickness",
        "ChildAssociations" : [ ],
        "ColumnID" : "f71fc3d3-2268-4659-8961-fea30afe0452",
        "Code" : "MomLowerLimitWallThickness",
        "Name" : "壁厚下限值",
        "MDataType" : "Decimal",
        "Length" : 18,
        "Precision" : 2,
        "EnableRtrim" : true
      }, {
        "ID" : "66155b1b-d7da-4104-9106-4e51f11c82d0",
        "LabelID" : "MomUpperLimitOperator",
        "ChildAssociations" : [ ],
        "ColumnID" : "eefe8a8c-0574-4815-bde8-58a0fc264f93",
        "Code" : "MomUpperLimitOperator",
        "Name" : "壁厚上限值比较符",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMGXTQQ.DGMOMGLSYMGXTQQ.Back.DGMOMGLSYMSYTQQ.DGMOMGLSYMSYTQQ.MomUpperLimitOperator.0",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "0",
          "Value" : "0",
          "Name" : "<"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMGXTQQ.DGMOMGLSYMGXTQQ.Back.DGMOMGLSYMSYTQQ.DGMOMGLSYMSYTQQ.MomUpperLimitOperator.1",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "1",
          "Value" : "1",
          "Name" : "≤"
        } ]
      }, {
        "ID" : "dad07ed1-8755-4fec-a883-9cefa8e10247",
        "LabelID" : "MomLowerLimitOperator",
        "ChildAssociations" : [ ],
        "ColumnID" : "baa53a16-44ee-47e9-8f4c-3d5d6567ca11",
        "Code" : "MomLowerLimitOperator",
        "Name" : "壁厚下限值比较符",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMGXTQQ.DGMOMGLSYMGXTQQ.Back.DGMOMGLSYMSYTQQ.DGMOMGLSYMSYTQQ.MomLowerLimitOperator.0",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "0",
          "Value" : "0",
          "Name" : ">"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMGXTQQ.DGMOMGLSYMGXTQQ.Back.DGMOMGLSYMSYTQQ.DGMOMGLSYMSYTQQ.MomLowerLimitOperator.1",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "1",
          "Value" : "1",
          "Name" : "≥"
        } ]
      }, {
        "ID" : "95ffec8a-3c48-48d3-bad3-41e8db031602",
        "LabelID" : "MomLeadTime",
        "ChildAssociations" : [ ],
        "ColumnID" : "ee741240-9607-4ab7-a4ca-714981fbc36d",
        "Code" : "MomLeadTime",
        "Name" : "提前期(h)",
        "MDataType" : "Integer",
        "EnableRtrim" : true
      }, {
        "ID" : "a2873ef7-66a5-4fdf-b98c-16478555146f",
        "LabelID" : "MomCreateEdit",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "ba50eacc-4fb2-4c77-9dd6-c3ca81412842",
          "LabelID" : "MomCreateEdit_CreatedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "2f68f132-ebc4-4f8c-b14e-585ec85eb6b6",
          "Code" : "MomCreateEdit_CreatedBy",
          "Name" : "创建人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "dfa01495-0a41-43d3-8863-c59625c844cf",
          "LabelID" : "MomCreateEdit_CreatedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "c19da33e-44ae-4114-9998-7b5d4b870579",
          "Code" : "MomCreateEdit_CreatedOn",
          "Name" : "创建时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "77b1dfce-bb8a-4778-a6b9-c9ae0f8d47eb",
          "LabelID" : "MomCreateEdit_LastChangedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "2baf9365-ca63-4cdd-9685-c8dea2259209",
          "Code" : "MomCreateEdit_LastChangedBy",
          "Name" : "最后修改人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "fd3415a8-2b2c-44dd-ac36-742f089f0689",
          "LabelID" : "MomCreateEdit_LastChangedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "2ad18979-a661-42f0-891a-be16cf16b4eb",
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
          "ba50eacc-4fb2-4c77-9dd6-c3ca81412842" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
        }, {
          "77b1dfce-bb8a-4778-a6b9-c9ae0f8d47eb" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
        }, {
          "fd3415a8-2b2c-44dd-ac36-742f089f0689" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
        }, {
          "dfa01495-0a41-43d3-8863-c59625c844cf" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
        } ]
      }, {
        "ID" : "e6ca3d75-e766-4494-a35a-6a0ed487e015",
        "LabelID" : "MomDataState",
        "ChildAssociations" : [ ],
        "ColumnID" : "2093f2ee-ed8f-4214-81f1-60519e7f0d0c",
        "Code" : "MomDataState",
        "Name" : "数据状态(0:有效，1:无效)",
        "MDataType" : "Boolean",
        "Length" : 1,
        "EnableRtrim" : true
      } ],
      "RefObjectName" : "bcfd22e3-36c2-43c1-ac36-a2824182700f",
      "LogicDeleteControlInfo" : {
        "EnableLogicDelete" : true,
        "LogicDeleteControlElementId" : "e6ca3d75-e766-4494-a35a-6a0ed487e015"
      },
      "ColumnGenerateID" : {
        "ColumnParameters" : [ ],
        "ElementID" : "a07d4d8f-2bce-4dee-87b5-5cd7906902ba",
        "GenerateType" : "Guid"
      },
      "BelongModelID" : "120570b6-a545-43b4-82eb-bafe592c2171"
    },
    "Variables" : {
      "ID" : "1d659985-744d-4ff1-b956-eb4917bfe0f1",
      "Code" : "DGMOMGLSYMSYTQQVariable",
      "Name" : "水压工序提前期变量",
      "I18nResourceInfoPrefix" : ""
    },
    "ComponentAssemblyName" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMGXTQQ.DGMOMGLSYMGXTQQ.Back"
  },
  "ExtendRule" : null,
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLSYMGXTQQ/bo-dgmomglsymgxtqq-back/metadata/be",
  "ExtendProperty" : "{\"enableEntryBills\":false}",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}