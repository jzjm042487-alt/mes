{
  "Header" : {
    "Code" : "DGMOMGLSYMXTSJSBLX",
    "Type" : "GSPBusinessEntity",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMXTSJSBGL.DGMOMGLSYMXTSJSBGL.Back",
    "CertId" : null,
    "Name" : "设备类型",
    "FileName" : "DGMOMGLSYMXTSJSBLX.be",
    "BizobjectID" : "6412523c-ca77-55aa-946e-4752a00e22bb",
    "Language" : null,
    "Extendable" : false,
    "ID" : "0ac86a66-2a62-4f96-b8ca-7bca3674a07b",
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
      "ID" : "fdf84e2e-493e-468c-a7fa-912eb50aff29",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMXTSJSBGL.DGMOMGLSYMXTSJSBGL.Back",
      "Code" : "DGMOMGLSYMXTSJSBLX.be",
      "Name" : "DGMOMGLSYMXTSJSBLX.be",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "6412523c-ca77-55aa-946e-4752a00e22bb"
    }
  } ],
  "Content" : {
    "ID" : "0ac86a66-2a62-4f96-b8ca-7bca3674a07b",
    "Code" : "DGMOMGLSYMXTSJSBLX",
    "Name" : "设备类型",
    "GeneratingAssembly" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMXTSJSBGL.DGMOMGLSYMXTSJSBGL.Back",
    "IsUseNamespaceConfig" : true,
    "VersionControlInfo" : {
      "VersionControlElementId" : "f04ff3e9-a8e0-44c1-adce-6452d5e1b8c4"
    },
    "IsSimplifyGen" : true,
    "MainObject" : {
      "ID" : "6cdd95af-ddde-4b14-816e-168e1136a300",
      "Code" : "DGMOMGLSYMXTSJSBLX",
      "Name" : "设备类型",
      "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMXTSJSBGL.DGMOMGLSYMXTSJSBGL.Back.DGMOMGLSYMXTSJSBLX.DGMOMGLSYMXTSJSBLX",
      "ContainElements" : [ {
        "ID" : "10bb537c-e048-4cfc-be33-15bd48c46d6b",
        "LabelID" : "ID",
        "ChildAssociations" : [ ],
        "ColumnID" : "d29e25b9-b6c8-4af4-9a3e-f76893eb9457",
        "Code" : "ID",
        "Name" : "主键",
        "MDataType" : "String",
        "Length" : 36,
        "IsRequire" : true,
        "EnableRtrim" : true
      }, {
        "ID" : "f04ff3e9-a8e0-44c1-adce-6452d5e1b8c4",
        "LabelID" : "Version",
        "ChildAssociations" : [ ],
        "ColumnID" : "9fc91452-024d-4399-8800-752b7ddd739d",
        "Code" : "Version",
        "Name" : "版本",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "4757b04e-a762-450f-9e29-ffaf2045163e",
        "LabelID" : "BillStatus",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "69bc74bc-e810-4c98-92c5-633399342d5a",
          "LabelID" : "BillStatus_BillStatus",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "8f860b1d-f23b-4b1b-b582-69d289e71bd7",
          "Code" : "BillStatus_BillStatus",
          "Name" : "状态",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        } ],
        "ColumnID" : "8f860b1d-f23b-4b1b-b582-69d289e71bd7",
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
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMXTSJSBGL.DGMOMGLSYMXTSJSBGL.Back.DGMOMGLSYMXTSJSBLX.DGMOMGLSYMXTSJSBLX.BillStatus.Billing",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "Name" : "制单",
          "StringIndex" : "",
          "Value" : "Billing"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMXTSJSBGL.DGMOMGLSYMXTSJSBGL.Back.DGMOMGLSYMXTSJSBLX.DGMOMGLSYMXTSJSBLX.BillStatus.SubmitApproval",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "Name" : "提交审批",
          "StringIndex" : "",
          "Value" : "SubmitApproval"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMXTSJSBGL.DGMOMGLSYMXTSJSBGL.Back.DGMOMGLSYMXTSJSBLX.DGMOMGLSYMXTSJSBLX.BillStatus.Approved",
          "Index" : 2,
          "IsDefaultEnum" : false,
          "Name" : "审批通过",
          "StringIndex" : "",
          "Value" : "Approved"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMXTSJSBGL.DGMOMGLSYMXTSJSBGL.Back.DGMOMGLSYMXTSJSBLX.DGMOMGLSYMXTSJSBLX.BillStatus.ApprovalNotPassed",
          "Index" : 3,
          "IsDefaultEnum" : false,
          "Name" : "审批不通过",
          "StringIndex" : "",
          "Value" : "ApprovalNotPassed"
        } ],
        "MappingRelation" : [ {
          "69bc74bc-e810-4c98-92c5-633399342d5a" : "a0b19650-0101-468f-ae3f-40c76c0f06b0"
        } ]
      }, {
        "ID" : "86661d8c-3d6e-49b4-8314-026492be75ff",
        "LabelID" : "ProcessInstance",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "96847015-95a4-4673-80db-76c44e764a1b",
          "LabelID" : "ProcessInstance_ProcessInstance",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "866f8a61-6239-40b6-8287-5af48a325f60",
          "Code" : "ProcessInstance_ProcessInstance",
          "Name" : "",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        } ],
        "ColumnID" : "866f8a61-6239-40b6-8287-5af48a325f60",
        "Code" : "ProcessInstance",
        "Name" : "流程实例",
        "MDataType" : "String",
        "Length" : 36,
        "IsUdt" : true,
        "EnableRtrim" : true,
        "UdtID" : "2e1beb7d-ad8f-4da3-a430-c8a7f2162135",
        "UdtName" : "流程实例",
        "MappingRelation" : [ {
          "96847015-95a4-4673-80db-76c44e764a1b" : "2e1beb7d-ad8f-4da3-a430-c8a7f2162135"
        } ]
      }, {
        "ID" : "5ac72d79-6242-4840-b880-24a98b13853d",
        "LabelID" : "MomCategoryCode",
        "ChildAssociations" : [ ],
        "ColumnID" : "36e448f8-bae9-4beb-bee8-cd0c5a96d14e",
        "Code" : "MomCategoryCode",
        "Name" : "类别编码",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "486b74e0-3d22-4a7c-9267-f9de172ddc72",
        "LabelID" : "MomCategoryName",
        "ChildAssociations" : [ ],
        "ColumnID" : "4b9fd114-0468-49d7-a66c-75cae03ae1d8",
        "Code" : "MomCategoryName",
        "Name" : "类别名称",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "1be88acc-5d04-4ea8-b441-7215d1aa2022",
        "LabelID" : "MomFactory",
        "ChildAssociations" : [ ],
        "ColumnID" : "5ab5bc36-5be8-4425-9943-f33d505a3c55",
        "Code" : "MomFactory",
        "Name" : "工厂",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "b595b1d4-8b4e-47f8-b177-573fa50b1a3c",
        "LabelID" : "MomBy1",
        "ChildAssociations" : [ ],
        "ColumnID" : "7525a79c-f4bc-4488-bf1d-5bec90fdd298",
        "Code" : "MomBy1",
        "Name" : "备用字段1",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "65df4a0c-0a08-4f4f-bc43-0c4291ec853e",
        "LabelID" : "MomBy2",
        "ChildAssociations" : [ ],
        "ColumnID" : "bebd35f0-9c4b-40df-9055-54375b5247f4",
        "Code" : "MomBy2",
        "Name" : "备用字段2",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "d3434019-4cf5-43ca-8f78-86a55f6c628c",
        "LabelID" : "MomBy3",
        "ChildAssociations" : [ ],
        "ColumnID" : "e51ee548-f09f-4031-a5ed-f91b2c291b09",
        "Code" : "MomBy3",
        "Name" : "备用字段3",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "c75e781d-325d-48ce-8c52-4e293b784d9b",
        "LabelID" : "MomBy4",
        "ChildAssociations" : [ ],
        "ColumnID" : "777f7c85-a536-4bdd-b4bf-beb99c89ac81",
        "Code" : "MomBy4",
        "Name" : "备用字段4",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "ac7b81bf-aecc-444e-8623-4e7bcd28dc21",
        "LabelID" : "MomBy5",
        "ChildAssociations" : [ ],
        "ColumnID" : "11b57fee-875c-482a-a600-b286ac8c8a77",
        "Code" : "MomBy5",
        "Name" : "备用字段5",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "705116e1-53c3-4091-bddd-c4c4a4b83a3e",
        "LabelID" : "MomBy6",
        "ChildAssociations" : [ ],
        "ColumnID" : "86661b7d-1de1-4d5e-a938-5de1f89ac7fd",
        "Code" : "MomBy6",
        "Name" : "备用字段6",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "4ba27e86-b776-452b-902b-776916cd0523",
        "LabelID" : "MomBy7",
        "ChildAssociations" : [ ],
        "ColumnID" : "83d36708-83d7-4b10-be18-e7a9a97b0b9f",
        "Code" : "MomBy7",
        "Name" : "备用字段7",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "65e87c93-5074-4b9a-8ac4-a0ead0b71174",
        "LabelID" : "MomBy8",
        "ChildAssociations" : [ ],
        "ColumnID" : "c07e70cc-b919-46da-b2fb-554fede2c0ad",
        "Code" : "MomBy8",
        "Name" : "备用字段8",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "bdbe629c-82ad-427d-be29-ae65def7c8a5",
        "LabelID" : "MomBy9",
        "ChildAssociations" : [ ],
        "ColumnID" : "6bac5a44-d43e-46f3-b803-8b1a59dae8e2",
        "Code" : "MomBy9",
        "Name" : "备用字段9",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "a6a732ed-9c76-46a0-9609-77f6e62666dc",
        "LabelID" : "MomBy10",
        "ChildAssociations" : [ ],
        "ColumnID" : "480a4462-ab9f-4a32-a5eb-782e831ddc5e",
        "Code" : "MomBy10",
        "Name" : "备用字段10",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "1d5f27a6-914f-4139-bcc2-ebc38c180c4b",
        "LabelID" : "MomCreateEdit",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "d5691edb-280b-46e4-8f19-720e74d3e85f",
          "LabelID" : "MomCreateEdit_CreatedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "6071ad5d-01c4-445f-8523-9bc48e995fd4",
          "Code" : "MomCreateEdit_CreatedBy",
          "Name" : "创建人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "50bd4e27-0229-48eb-a591-37bec89b82f6",
          "LabelID" : "MomCreateEdit_CreatedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "399da2a1-48e1-4e92-9fd9-525003f03859",
          "Code" : "MomCreateEdit_CreatedOn",
          "Name" : "创建时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "7341865e-f774-4258-bc1b-58ecccec02aa",
          "LabelID" : "MomCreateEdit_LastChangedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "f116c560-4a5f-4d1a-be67-32b2dc0f1c4c",
          "Code" : "MomCreateEdit_LastChangedBy",
          "Name" : "最后修改人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "eb3c217a-7a9d-4af7-bcbe-afc31576519b",
          "LabelID" : "MomCreateEdit_LastChangedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "b7c3bfeb-8aa0-4d3a-817f-564c8cc76cab",
          "Code" : "MomCreateEdit_LastChangedOn",
          "Name" : "最后修改时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        } ],
        "ColumnID" : "4b440b00-c7e3-412d-98e0-8a233f95e147",
        "Code" : "MomCreateEdit",
        "Name" : "数据新增和更新的人和时间",
        "MDataType" : "String",
        "Length" : 36,
        "IsUdt" : true,
        "EnableRtrim" : true,
        "UdtID" : "21a5a440-523f-4558-a432-7d71b5e19dfe",
        "UdtName" : "更新信息",
        "MappingRelation" : [ {
          "50bd4e27-0229-48eb-a591-37bec89b82f6" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
        }, {
          "d5691edb-280b-46e4-8f19-720e74d3e85f" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
        }, {
          "eb3c217a-7a9d-4af7-bcbe-afc31576519b" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
        }, {
          "7341865e-f774-4258-bc1b-58ecccec02aa" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
        } ]
      }, {
        "ID" : "1847faf0-057a-4103-a6df-b8b2a662fe0a",
        "LabelID" : "MomlsAbandon",
        "ChildAssociations" : [ ],
        "ColumnID" : "4cccdf10-607b-480e-98d9-f75520cfe955",
        "Code" : "MomlsAbandon",
        "Name" : "是否弃用(0:否，1: 是)",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "afc0bc85-f9cf-4997-843a-09b0802c0f24",
        "LabelID" : "MomDataState",
        "ChildAssociations" : [ ],
        "ColumnID" : "6ba65b0f-25f0-42a2-bfe1-aadfc8ab69ad",
        "Code" : "MomDataState",
        "Name" : "数据状态(0:有效，1:无效)",
        "MDataType" : "Integer",
        "DefaultValue" : "0",
        "EnableRtrim" : true
      }, {
        "ID" : "25a0b80e-7242-40b0-a8f9-8523784a1939",
        "LabelID" : "MomRemarks",
        "ChildAssociations" : [ ],
        "ColumnID" : "39be3496-ff2a-47c5-820d-e44f5d7f13ab",
        "Code" : "MomRemarks",
        "Name" : "备注",
        "MDataType" : "Text",
        "EnableRtrim" : true
      }, {
        "ID" : "2dd6f0e2-40b2-44ce-a812-0fc03df30f19",
        "LabelID" : "MomDataStatus",
        "ChildAssociations" : [ ],
        "ColumnID" : "2839435c-b0c7-44ad-aaf8-2cacc2196d2a",
        "Code" : "MomDataStatus",
        "Name" : "逻辑删除",
        "MDataType" : "Boolean",
        "Length" : 1,
        "EnableRtrim" : true
      } ],
      "RefObjectName" : "8ca26ef3-d521-49c0-a777-ecee115b811e",
      "LogicDeleteControlInfo" : {
        "EnableLogicDelete" : true,
        "LogicDeleteControlElementId" : "2dd6f0e2-40b2-44ce-a812-0fc03df30f19"
      },
      "ValBeforeSave" : [ {
        "ID" : "4efb537f-7e49-4bbb-afa0-a7925b931d49",
        "Code" : "VerificationTypeFactory",
        "Name" : "校验设备类型和工厂",
        "ComponentId" : "a34891ea-2d22-4f1d-ad8b-09c1586bd95f",
        "ComponentName" : "DGMOMGLSYMXTSJSBLXVerificationTypeFactoryValidationController",
        "GetExecutingDataStatus" : 3
      } ],
      "ColumnGenerateID" : {
        "ColumnParameters" : [ ],
        "ElementID" : "10bb537c-e048-4cfc-be33-15bd48c46d6b",
        "GenerateType" : "Guid"
      },
      "BelongModelID" : "0ac86a66-2a62-4f96-b8ca-7bca3674a07b"
    },
    "Variables" : {
      "ID" : "50be8af4-51aa-4b9d-886d-3e9af8eabdcd",
      "Code" : "DGMOMGLSYMXTSJSBLXVariable",
      "Name" : "设备类型变量",
      "I18nResourceInfoPrefix" : ""
    },
    "ComponentAssemblyName" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMXTSJSBGL.DGMOMGLSYMXTSJSBGL.Back",
    "EnableApproval" : true
  },
  "ExtendRule" : null,
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLSYMXTSJSBGL/bo-dgmomglsymxtsjsbgl-back/metadata/be",
  "ExtendProperty" : "{\"enableEntryBills\":true}",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}