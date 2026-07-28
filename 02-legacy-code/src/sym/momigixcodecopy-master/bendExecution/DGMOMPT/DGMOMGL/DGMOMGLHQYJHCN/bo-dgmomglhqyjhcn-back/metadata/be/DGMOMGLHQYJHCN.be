{
  "Header" : {
    "Code" : "DGMOMGLHQYJHCN",
    "Type" : "GSPBusinessEntity",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYJHCN.DGMOMGLHQYJHCN.Back",
    "CertId" : null,
    "Name" : "机焊产能",
    "FileName" : "DGMOMGLHQYJHCN.be",
    "BizobjectID" : "ed3e8d37-5655-7441-b2ca-3f07db1c7073",
    "Language" : null,
    "Extendable" : false,
    "ID" : "e77e9c09-5400-4f69-9f24-1d7d6a225d0e",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "c5c11e78-a799-4af0-955f-90430bbd8c84",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYJHCN.DGMOMGLHQYJHCN.Back",
      "Code" : "DGMOMGLHQYJHCNPushingDataMgrActionController",
      "Name" : "DGMOMGLHQYJHCNPushingDataMgrActionController",
      "Type" : "BEMgrComponent",
      "BizobjectID" : "ed3e8d37-5655-7441-b2ca-3f07db1c7073"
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
      "ID" : "e3486dd6-1826-42de-94a3-86b8f400002f",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYJHCN.DGMOMGLHQYJHCN.Back",
      "Code" : "DGMOMGLHQYJHCN.be",
      "Name" : "DGMOMGLHQYJHCN.be",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "ed3e8d37-5655-7441-b2ca-3f07db1c7073"
    }
  } ],
  "Content" : {
    "ID" : "e77e9c09-5400-4f69-9f24-1d7d6a225d0e",
    "Code" : "DGMOMGLHQYJHCN",
    "Name" : "机焊产能",
    "GeneratingAssembly" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYJHCN.DGMOMGLHQYJHCN.Back",
    "IsUseNamespaceConfig" : true,
    "VersionControlInfo" : {
      "VersionControlElementId" : "3b049d2f-a9f0-4e39-a7aa-d162ba305035"
    },
    "IsSimplifyGen" : true,
    "MainObject" : {
      "ID" : "82c1e3ed-2440-4425-bdc7-8b18ef5691de",
      "Code" : "DGMOMGLHQYJHCN",
      "Name" : "机焊产能",
      "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYJHCN.DGMOMGLHQYJHCN.Back.DGMOMGLHQYJHCN.DGMOMGLHQYJHCN",
      "ContainElements" : [ {
        "ID" : "65015d70-6bab-4a41-bf11-9a9fabed8888",
        "LabelID" : "ID",
        "ChildAssociations" : [ ],
        "ColumnID" : "6ff848bb-6671-4a49-b1fb-4903884e7830",
        "Code" : "ID",
        "Name" : "主键",
        "MDataType" : "String",
        "Length" : 36,
        "IsRequire" : true,
        "EnableRtrim" : true
      }, {
        "ID" : "3b049d2f-a9f0-4e39-a7aa-d162ba305035",
        "LabelID" : "Version",
        "ChildAssociations" : [ ],
        "ColumnID" : "df73048f-86ea-4276-9359-fec345454572",
        "Code" : "Version",
        "Name" : "版本",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "c2a00d66-bd9a-4e53-92b3-d1d788eff054",
        "LabelID" : "MomLowerLimitWallThickness",
        "ChildAssociations" : [ ],
        "ColumnID" : "9572a92f-3e82-4bb2-aaa3-ed9031c2a3df",
        "Code" : "MomLowerLimitWallThickness",
        "Name" : "壁厚下限值",
        "MDataType" : "Decimal",
        "Length" : 18,
        "Precision" : 2,
        "EnableRtrim" : true,
        "IsDefaultNull" : true
      }, {
        "ID" : "b8a57d4e-45b0-419d-81af-9cf332d0c3cd",
        "LabelID" : "MomLowerLimitOperator",
        "ChildAssociations" : [ ],
        "ColumnID" : "1e24dd6f-170d-4aff-b1e1-35444ef2eb0e",
        "Code" : "MomLowerLimitOperator",
        "Name" : "下限值比较符",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYJHCN.DGMOMGLHQYJHCN.Back.DGMOMGLHQYJHCN.DGMOMGLHQYJHCN.MomLowerLimitOperator.0",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "0",
          "Value" : "0",
          "Name" : "＞"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYJHCN.DGMOMGLHQYJHCN.Back.DGMOMGLHQYJHCN.DGMOMGLHQYJHCN.MomLowerLimitOperator.1",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "1",
          "Value" : "1",
          "Name" : "≥"
        } ],
        "IsDefaultNull" : true
      }, {
        "ID" : "aa989db6-371e-448d-8cb6-099b2f7a96d7",
        "LabelID" : "MomUpperLimitWallThickness",
        "ChildAssociations" : [ ],
        "ColumnID" : "a997f364-1fe9-42c0-a4d0-87ab490dd255",
        "Code" : "MomUpperLimitWallThickness",
        "Name" : "壁厚上限值",
        "MDataType" : "Decimal",
        "Length" : 18,
        "Precision" : 2,
        "EnableRtrim" : true,
        "IsDefaultNull" : true
      }, {
        "ID" : "0a94745c-df6a-4d19-9858-02a20e1200bb",
        "LabelID" : "MomUpperLimitOperator",
        "ChildAssociations" : [ ],
        "ColumnID" : "8e6df1fb-8132-4133-979b-40285ea28720",
        "Code" : "MomUpperLimitOperator",
        "Name" : "上限值比较符",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYJHCN.DGMOMGLHQYJHCN.Back.DGMOMGLHQYJHCN.DGMOMGLHQYJHCN.MomUpperLimitOperator.0",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "0",
          "Value" : "0",
          "Name" : "＜"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYJHCN.DGMOMGLHQYJHCN.Back.DGMOMGLHQYJHCN.DGMOMGLHQYJHCN.MomUpperLimitOperator.1",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "1",
          "Value" : "1",
          "Name" : "≤"
        } ],
        "IsDefaultNull" : true
      }, {
        "ID" : "334089da-a578-4927-9d81-51f0ed4a2532",
        "LabelID" : "MomHeadNumber",
        "ChildAssociations" : [ ],
        "ColumnID" : "8e698f6b-1432-4765-b8de-6814d88e27d4",
        "Code" : "MomHeadNumber",
        "Name" : "头数",
        "MDataType" : "Integer",
        "EnableRtrim" : true
      }, {
        "ID" : "c374675f-9034-41af-a6b9-a1e9b27e81e1",
        "LabelID" : "MomSingleHeadWeldTime",
        "ChildAssociations" : [ ],
        "ColumnID" : "9dda0683-c940-4973-ba7a-0f613608d93e",
        "Code" : "MomSingleHeadWeldTime",
        "Name" : "单头焊接时间",
        "MDataType" : "Integer",
        "EnableRtrim" : true
      }, {
        "ID" : "44d388ca-4233-48ed-a9f9-df75bd18e683",
        "LabelID" : "MomDataState",
        "ChildAssociations" : [ ],
        "ColumnID" : "f8d1bca2-9356-43c7-b5e6-8c229565a971",
        "Code" : "MomDataState",
        "Name" : "数据状态",
        "MDataType" : "Boolean",
        "Length" : 1,
        "EnableRtrim" : true
      }, {
        "ID" : "a2804a4e-03c8-4e22-8f96-a9006424f2de",
        "LabelID" : "MomCreateEdit",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "b5b89cc5-a8da-42df-8b54-9f60d9019948",
          "LabelID" : "MomCreateEdit_CreatedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "997d25d2-a397-4e3c-80a3-88d6595fd2b6",
          "Code" : "MomCreateEdit_CreatedBy",
          "Name" : "创建人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "ad123e7b-26bc-4caf-97b0-cc6996222e1a",
          "LabelID" : "MomCreateEdit_CreatedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "df1e8750-a7ad-44ea-a608-d31107537681",
          "Code" : "MomCreateEdit_CreatedOn",
          "Name" : "创建时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "f80dee2d-7dd1-488d-93e4-b3407284ad73",
          "LabelID" : "MomCreateEdit_LastChangedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "1e18bdcd-7b5f-40de-93a5-270e0bed0dbb",
          "Code" : "MomCreateEdit_LastChangedBy",
          "Name" : "最后修改人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "bfc60b93-d928-4be2-8dc8-0059acf7bbcd",
          "LabelID" : "MomCreateEdit_LastChangedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "18da10da-b097-421f-b6e9-c48485f797e2",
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
          "b5b89cc5-a8da-42df-8b54-9f60d9019948" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
        }, {
          "ad123e7b-26bc-4caf-97b0-cc6996222e1a" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
        }, {
          "bfc60b93-d928-4be2-8dc8-0059acf7bbcd" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
        }, {
          "f80dee2d-7dd1-488d-93e4-b3407284ad73" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
        } ]
      }, {
        "ID" : "78470699-40b8-44d8-a821-c6734c53263a",
        "LabelID" : "MomLineType",
        "ChildAssociations" : [ ],
        "ColumnID" : "b0704f7e-862e-441b-8750-0754513cfaed",
        "Code" : "MomLineType",
        "Name" : "线别",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYJHCN.DGMOMGLHQYJHCN.Back.DGMOMGLHQYJHCN.DGMOMGLHQYJHCN.MomLineType.0",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "0",
          "Value" : "0",
          "Name" : "自动线"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYJHCN.DGMOMGLHQYJHCN.Back.DGMOMGLHQYJHCN.DGMOMGLHQYJHCN.MomLineType.1",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "1",
          "Value" : "1",
          "Name" : "手工线"
        } ],
        "IsDefaultNull" : true
      }, {
        "ID" : "f19d4175-8661-484f-81f0-560aca961965",
        "LabelID" : "MomProcessingType",
        "ChildAssociations" : [ ],
        "ColumnID" : "15528b08-b816-4f85-ba8e-0c9feffa7cfa",
        "Code" : "MomProcessingType",
        "Name" : "加工类别",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYJHCN.DGMOMGLHQYJHCN.Back.DGMOMGLHQYJHCN.DGMOMGLHQYJHCN.MomProcessingType.0",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "0",
          "Value" : "0",
          "Name" : "机焊"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYJHCN.DGMOMGLHQYJHCN.Back.DGMOMGLHQYJHCN.DGMOMGLHQYJHCN.MomProcessingType.1",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "1",
          "Value" : "1",
          "Name" : "手氩"
        } ]
      }, {
        "ID" : "edf8351f-08f6-4de0-a839-25119c0d5499",
        "LabelID" : "MomRangeUpper",
        "ChildAssociations" : [ ],
        "ColumnID" : "5d5767bd-8e42-4398-996f-156ce9e47173",
        "Code" : "MomRangeUpper",
        "Name" : "外径范围上限",
        "MDataType" : "Decimal",
        "Length" : 18,
        "Precision" : 2,
        "EnableRtrim" : true
      }, {
        "ID" : "1c184c6a-f726-4720-a28c-155d1fa95bb9",
        "LabelID" : "MomRangeLower",
        "ChildAssociations" : [ ],
        "ColumnID" : "9cdac91c-d15d-4d71-8ff9-b90fb911562c",
        "Code" : "MomRangeLower",
        "Name" : "外径范围下限",
        "MDataType" : "Decimal",
        "Length" : 18,
        "Precision" : 2,
        "EnableRtrim" : true
      }, {
        "ID" : "cfbaa798-b42e-49cb-a1fe-17c66b86add5",
        "LabelID" : "MomRangeUpperOperator",
        "ChildAssociations" : [ ],
        "ColumnID" : "fe1afdb2-cb81-442b-87a0-25af58c231c7",
        "Code" : "MomRangeUpperOperator",
        "Name" : "外径范围上限符",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYJHCN.DGMOMGLHQYJHCN.Back.DGMOMGLHQYJHCN.DGMOMGLHQYJHCN.MomRangeUpperOperator.0",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "0",
          "Value" : "0",
          "Name" : "<"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYJHCN.DGMOMGLHQYJHCN.Back.DGMOMGLHQYJHCN.DGMOMGLHQYJHCN.MomRangeUpperOperator.1",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "1",
          "Value" : "1",
          "Name" : "≤"
        } ]
      }, {
        "ID" : "f93efc4c-a9b2-4e7b-80e8-0212cf17f9bd",
        "LabelID" : "MomRangeLowerOperator",
        "ChildAssociations" : [ ],
        "ColumnID" : "72ddad3b-a18d-44ee-8bc9-9f10538e00e4",
        "Code" : "MomRangeLowerOperator",
        "Name" : "外径范围下限符",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYJHCN.DGMOMGLHQYJHCN.Back.DGMOMGLHQYJHCN.DGMOMGLHQYJHCN.MomRangeLowerOperator.0",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "0",
          "Value" : "0",
          "Name" : ">"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYJHCN.DGMOMGLHQYJHCN.Back.DGMOMGLHQYJHCN.DGMOMGLHQYJHCN.MomRangeLowerOperator.1",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "1",
          "Value" : "1",
          "Name" : "≥"
        } ]
      } ],
      "RefObjectName" : "5cff478a-3c19-4269-901f-ac6fd3b2aa2e",
      "LogicDeleteControlInfo" : {
        "EnableLogicDelete" : true,
        "LogicDeleteControlElementId" : "44d388ca-4233-48ed-a9f9-df75bd18e683"
      },
      "ColumnGenerateID" : {
        "ColumnParameters" : [ ],
        "ElementID" : "65015d70-6bab-4a41-bf11-9a9fabed8888",
        "GenerateType" : "Guid"
      },
      "BelongModelID" : "e77e9c09-5400-4f69-9f24-1d7d6a225d0e"
    },
    "Variables" : {
      "ID" : "8c5dcd84-1857-4cbd-b92e-9adaf86918da",
      "Code" : "DGMOMGLHQYJHCNVariable",
      "Name" : "机焊产能变量",
      "I18nResourceInfoPrefix" : ""
    },
    "BizMgrActions" : [ {
      "ID" : "bf46259c-e3eb-4b0b-bea0-ecceba5d4fc6",
      "Code" : "PushingData",
      "Name" : "推送数据",
      "ComponentId" : "c5c11e78-a799-4af0-955f-90430bbd8c84",
      "ComponentName" : "DGMOMGLHQYJHCNPushingDataMgrActionController",
      "ReturnValue" : {
        "ID" : "46c2d28b-c70a-4990-bc51-c69bfbe6d0f0",
        "ParameterType" : 7,
        "Assembly" : "mscorlib.dll",
        "ClassName" : "Void",
        "JavaClassName" : "void",
        "Mode" : 1,
        "IsVoidReturnType" : true
      }
    } ],
    "ComponentAssemblyName" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYJHCN.DGMOMGLHQYJHCN.Back"
  },
  "ExtendRule" : null,
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYJHCN/bo-dgmomglhqyjhcn-back/metadata/be",
  "ExtendProperty" : "{\"enableEntryBills\":false}",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}