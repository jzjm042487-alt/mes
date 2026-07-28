{
  "Header" : {
    "Code" : "DGMOMHQYBCGL",
    "Type" : "GSPBusinessEntity",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYBCGLGL.DGMOMGLHQYBCGLGL.Back",
    "CertId" : null,
    "Name" : "班次管理",
    "FileName" : "DGMOMHQYBCGL.be",
    "BizobjectID" : "6ba49960-d811-d70f-8ae7-0fa0d20427fc",
    "Language" : null,
    "Extendable" : false,
    "ID" : "2411284c-f58a-457a-a48e-b0a644976f14",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "ae678fbd-0873-42d6-af3e-bd3716d4401e",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYBCGLGL.DGMOMGLHQYBCGLGL.Back",
      "Code" : "DGMOMHQYBCGLIsDeleteMgrActionController",
      "Name" : "DGMOMHQYBCGLIsDeleteMgrActionController",
      "Type" : "BEMgrComponent",
      "BizobjectID" : "6ba49960-d811-d70f-8ae7-0fa0d20427fc"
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
      "ID" : "25df245a-cb77-406d-8e21-ff605556d431",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYBCGLGL.DGMOMGLHQYBCGLGL.Back",
      "Code" : "DGMOMHQYBCGLIsDeleteActionController",
      "Name" : "DGMOMHQYBCGLIsDeleteActionController",
      "Type" : "BEComponent",
      "BizobjectID" : "6ba49960-d811-d70f-8ae7-0fa0d20427fc"
    }
  }, {
    "DependentMetadata" : {
      "ID" : "3c479634-c85e-4388-aff7-7e407f808598",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYBCGLGL.DGMOMGLHQYBCGLGL.Back",
      "Code" : "DGMOMHQYBCGL.be",
      "Name" : "DGMOMHQYBCGL.be",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "6ba49960-d811-d70f-8ae7-0fa0d20427fc"
    }
  } ],
  "Content" : {
    "ID" : "2411284c-f58a-457a-a48e-b0a644976f14",
    "Code" : "DGMOMHQYBCGL",
    "Name" : "班次管理",
    "GeneratingAssembly" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYBCGLGL.DGMOMGLHQYBCGLGL.Back",
    "IsUseNamespaceConfig" : true,
    "VersionControlInfo" : {
      "VersionControlElementId" : "deaf183a-9edd-4efa-99e7-e5685f4bb9ff"
    },
    "IsSimplifyGen" : true,
    "MainObject" : {
      "ID" : "2005c9f3-54e8-47a1-b001-c2f923caff22",
      "Code" : "DGMOMHQYBCGL",
      "Name" : "班次管理",
      "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYBCGLGL.DGMOMGLHQYBCGLGL.Back.DGMOMHQYBCGL.DGMOMHQYBCGL",
      "ContainElements" : [ {
        "ID" : "f49a1263-e5b9-47a3-a251-6412c760dd2e",
        "LabelID" : "ID",
        "ChildAssociations" : [ ],
        "ColumnID" : "2a0d143a-8e73-4793-b13d-2a6ef9c90b73",
        "Code" : "ID",
        "Name" : "主键",
        "MDataType" : "String",
        "Length" : 36,
        "IsRequire" : true,
        "EnableRtrim" : true
      }, {
        "ID" : "deaf183a-9edd-4efa-99e7-e5685f4bb9ff",
        "LabelID" : "Version",
        "ChildAssociations" : [ ],
        "ColumnID" : "2f3e0501-a9c4-4588-b4fe-6e1ec8a7eb37",
        "Code" : "Version",
        "Name" : "版本",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "151f2c05-1efc-4a0d-a13d-4fb60713d899",
        "LabelID" : "BillStatus",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "ec2a0cb9-cdf4-4754-9b0b-97ba41605795",
          "LabelID" : "BillStatus_BillStatus",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "85ad711a-986e-49ad-96a5-f9f4f282549e",
          "Code" : "BillStatus_BillStatus",
          "Name" : "状态",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        } ],
        "ColumnID" : "85ad711a-986e-49ad-96a5-f9f4f282549e",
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
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYBCGLGL.DGMOMGLHQYBCGLGL.Back.DGMOMHQYBCGL.DGMOMHQYBCGL.BillStatus.Billing",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "Name" : "制单",
          "StringIndex" : "",
          "Value" : "Billing"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYBCGLGL.DGMOMGLHQYBCGLGL.Back.DGMOMHQYBCGL.DGMOMHQYBCGL.BillStatus.SubmitApproval",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "Name" : "提交审批",
          "StringIndex" : "",
          "Value" : "SubmitApproval"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYBCGLGL.DGMOMGLHQYBCGLGL.Back.DGMOMHQYBCGL.DGMOMHQYBCGL.BillStatus.Approved",
          "Index" : 2,
          "IsDefaultEnum" : false,
          "Name" : "审批通过",
          "StringIndex" : "",
          "Value" : "Approved"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYBCGLGL.DGMOMGLHQYBCGLGL.Back.DGMOMHQYBCGL.DGMOMHQYBCGL.BillStatus.ApprovalNotPassed",
          "Index" : 3,
          "IsDefaultEnum" : false,
          "Name" : "审批不通过",
          "StringIndex" : "",
          "Value" : "ApprovalNotPassed"
        } ],
        "MappingRelation" : [ {
          "ec2a0cb9-cdf4-4754-9b0b-97ba41605795" : "a0b19650-0101-468f-ae3f-40c76c0f06b0"
        } ]
      }, {
        "ID" : "457d9240-968c-47ad-9bf1-1b1d9a1dbfba",
        "LabelID" : "ProcessInstance",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "48c47395-01db-45dd-b0ce-2393466a355c",
          "LabelID" : "ProcessInstance_ProcessInstance",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "0a73ef60-db93-4286-aee2-11bb574b14a7",
          "Code" : "ProcessInstance_ProcessInstance",
          "Name" : "",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        } ],
        "ColumnID" : "0a73ef60-db93-4286-aee2-11bb574b14a7",
        "Code" : "ProcessInstance",
        "Name" : "流程实例",
        "MDataType" : "String",
        "Length" : 36,
        "IsUdt" : true,
        "EnableRtrim" : true,
        "UdtID" : "2e1beb7d-ad8f-4da3-a430-c8a7f2162135",
        "UdtName" : "流程实例",
        "MappingRelation" : [ {
          "48c47395-01db-45dd-b0ce-2393466a355c" : "2e1beb7d-ad8f-4da3-a430-c8a7f2162135"
        } ]
      }, {
        "ID" : "7274371f-631d-43f7-b1ab-eb5b22abea30",
        "LabelID" : "MomClassesCode",
        "ChildAssociations" : [ ],
        "ColumnID" : "69130e12-b8f8-4a87-8d06-2587a44c2cc1",
        "Code" : "MomClassesCode",
        "Name" : "班次编码",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "58b05652-eadc-4890-92f1-6e242c943ef2",
        "LabelID" : "MomClassesName",
        "ChildAssociations" : [ ],
        "ColumnID" : "1d0b8607-2f42-41f1-ada9-33fd2041d62b",
        "Code" : "MomClassesName",
        "Name" : "班次名称",
        "MDataType" : "String",
        "Length" : 3600,
        "EnableRtrim" : true
      }, {
        "ID" : "db7565c2-ce55-484c-bd9b-33843cedadce",
        "LabelID" : "MomAttendanceStart",
        "ChildAssociations" : [ ],
        "ColumnID" : "42af5967-cf09-4cce-9235-304075070b84",
        "Code" : "MomAttendanceStart",
        "Name" : "考勤开始时间",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "60d0695e-4449-49d0-9781-7cbf763e2d71",
        "LabelID" : "MomAttendanceEnd",
        "ChildAssociations" : [ ],
        "ColumnID" : "ddbdcaa7-1cdf-4a43-b254-adbb902cf2b5",
        "Code" : "MomAttendanceEnd",
        "Name" : "考勤接收时间",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "b2ad5fdf-32fc-466d-8a4c-35cef71a4067",
        "LabelID" : "MomAffiliatedCompany",
        "ChildAssociations" : [ ],
        "ColumnID" : "795f14fa-be08-4b2d-a541-edf12162cd99",
        "Code" : "MomAffiliatedCompany",
        "Name" : "所属公司",
        "MDataType" : "String",
        "Length" : 3600,
        "EnableRtrim" : true
      }, {
        "ID" : "65ff4297-4433-48c3-8981-e8b1bfd1a5d1",
        "LabelID" : "MomBy1",
        "ChildAssociations" : [ ],
        "ColumnID" : "a9732fd7-f91f-4526-931a-2fc163dfb5f5",
        "Code" : "MomBy1",
        "Name" : "备用字段1",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "8f9447cb-9057-4b7a-9ade-f98611995940",
        "LabelID" : "MomBy2",
        "ChildAssociations" : [ ],
        "ColumnID" : "e6d48be2-5c1e-45bb-9aca-f57d7871cb7a",
        "Code" : "MomBy2",
        "Name" : "备用字段2",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "c2a134f8-d932-4992-bbf1-2b0ac8f5eae4",
        "LabelID" : "MomBy3",
        "ChildAssociations" : [ ],
        "ColumnID" : "f122eaa8-10d0-4bcc-8d9e-d32f6621f598",
        "Code" : "MomBy3",
        "Name" : "备用字段3",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "a917ac2c-3909-4587-a7bd-b095098e0fe4",
        "LabelID" : "MomBy4",
        "ChildAssociations" : [ ],
        "ColumnID" : "6db82ff6-ab18-4c4d-af20-67a6bb7f9965",
        "Code" : "MomBy4",
        "Name" : "备用字段4",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "e3129b39-2f59-499e-b50a-c59f9aef514e",
        "LabelID" : "MomBy5",
        "ChildAssociations" : [ ],
        "ColumnID" : "72fd3cb5-2e3b-4d39-84fa-33662ec5e6af",
        "Code" : "MomBy5",
        "Name" : "备用字段5",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "e507c227-9b58-44c6-8b80-3e43c8d43727",
        "LabelID" : "MomBy6",
        "ChildAssociations" : [ ],
        "ColumnID" : "84c10fbc-0ea2-4317-a3f1-3bffab2532dd",
        "Code" : "MomBy6",
        "Name" : "备用字段6",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "d6719cd5-88f8-416a-aef0-17ba2ac5c4c5",
        "LabelID" : "MomBy7",
        "ChildAssociations" : [ ],
        "ColumnID" : "0d92f5eb-1b19-4738-ad90-b2817bd53a77",
        "Code" : "MomBy7",
        "Name" : "备用字段7",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "670c2072-3c0b-4fc2-b002-9e396789237e",
        "LabelID" : "MomBy8",
        "ChildAssociations" : [ ],
        "ColumnID" : "b3b65c87-3a04-436d-a823-949ee2126b39",
        "Code" : "MomBy8",
        "Name" : "备用字段8",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "0d1c032a-2e33-48cc-830b-bd593e11871d",
        "LabelID" : "MomBy9",
        "ChildAssociations" : [ ],
        "ColumnID" : "34d40cb8-afa1-4916-88c5-90e8f3b1f956",
        "Code" : "MomBy9",
        "Name" : "备用字段9",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "ee9a7b6c-ee26-4896-9406-7775a4fe7e0a",
        "LabelID" : "MomBy10",
        "ChildAssociations" : [ ],
        "ColumnID" : "b7a5281e-634a-41d2-9c70-9a80ed226667",
        "Code" : "MomBy10",
        "Name" : "备用字段10",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "94e4019d-8366-4414-ab91-c72745243b11",
        "LabelID" : "MomCreateEdit",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "49794973-1510-41c6-9c74-3f9b0a5f09de",
          "LabelID" : "MomCreateEdit_CreatedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "fe2ff108-d8e1-4b7c-8f24-98c848548966",
          "Code" : "MomCreateEdit_CreatedBy",
          "Name" : "创建人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "bf3e4794-72fb-48c0-833d-41bcc4de7371",
          "LabelID" : "MomCreateEdit_CreatedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "791d68fd-4981-44ee-a419-859264e6e48a",
          "Code" : "MomCreateEdit_CreatedOn",
          "Name" : "创建时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "915cc0ba-8887-4662-bacb-cf1af1bff7c6",
          "LabelID" : "MomCreateEdit_LastChangedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "6e0d48cb-c8a9-47ee-812b-6166df927e49",
          "Code" : "MomCreateEdit_LastChangedBy",
          "Name" : "最后修改人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "b3c02e89-35b0-4572-9a9e-ab1f330d175c",
          "LabelID" : "MomCreateEdit_LastChangedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "bd68a5d0-6b60-48ca-8d5c-592072b357ce",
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
          "49794973-1510-41c6-9c74-3f9b0a5f09de" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
        }, {
          "b3c02e89-35b0-4572-9a9e-ab1f330d175c" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
        }, {
          "915cc0ba-8887-4662-bacb-cf1af1bff7c6" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
        }, {
          "bf3e4794-72fb-48c0-833d-41bcc4de7371" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
        } ]
      }, {
        "ID" : "88deff87-002a-420c-a6eb-03ab739b1a64",
        "LabelID" : "MomlsAbandon",
        "ChildAssociations" : [ ],
        "ColumnID" : "580bf652-df1e-42f0-a12a-cb5ae925bed3",
        "Code" : "MomlsAbandon",
        "Name" : "是否弃用(0:否，1: 是)",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "350f5113-55d8-4880-8039-e4801e9f8a16",
        "LabelID" : "MomDataState",
        "ChildAssociations" : [ ],
        "ColumnID" : "ee8d9c8b-eb6a-4960-98c9-90196ec4e264",
        "Code" : "MomDataState",
        "Name" : "数据状态(0:有效，1:无效)",
        "MDataType" : "String",
        "DefaultValue" : "0",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "ac943dd1-da35-4cbf-b30a-b024379ae7c3",
        "LabelID" : "MomDataStatus",
        "ChildAssociations" : [ ],
        "ColumnID" : "424782fb-5819-468c-a2a3-46935a3a3577",
        "Code" : "MomDataStatus",
        "Name" : "逻辑删除",
        "MDataType" : "Boolean",
        "Length" : 1,
        "EnableRtrim" : true
      } ],
      "RefObjectName" : "40de796e-9ebc-4729-96b9-058b16cc7ebe",
      "BizActions" : [ {
        "ID" : "b321e603-985c-4b56-89ce-cde4900fd84c",
        "Code" : "IsDelete",
        "Name" : "逻辑删除",
        "ComponentId" : "25df245a-cb77-406d-8e21-ff605556d431",
        "ComponentName" : "DGMOMHQYBCGLIsDeleteActionController",
        "Parameters" : [ {
          "ID" : "afef163b-9df0-48df-89bf-4b0c25bb3535",
          "ParamCode" : "flag",
          "ParamName" : "parameter1",
          "ParameterType" : 0,
          "Assembly" : "mscorlib.dll",
          "ClassName" : "System.String",
          "JavaClassName" : "java.lang.String"
        } ],
        "ReturnValue" : {
          "ID" : "cc7c34ec-2e8c-4e39-a394-b80c55f0ce8a",
          "ParameterType" : 0,
          "Assembly" : "mscorlib.dll",
          "ClassName" : "Void",
          "JavaClassName" : "void",
          "Mode" : 1
        }
      } ],
      "LogicDeleteControlInfo" : {
        "EnableLogicDelete" : true,
        "LogicDeleteControlElementId" : "ac943dd1-da35-4cbf-b30a-b024379ae7c3"
      },
      "ColumnGenerateID" : {
        "ColumnParameters" : [ ],
        "ElementID" : "f49a1263-e5b9-47a3-a251-6412c760dd2e",
        "GenerateType" : "Guid"
      },
      "ContainConstraints" : [ {
        "ID" : "96a45e6b-ff64-4085-8484-267c39abea8f",
        "Code" : "bcys",
        "Name" : "班次管理",
        "ConstraintMessage" : "注意字段需要唯一",
        "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYBCGLGL.DGMOMGLHQYBCGLGL.Back.DGMOMHQYBCGL.DGMOMHQYBCGL.bcys",
        "ElementList" : [ {
          "ID" : "7274371f-631d-43f7-b1ab-eb5b22abea30",
          "LabelID" : "MomClassesCode",
          "ChildAssociations" : [ ],
          "ColumnID" : "69130e12-b8f8-4a87-8d06-2587a44c2cc1",
          "Code" : "MomClassesCode",
          "Name" : "班次编码",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        } ]
      } ],
      "BelongModelID" : "2411284c-f58a-457a-a48e-b0a644976f14"
    },
    "Variables" : {
      "ID" : "851d006c-4bcc-4d0c-9d1e-d3d127e814ae",
      "Code" : "DGMOMHQYBCGLVariable",
      "Name" : "班次管理变量",
      "I18nResourceInfoPrefix" : ""
    },
    "BizMgrActions" : [ {
      "ID" : "27a8ee7e-44bf-4144-ab77-353a49837fa0",
      "Code" : "IsDelete",
      "Name" : "逻辑删除",
      "ComponentId" : "ae678fbd-0873-42d6-af3e-bd3716d4401e",
      "ComponentName" : "DGMOMHQYBCGLIsDeleteMgrActionController",
      "Parameters" : [ {
        "ID" : "b2281872-ebdf-42e2-9836-f3ae03aec259",
        "ParamCode" : "id",
        "ParamName" : "删除数据id",
        "ParameterType" : 0,
        "CollectionParameterType" : 2,
        "Assembly" : "mscorlib.dll",
        "ClassName" : "System.String",
        "JavaClassName" : "java.lang.String"
      }, {
        "ID" : "9d7541e0-19bf-4c73-a045-efd24891517f",
        "ParamCode" : "flag",
        "ParamName" : "删除数据标识",
        "ParameterType" : 0,
        "Assembly" : "mscorlib.dll",
        "ClassName" : "System.String",
        "JavaClassName" : "java.lang.String"
      } ],
      "ReturnValue" : {
        "ID" : "484f90d9-42d7-4800-a9d7-20e27d34e31e",
        "ParameterType" : 0,
        "Assembly" : "mscorlib.dll",
        "ClassName" : "Void",
        "JavaClassName" : "void",
        "Mode" : 1
      }
    } ],
    "ComponentAssemblyName" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYBCGLGL.DGMOMGLHQYBCGLGL.Back",
    "EnableApproval" : true
  },
  "ExtendRule" : null,
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYBCGLGL/bo-dgmomglhqybcglgl-back/metadata/be",
  "ExtendProperty" : "{\"enableEntryBills\":true}",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}