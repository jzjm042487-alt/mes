{
  "Header" : {
    "Code" : "DGMOMGLHQYJCGXTQQ",
    "Type" : "GSPBusinessEntity",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMGXTQQ.DGMOMGLSYMGXTQQ.Back",
    "CertId" : null,
    "Name" : "接长工序提前期",
    "FileName" : "DGMOMGLHQYJCGXTQQ.be",
    "BizobjectID" : "67ea7515-dd9d-6934-9d9f-fa30c4fa4694",
    "Language" : null,
    "Extendable" : false,
    "ID" : "3aebecca-3edd-4ab1-8baf-7de911281e8f",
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
      "ID" : "3e25799f-fe62-41b5-93ae-ce23b6b4087e",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMGXTQQ.DGMOMGLSYMGXTQQ.Back",
      "Code" : "DGMOMGLHQYJCGXTQQ.be",
      "Name" : "DGMOMGLHQYJCGXTQQ.be",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "67ea7515-dd9d-6934-9d9f-fa30c4fa4694"
    }
  } ],
  "Content" : {
    "ID" : "3aebecca-3edd-4ab1-8baf-7de911281e8f",
    "Code" : "DGMOMGLHQYJCGXTQQ",
    "Name" : "接长工序提前期",
    "GeneratingAssembly" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMGXTQQ.DGMOMGLSYMGXTQQ.Back",
    "IsUseNamespaceConfig" : true,
    "VersionControlInfo" : {
      "VersionControlElementId" : "dc52e154-03df-4529-bc56-05d4ae03a221"
    },
    "IsSimplifyGen" : true,
    "MainObject" : {
      "ID" : "03034a1d-a4d2-4ef1-9116-24f7d7bafd5c",
      "Code" : "DGMOMGLHQYJCGXTQQ",
      "Name" : "接长工序提前期",
      "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMGXTQQ.DGMOMGLSYMGXTQQ.Back.DGMOMGLHQYJCGXTQQ.DGMOMGLHQYJCGXTQQ",
      "ContainElements" : [ {
        "ID" : "58411723-d536-4517-9269-ed06e108cb09",
        "LabelID" : "ID",
        "ChildAssociations" : [ ],
        "ColumnID" : "0ac17cbc-d9a0-457a-8629-d61d3e1777ee",
        "Code" : "ID",
        "Name" : "主键",
        "MDataType" : "String",
        "Length" : 36,
        "IsRequire" : true,
        "EnableRtrim" : true
      }, {
        "ID" : "dc52e154-03df-4529-bc56-05d4ae03a221",
        "LabelID" : "Version",
        "ChildAssociations" : [ ],
        "ColumnID" : "6d56063c-877b-4fe8-a3df-da5e55ea7a17",
        "Code" : "Version",
        "Name" : "版本",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "171e6c50-ac2d-4520-b8ed-b3b50741dca9",
        "LabelID" : "MomLineType",
        "ChildAssociations" : [ ],
        "ColumnID" : "be01939d-a5d7-4a0a-bd04-69abe16233b4",
        "Code" : "MomLineType",
        "Name" : "线别",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMGXTQQ.DGMOMGLSYMGXTQQ.Back.DGMOMGLHQYJCGXTQQ.DGMOMGLHQYJCGXTQQ.MomLineType.0",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "0",
          "Value" : "0",
          "Name" : "自动线"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMGXTQQ.DGMOMGLSYMGXTQQ.Back.DGMOMGLHQYJCGXTQQ.DGMOMGLHQYJCGXTQQ.MomLineType.1",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "1",
          "Value" : "1",
          "Name" : "手工线"
        } ]
      }, {
        "ID" : "0fef17c3-c195-4ee0-b8dc-141e4535f0e6",
        "LabelID" : "MomProcesCate",
        "ChildAssociations" : [ ],
        "ColumnID" : "66b9e284-6462-4d5c-8498-7481dc81731b",
        "Code" : "MomProcesCate",
        "Name" : "加工类别",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMGXTQQ.DGMOMGLSYMGXTQQ.Back.DGMOMGLHQYJCGXTQQ.DGMOMGLHQYJCGXTQQ.MomProcesCate.0",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "0",
          "Value" : "0",
          "Name" : "机焊"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMGXTQQ.DGMOMGLSYMGXTQQ.Back.DGMOMGLHQYJCGXTQQ.DGMOMGLHQYJCGXTQQ.MomProcesCate.1",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "1",
          "Value" : "1",
          "Name" : "手氩"
        } ]
      }, {
        "ID" : "0a18af16-e0fa-457f-ba72-d5b7c4ab4a35",
        "LabelID" : "MomUpperLimitWallThickness",
        "ChildAssociations" : [ ],
        "ColumnID" : "b528c995-ceb2-4f90-9a3f-46ab1d0b44f6",
        "Code" : "MomUpperLimitWallThickness",
        "Name" : "壁厚上限值",
        "MDataType" : "Decimal",
        "Length" : 18,
        "Precision" : 2,
        "EnableRtrim" : true
      }, {
        "ID" : "f9a26edb-ef57-4c0c-86a4-936ba16275e9",
        "LabelID" : "MomLowerLimitWallThickness",
        "ChildAssociations" : [ ],
        "ColumnID" : "b986c2c6-8b28-4243-a952-a6759f8f2429",
        "Code" : "MomLowerLimitWallThickness",
        "Name" : "壁厚下限值",
        "MDataType" : "Decimal",
        "Length" : 18,
        "Precision" : 2,
        "EnableRtrim" : true
      }, {
        "ID" : "a131f02e-76f8-4fb7-8c7d-8e805ab43fc8",
        "LabelID" : "MomUpperLimitOperator",
        "ChildAssociations" : [ ],
        "ColumnID" : "3373f14f-b8c7-4153-83b8-d6c2ec255631",
        "Code" : "MomUpperLimitOperator",
        "Name" : "壁厚上限值比较符",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMGXTQQ.DGMOMGLSYMGXTQQ.Back.DGMOMGLHQYJCGXTQQ.DGMOMGLHQYJCGXTQQ.MomUpperLimitOperator.0",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "0",
          "Value" : "0",
          "Name" : "<"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMGXTQQ.DGMOMGLSYMGXTQQ.Back.DGMOMGLHQYJCGXTQQ.DGMOMGLHQYJCGXTQQ.MomUpperLimitOperator.1",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "1",
          "Value" : "1",
          "Name" : "≤"
        } ]
      }, {
        "ID" : "ad1f4a78-d2e7-47a3-86ff-f039ca5afb73",
        "LabelID" : "MomLowerLimitOperator",
        "ChildAssociations" : [ ],
        "ColumnID" : "2aa45b7f-f071-4ec8-bdf2-f970cb7f6b54",
        "Code" : "MomLowerLimitOperator",
        "Name" : "壁厚下限值比较符",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMGXTQQ.DGMOMGLSYMGXTQQ.Back.DGMOMGLHQYJCGXTQQ.DGMOMGLHQYJCGXTQQ.MomLowerLimitOperator.0",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "0",
          "Value" : "0",
          "Name" : ">"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMGXTQQ.DGMOMGLSYMGXTQQ.Back.DGMOMGLHQYJCGXTQQ.DGMOMGLHQYJCGXTQQ.MomLowerLimitOperator.1",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "1",
          "Value" : "1",
          "Name" : "≥"
        } ]
      }, {
        "ID" : "99744d2d-be6d-444f-a739-d1594fc71755",
        "LabelID" : "MomLeadTime",
        "ChildAssociations" : [ ],
        "ColumnID" : "d21e2fe0-6182-4e3b-a001-ad5272281ffc",
        "Code" : "MomLeadTime",
        "Name" : "提前期(h)",
        "MDataType" : "Integer",
        "EnableRtrim" : true
      }, {
        "ID" : "38bc3a2d-3cfa-4ec3-9358-71db5613284f",
        "LabelID" : "MomCreateEdit",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "ea9a5297-51bb-4524-a62c-b76c8e6f79cc",
          "LabelID" : "MomCreateEdit_CreatedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "aa58cd66-83f1-4654-a479-442799e3007d",
          "Code" : "MomCreateEdit_CreatedBy",
          "Name" : "创建人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "58355ced-94b5-4a4e-90a1-d185df1383b3",
          "LabelID" : "MomCreateEdit_CreatedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "0d57a835-21fa-47c5-a283-c83be8cbf5f5",
          "Code" : "MomCreateEdit_CreatedOn",
          "Name" : "创建时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "9af8c01a-5d25-4ae2-a9d3-20155c36bc3a",
          "LabelID" : "MomCreateEdit_LastChangedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "cfc97ac1-cfe3-4968-9243-5ab72f153493",
          "Code" : "MomCreateEdit_LastChangedBy",
          "Name" : "最后修改人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "a41a4d94-03a6-49da-afac-823230cbd702",
          "LabelID" : "MomCreateEdit_LastChangedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "a440741d-4cc7-4adc-a8a4-2ff56f7bd0b1",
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
          "9af8c01a-5d25-4ae2-a9d3-20155c36bc3a" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
        }, {
          "58355ced-94b5-4a4e-90a1-d185df1383b3" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
        }, {
          "a41a4d94-03a6-49da-afac-823230cbd702" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
        }, {
          "ea9a5297-51bb-4524-a62c-b76c8e6f79cc" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
        } ]
      }, {
        "ID" : "1d810cb8-35a3-47e5-85cb-3ae24441e992",
        "LabelID" : "MomDataState",
        "ChildAssociations" : [ ],
        "ColumnID" : "f83f91f7-8496-4ed4-985d-cee122a67705",
        "Code" : "MomDataState",
        "Name" : "数据状态(0:有效，1:无效)",
        "MDataType" : "Boolean",
        "Length" : 1,
        "EnableRtrim" : true
      } ],
      "RefObjectName" : "b7d0e2e1-a6b8-4d34-b211-cf988bdf148b",
      "LogicDeleteControlInfo" : {
        "EnableLogicDelete" : true,
        "LogicDeleteControlElementId" : "1d810cb8-35a3-47e5-85cb-3ae24441e992"
      },
      "ColumnGenerateID" : {
        "ColumnParameters" : [ ],
        "ElementID" : "58411723-d536-4517-9269-ed06e108cb09",
        "GenerateType" : "Guid"
      },
      "BelongModelID" : "3aebecca-3edd-4ab1-8baf-7de911281e8f"
    },
    "Variables" : {
      "ID" : "3c4c7ebb-2b69-42d5-b0ce-c68ec1fb6c9b",
      "Code" : "DGMOMGLHQYJCGXTQQVariable",
      "Name" : "接长工序提前期变量",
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