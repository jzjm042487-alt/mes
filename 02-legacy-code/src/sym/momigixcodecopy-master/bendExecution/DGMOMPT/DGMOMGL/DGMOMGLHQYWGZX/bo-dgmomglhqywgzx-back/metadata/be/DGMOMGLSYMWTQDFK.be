{
  "Header" : {
    "Code" : "DGMOMGLSYMWTQDFK",
    "Type" : "GSPBusinessEntity",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back",
    "CertId" : null,
    "Name" : "问题清单反馈表",
    "FileName" : "DGMOMGLSYMWTQDFK.be",
    "BizobjectID" : "b8480bfb-4ebb-acd3-87e3-547a1fcb44de",
    "Language" : null,
    "Extendable" : false,
    "NameLanguage" : null,
    "ID" : "d5a6911b-0a07-4d4c-bcf6-1dbfbd3e985a",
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
      "ID" : "911a6ca4-4c7a-433c-a5b3-9b01398603c8",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back",
      "Code" : "DGMOMGLSYMWTQDFK.be",
      "Name" : "DGMOMGLSYMWTQDFK.be",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "b8480bfb-4ebb-acd3-87e3-547a1fcb44de"
    }
  } ],
  "Content" : {
    "ID" : "d5a6911b-0a07-4d4c-bcf6-1dbfbd3e985a",
    "Code" : "DGMOMGLSYMWTQDFK",
    "Name" : "问题清单反馈表",
    "GeneratingAssembly" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back",
    "JavaGeneratingAssembly" : "com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.back",
    "IsUseNamespaceConfig" : true,
    "VersionControlInfo" : {
      "VersionControlElementId" : "db520415-7cca-4cbb-8692-e0adcc28adbb"
    },
    "IsSimplifyGen" : true,
    "MainObject" : {
      "ID" : "948f7c91-8a6d-44e1-a968-cfa43b3e1390",
      "Code" : "DGMOMGLSYMWTQDFK",
      "Name" : "问题清单反馈表",
      "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMWTQDFK.DGMOMGLSYMWTQDFK",
      "ContainElements" : [ {
        "ID" : "df565b4d-405d-4bd7-b171-21d31b829d09",
        "LabelID" : "ID",
        "ChildAssociations" : [ ],
        "ColumnID" : "685c692b-7c94-4d63-b784-0c1447eb28b6",
        "Code" : "ID",
        "Name" : "主键",
        "MDataType" : "String",
        "Length" : 36,
        "IsRequire" : true,
        "EnableRtrim" : true
      }, {
        "ID" : "db520415-7cca-4cbb-8692-e0adcc28adbb",
        "LabelID" : "Version",
        "ChildAssociations" : [ ],
        "ColumnID" : "bca99299-6f02-439b-8ab4-59a58affe1d4",
        "Code" : "Version",
        "Name" : "版本",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "690dcdc5-3294-4a0e-9bdf-de743b79cf96",
        "LabelID" : "MomCreateEdit",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "e061364b-f25f-4906-91d2-a0146da90fdb",
          "LabelID" : "MomCreateEdit_CreatedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "f2023a61-61d7-4e42-a3b8-df5a29d2acce",
          "Code" : "MomCreateEdit_CreatedBy",
          "Name" : "创建人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "a846d269-fbe5-4b5f-8a88-a003945257a3",
          "LabelID" : "MomCreateEdit_CreatedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "b4080df4-c851-4718-9bf8-b407516dfbc6",
          "Code" : "MomCreateEdit_CreatedOn",
          "Name" : "创建时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "eb4ab28d-8858-49f7-8cdd-968341c120a5",
          "LabelID" : "MomCreateEdit_LastChangedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "333696fd-6395-4975-b707-479504fa7745",
          "Code" : "MomCreateEdit_LastChangedBy",
          "Name" : "最后修改人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "9cf7d4b4-d059-496a-acbf-1e061b51682d",
          "LabelID" : "MomCreateEdit_LastChangedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "572cdd49-b32a-4292-bc8b-1decb909bc01",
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
          "a846d269-fbe5-4b5f-8a88-a003945257a3" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
        }, {
          "e061364b-f25f-4906-91d2-a0146da90fdb" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
        }, {
          "eb4ab28d-8858-49f7-8cdd-968341c120a5" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
        }, {
          "9cf7d4b4-d059-496a-acbf-1e061b51682d" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
        } ]
      }, {
        "ID" : "a1ee0bf9-a3ed-4639-8291-219d9ef7d24e",
        "LabelID" : "MomDataState",
        "ChildAssociations" : [ ],
        "ColumnID" : "bd57e17f-9c46-4a59-a712-b51619f437f8",
        "Code" : "MomDataState",
        "Name" : "数据状态(0:有效，1:无效)",
        "MDataType" : "Boolean",
        "Length" : 1,
        "EnableRtrim" : true
      }, {
        "ID" : "125f50be-ae6a-4e18-8b0f-dec257beeb36",
        "LabelID" : "MomProblemNumber",
        "ChildAssociations" : [ ],
        "ColumnID" : "fbd54c23-e52e-4220-9e4c-f3f9bf26bb4d",
        "Code" : "MomProblemNumber",
        "Name" : "问题清单号",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "BillCodeConfig" : {
          "CanBillCode" : true,
          "CodeGenerateOccasion" : "SavingTime",
          "BillCodeName" : "问题清单反馈",
          "BillCodeID" : "e2ff9ee5-9e24-482e-81f1-f50e93949b8b"
        }
      }, {
        "ID" : "48d0f08d-8ab1-436d-8918-c7862553ac32",
        "LabelID" : "MomPartNumber",
        "ChildAssociations" : [ ],
        "ColumnID" : "c4211629-cfca-4d8d-a8be-8669f06250ef",
        "Code" : "MomPartNumber",
        "Name" : "部件图号",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "5f028d08-3ea3-4203-bb48-ef4da4f3b901",
        "LabelID" : "PartName",
        "ChildAssociations" : [ ],
        "ColumnID" : "a50b8436-ef70-4845-ac83-3fda5f14fb65",
        "Code" : "PartName",
        "Name" : "部件名称",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "007c5e38-a37c-4321-a43d-b00273bbcee0",
        "LabelID" : "MomQuestion",
        "ChildAssociations" : [ ],
        "ColumnID" : "87da20f5-e957-476f-a635-d75c4f1f89b0",
        "Code" : "MomQuestion",
        "Name" : "问题",
        "MDataType" : "String",
        "Length" : 100,
        "EnableRtrim" : true
      }, {
        "ID" : "cf623847-848a-4222-b0c6-cd16e8e4be64",
        "LabelID" : "MomDescription",
        "ChildAssociations" : [ ],
        "ColumnID" : "d4c6ac80-9711-477e-9f5c-dd542396ff01",
        "Code" : "MomDescription",
        "Name" : "问题描述",
        "MDataType" : "String",
        "Length" : 1000,
        "EnableRtrim" : true
      }, {
        "ID" : "d53413b2-f277-48c3-b670-be80743089e4",
        "LabelID" : "SuggestedHandMethod",
        "ChildAssociations" : [ ],
        "ColumnID" : "c7e5271c-819b-41a5-8240-3f158eb2ca3f",
        "Code" : "SuggestedHandMethod",
        "Name" : "建议处理方式",
        "MDataType" : "String",
        "Length" : 100,
        "EnableRtrim" : true
      }, {
        "ID" : "2dd5006c-13b0-48e4-8b07-2daffdfc3293",
        "LabelID" : "ProposeWorkshopId",
        "ChildAssociations" : [ ],
        "ColumnID" : "c6734309-d152-461f-8c40-0bbd0f7aa412",
        "Code" : "ProposeWorkshopId",
        "Name" : "提出车间ID",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "1099e8fe-8bd0-4607-8141-06956b69724f",
        "LabelID" : "ProposeWorkshop",
        "ChildAssociations" : [ ],
        "ColumnID" : "e64b04de-e30f-4c96-9d79-75ebef7fbcaf",
        "Code" : "ProposeWorkshop",
        "Name" : "提出车间",
        "MDataType" : "String",
        "Length" : 50,
        "EnableRtrim" : true
      }, {
        "ID" : "c5359b4e-1331-4146-87cc-5f74b7f96467",
        "LabelID" : "ProposerId",
        "ChildAssociations" : [ ],
        "ColumnID" : "e251cb5f-faae-4e87-aba8-c491edfc30e4",
        "Code" : "ProposerId",
        "Name" : "提出人Id",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "b099cf53-24c7-44c0-975e-a21cf30e8373",
        "LabelID" : "Proposer",
        "ChildAssociations" : [ ],
        "ColumnID" : "af859e09-bd96-4c34-8a34-a6e4978d1de2",
        "Code" : "Proposer",
        "Name" : "提出人",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "6894d6cb-4551-496f-9f18-16031b7038ec",
        "LabelID" : "ProposeTime",
        "ChildAssociations" : [ ],
        "ColumnID" : "d803e187-c6d7-4503-8cba-053d13759e91",
        "Code" : "ProposeTime",
        "Name" : "提出时间",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "d5e0bbff-21a8-4d1f-bf0e-52c0d6134b86",
        "LabelID" : "ProcessingStatus",
        "ChildAssociations" : [ ],
        "ColumnID" : "c5c6deb7-79fd-49af-b868-7a32c3343b50",
        "Code" : "ProcessingStatus",
        "Name" : "处理状态",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMWTQDFK.DGMOMGLSYMWTQDFK.ProcessingStatus.0",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "0",
          "Value" : "0",
          "Name" : "未处理"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMWTQDFK.DGMOMGLSYMWTQDFK.ProcessingStatus.1",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "1",
          "Value" : "1",
          "Name" : "处理未解决"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMWTQDFK.DGMOMGLSYMWTQDFK.ProcessingStatus.2",
          "Index" : 2,
          "IsDefaultEnum" : false,
          "StringIndex" : "2",
          "Value" : "2",
          "Name" : "处理已解决"
        } ]
      }, {
        "ID" : "5ab6559a-0757-47f8-a8ba-b18506964df2",
        "LabelID" : "SynStatus",
        "ChildAssociations" : [ ],
        "ColumnID" : "6d77d61e-0334-4f0e-aa35-aa3c860797c6",
        "Code" : "SynStatus",
        "Name" : "同步状态",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMWTQDFK.DGMOMGLSYMWTQDFK.SynStatus.0",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "0",
          "Value" : "0",
          "Name" : "未同步"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMWTQDFK.DGMOMGLSYMWTQDFK.SynStatus.1",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "1",
          "Value" : "1",
          "Name" : "已同步"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMWTQDFK.DGMOMGLSYMWTQDFK.SynStatus.2",
          "Index" : 2,
          "IsDefaultEnum" : false,
          "StringIndex" : "2",
          "Value" : "2",
          "Name" : "已撤回"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMWTQDFK.DGMOMGLSYMWTQDFK.SynStatus.3",
          "Index" : 3,
          "IsDefaultEnum" : false,
          "StringIndex" : "3",
          "Value" : "3",
          "Name" : "同步失败"
        } ]
      }, {
        "ID" : "becabe65-e994-4d16-b71d-78b34b38fb5f",
        "LabelID" : "Designers",
        "ChildAssociations" : [ ],
        "ColumnID" : "83f31f09-1a3a-4f69-bff9-31821549beb1",
        "Code" : "Designers",
        "Name" : "设计人员",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "bc97c354-b655-44ab-ac54-77951ae27833",
        "LabelID" : "DesignDate",
        "ChildAssociations" : [ ],
        "ColumnID" : "a88251ff-70ae-45e8-b09f-b2acb2a992c8",
        "Code" : "DesignDate",
        "Name" : "设计日期",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "65066e94-23ba-446a-8d22-d7baea7c1bc5",
        "LabelID" : "ProcessingTime",
        "ChildAssociations" : [ ],
        "ColumnID" : "2e386906-afe8-4e70-a416-696e3a7ea609",
        "Code" : "ProcessingTime",
        "Name" : "处理时间",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "61d5b3c5-bc2b-4d29-9726-f1812bc61889",
        "LabelID" : "HandlingSuggestions",
        "ChildAssociations" : [ ],
        "ColumnID" : "eaccb926-ca07-4408-a607-9aa25f53c8b7",
        "Code" : "HandlingSuggestions",
        "Name" : "处理意见",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMWTQDFK.DGMOMGLSYMWTQDFK.HandlingSuggestions.0",
          "Index" : 0,
          "IsDefaultEnum" : false,
          "StringIndex" : "0",
          "Value" : "0",
          "Name" : "处理未解决"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMWTQDFK.DGMOMGLSYMWTQDFK.HandlingSuggestions.1",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "1",
          "Value" : "1",
          "Name" : "处理已解决"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMWTQDFK.DGMOMGLSYMWTQDFK.HandlingSuggestions.2",
          "Index" : 2,
          "IsDefaultEnum" : true,
          "StringIndex" : "2",
          "Value" : "2",
          "Name" : " "
        } ]
      }, {
        "ID" : "6607716e-af07-4a85-b2b9-5d8f6646ecd1",
        "LabelID" : "HandlingNotes",
        "ChildAssociations" : [ ],
        "ColumnID" : "6ff68c25-9e4c-4b19-b747-f8523e764be9",
        "Code" : "HandlingNotes",
        "Name" : "处理备注",
        "MDataType" : "String",
        "Length" : 1000,
        "EnableRtrim" : true
      }, {
        "ID" : "c439fe7e-a92c-4e34-9d17-051e6dbd74c0",
        "LabelID" : "FailureReason",
        "ChildAssociations" : [ ],
        "ColumnID" : "8ce7401c-967a-41b8-aa0c-f9b602e16c85",
        "Code" : "FailureReason",
        "Name" : "同步失败原因",
        "MDataType" : "String",
        "Length" : 500,
        "EnableRtrim" : true
      }, {
        "ID" : "405e922d-96c4-4d0d-a50a-1709b65c529a",
        "LabelID" : "ProcessingResults",
        "ChildAssociations" : [ ],
        "ColumnID" : "4fd4e99c-89e3-4354-9b49-bbe542546224",
        "Code" : "ProcessingResults",
        "Name" : "处理结果",
        "MDataType" : "String",
        "Length" : 100,
        "EnableRtrim" : true
      }, {
        "ID" : "53a42177-fbb3-4846-b096-a298063a64f0",
        "LabelID" : "ChangeOrderNumber",
        "ChildAssociations" : [ ],
        "ColumnID" : "e9e8e614-e071-4da3-a3dc-3119fc492379",
        "Code" : "ChangeOrderNumber",
        "Name" : "更改单号",
        "MDataType" : "String",
        "Length" : 100,
        "EnableRtrim" : true
      }, {
        "ID" : "e96ea65b-52ae-4221-944d-0385ef623caf",
        "LabelID" : "Department",
        "ChildAssociations" : [ ],
        "ColumnID" : "00aad06b-84f4-4431-b04c-7c024343d68e",
        "Code" : "Department",
        "Name" : "责任部门",
        "MDataType" : "String",
        "Length" : 50,
        "EnableRtrim" : true
      }, {
        "ID" : "99528909-6997-4019-a3a1-1f3c9839bf74",
        "LabelID" : "PersonResponsible",
        "ChildAssociations" : [ ],
        "ColumnID" : "6a7c180c-ec9a-41fd-bb80-eacf50e23c22",
        "Code" : "PersonResponsible",
        "Name" : "责任人",
        "MDataType" : "String",
        "Length" : 50,
        "EnableRtrim" : true
      } ],
      "RefObjectName" : "93827d8e-01ae-400a-9522-54b985c16da2",
      "ColumnGenerateID" : {
        "ColumnParameters" : [ ],
        "ElementID" : "df565b4d-405d-4bd7-b171-21d31b829d09",
        "GenerateType" : "Guid"
      },
      "BelongModelID" : "d5a6911b-0a07-4d4c-bcf6-1dbfbd3e985a"
    },
    "Variables" : {
      "ID" : "b1ad40b1-829a-4396-9ac0-5dbdcab9ce0a",
      "Code" : "DGMOMGLSYMWTQDFKVariable",
      "Name" : "问题清单反馈表变量",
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