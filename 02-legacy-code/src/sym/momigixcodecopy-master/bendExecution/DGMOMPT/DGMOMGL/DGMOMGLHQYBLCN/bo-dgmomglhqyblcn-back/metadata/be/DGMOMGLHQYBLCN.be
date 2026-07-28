{
  "Header" : {
    "Code" : "DGMOMGLHQYBLCN",
    "Type" : "GSPBusinessEntity",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYBLCN.DGMOMGLHQYBLCN.Back",
    "CertId" : null,
    "Name" : "备料产能",
    "FileName" : "DGMOMGLHQYBLCN.be",
    "BizobjectID" : "3d49f822-2753-2804-9f51-8ed4389c26cd",
    "Language" : null,
    "Extendable" : false,
    "ID" : "9287ff72-13c3-4859-9038-78695c4492c7",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "db02c8d0-3c66-4cc4-97d1-b5fa17f84a1b",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYBLCN.DGMOMGLHQYBLCN.Back",
      "Code" : "DGMOMGLHQYBLCNPushingDataMgrActionController",
      "Name" : "DGMOMGLHQYBLCNPushingDataMgrActionController",
      "Type" : "BEMgrComponent",
      "BizobjectID" : "3d49f822-2753-2804-9f51-8ed4389c26cd"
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
      "ID" : "35043187-b5e0-4b9b-b758-70b7e42080c2",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYBLCN.DGMOMGLHQYBLCN.Back",
      "Code" : "DGMOMGLHQYBLCN.be",
      "Name" : "DGMOMGLHQYBLCN.be",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "3d49f822-2753-2804-9f51-8ed4389c26cd"
    }
  } ],
  "Content" : {
    "ID" : "9287ff72-13c3-4859-9038-78695c4492c7",
    "Code" : "DGMOMGLHQYBLCN",
    "Name" : "备料产能",
    "GeneratingAssembly" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYBLCN.DGMOMGLHQYBLCN.Back",
    "IsUseNamespaceConfig" : true,
    "VersionControlInfo" : {
      "VersionControlElementId" : "27b6a1ba-bbde-4c9d-b05f-4f30ce2764c6"
    },
    "IsSimplifyGen" : true,
    "MainObject" : {
      "ID" : "4a7a5017-94de-4e1f-b0c5-f7972b0584a3",
      "Code" : "DGMOMGLHQYBLCN",
      "Name" : "备料产能",
      "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYBLCN.DGMOMGLHQYBLCN.Back.DGMOMGLHQYBLCN.DGMOMGLHQYBLCN",
      "ContainElements" : [ {
        "ID" : "e3ed7dac-7b89-408f-88c2-623914052fa1",
        "LabelID" : "ID",
        "ChildAssociations" : [ ],
        "ColumnID" : "309f98cc-4a71-4f83-9a45-11af6a4a07ad",
        "Code" : "ID",
        "Name" : "主键",
        "MDataType" : "String",
        "Length" : 36,
        "IsRequire" : true,
        "EnableRtrim" : true
      }, {
        "ID" : "27b6a1ba-bbde-4c9d-b05f-4f30ce2764c6",
        "LabelID" : "Version",
        "ChildAssociations" : [ ],
        "ColumnID" : "57c2596b-e3ff-4eab-ba4c-2c695ebd6fe3",
        "Code" : "Version",
        "Name" : "版本",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "5e5b4f06-d613-488a-8591-4b3f00a1985b",
        "LabelID" : "MomMaterial",
        "ChildAssociations" : [ ],
        "ColumnID" : "c7d4b547-3fe0-4fb3-9a77-96fdab8fa8de",
        "Code" : "MomMaterial",
        "Name" : "材质(已弃用)",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYBLCN.DGMOMGLHQYBLCN.Back.DGMOMGLHQYBLCN.DGMOMGLHQYBLCN.MomMaterial.SA-213TP310HCbN",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "SA-213TP310HCbN",
          "Value" : "SA-213TP310HCbN",
          "Name" : "SA-213TP310HCbN"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYBLCN.DGMOMGLHQYBLCN.Back.DGMOMGLHQYBLCN.DGMOMGLHQYBLCN.MomMaterial.SA-213TP347H",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "SA-213TP347H",
          "Value" : "SA-213TP347H",
          "Name" : "SA-213TP347H"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYBLCN.DGMOMGLHQYBLCN.Back.DGMOMGLHQYBLCN.DGMOMGLHQYBLCN.MomMaterial.SA-213S30432",
          "Index" : 2,
          "IsDefaultEnum" : false,
          "StringIndex" : "SA-213S30432",
          "Value" : "SA-213S30432",
          "Name" : "SA-213S30432"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYBLCN.DGMOMGLHQYBLCN.Back.DGMOMGLHQYBLCN.DGMOMGLHQYBLCN.MomMaterial.SA-213TP304HFG",
          "Index" : 3,
          "IsDefaultEnum" : false,
          "StringIndex" : "SA-213TP304HFG",
          "Value" : "SA-213TP304HFG",
          "Name" : "SA-213TP304HFG"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYBLCN.DGMOMGLHQYBLCN.Back.DGMOMGLHQYBLCN.DGMOMGLHQYBLCN.MomMaterial.SA-213T91",
          "Index" : 4,
          "IsDefaultEnum" : false,
          "StringIndex" : "SA-213T91",
          "Value" : "SA-213T91",
          "Name" : "SA-213T91"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYBLCN.DGMOMGLHQYBLCN.Back.DGMOMGLHQYBLCN.DGMOMGLHQYBLCN.MomMaterial.SA-213T92",
          "Index" : 5,
          "IsDefaultEnum" : false,
          "StringIndex" : "SA-213T92",
          "Value" : "SA-213T92",
          "Name" : "SA-213T92"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYBLCN.DGMOMGLHQYBLCN.Back.DGMOMGLHQYBLCN.DGMOMGLHQYBLCN.MomMaterial.12Cr1MoVG",
          "Index" : 6,
          "IsDefaultEnum" : false,
          "StringIndex" : "12Cr1MoVG",
          "Value" : "12Cr1MoVG",
          "Name" : "12Cr1MoVG"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYBLCN.DGMOMGLHQYBLCN.Back.DGMOMGLHQYBLCN.DGMOMGLHQYBLCN.MomMaterial.SA-213T91type1",
          "Index" : 7,
          "IsDefaultEnum" : false,
          "StringIndex" : "SA-213T91type1",
          "Value" : "SA-213T91type1",
          "Name" : "SA-213T91type1"
        } ]
      }, {
        "ID" : "38be4911-c645-4850-88fc-0dac32c655a1",
        "LabelID" : "MomLowerLimitWallThickness",
        "ChildAssociations" : [ ],
        "ColumnID" : "1425400a-edc4-4829-9ef3-c30ade8d5740",
        "Code" : "MomLowerLimitWallThickness",
        "Name" : "壁厚下限值",
        "MDataType" : "Decimal",
        "Length" : 18,
        "Precision" : 2,
        "EnableRtrim" : true,
        "IsDefaultNull" : true
      }, {
        "ID" : "d87935af-8929-401b-adf6-0cc0c4c3a809",
        "LabelID" : "MomLowerLimitOperator",
        "ChildAssociations" : [ ],
        "ColumnID" : "d8fb9871-5e48-4283-977f-499830ba57bf",
        "Code" : "MomLowerLimitOperator",
        "Name" : "下限值比较符",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYBLCN.DGMOMGLHQYBLCN.Back.DGMOMGLHQYBLCN.DGMOMGLHQYBLCN.MomLowerLimitOperator.0",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "0",
          "Value" : "0",
          "Name" : ">"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYBLCN.DGMOMGLHQYBLCN.Back.DGMOMGLHQYBLCN.DGMOMGLHQYBLCN.MomLowerLimitOperator.1",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "1",
          "Value" : "1",
          "Name" : "≥"
        } ],
        "IsDefaultNull" : true
      }, {
        "ID" : "6685a2d9-2755-4dd3-a764-f5ebecc0a804",
        "LabelID" : "MomUpperLimitWallThickness",
        "ChildAssociations" : [ ],
        "ColumnID" : "e236101b-d4b3-4a07-9822-7457d80c8d45",
        "Code" : "MomUpperLimitWallThickness",
        "Name" : "壁厚上限值",
        "MDataType" : "Decimal",
        "Length" : 18,
        "Precision" : 2,
        "EnableRtrim" : true,
        "IsDefaultNull" : true
      }, {
        "ID" : "19ace030-cf51-4442-8c38-89795e1a4a3f",
        "LabelID" : "MomUpperLimitOperator",
        "ChildAssociations" : [ ],
        "ColumnID" : "21d5e7db-e9e1-4d0e-ae0c-5b30861e7703",
        "Code" : "MomUpperLimitOperator",
        "Name" : "上限值比较符",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYBLCN.DGMOMGLHQYBLCN.Back.DGMOMGLHQYBLCN.DGMOMGLHQYBLCN.MomUpperLimitOperator.0",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "0",
          "Value" : "0",
          "Name" : "<"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYBLCN.DGMOMGLHQYBLCN.Back.DGMOMGLHQYBLCN.DGMOMGLHQYBLCN.MomUpperLimitOperator.1",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "1",
          "Value" : "1",
          "Name" : "≤"
        } ],
        "IsDefaultNull" : true
      }, {
        "ID" : "ad535d09-093e-48eb-9ac5-acf0ad79d15c",
        "LabelID" : "MomSingleProcessingTime",
        "ChildAssociations" : [ ],
        "ColumnID" : "b5c4e768-6c62-49be-baef-b6ade4ac345a",
        "Code" : "MomSingleProcessingTime",
        "Name" : "单根加工时间（s）",
        "MDataType" : "Integer",
        "EnableRtrim" : true
      }, {
        "ID" : "c2592e20-3ec9-4f69-9da1-efb64010e241",
        "LabelID" : "MomDataState",
        "ChildAssociations" : [ ],
        "ColumnID" : "5c2ceb96-64e3-4ee6-bb27-c4d34cfcf909",
        "Code" : "MomDataState",
        "Name" : "数据状态",
        "MDataType" : "Boolean",
        "Length" : 1,
        "EnableRtrim" : true
      }, {
        "ID" : "d888d292-34d1-4c52-a8a5-01a555000e09",
        "LabelID" : "MomCreateEdit",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "18d86e0d-ccb9-4c06-a93c-194bfd16112b",
          "LabelID" : "MomCreateEdit_CreatedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "ed69ed34-2582-41fe-9ebc-db98e5621889",
          "Code" : "MomCreateEdit_CreatedBy",
          "Name" : "创建人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "5dfc3249-c6b9-4d74-8f77-347678a5c0a8",
          "LabelID" : "MomCreateEdit_CreatedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "270f5864-9af9-4288-87e1-80b8f725a0a1",
          "Code" : "MomCreateEdit_CreatedOn",
          "Name" : "创建时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "0d070e4d-d1c0-4007-a688-d3b240b93f3b",
          "LabelID" : "MomCreateEdit_LastChangedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "af23d9ad-1ca5-4734-8bd2-e64fc030cbd8",
          "Code" : "MomCreateEdit_LastChangedBy",
          "Name" : "最后修改人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "630a5eaf-c8af-4304-95ee-3dc76ad33387",
          "LabelID" : "MomCreateEdit_LastChangedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "09424568-8f21-47af-b135-d441a42955e5",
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
          "0d070e4d-d1c0-4007-a688-d3b240b93f3b" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
        }, {
          "5dfc3249-c6b9-4d74-8f77-347678a5c0a8" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
        }, {
          "630a5eaf-c8af-4304-95ee-3dc76ad33387" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
        }, {
          "18d86e0d-ccb9-4c06-a93c-194bfd16112b" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
        } ]
      }, {
        "ID" : "78c3e35a-cfff-4aba-940c-af68efa94f57",
        "LabelID" : "MomCapacity",
        "ChildAssociations" : [ ],
        "ColumnID" : "0634d960-ba40-456f-a44d-28a495ed4a39",
        "Code" : "MomCapacity",
        "Name" : "备料线能力（根）",
        "MDataType" : "Integer",
        "EnableRtrim" : true
      }, {
        "ID" : "e81d5b08-d619-4d74-adcb-776eeb73adbd",
        "LabelID" : "MomLineType",
        "ChildAssociations" : [ ],
        "ColumnID" : "b7f5ceac-7079-45c9-8a11-c2e3bb75ed0e",
        "Code" : "MomLineType",
        "Name" : "线别",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYBLCN.DGMOMGLHQYBLCN.Back.DGMOMGLHQYBLCN.DGMOMGLHQYBLCN.MomLineType.0",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "0",
          "Value" : "0",
          "Name" : "自动线"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYBLCN.DGMOMGLHQYBLCN.Back.DGMOMGLHQYBLCN.DGMOMGLHQYBLCN.MomLineType.1",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "1",
          "Value" : "1",
          "Name" : "手工线"
        } ],
        "IsDefaultNull" : true
      }, {
        "ID" : "81873015-7d29-4fa9-aefe-b10a88a2934d",
        "LabelID" : "MomProcessingType",
        "ChildAssociations" : [ ],
        "ColumnID" : "fcd552f9-ed1b-48ed-bc7f-b8ed10e1605b",
        "Code" : "MomProcessingType",
        "Name" : "加工类别",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYBLCN.DGMOMGLHQYBLCN.Back.DGMOMGLHQYBLCN.DGMOMGLHQYBLCN.MomProcessingType.0",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "0",
          "Value" : "0",
          "Name" : "切管"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYBLCN.DGMOMGLHQYBLCN.Back.DGMOMGLHQYBLCN.DGMOMGLHQYBLCN.MomProcessingType.1",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "1",
          "Value" : "1",
          "Name" : "倒角"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYBLCN.DGMOMGLHQYBLCN.Back.DGMOMGLHQYBLCN.DGMOMGLHQYBLCN.MomProcessingType.2",
          "Index" : 2,
          "IsDefaultEnum" : false,
          "StringIndex" : "2",
          "Value" : "2",
          "Name" : "磨光"
        } ]
      }, {
        "ID" : "9a712e9a-30be-4f92-af33-8dc23f09fbe2",
        "LabelID" : "MomMaterialnew",
        "ChildAssociations" : [ {
          "ID" : "aa363bc2-1bbd-40a3-93d8-a5fff579a85b",
          "RefElementCollection" : [ {
            "ID" : "35746f50-70b8-40f3-a9d7-4a6d08e66c6f",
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
            "ID" : "1490c6dd-5e9c-4ac4-8d14-a421a7be2bab",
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
            "TargetElement" : "9a712e9a-30be-4f92-af33-8dc23f09fbe2",
            "TargetElementDisplay" : "材质"
          } ],
          "ForeignKeyConstraintType" : 0,
          "DeleteRuleType" : 1,
          "AssoModelInfo" : {
            "MainObjCode" : "DGMOMGLHQYCZGL",
            "ModelConfigId" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYCZGL.DGMOMGLHQYCZGL.Back.DGMOMGLHQYCZGL"
          }
        } ],
        "ColumnID" : "5a1957bc-c4d8-4614-a9cf-a8fa644f5151",
        "Code" : "MomMaterialnew",
        "Name" : "材质",
        "ObjectType" : "Association",
        "MDataType" : "String",
        "Length" : 360,
        "EnableRtrim" : true
      } ],
      "RefObjectName" : "d1096eaf-12aa-4dad-8ab5-a641658a8174",
      "LogicDeleteControlInfo" : {
        "EnableLogicDelete" : true,
        "LogicDeleteControlElementId" : "c2592e20-3ec9-4f69-9da1-efb64010e241"
      },
      "ColumnGenerateID" : {
        "ColumnParameters" : [ ],
        "ElementID" : "e3ed7dac-7b89-408f-88c2-623914052fa1",
        "GenerateType" : "Guid"
      },
      "BelongModelID" : "9287ff72-13c3-4859-9038-78695c4492c7"
    },
    "Variables" : {
      "ID" : "28d94289-3c04-41cf-aada-ad2dc67e9d5c",
      "Code" : "DGMOMGLHQYBLCNVariable",
      "Name" : "备料产能变量",
      "I18nResourceInfoPrefix" : ""
    },
    "BizMgrActions" : [ {
      "ID" : "2f273448-9902-4d05-9e3f-15c70a15addd",
      "Code" : "PushingData",
      "Name" : "推送数据",
      "ComponentId" : "db02c8d0-3c66-4cc4-97d1-b5fa17f84a1b",
      "ComponentName" : "DGMOMGLHQYBLCNPushingDataMgrActionController",
      "ReturnValue" : {
        "ID" : "5520c5b6-fb8c-4f83-ba43-090822485fae",
        "ParameterType" : 7,
        "Assembly" : "mscorlib.dll",
        "ClassName" : "Void",
        "JavaClassName" : "void",
        "Mode" : 1,
        "IsVoidReturnType" : true
      }
    } ],
    "ComponentAssemblyName" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYBLCN.DGMOMGLHQYBLCN.Back"
  },
  "ExtendRule" : null,
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYBLCN/bo-dgmomglhqyblcn-back/metadata/be",
  "ExtendProperty" : "{\"enableEntryBills\":false}",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}