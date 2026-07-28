{
  "Header" : {
    "Code" : "DGMOMGLSYMRCLGXTQQ",
    "Type" : "GSPBusinessEntity",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMGXTQQ.DGMOMGLSYMGXTQQ.Back",
    "CertId" : null,
    "Name" : "热处理工序提前期",
    "FileName" : "DGMOMGLSYMRCLGXTQQ.be",
    "BizobjectID" : "67ea7515-dd9d-6934-9d9f-fa30c4fa4694",
    "Language" : null,
    "Extendable" : false,
    "ID" : "c724ef75-71e5-47a4-9e40-214712ef203c",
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
      "ID" : "65bea685-ebdc-4d50-9ecc-bb9c1f548938",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMGXTQQ.DGMOMGLSYMGXTQQ.Back",
      "Code" : "DGMOMGLSYMRCLGXTQQ.be",
      "Name" : "DGMOMGLSYMRCLGXTQQ.be",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "67ea7515-dd9d-6934-9d9f-fa30c4fa4694"
    }
  } ],
  "Content" : {
    "ID" : "c724ef75-71e5-47a4-9e40-214712ef203c",
    "Code" : "DGMOMGLSYMRCLGXTQQ",
    "Name" : "热处理工序提前期",
    "GeneratingAssembly" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMGXTQQ.DGMOMGLSYMGXTQQ.Back",
    "IsUseNamespaceConfig" : true,
    "VersionControlInfo" : {
      "VersionControlElementId" : "edcc66e9-2978-4496-b385-117b88c9c3f4"
    },
    "IsSimplifyGen" : true,
    "MainObject" : {
      "ID" : "bf209a38-1a26-4cf1-8019-dfff9b3d2c76",
      "Code" : "DGMOMGLSYMRCLGXTQQ",
      "Name" : "热处理工序提前期",
      "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMGXTQQ.DGMOMGLSYMGXTQQ.Back.DGMOMGLSYMRCLGXTQQ.DGMOMGLSYMRCLGXTQQ",
      "ContainElements" : [ {
        "ID" : "43f9cdee-1054-4208-a39b-c6ca3d60c400",
        "LabelID" : "ID",
        "ChildAssociations" : [ ],
        "ColumnID" : "bcc8bbf4-1540-48f0-ba1a-4cbc289ff6ac",
        "Code" : "ID",
        "Name" : "主键",
        "MDataType" : "String",
        "Length" : 36,
        "IsRequire" : true,
        "EnableRtrim" : true
      }, {
        "ID" : "edcc66e9-2978-4496-b385-117b88c9c3f4",
        "LabelID" : "Version",
        "ChildAssociations" : [ ],
        "ColumnID" : "12b3ce03-e1a6-49b0-b553-8626ef6b530b",
        "Code" : "Version",
        "Name" : "版本",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "54027191-8bdc-4e3f-8003-ec17e7a5e9e5",
        "LabelID" : "MomMaterialnew",
        "ChildAssociations" : [ ],
        "ColumnID" : "5811c54e-d618-40e5-bab0-0fa275747728",
        "Code" : "MomMaterialnew",
        "Name" : "材质",
        "MDataType" : "String",
        "Length" : 3600,
        "EnableRtrim" : true
      }, {
        "ID" : "e42124d3-cfbb-40f0-9ab6-b28b7cec23ef",
        "LabelID" : "MomUpperLimitWallThickness",
        "ChildAssociations" : [ ],
        "ColumnID" : "2be3c4c7-2eb1-4760-b0bd-0e300673d2a1",
        "Code" : "MomUpperLimitWallThickness",
        "Name" : "壁厚上限值",
        "MDataType" : "Decimal",
        "Length" : 18,
        "Precision" : 2,
        "EnableRtrim" : true
      }, {
        "ID" : "42a4b3ef-4a51-4a7e-8e56-05e3828bada0",
        "LabelID" : "MomLowerLimitWallThickness",
        "ChildAssociations" : [ ],
        "ColumnID" : "c1dd8945-4ab4-4512-85ef-9e3bd16b7efc",
        "Code" : "MomLowerLimitWallThickness",
        "Name" : "壁厚下限值",
        "MDataType" : "Decimal",
        "Length" : 18,
        "Precision" : 2,
        "EnableRtrim" : true
      }, {
        "ID" : "99088996-d39b-443e-8eaa-c9185443eb0d",
        "LabelID" : "MomUpperLimitOperator",
        "ChildAssociations" : [ ],
        "ColumnID" : "945ea660-8165-43a0-ad12-6e288df8f0df",
        "Code" : "MomUpperLimitOperator",
        "Name" : "壁厚上限值比较符",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMGXTQQ.DGMOMGLSYMGXTQQ.Back.DGMOMGLSYMRCLGXTQQ.DGMOMGLSYMRCLGXTQQ.MomUpperLimitOperator.0",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "0",
          "Value" : "0",
          "Name" : "<"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMGXTQQ.DGMOMGLSYMGXTQQ.Back.DGMOMGLSYMRCLGXTQQ.DGMOMGLSYMRCLGXTQQ.MomUpperLimitOperator.1",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "1",
          "Value" : "1",
          "Name" : "≤"
        } ]
      }, {
        "ID" : "73d4a7c0-00e3-4ba9-88d2-2bcfdfaa1b58",
        "LabelID" : "MomLowerLimitOperator",
        "ChildAssociations" : [ ],
        "ColumnID" : "5e1aa14e-0533-47db-b2db-85934b91e862",
        "Code" : "MomLowerLimitOperator",
        "Name" : "壁厚下限值比较符",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMGXTQQ.DGMOMGLSYMGXTQQ.Back.DGMOMGLSYMRCLGXTQQ.DGMOMGLSYMRCLGXTQQ.MomLowerLimitOperator.0",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "0",
          "Value" : "0",
          "Name" : ">"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMGXTQQ.DGMOMGLSYMGXTQQ.Back.DGMOMGLSYMRCLGXTQQ.DGMOMGLSYMRCLGXTQQ.MomLowerLimitOperator.1",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "1",
          "Value" : "1",
          "Name" : "≥"
        } ]
      }, {
        "ID" : "6f8093ea-f2bd-46b0-b559-1cccee8b6141",
        "LabelID" : "MomLeadTime",
        "ChildAssociations" : [ ],
        "ColumnID" : "16b437bd-bbda-47f5-9dbd-75eee7b02d68",
        "Code" : "MomLeadTime",
        "Name" : "提前期(h)",
        "MDataType" : "Integer",
        "EnableRtrim" : true
      }, {
        "ID" : "eb62c318-75aa-48e1-936a-f2b71eef04e8",
        "LabelID" : "MomCreateEdit",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "3fe4af94-c472-48e4-afd9-03e10b6dfb5d",
          "LabelID" : "MomCreateEdit_CreatedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "11b60b07-5bdd-44d6-a9a6-1225262ddf94",
          "Code" : "MomCreateEdit_CreatedBy",
          "Name" : "创建人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "b24d9424-4e82-4403-ace1-835ffc7fcf8b",
          "LabelID" : "MomCreateEdit_CreatedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "32cababe-eb88-4c9c-a911-014dcf44af8f",
          "Code" : "MomCreateEdit_CreatedOn",
          "Name" : "创建时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "c39ea286-d4f0-404b-b77d-e2452df0ff4d",
          "LabelID" : "MomCreateEdit_LastChangedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "4e24e182-a6c8-4823-8594-873c4e42c218",
          "Code" : "MomCreateEdit_LastChangedBy",
          "Name" : "最后修改人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "40905eab-64cc-44b9-8137-2ffcc7604dc2",
          "LabelID" : "MomCreateEdit_LastChangedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "8f3bba97-97f9-40ac-881b-5f4571eeab2d",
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
          "b24d9424-4e82-4403-ace1-835ffc7fcf8b" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
        }, {
          "40905eab-64cc-44b9-8137-2ffcc7604dc2" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
        }, {
          "3fe4af94-c472-48e4-afd9-03e10b6dfb5d" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
        }, {
          "c39ea286-d4f0-404b-b77d-e2452df0ff4d" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
        } ]
      }, {
        "ID" : "412e7703-847f-4977-ab69-55a654c2db43",
        "LabelID" : "MomDataState",
        "ChildAssociations" : [ ],
        "ColumnID" : "b4a4aaa7-fba3-43b0-9677-9f706345f90b",
        "Code" : "MomDataState",
        "Name" : "数据状态(0:有效，1:无效)",
        "MDataType" : "Boolean",
        "Length" : 1,
        "EnableRtrim" : true
      } ],
      "RefObjectName" : "f822de1f-b65a-44a3-83a4-5b66eb603a44",
      "LogicDeleteControlInfo" : {
        "EnableLogicDelete" : true,
        "LogicDeleteControlElementId" : "412e7703-847f-4977-ab69-55a654c2db43"
      },
      "ColumnGenerateID" : {
        "ColumnParameters" : [ ],
        "ElementID" : "43f9cdee-1054-4208-a39b-c6ca3d60c400",
        "GenerateType" : "Guid"
      },
      "BelongModelID" : "c724ef75-71e5-47a4-9e40-214712ef203c"
    },
    "Variables" : {
      "ID" : "0b7d9c85-089a-4383-9581-12a6d17e54da",
      "Code" : "DGMOMGLSYMRCLGXTQQVariable",
      "Name" : "热处理工序提前期变量",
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