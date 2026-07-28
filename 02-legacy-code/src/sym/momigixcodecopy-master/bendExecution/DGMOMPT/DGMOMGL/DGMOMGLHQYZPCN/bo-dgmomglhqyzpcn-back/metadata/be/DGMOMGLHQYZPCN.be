{
  "Header" : {
    "Code" : "DGMOMGLHQYZPCN",
    "Type" : "GSPBusinessEntity",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYZPCN.DGMOMGLHQYZPCN.Back",
    "CertId" : null,
    "Name" : "装配产能",
    "FileName" : "DGMOMGLHQYZPCN.be",
    "BizobjectID" : "5102982f-8d62-d7ff-9bdf-d919f2b58263",
    "Language" : null,
    "Extendable" : false,
    "ID" : "10d95a10-1001-42f0-83d0-a5a52db63477",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "99edeb66-ef06-4aae-90a1-705d256a2522",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYZPCN.DGMOMGLHQYZPCN.Back",
      "Code" : "DGMOMGLHQYZPCNPushingDataMgrActionController",
      "Name" : "DGMOMGLHQYZPCNPushingDataMgrActionController",
      "Type" : "BEMgrComponent",
      "BizobjectID" : "5102982f-8d62-d7ff-9bdf-d919f2b58263"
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
      "ID" : "d2f4de09-6a68-4145-bf77-01f186c58471",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYZPCN.DGMOMGLHQYZPCN.Back",
      "Code" : "DGMOMGLHQYZPCN.be",
      "Name" : "DGMOMGLHQYZPCN.be",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "5102982f-8d62-d7ff-9bdf-d919f2b58263"
    }
  } ],
  "Content" : {
    "ID" : "10d95a10-1001-42f0-83d0-a5a52db63477",
    "Code" : "DGMOMGLHQYZPCN",
    "Name" : "装配产能",
    "GeneratingAssembly" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYZPCN.DGMOMGLHQYZPCN.Back",
    "IsUseNamespaceConfig" : true,
    "VersionControlInfo" : {
      "VersionControlElementId" : "96afdb51-a715-45e6-8ee7-152d088bea53"
    },
    "IsSimplifyGen" : true,
    "MainObject" : {
      "ID" : "9481718a-9827-44fd-8a8c-d121b445f883",
      "Code" : "DGMOMGLHQYZPCN",
      "Name" : "装配产能",
      "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYZPCN.DGMOMGLHQYZPCN.Back.DGMOMGLHQYZPCN.DGMOMGLHQYZPCN",
      "ContainElements" : [ {
        "ID" : "cd7b1c2e-df7a-4456-93ce-27727a9f4da4",
        "LabelID" : "ID",
        "ChildAssociations" : [ ],
        "ColumnID" : "67710a22-ae00-4e19-ba64-e745283c5cc2",
        "Code" : "ID",
        "Name" : "主键",
        "MDataType" : "String",
        "Length" : 36,
        "IsRequire" : true,
        "EnableRtrim" : true
      }, {
        "ID" : "96afdb51-a715-45e6-8ee7-152d088bea53",
        "LabelID" : "Version",
        "ChildAssociations" : [ ],
        "ColumnID" : "275c4af0-4063-4b61-8dc0-4854d8aae85a",
        "Code" : "Version",
        "Name" : "版本",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "29dd5b6e-f843-44df-89a3-c0a1adf34b8d",
        "LabelID" : "MomLowerLimitTurns",
        "ChildAssociations" : [ ],
        "ColumnID" : "41df1d98-006f-46ec-b15d-29b4a5db8282",
        "Code" : "MomLowerLimitTurns",
        "Name" : "圈数下限值",
        "MDataType" : "Integer",
        "EnableRtrim" : true,
        "IsDefaultNull" : true
      }, {
        "ID" : "d831d7a5-f8b9-4821-b047-5dc889d2763a",
        "LabelID" : "MomLowerLimitOperator",
        "ChildAssociations" : [ ],
        "ColumnID" : "2d3c8012-5580-40ef-a928-6faa8982ea59",
        "Code" : "MomLowerLimitOperator",
        "Name" : "下限值比较符",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYZPCN.DGMOMGLHQYZPCN.Back.DGMOMGLHQYZPCN.DGMOMGLHQYZPCN.MomLowerLimitOperator.0",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "0",
          "Value" : "0",
          "Name" : "＞"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYZPCN.DGMOMGLHQYZPCN.Back.DGMOMGLHQYZPCN.DGMOMGLHQYZPCN.MomLowerLimitOperator.1",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "1",
          "Value" : "1",
          "Name" : "≥"
        } ],
        "IsDefaultNull" : true
      }, {
        "ID" : "f1d1f8ef-2b55-4f03-b22e-d5d35d307247",
        "LabelID" : "MomUpperLimitTurns",
        "ChildAssociations" : [ ],
        "ColumnID" : "ad8d75b9-a072-4cec-9251-5f43e157b22c",
        "Code" : "MomUpperLimitTurns",
        "Name" : "圈数上限值",
        "MDataType" : "Integer",
        "EnableRtrim" : true,
        "IsDefaultNull" : true
      }, {
        "ID" : "bcdf794d-fb2a-46aa-90f6-fffa6b235d99",
        "LabelID" : "MomUpperLimitOperator",
        "ChildAssociations" : [ ],
        "ColumnID" : "6aaed6e4-0811-4915-9602-afec2a05a313",
        "Code" : "MomUpperLimitOperator",
        "Name" : "上限值比较符",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYZPCN.DGMOMGLHQYZPCN.Back.DGMOMGLHQYZPCN.DGMOMGLHQYZPCN.MomUpperLimitOperator.0",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "0",
          "Value" : "0",
          "Name" : "＜"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYZPCN.DGMOMGLHQYZPCN.Back.DGMOMGLHQYZPCN.DGMOMGLHQYZPCN.MomUpperLimitOperator.1",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "1",
          "Value" : "1",
          "Name" : "≤"
        } ],
        "IsDefaultNull" : true
      }, {
        "ID" : "8afa930f-efef-4e47-a24f-4495b7fa2e0b",
        "LabelID" : "MomWeldingScreensNumber",
        "ChildAssociations" : [ ],
        "ColumnID" : "e808b376-6365-4f68-baf7-27d1db7eb34b",
        "Code" : "MomWeldingScreensNumber",
        "Name" : "7跨装焊屏数",
        "MDataType" : "Integer",
        "EnableRtrim" : true
      }, {
        "ID" : "c05b221d-9e9f-4f9f-92af-9836abc035cf",
        "LabelID" : "MomSingleScreenTime",
        "ChildAssociations" : [ ],
        "ColumnID" : "e6a189ae-cfa8-4df0-a10c-648a9b6181e6",
        "Code" : "MomSingleScreenTime",
        "Name" : "单屏组装时间",
        "MDataType" : "Integer",
        "EnableRtrim" : true
      }, {
        "ID" : "1576a6b5-44dc-422a-9219-e4c2284e46bb",
        "LabelID" : "MomDataState",
        "ChildAssociations" : [ ],
        "ColumnID" : "6c8ec85a-6679-4f28-aa1c-9624ed834408",
        "Code" : "MomDataState",
        "Name" : "数据状态",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "da0053a5-1ac2-4e86-b110-de36c0cdc6fe",
        "LabelID" : "MomCreateEdit",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "ae38105a-d4ee-441d-a617-92cebfd9cd62",
          "LabelID" : "MomCreateEdit_CreatedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "a6f4b695-baa5-4c9b-9669-c4579b3b6d9d",
          "Code" : "MomCreateEdit_CreatedBy",
          "Name" : "创建人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "92c273f3-112f-427e-b72a-dc97ce5be7e8",
          "LabelID" : "MomCreateEdit_CreatedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "80718d80-9294-40d2-a248-ea7f14621009",
          "Code" : "MomCreateEdit_CreatedOn",
          "Name" : "创建时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "e6891a48-adb1-4fe5-8fde-d057f8383d7c",
          "LabelID" : "MomCreateEdit_LastChangedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "9a8840c6-2308-452e-b4e6-4590de51d999",
          "Code" : "MomCreateEdit_LastChangedBy",
          "Name" : "最后修改人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "cc8797e5-1413-4783-b6b3-8ded9bf2e58e",
          "LabelID" : "MomCreateEdit_LastChangedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "cefba52a-5ac0-4032-8adf-f477e1bc2b64",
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
          "e6891a48-adb1-4fe5-8fde-d057f8383d7c" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
        }, {
          "92c273f3-112f-427e-b72a-dc97ce5be7e8" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
        }, {
          "cc8797e5-1413-4783-b6b3-8ded9bf2e58e" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
        }, {
          "ae38105a-d4ee-441d-a617-92cebfd9cd62" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
        } ]
      }, {
        "ID" : "82f7b3ba-1471-4b8c-a52c-6b798751079c",
        "LabelID" : "MomLineType",
        "ChildAssociations" : [ ],
        "ColumnID" : "2acc566c-d88e-4b49-80e0-70630edf9aa1",
        "Code" : "MomLineType",
        "Name" : "线别",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYZPCN.DGMOMGLHQYZPCN.Back.DGMOMGLHQYZPCN.DGMOMGLHQYZPCN.MomLineType.0",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "0",
          "Value" : "0",
          "Name" : "自动线"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYZPCN.DGMOMGLHQYZPCN.Back.DGMOMGLHQYZPCN.DGMOMGLHQYZPCN.MomLineType.1",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "1",
          "Value" : "1",
          "Name" : "手工线"
        } ],
        "IsDefaultNull" : true
      } ],
      "RefObjectName" : "6b1a6187-3e38-425a-875b-a6a81129fea2",
      "ColumnGenerateID" : {
        "ColumnParameters" : [ ],
        "ElementID" : "cd7b1c2e-df7a-4456-93ce-27727a9f4da4",
        "GenerateType" : "Guid"
      },
      "BelongModelID" : "10d95a10-1001-42f0-83d0-a5a52db63477"
    },
    "Variables" : {
      "ID" : "dd88c2b9-e73a-4611-a815-30f746b5614e",
      "Code" : "DGMOMGLHQYZPCNVariable",
      "Name" : "装配产能变量",
      "I18nResourceInfoPrefix" : ""
    },
    "BizMgrActions" : [ {
      "ID" : "f1a11d47-f60c-480f-adfc-a41fa6361d34",
      "Code" : "PushingData",
      "Name" : "推送数据",
      "ComponentId" : "99edeb66-ef06-4aae-90a1-705d256a2522",
      "ComponentName" : "DGMOMGLHQYZPCNPushingDataMgrActionController",
      "ReturnValue" : {
        "ID" : "5a5a970e-05bd-4f26-a6ef-ce9e31e73e2f",
        "ParameterType" : 7,
        "Assembly" : "mscorlib.dll",
        "ClassName" : "Void",
        "JavaClassName" : "void",
        "Mode" : 1,
        "IsVoidReturnType" : true
      }
    } ],
    "ComponentAssemblyName" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYZPCN.DGMOMGLHQYZPCN.Back"
  },
  "ExtendRule" : null,
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYZPCN/bo-dgmomglhqyzpcn-back/metadata/be",
  "ExtendProperty" : "{\"enableEntryBills\":false}",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}