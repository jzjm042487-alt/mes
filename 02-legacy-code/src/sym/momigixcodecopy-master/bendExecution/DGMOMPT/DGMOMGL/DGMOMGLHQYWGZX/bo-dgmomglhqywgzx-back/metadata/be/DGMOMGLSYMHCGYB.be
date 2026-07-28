{
  "Header" : {
    "Code" : "DGMOMGLSYMHCGYB",
    "Type" : "GSPBusinessEntity",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back",
    "CertId" : null,
    "Name" : "焊材工艺表",
    "FileName" : "DGMOMGLSYMHCGYB.be",
    "BizobjectID" : "b8480bfb-4ebb-acd3-87e3-547a1fcb44de",
    "Language" : null,
    "Extendable" : false,
    "NameLanguage" : {
      "zh-CHS" : "焊材工艺表",
      "en" : "",
      "zh-CHT" : ""
    },
    "ID" : "4e705edc-a07a-4f11-82df-9dffaa2a25ac",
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
      "ID" : "14e18c61-1516-454e-afcb-0f74c6282e48",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back",
      "Code" : "DGMOMGLSYMHCGYB.be",
      "Name" : "DGMOMGLSYMHCGYB.be",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "b8480bfb-4ebb-acd3-87e3-547a1fcb44de"
    }
  } ],
  "Content" : {
    "ID" : "4e705edc-a07a-4f11-82df-9dffaa2a25ac",
    "Code" : "DGMOMGLSYMHCGYB",
    "Name" : "焊材工艺表",
    "GeneratingAssembly" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back",
    "JavaGeneratingAssembly" : "com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.back",
    "IsUseNamespaceConfig" : true,
    "VersionControlInfo" : {
      "VersionControlElementId" : "416f07b2-00a8-473f-a808-fd13218abd90"
    },
    "IsSimplifyGen" : true,
    "MainObject" : {
      "ID" : "9f42c3e5-3573-4cdc-ace0-7f3021221381",
      "Code" : "DGMOMGLSYMHCGYB",
      "Name" : "焊材工艺表",
      "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMHCGYB.DGMOMGLSYMHCGYB",
      "ContainElements" : [ {
        "ID" : "eb044409-e93a-44f7-a7d3-8dcab6beba3e",
        "LabelID" : "ID",
        "ChildAssociations" : [ ],
        "ColumnID" : "4239b4c9-c115-40e9-a5fd-7ee0a833cc3c",
        "Code" : "ID",
        "Name" : "主键",
        "MDataType" : "String",
        "Length" : 36,
        "IsRequire" : true,
        "EnableRtrim" : true
      }, {
        "ID" : "416f07b2-00a8-473f-a808-fd13218abd90",
        "LabelID" : "Version",
        "ChildAssociations" : [ ],
        "ColumnID" : "18b0505c-dfce-427f-adb4-f4f385eef40e",
        "Code" : "Version",
        "Name" : "版本",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "da00b90c-1641-4971-b830-39846f8f36df",
        "LabelID" : "BillStatus",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "d1eaed95-7e7e-49fa-8503-d4231f9aed1d",
          "LabelID" : "BillStatus_BillStatus",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "3cdaa30a-8947-4c6a-860f-16a0bf631daf",
          "Code" : "BillStatus_BillStatus",
          "Name" : "状态",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        } ],
        "ColumnID" : "3cdaa30a-8947-4c6a-860f-16a0bf631daf",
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
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMHCGYB.DGMOMGLSYMHCGYB.BillStatus.Billing",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "",
          "Value" : "Billing",
          "Name" : "制单"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMHCGYB.DGMOMGLSYMHCGYB.BillStatus.SubmitApproval",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "",
          "Value" : "SubmitApproval",
          "Name" : "提交审批"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMHCGYB.DGMOMGLSYMHCGYB.BillStatus.Approved",
          "Index" : 2,
          "IsDefaultEnum" : false,
          "StringIndex" : "",
          "Value" : "Approved",
          "Name" : "审批通过"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMHCGYB.DGMOMGLSYMHCGYB.BillStatus.ApprovalNotPassed",
          "Index" : 3,
          "IsDefaultEnum" : false,
          "StringIndex" : "",
          "Value" : "ApprovalNotPassed",
          "Name" : "审批不通过"
        } ],
        "MappingRelation" : [ {
          "d1eaed95-7e7e-49fa-8503-d4231f9aed1d" : "a0b19650-0101-468f-ae3f-40c76c0f06b0"
        } ]
      }, {
        "ID" : "f90387b0-cd28-4fdf-8da9-a116102ff26c",
        "LabelID" : "ProcessInstance",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "a308de55-d2df-42b3-9422-e6967e44ae4f",
          "LabelID" : "ProcessInstance_ProcessInstance",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "4779e8bc-d040-406b-b8c9-894e5ee0bc9c",
          "Code" : "ProcessInstance_ProcessInstance",
          "Name" : "",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        } ],
        "ColumnID" : "4779e8bc-d040-406b-b8c9-894e5ee0bc9c",
        "Code" : "ProcessInstance",
        "Name" : "流程实例",
        "MDataType" : "String",
        "Length" : 36,
        "IsUdt" : true,
        "EnableRtrim" : true,
        "UdtID" : "2e1beb7d-ad8f-4da3-a430-c8a7f2162135",
        "UdtName" : "流程实例",
        "MappingRelation" : [ {
          "a308de55-d2df-42b3-9422-e6967e44ae4f" : "2e1beb7d-ad8f-4da3-a430-c8a7f2162135"
        } ]
      }, {
        "ID" : "475fcea8-1924-48ea-9e95-f9dc26ed81ba",
        "LabelID" : "MomCreateEdit",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "1f44ce84-e765-4f31-b40a-b681436cdfca",
          "LabelID" : "MomCreateEdit_CreatedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "5d762efa-e7fa-41bf-8644-0cdaca28a438",
          "Code" : "MomCreateEdit_CreatedBy",
          "Name" : "创建人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "abf46d6a-9a5f-458d-84ca-bb499157f814",
          "LabelID" : "MomCreateEdit_CreatedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "fe590d86-0540-425c-be1d-40a603c59d23",
          "Code" : "MomCreateEdit_CreatedOn",
          "Name" : "创建时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "bc2111a6-fb36-4188-8395-32f066509db7",
          "LabelID" : "MomCreateEdit_LastChangedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "f36c744d-0b6a-4c3e-b4da-1cabecec7e66",
          "Code" : "MomCreateEdit_LastChangedBy",
          "Name" : "最后修改人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "75141053-c05f-4a63-aed2-424b5632d7a1",
          "LabelID" : "MomCreateEdit_LastChangedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "44abb670-ff28-4dc2-ad37-7f831754f767",
          "Code" : "MomCreateEdit_LastChangedOn",
          "Name" : "最后修改时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "6b0f2a41-2f8c-416b-b91b-8e5e655250ca",
          "LabelID" : "MomCreateEdit_CreatedById",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "0dba5e38-6490-424b-a0f6-52eb9a443b30",
          "Code" : "MomCreateEdit_CreatedById",
          "Name" : "创建人ID",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "8bc52f13-44b9-4633-a1a8-046665740009",
          "LabelID" : "MomCreateEdit_LastChangedById",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "8b42ffa0-fe3a-4e83-8685-91810cafe749",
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
          "8bc52f13-44b9-4633-a1a8-046665740009" : "5001a33f-bc80-478d-a669-a4728588686c"
        }, {
          "abf46d6a-9a5f-458d-84ca-bb499157f814" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
        }, {
          "6b0f2a41-2f8c-416b-b91b-8e5e655250ca" : "cd3da972-a671-4a90-82ba-273972ffa1ab"
        }, {
          "1f44ce84-e765-4f31-b40a-b681436cdfca" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
        }, {
          "bc2111a6-fb36-4188-8395-32f066509db7" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
        }, {
          "75141053-c05f-4a63-aed2-424b5632d7a1" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
        } ]
      }, {
        "ID" : "24ebd791-a2da-4013-b1a7-bd0ee0458cf1",
        "LabelID" : "MomDataState",
        "ChildAssociations" : [ ],
        "ColumnID" : "c42c292e-a5c3-4a14-a47a-39967ab99b4e",
        "Code" : "MomDataState",
        "Name" : "数据状态(0:有效，1:无效)",
        "MDataType" : "Boolean",
        "Length" : 1,
        "EnableRtrim" : true
      }, {
        "ID" : "48759d86-d4cc-41cb-b553-9c0b899149f7",
        "LabelID" : "StructuralComponent",
        "ChildAssociations" : [ ],
        "ColumnID" : "3a414ad1-41bf-4a8f-a72f-2c66ff3a94fb",
        "Code" : "StructuralComponent",
        "Name" : "结构件",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "6495f7ee-dfa5-4536-8f02-9f64b3055084",
        "LabelID" : "BaseMaterial1",
        "ChildAssociations" : [ ],
        "ColumnID" : "48c62447-ad91-4081-a333-fdc3058e15e9",
        "Code" : "BaseMaterial1",
        "Name" : "母材材质1",
        "MDataType" : "String",
        "Length" : 100,
        "EnableRtrim" : false
      }, {
        "ID" : "ef6fc691-3a26-4780-933e-61c53b9edc92",
        "LabelID" : "BaseMaterial2",
        "ChildAssociations" : [ ],
        "ColumnID" : "3623b669-cb21-497b-af71-12ad2549bd23",
        "Code" : "BaseMaterial2",
        "Name" : "母材材质2",
        "MDataType" : "String",
        "Length" : 100,
        "EnableRtrim" : true
      }, {
        "ID" : "f717c708-db4b-4cb7-bdab-b38ce44c3fa9",
        "LabelID" : "WeldingMethod",
        "ChildAssociations" : [ ],
        "ColumnID" : "97f3bf9e-d5fd-45b6-80d6-1ef1fa8a2a04",
        "Code" : "WeldingMethod",
        "Name" : "焊接方法",
        "MDataType" : "String",
        "Length" : 100,
        "EnableRtrim" : true
      }, {
        "ID" : "4dc711d4-9cff-46d0-9cdb-f3acee8104d5",
        "LabelID" : "WeldingMaterialGrade",
        "ChildAssociations" : [ ],
        "ColumnID" : "27c65fb6-710c-47df-a122-65ec516b8895",
        "Code" : "WeldingMaterialGrade",
        "Name" : "焊材牌号",
        "MDataType" : "String",
        "Length" : 100,
        "EnableRtrim" : true
      }, {
        "ID" : "c6c83f14-b08f-4fc5-b80b-eb4053f5305c",
        "LabelID" : "Specifications",
        "ChildAssociations" : [ ],
        "ColumnID" : "d46f79e2-a6f5-4f0c-9ecd-3898abf8b249",
        "Code" : "Specifications",
        "Name" : "焊材规格",
        "MDataType" : "String",
        "Length" : 100,
        "EnableRtrim" : true
      }, {
        "ID" : "96488bd1-ed16-4e53-9234-f1a65d3b140d",
        "LabelID" : "WeldingCurrent",
        "ChildAssociations" : [ ],
        "ColumnID" : "a0e2eeed-3dc2-4c9a-bc4e-ec3705d4b0a1",
        "Code" : "WeldingCurrent",
        "Name" : "焊接电流",
        "MDataType" : "String",
        "Length" : 100,
        "EnableRtrim" : true
      }, {
        "ID" : "85df8d2a-5a84-48ae-8ee9-3d38fc481a4c",
        "LabelID" : "WeldingVoltage",
        "ChildAssociations" : [ ],
        "ColumnID" : "238f9868-c6d6-4ae4-bd09-173f7de2f538",
        "Code" : "WeldingVoltage",
        "Name" : "焊接电压",
        "MDataType" : "String",
        "Length" : 100,
        "EnableRtrim" : true
      }, {
        "ID" : "de1342c9-d83f-4e85-a4d3-0d4ebcc0b7fc",
        "LabelID" : "WeldingSpeed",
        "ChildAssociations" : [ ],
        "ColumnID" : "557127ce-e762-4414-b724-b8b0fd99b99f",
        "Code" : "WeldingSpeed",
        "Name" : "焊接速度",
        "MDataType" : "String",
        "Length" : 100,
        "EnableRtrim" : true
      }, {
        "ID" : "8e30b638-335f-45b4-9aeb-caf5ac9884e5",
        "LabelID" : "PreheatingTemperature",
        "ChildAssociations" : [ ],
        "ColumnID" : "da7cd62f-1031-460c-a42a-283ec7090383",
        "Code" : "PreheatingTemperature",
        "Name" : "预热温度",
        "MDataType" : "String",
        "Length" : 100,
        "EnableRtrim" : true
      }, {
        "ID" : "9b40c90a-71b7-4a5a-a64e-d8b096a6f061",
        "LabelID" : "InterpassTemperature",
        "ChildAssociations" : [ ],
        "ColumnID" : "0fc402b2-b5c3-4e80-8e6e-b29d4c0d5676",
        "Code" : "InterpassTemperature",
        "Name" : "层间温度",
        "MDataType" : "String",
        "Length" : 100,
        "EnableRtrim" : true
      }, {
        "ID" : "0fe78f49-88be-402c-abe5-688e8119b502",
        "LabelID" : "MomNotes",
        "ChildAssociations" : [ ],
        "ColumnID" : "df2eb564-fe67-49c0-9f98-0a7252428f07",
        "Code" : "MomNotes",
        "Name" : "备注",
        "MDataType" : "String",
        "Length" : 500,
        "EnableRtrim" : true
      } ],
      "RefObjectName" : "db4525a0-4e86-463f-9fa9-026a8ea5df6d",
      "LogicDeleteControlInfo" : {
        "EnableLogicDelete" : true,
        "LogicDeleteControlElementId" : "24ebd791-a2da-4013-b1a7-bd0ee0458cf1"
      },
      "ColumnGenerateID" : {
        "ColumnParameters" : [ ],
        "ElementID" : "eb044409-e93a-44f7-a7d3-8dcab6beba3e",
        "GenerateType" : "Guid"
      },
      "BelongModelID" : "4e705edc-a07a-4f11-82df-9dffaa2a25ac"
    },
    "Variables" : {
      "ID" : "607db1e5-d609-4c7f-8352-a4cd2665a4a0",
      "Code" : "DGMOMGLSYMHCGYBVariable",
      "Name" : "焊材工艺表变量",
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