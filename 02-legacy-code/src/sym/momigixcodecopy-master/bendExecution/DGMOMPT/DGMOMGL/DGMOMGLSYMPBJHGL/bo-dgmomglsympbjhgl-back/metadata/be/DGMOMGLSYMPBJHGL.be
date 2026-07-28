{
  "Header" : {
    "Code" : "DGMOMGLSYMPBJHGL",
    "Type" : "GSPBusinessEntity",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMPBJHGL.DGMOMGLSYMPBJHGL.Back",
    "CertId" : null,
    "Name" : "排班计划",
    "FileName" : "DGMOMGLSYMPBJHGL.be",
    "BizobjectID" : "3c680a2a-e612-9218-9aa0-85f9e98f34a3",
    "Language" : null,
    "Extendable" : false,
    "ID" : "b4ddab5d-b817-4407-a859-4246d6525c9a",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "dd5d9360-e4a9-4325-a3b1-c6d6adadcb62",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMPBJHGL.DGMOMGLSYMPBJHGL.Back",
      "Code" : "DGMOMGLSYMPBJHGLIsDeleteMgrActionController",
      "Name" : "DGMOMGLSYMPBJHGLIsDeleteMgrActionController",
      "Type" : "BEMgrComponent",
      "BizobjectID" : "3c680a2a-e612-9218-9aa0-85f9e98f34a3"
    }
  }, {
    "DependentMetadata" : {
      "ID" : "a0b19650-0101-468f-ae3f-40c76c0f06b0",
      "CertId" : null,
      "NameSpace" : "Inspur.Gsp.Common.CommonUdt",
      "Code" : "BillState",
      "Name" : "状态",
      "Type" : "UnifiedDataType",
      "BizobjectID" : "CommonUdt"
    }
  }, {
    "DependentMetadata" : {
      "ID" : "2e1beb7d-ad8f-4da3-a430-c8a7f2162135",
      "CertId" : null,
      "NameSpace" : "Inspur.Gsp.Common.CommonUdt",
      "Code" : "ProcessInstance",
      "Name" : "流程实例",
      "Type" : "UnifiedDataType",
      "BizobjectID" : "CommonUdt"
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
      "ID" : "0c7efa77-8cb2-4c33-afdf-69c6a5d045de",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMPBJHGL.DGMOMGLSYMPBJHGL.Back",
      "Code" : "DGMOMGLSYMPBJHGLIsDeleteActionController",
      "Name" : "DGMOMGLSYMPBJHGLIsDeleteActionController",
      "Type" : "BEComponent",
      "BizobjectID" : "3c680a2a-e612-9218-9aa0-85f9e98f34a3"
    }
  }, {
    "DependentMetadata" : {
      "ID" : "59a243ee-04f8-4e4e-930c-fdd5352f0726",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMPBJHGL.DGMOMGLSYMPBJHGL.Back",
      "Code" : "DGMOMGLSYMPBJHGL.be",
      "Name" : "DGMOMGLSYMPBJHGL.be",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "3c680a2a-e612-9218-9aa0-85f9e98f34a3"
    }
  } ],
  "Content" : {
    "ID" : "b4ddab5d-b817-4407-a859-4246d6525c9a",
    "Code" : "DGMOMGLSYMPBJHGL",
    "Name" : "排班计划",
    "GeneratingAssembly" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMPBJHGL.DGMOMGLSYMPBJHGL.Back",
    "IsUseNamespaceConfig" : true,
    "VersionControlInfo" : {
      "VersionControlElementId" : "0f78f384-835a-40ca-b15b-e9da1b87227c"
    },
    "IsSimplifyGen" : true,
    "MainObject" : {
      "ID" : "56387264-575c-4127-adf7-b91112702a1c",
      "Code" : "DGMOMGLSYMPBJHGL",
      "Name" : "排班计划",
      "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMPBJHGL.DGMOMGLSYMPBJHGL.Back.DGMOMGLSYMPBJHGL.DGMOMGLSYMPBJHGL",
      "ContainElements" : [ {
        "ID" : "28b059aa-a60a-428c-b8c8-5a88940c2044",
        "LabelID" : "ID",
        "ChildAssociations" : [ ],
        "ColumnID" : "aa891d82-dacb-465c-8458-9b8a6e0bce35",
        "Code" : "ID",
        "Name" : "主键",
        "MDataType" : "String",
        "Length" : 36,
        "IsRequire" : true,
        "EnableRtrim" : true
      }, {
        "ID" : "0f78f384-835a-40ca-b15b-e9da1b87227c",
        "LabelID" : "Version",
        "ChildAssociations" : [ ],
        "ColumnID" : "f0200e1f-d923-4680-8865-212495a4c625",
        "Code" : "Version",
        "Name" : "版本",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "a36e4b43-af44-4225-98d0-4be9779eb97a",
        "LabelID" : "BillStatus",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "2c5c986a-2ee3-4e72-8447-af42e387702c",
          "LabelID" : "BillStatus_BillStatus",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "9b12dfda-7379-493a-bcec-9a0822608ad1",
          "Code" : "BillStatus_BillStatus",
          "Name" : "状态",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        } ],
        "ColumnID" : "9b12dfda-7379-493a-bcec-9a0822608ad1",
        "Code" : "BillStatus",
        "Name" : "状态",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "IsUdt" : true,
        "EnableRtrim" : true,
        "UdtID" : "a0b19650-0101-468f-ae3f-40c76c0f06b0",
        "UdtName" : "状态",
        "EnumIndexType" : 0,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMPBJHGL.DGMOMGLSYMPBJHGL.Back.DGMOMGLSYMPBJHGL.DGMOMGLSYMPBJHGL.BillStatus.Billing",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "Name" : "制单",
          "StringIndex" : "",
          "Value" : "Billing"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMPBJHGL.DGMOMGLSYMPBJHGL.Back.DGMOMGLSYMPBJHGL.DGMOMGLSYMPBJHGL.BillStatus.SubmitApproval",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "Name" : "提交审批",
          "StringIndex" : "",
          "Value" : "SubmitApproval"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMPBJHGL.DGMOMGLSYMPBJHGL.Back.DGMOMGLSYMPBJHGL.DGMOMGLSYMPBJHGL.BillStatus.Approved",
          "Index" : 2,
          "IsDefaultEnum" : false,
          "Name" : "审批通过",
          "StringIndex" : "",
          "Value" : "Approved"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMPBJHGL.DGMOMGLSYMPBJHGL.Back.DGMOMGLSYMPBJHGL.DGMOMGLSYMPBJHGL.BillStatus.ApprovalNotPassed",
          "Index" : 3,
          "IsDefaultEnum" : false,
          "Name" : "审批不通过",
          "StringIndex" : "",
          "Value" : "ApprovalNotPassed"
        } ],
        "MappingRelation" : [ {
          "2c5c986a-2ee3-4e72-8447-af42e387702c" : "a0b19650-0101-468f-ae3f-40c76c0f06b0"
        } ]
      }, {
        "ID" : "a05e719f-34c3-4861-b6d0-16af39a05b14",
        "LabelID" : "ProcessInstance",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "09c204d9-63e8-42c0-a79f-10d486667a7a",
          "LabelID" : "ProcessInstance_ProcessInstance",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "efa19170-58d2-4d5d-b659-abef4d5e9d40",
          "Code" : "ProcessInstance_ProcessInstance",
          "Name" : "",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        } ],
        "ColumnID" : "efa19170-58d2-4d5d-b659-abef4d5e9d40",
        "Code" : "ProcessInstance",
        "Name" : "流程实例",
        "MDataType" : "String",
        "Length" : 36,
        "IsUdt" : true,
        "EnableRtrim" : true,
        "UdtID" : "2e1beb7d-ad8f-4da3-a430-c8a7f2162135",
        "UdtName" : "流程实例",
        "MappingRelation" : [ {
          "09c204d9-63e8-42c0-a79f-10d486667a7a" : "2e1beb7d-ad8f-4da3-a430-c8a7f2162135"
        } ]
      }, {
        "ID" : "50405d1e-1cbb-4b02-bb57-218c3db2f7ff",
        "LabelID" : "MomRosterName",
        "ChildAssociations" : [ ],
        "ColumnID" : "6b0293f6-387a-48b4-ae17-59b6500b07d9",
        "Code" : "MomRosterName",
        "Name" : "排班名称",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "641e501e-94d0-4eea-90cc-c00c2bdeec24",
        "LabelID" : "MomAffiliatedFactory",
        "ChildAssociations" : [ ],
        "ColumnID" : "6ad22de4-40eb-46d7-b2bf-2ef8f6b88531",
        "Code" : "MomAffiliatedFactory",
        "Name" : "所属工厂",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "37deddd4-5b1e-4618-991d-b1f8b9f37edc",
        "LabelID" : "MomNameSchedulingTeam",
        "ChildAssociations" : [ ],
        "ColumnID" : "df221af2-6bb1-4844-bbf4-ce991cb452bf",
        "Code" : "MomNameSchedulingTeam",
        "Name" : "排班班组名称",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "ee599564-7c8c-4d77-bf2d-668832e324cd",
        "LabelID" : "MomShiftScheduling",
        "ChildAssociations" : [ ],
        "ColumnID" : "de801967-237e-42dd-8338-5b9af34d8cc0",
        "Code" : "MomShiftScheduling",
        "Name" : "排班班次",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "47ee5b5c-a0b4-478b-9eff-2358b0f1897d",
        "LabelID" : "MomBy1",
        "ChildAssociations" : [ ],
        "ColumnID" : "f7b9af38-4df4-455b-b535-2fa480f26e10",
        "Code" : "MomBy1",
        "Name" : "备用字段1",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "5b228a24-9608-4587-a177-6c677a44c8d3",
        "LabelID" : "MomBy2",
        "ChildAssociations" : [ ],
        "ColumnID" : "ef143a41-a370-4b98-958e-779d563e2120",
        "Code" : "MomBy2",
        "Name" : "备用字段2",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "76fc510c-df25-4644-9979-ad7ca66d84b6",
        "LabelID" : "MomBy3",
        "ChildAssociations" : [ ],
        "ColumnID" : "b29d3206-123b-4ff7-bcbe-f92dcdaa8aef",
        "Code" : "MomBy3",
        "Name" : "备用字段3",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "445fb3f8-ad58-4804-b538-6bc0d67ec1df",
        "LabelID" : "MomBy4",
        "ChildAssociations" : [ ],
        "ColumnID" : "591eafb5-bbb2-49c5-80a9-38d5ab96edae",
        "Code" : "MomBy4",
        "Name" : "备用字段4",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "e644d19d-6ebd-4163-bf9c-8e7c9fa2fdda",
        "LabelID" : "MomBy5",
        "ChildAssociations" : [ ],
        "ColumnID" : "b9503902-1b43-40bb-befb-657834190ca9",
        "Code" : "MomBy5",
        "Name" : "备用字段5",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "bbabc3ce-b107-465e-9dfb-351cb3c6c6c7",
        "LabelID" : "MomBy6",
        "ChildAssociations" : [ ],
        "ColumnID" : "c141b9f5-167b-4690-9f3d-2e5e5498e160",
        "Code" : "MomBy6",
        "Name" : "备用字段6",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "de87a09f-8324-46b7-96f5-297056110bf0",
        "LabelID" : "MomBy7",
        "ChildAssociations" : [ ],
        "ColumnID" : "4ac27754-6c80-48ed-a97e-e0d9c775bf6c",
        "Code" : "MomBy7",
        "Name" : "备用字段7",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "137439c2-9be9-482c-89c0-de5ab5ad7f24",
        "LabelID" : "MomBy8",
        "ChildAssociations" : [ ],
        "ColumnID" : "36c949cf-09cb-40ae-817d-2e3ffb0e6eb3",
        "Code" : "MomBy8",
        "Name" : "备用字段8",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "f3ae6431-b4be-4378-b04b-83401b6bcae3",
        "LabelID" : "MomBy9",
        "ChildAssociations" : [ ],
        "ColumnID" : "e3291ec3-1f03-40de-8916-d0336ef91101",
        "Code" : "MomBy9",
        "Name" : "备用字段9",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "395631c0-b585-462c-a40e-cbd4c2ab3aa1",
        "LabelID" : "MomBy10",
        "ChildAssociations" : [ ],
        "ColumnID" : "b0d1deb2-e95a-40b8-befa-3e6c113b7909",
        "Code" : "MomBy10",
        "Name" : "备用字段10",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "99d86689-83f3-40cc-99bd-5c485c4dd3af",
        "LabelID" : "MomCreateEdit",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "3c6fadcb-8f4a-4e74-9756-d1abd08a1ec7",
          "LabelID" : "MomCreateEdit_CreatedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "6a7ce89d-6600-4391-91a3-4a11c286cbb9",
          "Code" : "MomCreateEdit_CreatedBy",
          "Name" : "创建人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "4a2a3a48-f5aa-4a8c-a930-9eb2a56b2093",
          "LabelID" : "MomCreateEdit_CreatedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "de80e383-742c-4602-a3bf-8aa1efcb318b",
          "Code" : "MomCreateEdit_CreatedOn",
          "Name" : "创建时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "b4620827-9f6e-474f-bfc0-5fcb307ce650",
          "LabelID" : "MomCreateEdit_LastChangedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "d43a80da-4543-46ce-a765-0beb0bd55607",
          "Code" : "MomCreateEdit_LastChangedBy",
          "Name" : "最后修改人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "981a8762-0d26-4e44-8ff3-8c6481e6b27a",
          "LabelID" : "MomCreateEdit_LastChangedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "e22e8230-ab01-463f-9c45-791e8b993a07",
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
          "3c6fadcb-8f4a-4e74-9756-d1abd08a1ec7" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
        }, {
          "b4620827-9f6e-474f-bfc0-5fcb307ce650" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
        }, {
          "981a8762-0d26-4e44-8ff3-8c6481e6b27a" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
        }, {
          "4a2a3a48-f5aa-4a8c-a930-9eb2a56b2093" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
        } ]
      }, {
        "ID" : "14f6d6cf-fa73-4229-9d95-aab81058d387",
        "LabelID" : "MomlsAbandon",
        "ChildAssociations" : [ ],
        "ColumnID" : "b09ce1ad-3645-4510-857b-b896eb8acd1e",
        "Code" : "MomlsAbandon",
        "Name" : "是否弃用(0:否，1: 是)",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "e994d0ab-6306-4217-9ffc-e17f17f53de9",
        "LabelID" : "MomDataState",
        "ChildAssociations" : [ ],
        "ColumnID" : "30deb3c4-17a5-4e57-984d-beb087835ef6",
        "Code" : "MomDataState",
        "Name" : "数据状态(0:有效，1:无效)",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      } ],
      "RefObjectName" : "f2831705-2ef0-461f-95c4-119c2cb25367",
      "BizActions" : [ {
        "ID" : "d10ca1b2-8d36-4d72-b927-6ca09d4d1f46",
        "Code" : "IsDelete",
        "Name" : "逻辑删除",
        "ComponentId" : "0c7efa77-8cb2-4c33-afdf-69c6a5d045de",
        "ComponentName" : "DGMOMGLSYMPBJHGLIsDeleteActionController",
        "Parameters" : [ {
          "ID" : "86891634-6f16-483f-8710-3ca77300d26a",
          "ParamCode" : "flag",
          "ParamName" : "标识",
          "ParameterType" : 0,
          "Assembly" : "mscorlib.dll",
          "ClassName" : "System.String",
          "JavaClassName" : "java.lang.String"
        } ],
        "ReturnValue" : {
          "ID" : "a27995bc-4ead-44a4-af1f-1c35c1a41fdd",
          "ParameterType" : 0,
          "Assembly" : "mscorlib.dll",
          "ClassName" : "Void",
          "JavaClassName" : "void",
          "Mode" : 1
        }
      } ],
      "ColumnGenerateID" : {
        "ColumnParameters" : [ ],
        "ElementID" : "28b059aa-a60a-428c-b8c8-5a88940c2044",
        "GenerateType" : "Guid"
      },
      "BelongModelID" : "b4ddab5d-b817-4407-a859-4246d6525c9a"
    },
    "Variables" : {
      "ID" : "e6701ee3-ef43-470c-bc04-3dc494987c1b",
      "Code" : "DGMOMGLSYMPBJHGLVariable",
      "Name" : "排班计划变量",
      "I18nResourceInfoPrefix" : ""
    },
    "BizMgrActions" : [ {
      "ID" : "912ecfd8-7e14-41db-bdca-17deaa41c9a9",
      "Code" : "IsDelete",
      "Name" : "逻辑删除",
      "ComponentId" : "dd5d9360-e4a9-4325-a3b1-c6d6adadcb62",
      "ComponentName" : "DGMOMGLSYMPBJHGLIsDeleteMgrActionController",
      "Parameters" : [ {
        "ID" : "ffdaa676-9dfb-4cb8-9dcd-0eee4bdcdac5",
        "ParamCode" : "id",
        "ParamName" : "删除数据的id",
        "ParameterType" : 0,
        "CollectionParameterType" : 2,
        "Assembly" : "mscorlib.dll",
        "ClassName" : "System.String",
        "JavaClassName" : "java.lang.String"
      }, {
        "ID" : "73fe64b8-b9d3-41ff-b776-5f187e508fe7",
        "ParamCode" : "flag",
        "ParamName" : "删除标识",
        "ParameterType" : 0,
        "Assembly" : "mscorlib.dll",
        "ClassName" : "System.String",
        "JavaClassName" : "java.lang.String"
      } ],
      "ReturnValue" : {
        "ID" : "b09f93a2-fa25-402f-8a81-bea349d94dc7",
        "ParameterType" : 0,
        "Assembly" : "mscorlib.dll",
        "ClassName" : "Void",
        "JavaClassName" : "void",
        "Mode" : 1
      }
    } ],
    "ComponentAssemblyName" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMPBJHGL.DGMOMGLSYMPBJHGL.Back",
    "EnableApproval" : true
  },
  "ExtendRule" : null,
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLSYMPBJHGL/bo-dgmomglsympbjhgl-back/metadata/be",
  "ExtendProperty" : "{\"enableEntryBills\":true}",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}