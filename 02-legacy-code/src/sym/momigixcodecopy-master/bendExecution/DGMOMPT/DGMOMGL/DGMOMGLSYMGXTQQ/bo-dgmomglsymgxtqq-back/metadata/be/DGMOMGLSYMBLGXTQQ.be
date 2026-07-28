{
  "Header" : {
    "Code" : "DGMOMGLSYMBLGXTQQ",
    "Type" : "GSPBusinessEntity",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMGXTQQ.DGMOMGLSYMGXTQQ.Back",
    "CertId" : null,
    "Name" : "备料工序提前期",
    "FileName" : "DGMOMGLSYMBLGXTQQ.be",
    "BizobjectID" : "8f60ed2b-b6de-2b41-af1f-d403423007e5",
    "Language" : null,
    "Extendable" : false,
    "ID" : "c3447bfb-7292-4805-8045-22cc8fedfb76",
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
      "ID" : "7acdd8d7-f690-4984-8e2a-4a528240abd4",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMGXTQQ.DGMOMGLSYMGXTQQ.Back",
      "Code" : "DGMOMGLSYMBLGXTQQ.be",
      "Name" : "DGMOMGLSYMBLGXTQQ.be",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "8f60ed2b-b6de-2b41-af1f-d403423007e5"
    }
  } ],
  "Content" : {
    "ID" : "c3447bfb-7292-4805-8045-22cc8fedfb76",
    "Code" : "DGMOMGLSYMBLGXTQQ",
    "Name" : "备料工序提前期",
    "GeneratingAssembly" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMGXTQQ.DGMOMGLSYMGXTQQ.Back",
    "IsUseNamespaceConfig" : true,
    "VersionControlInfo" : {
      "VersionControlElementId" : "d62f2b96-7b43-41c3-be6f-eafe9cc382e8"
    },
    "IsSimplifyGen" : true,
    "MainObject" : {
      "ID" : "abab1f49-f77c-4f81-946a-570a4086c140",
      "Code" : "DGMOMGLSYMBLGXTQQ",
      "Name" : "备料工序提前期",
      "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMGXTQQ.DGMOMGLSYMGXTQQ.Back.DGMOMGLSYMBLGXTQQ.DGMOMGLSYMBLGXTQQ",
      "ContainElements" : [ {
        "ID" : "a2647039-71d6-4831-9c02-12fd09a1f1d2",
        "LabelID" : "ID",
        "ChildAssociations" : [ ],
        "ColumnID" : "f624cfb1-9ad6-4929-b096-9f374ecd0ac2",
        "Code" : "ID",
        "Name" : "主键",
        "MDataType" : "String",
        "Length" : 36,
        "IsRequire" : true,
        "EnableRtrim" : true
      }, {
        "ID" : "d62f2b96-7b43-41c3-be6f-eafe9cc382e8",
        "LabelID" : "Version",
        "ChildAssociations" : [ ],
        "ColumnID" : "33b55712-4b4c-49dd-89de-6c7f4f6407a6",
        "Code" : "Version",
        "Name" : "版本",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "de346ab8-9b4a-4078-b1f5-160d00657693",
        "LabelID" : "MomLineType",
        "ChildAssociations" : [ ],
        "ColumnID" : "c0b8aaa8-4384-4c81-a0cf-c95577fde731",
        "Code" : "MomLineType",
        "Name" : "线别",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMGXTQQ.DGMOMGLSYMGXTQQ.Back.DGMOMGLSYMBLGXTQQ.DGMOMGLSYMBLGXTQQ.MomLineType.0",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "0",
          "Value" : "0",
          "Name" : "自动线"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMGXTQQ.DGMOMGLSYMGXTQQ.Back.DGMOMGLSYMBLGXTQQ.DGMOMGLSYMBLGXTQQ.MomLineType.1",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "1",
          "Value" : "1",
          "Name" : "手工线"
        } ]
      }, {
        "ID" : "3ef2ba6c-dab4-480a-874c-5e9562f072af",
        "LabelID" : "MomMaterialnew",
        "ChildAssociations" : [ ],
        "ColumnID" : "9bdfd0da-2d29-4ee0-bdab-2ba16cdac50e",
        "Code" : "MomMaterialnew",
        "Name" : "材质",
        "MDataType" : "String",
        "Length" : 3600,
        "EnableRtrim" : true
      }, {
        "ID" : "b55ca247-b22a-4bec-a701-b9e79cf78ad9",
        "LabelID" : "MomUpperLimitWallThickness",
        "ChildAssociations" : [ ],
        "ColumnID" : "413c8896-a736-4534-a0e9-7a58fcfc54e9",
        "Code" : "MomUpperLimitWallThickness",
        "Name" : "壁厚上限值",
        "MDataType" : "Decimal",
        "Length" : 18,
        "Precision" : 2,
        "EnableRtrim" : true
      }, {
        "ID" : "0a378298-d902-4299-b3e0-5015c2d498aa",
        "LabelID" : "MomLowerLimitWallThickness",
        "ChildAssociations" : [ ],
        "ColumnID" : "f2054c52-03a1-4a97-b56b-3e43b3b61300",
        "Code" : "MomLowerLimitWallThickness",
        "Name" : "壁厚下限值",
        "MDataType" : "Decimal",
        "Length" : 18,
        "Precision" : 2,
        "EnableRtrim" : true
      }, {
        "ID" : "ece795d2-d88f-4931-9b41-ea39ab3de4ee",
        "LabelID" : "MomUpperLimitOperator",
        "ChildAssociations" : [ ],
        "ColumnID" : "c1d7bc80-0da2-4a83-8112-3bebf7501fc2",
        "Code" : "MomUpperLimitOperator",
        "Name" : "壁厚上限值比较符",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMGXTQQ.DGMOMGLSYMGXTQQ.Back.DGMOMGLSYMBLGXTQQ.DGMOMGLSYMBLGXTQQ.MomUpperLimitOperator.0",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "0",
          "Value" : "0",
          "Name" : "<"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMGXTQQ.DGMOMGLSYMGXTQQ.Back.DGMOMGLSYMBLGXTQQ.DGMOMGLSYMBLGXTQQ.MomUpperLimitOperator.1",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "1",
          "Value" : "1",
          "Name" : "≤"
        } ]
      }, {
        "ID" : "99bbc66c-8ce9-40d0-8c1b-838d53a68c3b",
        "LabelID" : "MomLowerLimitOperator",
        "ChildAssociations" : [ ],
        "ColumnID" : "011da1ae-6796-40b0-91db-ad8b09c5e79c",
        "Code" : "MomLowerLimitOperator",
        "Name" : "壁厚下限值比较符",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMGXTQQ.DGMOMGLSYMGXTQQ.Back.DGMOMGLSYMBLGXTQQ.DGMOMGLSYMBLGXTQQ.MomLowerLimitOperator.0",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "0",
          "Value" : "0",
          "Name" : ">"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMGXTQQ.DGMOMGLSYMGXTQQ.Back.DGMOMGLSYMBLGXTQQ.DGMOMGLSYMBLGXTQQ.MomLowerLimitOperator.1",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "1",
          "Value" : "1",
          "Name" : "≥"
        } ]
      }, {
        "ID" : "421b8448-8ca5-40ea-a281-8b4d017777af",
        "LabelID" : "MomLeadTime",
        "ChildAssociations" : [ ],
        "ColumnID" : "b3d795f8-b268-41a9-9b78-5fd877f280d9",
        "Code" : "MomLeadTime",
        "Name" : "提前期(h)",
        "MDataType" : "Integer",
        "EnableRtrim" : true
      }, {
        "ID" : "e7f00ac9-75e4-486f-ad88-9f4d8d8771b6",
        "LabelID" : "MomCreateEdit",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "d362ab1a-12ad-40c5-b8d4-1b4eb859e533",
          "LabelID" : "MomCreateEdit_CreatedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "acc0e5f2-ea17-4349-be07-8efbae5713bd",
          "Code" : "MomCreateEdit_CreatedBy",
          "Name" : "创建人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "dafbf52e-b6b2-42dd-934d-b5ad2bcb747b",
          "LabelID" : "MomCreateEdit_CreatedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "1a0074f4-4e21-41f5-b3af-637848d90ae1",
          "Code" : "MomCreateEdit_CreatedOn",
          "Name" : "创建时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "dbf65929-c886-415a-969c-a9b99f540c97",
          "LabelID" : "MomCreateEdit_LastChangedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "53821e11-8758-411b-837b-864d1f6bde63",
          "Code" : "MomCreateEdit_LastChangedBy",
          "Name" : "最后修改人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "39cda917-6eed-4817-abc8-fab4c137c73d",
          "LabelID" : "MomCreateEdit_LastChangedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "f7a5d34e-8a81-455f-b07e-3cf02312f25a",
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
          "39cda917-6eed-4817-abc8-fab4c137c73d" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
        }, {
          "dbf65929-c886-415a-969c-a9b99f540c97" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
        }, {
          "dafbf52e-b6b2-42dd-934d-b5ad2bcb747b" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
        }, {
          "d362ab1a-12ad-40c5-b8d4-1b4eb859e533" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
        } ]
      }, {
        "ID" : "011f31dc-6ff1-49f9-8db4-995b70a6f166",
        "LabelID" : "MomDataState",
        "ChildAssociations" : [ ],
        "ColumnID" : "c94e3d04-acf9-4680-b92b-068010228d59",
        "Code" : "MomDataState",
        "Name" : "数据状态(0:有效，1:无效)",
        "MDataType" : "Boolean",
        "Length" : 1,
        "EnableRtrim" : true
      } ],
      "RefObjectName" : "7ea42acd-e9b1-4603-8167-f4007ab87ad2",
      "LogicDeleteControlInfo" : {
        "EnableLogicDelete" : true,
        "LogicDeleteControlElementId" : "011f31dc-6ff1-49f9-8db4-995b70a6f166"
      },
      "ColumnGenerateID" : {
        "ColumnParameters" : [ ],
        "ElementID" : "a2647039-71d6-4831-9c02-12fd09a1f1d2",
        "GenerateType" : "Guid"
      },
      "BelongModelID" : "c3447bfb-7292-4805-8045-22cc8fedfb76"
    },
    "Variables" : {
      "ID" : "d5adfab4-0b58-4965-a8a4-f38499a08148",
      "Code" : "DGMOMGLSYMBLGXTQQVariable",
      "Name" : "备料工序提前期变量",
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