{
  "Header" : {
    "Code" : "DGMOMGLHQYWGCN",
    "Type" : "GSPBusinessEntity",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGCN.DGMOMGLHQYWGCN.Back",
    "CertId" : null,
    "Name" : "弯管产能",
    "FileName" : "DGMOMGLHQYWGCN.be",
    "BizobjectID" : "65859c32-879c-69c2-aecc-6333311d58f8",
    "Language" : null,
    "Extendable" : false,
    "NameLanguage" : null,
    "ID" : "47365c03-9ecf-4e1c-abb7-bf34853cb93a",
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
      "ID" : "28b75b3e-cfcc-4524-9c86-0589cb694ead",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLYJYJCSJBJLX.DGMOMGLYJYJCSJBJLX.Back",
      "Code" : "DgFgmPartType",
      "Name" : "部件类型",
      "Type" : "GSPBusinessEntity",
      "BizobjectID" : "04b28d95-c7cc-e40a-b922-ca7a24c8a2b4"
    }
  }, {
    "DependentMetadata" : {
      "ID" : "e56cdd5e-dfc9-4fe6-aa18-ed0fbbb263d2",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGCN.DGMOMGLHQYWGCN.Back",
      "Code" : "DGMOMGLHQYWGCN.be",
      "Name" : "DGMOMGLHQYWGCN.be",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "65859c32-879c-69c2-aecc-6333311d58f8"
    }
  } ],
  "Content" : {
    "ID" : "47365c03-9ecf-4e1c-abb7-bf34853cb93a",
    "Code" : "DGMOMGLHQYWGCN",
    "Name" : "弯管产能",
    "GeneratingAssembly" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGCN.DGMOMGLHQYWGCN.Back",
    "JavaGeneratingAssembly" : "com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgcn.dgmomglhqywgcn.back",
    "IsUseNamespaceConfig" : true,
    "VersionControlInfo" : {
      "VersionControlElementId" : "bfae6caa-4a20-4692-8a92-2903f1b08227"
    },
    "IsSimplifyGen" : true,
    "MainObject" : {
      "ID" : "73157294-4caa-4ef8-91a8-8fc1bd40ea16",
      "Code" : "DGMOMGLHQYWGCN",
      "Name" : "弯管产能",
      "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGCN.DGMOMGLHQYWGCN.Back.DGMOMGLHQYWGCN.DGMOMGLHQYWGCN",
      "ContainElements" : [ {
        "ID" : "0998601a-ecd5-4082-b6c1-a999ac89edf6",
        "LabelID" : "ID",
        "ChildAssociations" : [ ],
        "ColumnID" : "da2850f4-cdff-479b-a46b-00e8a9e10e5b",
        "Code" : "ID",
        "Name" : "主键",
        "MDataType" : "String",
        "Length" : 36,
        "IsRequire" : true,
        "EnableRtrim" : true
      }, {
        "ID" : "bfae6caa-4a20-4692-8a92-2903f1b08227",
        "LabelID" : "Version",
        "ChildAssociations" : [ ],
        "ColumnID" : "3317c90a-8996-40ab-8a43-0a945a906044",
        "Code" : "Version",
        "Name" : "版本",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "0e7a4ff7-4d82-4f9b-87e6-5516f5b80f2f",
        "LabelID" : "MomNumber",
        "ChildAssociations" : [ ],
        "ColumnID" : "1b435247-b1a0-4751-a9d1-5c4fc6f16cca",
        "Code" : "MomNumber",
        "Name" : "7跨弯管头数(头/班)",
        "MDataType" : "Integer",
        "EnableRtrim" : true
      }, {
        "ID" : "fdeefc8b-b351-43e2-82b4-5700d44fad33",
        "LabelID" : "MomDataState",
        "ChildAssociations" : [ ],
        "ColumnID" : "4c1bfc5b-c1e4-43c7-b879-5d960da63bb9",
        "Code" : "MomDataState",
        "Name" : "数据状态",
        "MDataType" : "Boolean",
        "Length" : 1,
        "EnableRtrim" : true
      }, {
        "ID" : "8b7bfc01-a5db-4c51-91a1-8011922c3189",
        "LabelID" : "MomCreateEdit",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "46f2e31f-a5ad-4352-8ef2-a05587fc531a",
          "LabelID" : "MomCreateEdit_CreatedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "d6e70d3e-b5c2-43bf-997c-b01b535c7d0e",
          "Code" : "MomCreateEdit_CreatedBy",
          "Name" : "创建人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "3d70d919-2279-4b18-aa87-8d33ea0a4fc8",
          "LabelID" : "MomCreateEdit_CreatedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "42caaced-4b12-4496-b80f-cf8b97a73b82",
          "Code" : "MomCreateEdit_CreatedOn",
          "Name" : "创建时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "98de8078-fd17-4253-9171-9055fb20f1ee",
          "LabelID" : "MomCreateEdit_LastChangedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "28cc38dd-50a0-48bb-b783-e6b243357fec",
          "Code" : "MomCreateEdit_LastChangedBy",
          "Name" : "最后修改人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "0fed3f28-c3ad-4f89-ae06-656249c2b66e",
          "LabelID" : "MomCreateEdit_LastChangedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "64732baf-f0ed-4941-84ff-d11a35068633",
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
          "98de8078-fd17-4253-9171-9055fb20f1ee" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
        }, {
          "3d70d919-2279-4b18-aa87-8d33ea0a4fc8" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
        }, {
          "46f2e31f-a5ad-4352-8ef2-a05587fc531a" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
        }, {
          "0fed3f28-c3ad-4f89-ae06-656249c2b66e" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
        } ]
      }, {
        "ID" : "91d8772e-5f76-4167-a47e-e87769ccdefe",
        "LabelID" : "MomLineType",
        "ChildAssociations" : [ ],
        "ColumnID" : "4df1b488-d1a0-4d54-b9e4-2d63a16135bf",
        "Code" : "MomLineType",
        "Name" : "线别",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGCN.DGMOMGLHQYWGCN.Back.DGMOMGLHQYWGCN.DGMOMGLHQYWGCN.MomLineType.0",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "0",
          "Value" : "0",
          "Name" : "自动线"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGCN.DGMOMGLHQYWGCN.Back.DGMOMGLHQYWGCN.DGMOMGLHQYWGCN.MomLineType.1",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "1",
          "Value" : "1",
          "Name" : "手工线"
        } ]
      }, {
        "ID" : "a6aad149-0937-4262-9a0e-79a1f3ac14c1",
        "LabelID" : "MomRNumber",
        "ChildAssociations" : [ ],
        "ColumnID" : "b904e5f3-fcd5-4732-b757-8735249b91c6",
        "Code" : "MomRNumber",
        "Name" : "R数量",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGCN.DGMOMGLHQYWGCN.Back.DGMOMGLHQYWGCN.DGMOMGLHQYWGCN.MomRNumber.0",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "0",
          "Value" : "0",
          "Name" : "单R"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGCN.DGMOMGLHQYWGCN.Back.DGMOMGLHQYWGCN.DGMOMGLHQYWGCN.MomRNumber.1",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "1",
          "Value" : "1",
          "Name" : "双R"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGCN.DGMOMGLHQYWGCN.Back.DGMOMGLHQYWGCN.DGMOMGLHQYWGCN.MomRNumber.2",
          "Index" : 2,
          "IsDefaultEnum" : false,
          "StringIndex" : "2",
          "Value" : "2",
          "Name" : "手弯"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGCN.DGMOMGLHQYWGCN.Back.DGMOMGLHQYWGCN.DGMOMGLHQYWGCN.MomRNumber.3",
          "Index" : 3,
          "IsDefaultEnum" : false,
          "StringIndex" : "3",
          "Value" : "3",
          "Name" : "挤压"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGCN.DGMOMGLHQYWGCN.Back.DGMOMGLHQYWGCN.DGMOMGLHQYWGCN.MomRNumber.4",
          "Index" : 4,
          "IsDefaultEnum" : false,
          "StringIndex" : "4",
          "Value" : "4",
          "Name" : "机弯"
        } ]
      }, {
        "ID" : "dbd99f5c-b399-490d-8da7-413c2996e311",
        "LabelID" : "MomSingleProcessingTime",
        "ChildAssociations" : [ ],
        "ColumnID" : "aeb4fc6f-022e-4de5-bfec-8f3d5d813ea1",
        "Code" : "MomSingleProcessingTime",
        "Name" : "单头加工时长",
        "MDataType" : "Integer",
        "EnableRtrim" : true
      }, {
        "ID" : "e7a4ac02-2879-4516-a7eb-a66a981ee712",
        "LabelID" : "MomBJSCtype",
        "ChildAssociations" : [ {
          "ID" : "ac81194e-d26b-4c9b-aea3-365c8a478a0f",
          "RefElementCollection" : [ {
            "ID" : "5852a75f-cb82-4686-9bf0-da72a87d6311",
            "LabelID" : "MomBJSCtype_ID",
            "ChildAssociations" : [ ],
            "ColumnID" : "502c648c-a84c-495c-8a9d-1cb0ba76cb6b",
            "Code" : "ID",
            "Name" : "主键",
            "MDataType" : "String",
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "a083d64d-dd67-4a21-b960-5d8b8620d705",
            "EnableRtrim" : true
          }, {
            "ID" : "d0318f05-9102-4aa9-b379-a5c7a41e59f8",
            "LabelID" : "MomBJSCtype_MomPartType",
            "ChildAssociations" : [ ],
            "ColumnID" : "20aea858-f635-417d-8702-820eaf4acb77",
            "Code" : "MomPartType",
            "Name" : "部件类型",
            "MDataType" : "String",
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "72cb8baf-a7ca-4f67-861e-57144d2c79e0",
            "EnableRtrim" : true
          } ],
          "RefModelID" : "28b75b3e-cfcc-4524-9c86-0589cb694ead",
          "RefModelName" : "部件类型",
          "RefModelCode" : "DgFgmPartType",
          "RefModelPkgName" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLYJYJCSJBJLX.DGMOMGLYJYJCSJBJLX.Back",
          "RefObjectID" : "6b08fc08-0132-438b-be0b-d056d94c46ea",
          "RefObjectCode" : "DgFgmPartType",
          "RefObjectName" : "部件类型",
          "KeyCollection" : [ {
            "RefDataModelName" : "",
            "SourceElement" : "a083d64d-dd67-4a21-b960-5d8b8620d705",
            "SourceElementDisplay" : "主键",
            "TargetElement" : "e7a4ac02-2879-4516-a7eb-a66a981ee712",
            "TargetElementDisplay" : "部件生产类型"
          } ],
          "ForeignKeyConstraintType" : 0,
          "DeleteRuleType" : 1,
          "AssoModelInfo" : {
            "MainObjCode" : "DgFgmPartType",
            "ModelConfigId" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLYJYJCSJBJLX.DGMOMGLYJYJCSJBJLX.Back.DgFgmPartType"
          }
        } ],
        "ColumnID" : "457fc46a-c2f1-41ee-8aae-a016247951de",
        "Code" : "MomBJSCtype",
        "Name" : "部件生产类型",
        "ObjectType" : "Association",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "1e9a0563-10e1-4aa7-ad8f-b4af10a65078",
        "LabelID" : "WorkshopCode",
        "ChildAssociations" : [ ],
        "ColumnID" : "f7aa9b70-2758-4006-bb4b-69201e3430a2",
        "Code" : "WorkshopCode",
        "Name" : "车间编码",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGCN.DGMOMGLHQYWGCN.Back.DGMOMGLHQYWGCN.DGMOMGLHQYWGCN.WorkshopCode.0",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "0",
          "Value" : "0",
          "Name" : "A102"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGCN.DGMOMGLHQYWGCN.Back.DGMOMGLHQYWGCN.DGMOMGLHQYWGCN.WorkshopCode.1",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "1",
          "Value" : "1",
          "Name" : "A102_2"
        } ]
      }, {
        "ID" : "7c251c73-407d-4e95-8fa2-98b0647e55aa",
        "LabelID" : "BendMachineEquipment",
        "ChildAssociations" : [ ],
        "ColumnID" : "d98272e2-3deb-4807-ae5b-56acb668a02a",
        "Code" : "BendMachineEquipment",
        "Name" : "弯管机设备",
        "MDataType" : "String",
        "Length" : 100,
        "EnableRtrim" : true
      }, {
        "ID" : "3504e984-d646-46f9-95ce-ef13de2753a1",
        "LabelID" : "MinWallThick",
        "ChildAssociations" : [ ],
        "ColumnID" : "7066d19a-74bc-49b8-a2bd-4739a40b2e3f",
        "Code" : "MinWallThick",
        "Name" : "最低壁厚范围",
        "MDataType" : "Decimal",
        "Length" : 18,
        "Precision" : 2,
        "EnableRtrim" : true
      }, {
        "ID" : "6c1ca502-7427-4739-b032-6adcd2b0fee0",
        "LabelID" : "MaxWallThick",
        "ChildAssociations" : [ ],
        "ColumnID" : "51473592-8cfe-47f5-8999-b932244e2b14",
        "Code" : "MaxWallThick",
        "Name" : "最高壁厚范围",
        "MDataType" : "Decimal",
        "Length" : 18,
        "Precision" : 2,
        "EnableRtrim" : true
      }, {
        "ID" : "acc243b7-8767-42a7-b00c-7a43fb410f96",
        "LabelID" : "MinWallThickComparator",
        "ChildAssociations" : [ ],
        "ColumnID" : "fa20163b-f102-4a8c-871f-6470f0e62ad4",
        "Code" : "MinWallThickComparator",
        "Name" : "壁厚最小值比较符",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGCN.DGMOMGLHQYWGCN.Back.DGMOMGLHQYWGCN.DGMOMGLHQYWGCN.MinWallThickComparator.0",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "0",
          "Value" : "0",
          "Name" : ">"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGCN.DGMOMGLHQYWGCN.Back.DGMOMGLHQYWGCN.DGMOMGLHQYWGCN.MinWallThickComparator.1",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "1",
          "Value" : "1",
          "Name" : ">="
        } ]
      }, {
        "ID" : "47afcb6b-ed4a-4aea-a575-3664d0be984a",
        "LabelID" : "MaxWallThickComparator",
        "ChildAssociations" : [ ],
        "ColumnID" : "0b6a7281-3567-4a5f-afd9-e241210ce6c0",
        "Code" : "MaxWallThickComparator",
        "Name" : "壁厚最大值比较符",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGCN.DGMOMGLHQYWGCN.Back.DGMOMGLHQYWGCN.DGMOMGLHQYWGCN.MaxWallThickComparator.0",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "0",
          "Value" : "0",
          "Name" : "<"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGCN.DGMOMGLHQYWGCN.Back.DGMOMGLHQYWGCN.DGMOMGLHQYWGCN.MaxWallThickComparator.1",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "1",
          "Value" : "1",
          "Name" : "<="
        } ]
      } ],
      "RefObjectName" : "b85cae4f-e937-4a58-a57d-2400677b388e",
      "ColumnGenerateID" : {
        "ColumnParameters" : [ ],
        "ElementID" : "0998601a-ecd5-4082-b6c1-a999ac89edf6",
        "GenerateType" : "Guid"
      },
      "BelongModelID" : "47365c03-9ecf-4e1c-abb7-bf34853cb93a"
    },
    "Variables" : {
      "ID" : "0f93c505-b124-4107-be16-8553390064a6",
      "Code" : "DGMOMGLHQYWGCNVariable",
      "Name" : "弯管产能变量",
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