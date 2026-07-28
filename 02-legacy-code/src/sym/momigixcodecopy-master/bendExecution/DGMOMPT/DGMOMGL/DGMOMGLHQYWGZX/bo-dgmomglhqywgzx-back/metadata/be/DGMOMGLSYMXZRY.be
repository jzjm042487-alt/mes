{
  "Header" : {
    "Code" : "DGMOMGLSYMXZRY",
    "Type" : "GSPBusinessEntity",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back",
    "CertId" : null,
    "Name" : "报工协作人员",
    "FileName" : "DGMOMGLSYMXZRY.be",
    "BizobjectID" : "b8480bfb-4ebb-acd3-87e3-547a1fcb44de",
    "Language" : null,
    "Extendable" : false,
    "ID" : "66f3b28a-88df-4dd7-9646-d1726cd9f8ac",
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
      "ID" : "6a3655f4-8008-4352-be40-86dccf1217b8",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back",
      "Code" : "DGMOMGLSYMXZRY.be",
      "Name" : "DGMOMGLSYMXZRY.be",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "b8480bfb-4ebb-acd3-87e3-547a1fcb44de"
    }
  } ],
  "Content" : {
    "ID" : "66f3b28a-88df-4dd7-9646-d1726cd9f8ac",
    "Code" : "DGMOMGLSYMXZRY",
    "Name" : "报工协作人员",
    "GeneratingAssembly" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back",
    "IsUseNamespaceConfig" : true,
    "VersionControlInfo" : {
      "VersionControlElementId" : "b452afe1-4b25-4f79-8357-5fb8ebcc9d56"
    },
    "IsSimplifyGen" : true,
    "MainObject" : {
      "ID" : "824dc99c-f7e1-409e-a118-57e6be1b87cb",
      "Code" : "DGMOMGLSYMXZRY",
      "Name" : "报工协作人员",
      "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMXZRY.DGMOMGLSYMXZRY",
      "ContainElements" : [ {
        "ID" : "cd40950a-ebc0-4446-88a0-ec3a7ca86eef",
        "LabelID" : "ID",
        "ChildAssociations" : [ ],
        "ColumnID" : "2c4abd39-0700-4650-89c7-75faf56231b0",
        "Code" : "ID",
        "Name" : "主键",
        "MDataType" : "String",
        "Length" : 36,
        "IsRequire" : true,
        "EnableRtrim" : true
      }, {
        "ID" : "b452afe1-4b25-4f79-8357-5fb8ebcc9d56",
        "LabelID" : "Version",
        "ChildAssociations" : [ ],
        "ColumnID" : "b446cc9d-6cfd-4896-b0dd-5897279f231c",
        "Code" : "Version",
        "Name" : "版本",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "7f6aad78-d73c-40c8-9eaa-9a1ae699e84c",
        "LabelID" : "MomCreateEdit",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "f7cd1145-bf9b-4422-b12c-a79185e75eda",
          "LabelID" : "MomCreateEdit_CreatedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "590aa5ba-a48f-46dd-847e-02ca88d80981",
          "Code" : "MomCreateEdit_CreatedBy",
          "Name" : "创建人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "3a7f98c4-a3c0-4565-8174-2e37dd9e29fc",
          "LabelID" : "MomCreateEdit_CreatedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "6f97f8e6-afe8-4054-aacb-827f085335ad",
          "Code" : "MomCreateEdit_CreatedOn",
          "Name" : "创建时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "9a67d790-bdf3-42f1-b371-8018563876bb",
          "LabelID" : "MomCreateEdit_LastChangedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "55e9ddab-566f-4f87-a95b-a155039d1b17",
          "Code" : "MomCreateEdit_LastChangedBy",
          "Name" : "最后修改人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "4613ee9d-eade-423f-8b2c-f2b132ed09dd",
          "LabelID" : "MomCreateEdit_LastChangedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "59d6adac-9f7f-416f-bf4e-4b9adb793b52",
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
          "f7cd1145-bf9b-4422-b12c-a79185e75eda" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
        }, {
          "3a7f98c4-a3c0-4565-8174-2e37dd9e29fc" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
        }, {
          "9a67d790-bdf3-42f1-b371-8018563876bb" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
        }, {
          "4613ee9d-eade-423f-8b2c-f2b132ed09dd" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
        } ]
      }, {
        "ID" : "9293626c-27d8-4860-9d02-351b32d1860c",
        "LabelID" : "MomDataState",
        "ChildAssociations" : [ ],
        "ColumnID" : "f206892f-b980-4dee-8668-e1fd0390d661",
        "Code" : "MomDataState",
        "Name" : "数据状态(0:有效，1:无效)",
        "MDataType" : "Boolean",
        "Length" : 1,
        "EnableRtrim" : true
      }, {
        "ID" : "63c03dc4-ed76-4045-9f12-ade973b63a29",
        "LabelID" : "MomCollaboratorId",
        "ChildAssociations" : [ ],
        "ColumnID" : "c3cd46f2-3bf3-4351-beae-68a8fb96d4a9",
        "Code" : "MomCollaboratorId",
        "Name" : "协作人员Id",
        "MDataType" : "String",
        "Length" : 1000,
        "EnableRtrim" : true
      }, {
        "ID" : "7c964660-1f4a-4336-a4ed-892eb643ee7d",
        "LabelID" : "MomCollaborator",
        "ChildAssociations" : [ ],
        "ColumnID" : "855fc972-79d1-4fa7-bbb0-618e2a36a023",
        "Code" : "MomCollaborator",
        "Name" : "协作人员名称",
        "MDataType" : "String",
        "Length" : 1000,
        "EnableRtrim" : true
      }, {
        "ID" : "a396464a-8d19-4543-b68a-9786ac398c02",
        "LabelID" : "MomLoginPersonId",
        "ChildAssociations" : [ ],
        "ColumnID" : "b1e4cfdf-77ed-4143-8351-7d7b4e8d696b",
        "Code" : "MomLoginPersonId",
        "Name" : "登录人Id",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "ded8f92b-01af-4201-beb2-de2557a50c08",
        "LabelID" : "MomLoginPerson",
        "ChildAssociations" : [ ],
        "ColumnID" : "1b2ee7d0-a126-4418-9286-562586e0871d",
        "Code" : "MomLoginPerson",
        "Name" : "登录人",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "98ecfc76-ca0f-49af-a023-f63243d89781",
        "LabelID" : "MomTeamGroupNames",
        "ChildAssociations" : [ ],
        "ColumnID" : "73544d6b-7884-4dc7-8109-5d5945d2d0e4",
        "Code" : "MomTeamGroupNames",
        "Name" : "班组名称（协作人员的）",
        "MDataType" : "String",
        "Length" : 1000,
        "EnableRtrim" : true
      }, {
        "ID" : "62245c11-8c43-4030-9dca-32fecdafe0d8",
        "LabelID" : "MomTeamGroupIds",
        "ChildAssociations" : [ ],
        "ColumnID" : "b0108766-530e-4f37-ad21-b11c6af5bd4f",
        "Code" : "MomTeamGroupIds",
        "Name" : "班组ids",
        "MDataType" : "String",
        "Length" : 1000,
        "EnableRtrim" : true
      } ],
      "RefObjectName" : "691ac516-a494-403f-a606-fbe0719e58d1",
      "LogicDeleteControlInfo" : {
        "EnableLogicDelete" : true,
        "LogicDeleteControlElementId" : "9293626c-27d8-4860-9d02-351b32d1860c"
      },
      "ColumnGenerateID" : {
        "ColumnParameters" : [ ],
        "ElementID" : "cd40950a-ebc0-4446-88a0-ec3a7ca86eef",
        "GenerateType" : "Guid"
      },
      "BelongModelID" : "66f3b28a-88df-4dd7-9646-d1726cd9f8ac"
    },
    "Variables" : {
      "ID" : "7163277b-149e-4935-9e56-06da899b4fe5",
      "Code" : "DGMOMGLSYMXZRYVariable",
      "Name" : "报工协作人员变量",
      "I18nResourceInfoPrefix" : ""
    },
    "ComponentAssemblyName" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back"
  },
  "ExtendRule" : null,
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYWGZX/bo-dgmomglhqywgzx-back/metadata/be",
  "ExtendProperty" : "{\"enableEntryBills\":false}",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}