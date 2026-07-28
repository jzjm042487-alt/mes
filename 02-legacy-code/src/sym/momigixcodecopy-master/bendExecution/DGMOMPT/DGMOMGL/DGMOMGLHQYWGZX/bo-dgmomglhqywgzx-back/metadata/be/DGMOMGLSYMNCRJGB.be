{
  "Header" : {
    "Code" : "DGMOMGLSYMNCRJGB",
    "Type" : "GSPBusinessEntity",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back",
    "CertId" : null,
    "Name" : "NCR结果接收表",
    "FileName" : "DGMOMGLSYMNCRJGB.be",
    "BizobjectID" : "b8480bfb-4ebb-acd3-87e3-547a1fcb44de",
    "Language" : null,
    "Extendable" : false,
    "NameLanguage" : {
      "zh-CHS" : "NCR结果接收表",
      "en" : "",
      "zh-CHT" : ""
    },
    "ID" : "4bc0aa57-3705-43df-ba2a-74de55d773c7",
    "IsTranslating" : false
  },
  "Refs" : [ {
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
      "ID" : "21b696ed-b8e1-43a4-9f76-ab0d85d514fe",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back",
      "Code" : "DGMOMGLSYMNCRJGB.be",
      "Name" : "DGMOMGLSYMNCRJGB.be",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "b8480bfb-4ebb-acd3-87e3-547a1fcb44de"
    }
  } ],
  "Content" : {
    "ID" : "4bc0aa57-3705-43df-ba2a-74de55d773c7",
    "Code" : "DGMOMGLSYMNCRJGB",
    "Name" : "NCR结果接收表",
    "GeneratingAssembly" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back",
    "JavaGeneratingAssembly" : "com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.back",
    "IsUseNamespaceConfig" : true,
    "VersionControlInfo" : {
      "VersionControlElementId" : "40a2f3e5-06f5-42e4-b3ae-e192be144372"
    },
    "IsSimplifyGen" : true,
    "MainObject" : {
      "ID" : "7dc1f2d3-d89b-4a4d-ae74-c6ae99c857c7",
      "Code" : "DGMOMGLSYMNCRJGB",
      "Name" : "NCR结果接收表",
      "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMNCRJGB.DGMOMGLSYMNCRJGB",
      "ContainElements" : [ {
        "ID" : "659ad2bd-ffa0-463f-b390-3ab16a3c4553",
        "LabelID" : "ID",
        "ChildAssociations" : [ ],
        "ColumnID" : "1eff408a-3abe-4174-9bea-84c208a4e04a",
        "Code" : "ID",
        "Name" : "主键",
        "MDataType" : "String",
        "Length" : 36,
        "IsRequire" : true,
        "EnableRtrim" : true
      }, {
        "ID" : "40a2f3e5-06f5-42e4-b3ae-e192be144372",
        "LabelID" : "Version",
        "ChildAssociations" : [ ],
        "ColumnID" : "65f0ae9a-9a02-41a6-a407-c3ccc9bbb737",
        "Code" : "Version",
        "Name" : "版本",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "5a6fb283-10e5-49de-8241-024c89cebbc0",
        "LabelID" : "BillStatus",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "e3dfa10c-56c7-4f70-a7be-599c21c90f4f",
          "LabelID" : "BillStatus_BillStatus",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "e8c786ad-caef-49b9-89fb-d483b85f76a0",
          "Code" : "BillStatus_BillStatus",
          "Name" : "状态",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        } ],
        "ColumnID" : "e8c786ad-caef-49b9-89fb-d483b85f76a0",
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
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMNCRJGB.DGMOMGLSYMNCRJGB.BillStatus.Billing",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "",
          "Value" : "Billing",
          "Name" : "制单"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMNCRJGB.DGMOMGLSYMNCRJGB.BillStatus.SubmitApproval",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "",
          "Value" : "SubmitApproval",
          "Name" : "提交审批"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMNCRJGB.DGMOMGLSYMNCRJGB.BillStatus.Approved",
          "Index" : 2,
          "IsDefaultEnum" : false,
          "StringIndex" : "",
          "Value" : "Approved",
          "Name" : "审批通过"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMNCRJGB.DGMOMGLSYMNCRJGB.BillStatus.ApprovalNotPassed",
          "Index" : 3,
          "IsDefaultEnum" : false,
          "StringIndex" : "",
          "Value" : "ApprovalNotPassed",
          "Name" : "审批不通过"
        } ],
        "MappingRelation" : [ {
          "e3dfa10c-56c7-4f70-a7be-599c21c90f4f" : "a0b19650-0101-468f-ae3f-40c76c0f06b0"
        } ]
      }, {
        "ID" : "4c83389a-6705-4622-893f-889a0aa27556",
        "LabelID" : "ProcessInstance",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "ac1e7eaf-fd57-4186-b385-1b30826e1e2e",
          "LabelID" : "ProcessInstance_ProcessInstance",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "92adbf49-88d4-49eb-9d2d-04a579bcc74b",
          "Code" : "ProcessInstance_ProcessInstance",
          "Name" : "",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        } ],
        "ColumnID" : "92adbf49-88d4-49eb-9d2d-04a579bcc74b",
        "Code" : "ProcessInstance",
        "Name" : "流程实例",
        "MDataType" : "String",
        "Length" : 36,
        "IsUdt" : true,
        "EnableRtrim" : true,
        "UdtID" : "2e1beb7d-ad8f-4da3-a430-c8a7f2162135",
        "UdtName" : "流程实例",
        "MappingRelation" : [ {
          "ac1e7eaf-fd57-4186-b385-1b30826e1e2e" : "2e1beb7d-ad8f-4da3-a430-c8a7f2162135"
        } ]
      }, {
        "ID" : "58064a79-d48b-4268-856f-10fdc4bbe62f",
        "LabelID" : "MomCreateEdit",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "854e92a3-8403-40cb-ac00-3b727b0b33c6",
          "LabelID" : "MomCreateEdit_CreatedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "fbb38475-6581-49b4-abbe-70a84a2d706d",
          "Code" : "MomCreateEdit_CreatedBy",
          "Name" : "创建人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "ba3308cf-17f0-4d1e-9083-8b21b88cccc0",
          "LabelID" : "MomCreateEdit_CreatedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "dc17edf4-f7fd-421e-8bbb-4fd74471d156",
          "Code" : "MomCreateEdit_CreatedOn",
          "Name" : "创建时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "6e5d2b6e-4239-41b5-89ca-a2054b5d460c",
          "LabelID" : "MomCreateEdit_LastChangedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "c200f214-b3a7-44bf-8594-7108dadc6a49",
          "Code" : "MomCreateEdit_LastChangedBy",
          "Name" : "最后修改人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "3bbce435-367b-4b4e-9faf-e60697f2256a",
          "LabelID" : "MomCreateEdit_LastChangedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "63f03b7b-bbbe-4ef4-ac90-b4e1d2c6c647",
          "Code" : "MomCreateEdit_LastChangedOn",
          "Name" : "最后修改时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "564374f4-ee0d-4d0a-a58a-c97ffbc3a617",
          "LabelID" : "MomCreateEdit_CreatedById",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "67960ee4-27dc-40d2-8b26-ca2044b9a879",
          "Code" : "MomCreateEdit_CreatedById",
          "Name" : "创建人ID",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "41290bdc-909f-4d9b-b1de-4a3061d48266",
          "LabelID" : "MomCreateEdit_LastChangedById",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "9fe7de28-a072-4f8f-99b7-b14f8ed2c714",
          "Code" : "MomCreateEdit_LastChangedById",
          "Name" : "最后修改人ID",
          "MDataType" : "String",
          "Length" : 36,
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
          "854e92a3-8403-40cb-ac00-3b727b0b33c6" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
        }, {
          "ba3308cf-17f0-4d1e-9083-8b21b88cccc0" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
        }, {
          "6e5d2b6e-4239-41b5-89ca-a2054b5d460c" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
        }, {
          "564374f4-ee0d-4d0a-a58a-c97ffbc3a617" : "cd3da972-a671-4a90-82ba-273972ffa1ab"
        }, {
          "3bbce435-367b-4b4e-9faf-e60697f2256a" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
        }, {
          "41290bdc-909f-4d9b-b1de-4a3061d48266" : "5001a33f-bc80-478d-a669-a4728588686c"
        } ]
      }, {
        "ID" : "71210351-e37d-43fa-86ff-ef2963e8079a",
        "LabelID" : "MomDataState",
        "ChildAssociations" : [ ],
        "ColumnID" : "7ca164dc-feca-4a41-b753-8a646542f575",
        "Code" : "MomDataState",
        "Name" : "数据状态(0:有效，1:无效)",
        "MDataType" : "Boolean",
        "Length" : 1,
        "EnableRtrim" : true
      }, {
        "ID" : "96c49aed-67c8-49df-a204-9d7d1bf54136",
        "LabelID" : "taskID",
        "ChildAssociations" : [ ],
        "ColumnID" : "b210bcce-4cb2-41c7-a635-5f959f017647",
        "Code" : "taskID",
        "Name" : "任务id",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "f33239f7-910e-439d-8f03-9dc56980df42",
        "LabelID" : "batch",
        "ChildAssociations" : [ ],
        "ColumnID" : "17dc699e-7a53-48ef-b692-55e9c85b3b6f",
        "Code" : "batch",
        "Name" : "分批号（小号）",
        "MDataType" : "String",
        "Length" : 50,
        "EnableRtrim" : true
      }, {
        "ID" : "0161d090-0506-48c8-8f77-83694cf469c0",
        "LabelID" : "ncrCode",
        "ChildAssociations" : [ ],
        "ColumnID" : "2a36b687-bdd1-4cea-9ad6-06d4503665a2",
        "Code" : "ncrCode",
        "Name" : "NCR编号",
        "MDataType" : "String",
        "Length" : 50,
        "EnableRtrim" : true
      }, {
        "ID" : "56699435-9ced-4034-9519-8e2620f46ecf",
        "LabelID" : "ncrId",
        "ChildAssociations" : [ ],
        "ColumnID" : "29c4055c-8829-493a-b9f3-0c4485ab6871",
        "Code" : "ncrId",
        "Name" : "NCR唯一标识",
        "MDataType" : "String",
        "Length" : 50,
        "EnableRtrim" : true
      }, {
        "ID" : "b62fc480-4cf2-478c-809e-dd789b5a4d37",
        "LabelID" : "handMsg",
        "ChildAssociations" : [ ],
        "ColumnID" : "3d2ee75d-12c7-4388-8810-c7718e786cf6",
        "Code" : "handMsg",
        "Name" : "处理意见",
        "MDataType" : "String",
        "Length" : 500,
        "EnableRtrim" : true
      } ],
      "RefObjectName" : "b99d0214-9822-4016-8a64-e5d1dfd94072",
      "ColumnGenerateID" : {
        "ColumnParameters" : [ ],
        "ElementID" : "659ad2bd-ffa0-463f-b390-3ab16a3c4553",
        "GenerateType" : "Guid"
      },
      "BelongModelID" : "4bc0aa57-3705-43df-ba2a-74de55d773c7"
    },
    "Variables" : {
      "ID" : "42412041-442a-4659-8694-59a4538dfc46",
      "Code" : "DGMOMGLSYMNCRJGBVariable",
      "Name" : "NCR结果接收表变量",
      "I18nResourceInfoPrefix" : ""
    },
    "ComponentAssemblyName" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back",
    "EnableApproval" : true
  },
  "ExtendRule" : null,
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYWGZX/bo-dgmomglhqywgzx-back/metadata/be",
  "ExtendProperty" : "{\"enableEntryBills\":true}",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}