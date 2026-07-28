{
  "Header" : {
    "Code" : "DGMOMGLSYMWGGXTQQ",
    "Type" : "GSPBusinessEntity",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMGXTQQ.DGMOMGLSYMGXTQQ.Back",
    "CertId" : null,
    "Name" : "弯管工序提前期",
    "FileName" : "DGMOMGLSYMWGGXTQQ.be",
    "BizobjectID" : "67ea7515-dd9d-6934-9d9f-fa30c4fa4694",
    "Language" : null,
    "Extendable" : false,
    "ID" : "dc96c9f2-a93f-46f7-91ae-db69c62396ce",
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
      "ID" : "496526bf-e2d9-412f-9592-dc2cd6712e72",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMGXTQQ.DGMOMGLSYMGXTQQ.Back",
      "Code" : "DGMOMGLSYMWGGXTQQ.be",
      "Name" : "DGMOMGLSYMWGGXTQQ.be",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "67ea7515-dd9d-6934-9d9f-fa30c4fa4694"
    }
  } ],
  "Content" : {
    "ID" : "dc96c9f2-a93f-46f7-91ae-db69c62396ce",
    "Code" : "DGMOMGLSYMWGGXTQQ",
    "Name" : "弯管工序提前期",
    "GeneratingAssembly" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMGXTQQ.DGMOMGLSYMGXTQQ.Back",
    "IsUseNamespaceConfig" : true,
    "VersionControlInfo" : {
      "VersionControlElementId" : "79ea43c3-3195-42bf-a03d-b6cb05261ae9"
    },
    "IsSimplifyGen" : true,
    "MainObject" : {
      "ID" : "d5ee000a-df6f-47c1-ab3a-a368d4a4e66e",
      "Code" : "DGMOMGLSYMWGGXTQQ",
      "Name" : "弯管工序提前期",
      "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMGXTQQ.DGMOMGLSYMGXTQQ.Back.DGMOMGLSYMWGGXTQQ.DGMOMGLSYMWGGXTQQ",
      "ContainElements" : [ {
        "ID" : "338f14dd-44a9-4017-9527-8e018c75e221",
        "LabelID" : "ID",
        "ChildAssociations" : [ ],
        "ColumnID" : "dea09c03-4513-469d-b6fe-7c9651ce45fc",
        "Code" : "ID",
        "Name" : "主键",
        "MDataType" : "String",
        "Length" : 36,
        "IsRequire" : true,
        "EnableRtrim" : true
      }, {
        "ID" : "79ea43c3-3195-42bf-a03d-b6cb05261ae9",
        "LabelID" : "Version",
        "ChildAssociations" : [ ],
        "ColumnID" : "467e3a88-cb6e-4694-acd0-5985dacd3524",
        "Code" : "Version",
        "Name" : "版本",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "1f95158c-2666-480e-9ca0-5559819b682d",
        "LabelID" : "MomLineType",
        "ChildAssociations" : [ ],
        "ColumnID" : "a2ef732c-02fd-479a-8b65-084820af8780",
        "Code" : "MomLineType",
        "Name" : "线别",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMGXTQQ.DGMOMGLSYMGXTQQ.Back.DGMOMGLSYMWGGXTQQ.DGMOMGLSYMWGGXTQQ.MomLineType.0",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "0",
          "Value" : "0",
          "Name" : "自动线"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMGXTQQ.DGMOMGLSYMGXTQQ.Back.DGMOMGLSYMWGGXTQQ.DGMOMGLSYMWGGXTQQ.MomLineType.1",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "1",
          "Value" : "1",
          "Name" : "手工线"
        } ]
      }, {
        "ID" : "17ca34bf-7fe0-4a4d-b1b8-e43ad29d70aa",
        "LabelID" : "RNumber",
        "ChildAssociations" : [ ],
        "ColumnID" : "d3c6db75-9d54-4a73-8a1b-0019f7761d64",
        "Code" : "RNumber",
        "Name" : "R数量",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMGXTQQ.DGMOMGLSYMGXTQQ.Back.DGMOMGLSYMWGGXTQQ.DGMOMGLSYMWGGXTQQ.RNumber.0",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "0",
          "Value" : "0",
          "Name" : "单R"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMGXTQQ.DGMOMGLSYMGXTQQ.Back.DGMOMGLSYMWGGXTQQ.DGMOMGLSYMWGGXTQQ.RNumber.1",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "1",
          "Value" : "1",
          "Name" : "双R"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMGXTQQ.DGMOMGLSYMGXTQQ.Back.DGMOMGLSYMWGGXTQQ.DGMOMGLSYMWGGXTQQ.RNumber.2",
          "Index" : 2,
          "IsDefaultEnum" : false,
          "StringIndex" : "2",
          "Value" : "2",
          "Name" : "手弯"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMGXTQQ.DGMOMGLSYMGXTQQ.Back.DGMOMGLSYMWGGXTQQ.DGMOMGLSYMWGGXTQQ.RNumber.3",
          "Index" : 3,
          "IsDefaultEnum" : false,
          "StringIndex" : "3",
          "Value" : "3",
          "Name" : "挤压"
        } ]
      }, {
        "ID" : "fc5d4cee-442e-4cfc-8259-f4b5835591fb",
        "LabelID" : "MomLeadTime",
        "ChildAssociations" : [ ],
        "ColumnID" : "5b966a84-59c7-401a-8ed8-33a3fbc71f81",
        "Code" : "MomLeadTime",
        "Name" : "提前期(h)",
        "MDataType" : "Integer",
        "EnableRtrim" : true
      }, {
        "ID" : "70dd2261-21e8-472c-877b-d5b1bebc84f0",
        "LabelID" : "MomCreateEdit",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "7b6bef41-fd90-49aa-8216-dbcac4ec8653",
          "LabelID" : "MomCreateEdit_CreatedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "938be967-8a24-4161-bdd7-f0d16957bd60",
          "Code" : "MomCreateEdit_CreatedBy",
          "Name" : "创建人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "048ec0e7-67ce-4873-af2d-0cb38d1874c5",
          "LabelID" : "MomCreateEdit_CreatedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "b110dc6c-78ac-4e5f-99c5-ffc58e5c897a",
          "Code" : "MomCreateEdit_CreatedOn",
          "Name" : "创建时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "116d95b1-042d-48f8-9b8a-f632e453ce95",
          "LabelID" : "MomCreateEdit_LastChangedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "74ae970c-f77b-4ac3-a23d-afbeef1c7266",
          "Code" : "MomCreateEdit_LastChangedBy",
          "Name" : "最后修改人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "b94e473a-b1f3-411b-b5d6-89ccb3fd6fc7",
          "LabelID" : "MomCreateEdit_LastChangedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "63cb0355-0724-4449-b8ec-3c2db9b1f90f",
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
          "048ec0e7-67ce-4873-af2d-0cb38d1874c5" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
        }, {
          "7b6bef41-fd90-49aa-8216-dbcac4ec8653" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
        }, {
          "116d95b1-042d-48f8-9b8a-f632e453ce95" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
        }, {
          "b94e473a-b1f3-411b-b5d6-89ccb3fd6fc7" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
        } ]
      }, {
        "ID" : "7c652391-0eda-47da-b4ba-9b1ce2a24d4c",
        "LabelID" : "MomDataState",
        "ChildAssociations" : [ ],
        "ColumnID" : "79496500-a2d5-4f3d-a7e4-afe308f12560",
        "Code" : "MomDataState",
        "Name" : "数据状态(0:有效，1:无效)",
        "MDataType" : "Boolean",
        "Length" : 1,
        "EnableRtrim" : true
      } ],
      "RefObjectName" : "c41f327e-8d7f-4475-ae2c-b790da76e5e9",
      "LogicDeleteControlInfo" : {
        "EnableLogicDelete" : true,
        "LogicDeleteControlElementId" : "7c652391-0eda-47da-b4ba-9b1ce2a24d4c"
      },
      "ColumnGenerateID" : {
        "ColumnParameters" : [ ],
        "ElementID" : "338f14dd-44a9-4017-9527-8e018c75e221",
        "GenerateType" : "Guid"
      },
      "BelongModelID" : "dc96c9f2-a93f-46f7-91ae-db69c62396ce"
    },
    "Variables" : {
      "ID" : "d48873bb-e45d-4bcf-8d44-7da8160d21c0",
      "Code" : "DGMOMGLSYMWGGXTQQVariable",
      "Name" : "弯管工序提前期变量",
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