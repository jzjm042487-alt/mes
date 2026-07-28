{
  "Header" : {
    "Code" : "DGMOMGLSYMBDSP",
    "Type" : "GSPBusinessEntity",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back",
    "CertId" : null,
    "Name" : "表单审批",
    "FileName" : "DGMOMGLSYMBDSP.be",
    "BizobjectID" : "b8480bfb-4ebb-acd3-87e3-547a1fcb44de",
    "Language" : null,
    "Extendable" : false,
    "NameLanguage" : {
      "zh-CHS" : "表单审批",
      "en" : "",
      "zh-CHT" : ""
    },
    "ID" : "04c4a722-dc1b-4249-aade-e61c7004acf9",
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
      "ID" : "7374295b-4355-4c90-865c-6225f0a49b3f",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back",
      "Code" : "DGMOMGLSYMBDSP.be",
      "Name" : "DGMOMGLSYMBDSP.be",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "b8480bfb-4ebb-acd3-87e3-547a1fcb44de"
    }
  } ],
  "Content" : {
    "ID" : "04c4a722-dc1b-4249-aade-e61c7004acf9",
    "Code" : "DGMOMGLSYMBDSP",
    "Name" : "表单审批",
    "GeneratingAssembly" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back",
    "JavaGeneratingAssembly" : "com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.back",
    "IsUseNamespaceConfig" : true,
    "VersionControlInfo" : {
      "VersionControlElementId" : "3839833c-7982-4059-b6e9-238c2b27726e"
    },
    "IsSimplifyGen" : true,
    "MainObject" : {
      "ID" : "081fcc49-e983-4f6d-beeb-0a6e47581aa7",
      "Code" : "DGMOMGLSYMBDSP",
      "Name" : "表单审批",
      "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMBDSP.DGMOMGLSYMBDSP",
      "ContainElements" : [ {
        "ID" : "5092d630-2b7e-4370-a732-2229aea65bc8",
        "LabelID" : "ID",
        "ChildAssociations" : [ ],
        "ColumnID" : "7ae42d03-0c7c-4733-bc8c-f2c38b970149",
        "Code" : "ID",
        "Name" : "主键",
        "MDataType" : "String",
        "Length" : 36,
        "IsRequire" : true,
        "EnableRtrim" : true
      }, {
        "ID" : "3839833c-7982-4059-b6e9-238c2b27726e",
        "LabelID" : "Version",
        "ChildAssociations" : [ ],
        "ColumnID" : "a907cd0b-4edb-4853-8841-6287cd9ac236",
        "Code" : "Version",
        "Name" : "版本",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "e5005956-bd8f-4415-b301-d881d5357512",
        "LabelID" : "BillStatus",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "c8838abf-7646-4ee4-822e-de5364f64567",
          "LabelID" : "BillStatus_BillStatus",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "4739ce3e-3742-4cad-a760-6bbb90eeac26",
          "Code" : "BillStatus_BillStatus",
          "Name" : "状态",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        } ],
        "ColumnID" : "4739ce3e-3742-4cad-a760-6bbb90eeac26",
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
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMBDSP.DGMOMGLSYMBDSP.BillStatus.Billing",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "",
          "Value" : "Billing",
          "Name" : "制单"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMBDSP.DGMOMGLSYMBDSP.BillStatus.SubmitApproval",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "",
          "Value" : "SubmitApproval",
          "Name" : "提交审批"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMBDSP.DGMOMGLSYMBDSP.BillStatus.Approved",
          "Index" : 2,
          "IsDefaultEnum" : false,
          "StringIndex" : "",
          "Value" : "Approved",
          "Name" : "审批通过"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMBDSP.DGMOMGLSYMBDSP.BillStatus.ApprovalNotPassed",
          "Index" : 3,
          "IsDefaultEnum" : false,
          "StringIndex" : "",
          "Value" : "ApprovalNotPassed",
          "Name" : "审批不通过"
        } ],
        "MappingRelation" : [ {
          "c8838abf-7646-4ee4-822e-de5364f64567" : "a0b19650-0101-468f-ae3f-40c76c0f06b0"
        } ]
      }, {
        "ID" : "fcec9f2d-1647-4ae7-913d-759222fcfb20",
        "LabelID" : "ProcessInstance",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "ac6d8299-6333-4fa5-a0f7-dd635affb63f",
          "LabelID" : "ProcessInstance_ProcessInstance",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "3dc5820f-5787-4ae9-9673-74b26c5ed55b",
          "Code" : "ProcessInstance_ProcessInstance",
          "Name" : "",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        } ],
        "ColumnID" : "3dc5820f-5787-4ae9-9673-74b26c5ed55b",
        "Code" : "ProcessInstance",
        "Name" : "流程实例",
        "MDataType" : "String",
        "Length" : 36,
        "IsUdt" : true,
        "EnableRtrim" : true,
        "UdtID" : "2e1beb7d-ad8f-4da3-a430-c8a7f2162135",
        "UdtName" : "流程实例",
        "MappingRelation" : [ {
          "ac6d8299-6333-4fa5-a0f7-dd635affb63f" : "2e1beb7d-ad8f-4da3-a430-c8a7f2162135"
        } ]
      }, {
        "ID" : "aa19620f-7bf7-452c-8a29-ea451606a385",
        "LabelID" : "MomCreateEdit",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "0b23bf06-583a-44ec-8ced-5c6bdec3be51",
          "LabelID" : "MomCreateEdit_CreatedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "f6d8f66a-9e6b-40d2-923e-7256e5e60ed0",
          "Code" : "MomCreateEdit_CreatedBy",
          "Name" : "创建人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "0129fda5-d813-413a-9138-17bacf8f976a",
          "LabelID" : "MomCreateEdit_CreatedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "a0c54716-57d0-4f5b-b4f9-e869ca56969d",
          "Code" : "MomCreateEdit_CreatedOn",
          "Name" : "创建时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "50a24368-94c9-402b-8951-bbaf0515eedb",
          "LabelID" : "MomCreateEdit_LastChangedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "304c1e37-ac14-4e31-aa4d-9acdc6f222a9",
          "Code" : "MomCreateEdit_LastChangedBy",
          "Name" : "最后修改人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "222e3c4c-302f-4e10-a47e-f0c8954dba89",
          "LabelID" : "MomCreateEdit_LastChangedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "142e6d67-837b-4088-8f20-d39c0e5627d4",
          "Code" : "MomCreateEdit_LastChangedOn",
          "Name" : "最后修改时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "d610ba94-03e3-4334-896d-7a4a386d741a",
          "LabelID" : "MomCreateEdit_CreatedById",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "caf242ec-fe72-4b84-8161-cf24469b34c0",
          "Code" : "MomCreateEdit_CreatedById",
          "Name" : "创建人ID",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "701e13b6-334e-4537-9b10-45c1c00c33c6",
          "LabelID" : "MomCreateEdit_LastChangedById",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "746ee799-37c1-402f-9e80-b37541637f1e",
          "Code" : "MomCreateEdit_LastChangedById",
          "Name" : "最后修改人ID",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        } ],
        "ColumnID" : "c9776153-6d48-4837-be5c-6b78c80f0c23",
        "Code" : "MomCreateEdit",
        "Name" : "数据新增和更新的人和时间",
        "MDataType" : "String",
        "Length" : 36,
        "IsUdt" : true,
        "EnableRtrim" : true,
        "UdtID" : "21a5a440-523f-4558-a432-7d71b5e19dfe",
        "UdtName" : "更新信息",
        "MappingRelation" : [ {
          "50a24368-94c9-402b-8951-bbaf0515eedb" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
        }, {
          "0129fda5-d813-413a-9138-17bacf8f976a" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
        }, {
          "0b23bf06-583a-44ec-8ced-5c6bdec3be51" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
        }, {
          "222e3c4c-302f-4e10-a47e-f0c8954dba89" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
        }, {
          "d610ba94-03e3-4334-896d-7a4a386d741a" : "cd3da972-a671-4a90-82ba-273972ffa1ab"
        }, {
          "701e13b6-334e-4537-9b10-45c1c00c33c6" : "5001a33f-bc80-478d-a669-a4728588686c"
        } ]
      }, {
        "ID" : "42e388bb-5a8c-4f30-a1d4-83e4e6b56562",
        "LabelID" : "MomDataState",
        "ChildAssociations" : [ ],
        "ColumnID" : "293a2c72-ad23-4ae2-9432-6b33dfc36e6b",
        "Code" : "MomDataState",
        "Name" : "数据状态(0:有效，1:无效)",
        "MDataType" : "Boolean",
        "Length" : 1,
        "EnableRtrim" : true
      }, {
        "ID" : "a3fdeaf0-1cf8-4166-b9f0-dcb5fa5ee23c",
        "LabelID" : "MomJobNumber",
        "ChildAssociations" : [ ],
        "ColumnID" : "766afce7-bd7c-43da-9ef8-456208665027",
        "Code" : "MomJobNumber",
        "Name" : "工号",
        "MDataType" : "String",
        "Length" : 50,
        "EnableRtrim" : true
      }, {
        "ID" : "6943d82d-2aac-451a-b776-a94ee6c68659",
        "LabelID" : "MomPartNumber",
        "ChildAssociations" : [ ],
        "ColumnID" : "7df26741-b700-492e-8e47-0634f84a1fe4",
        "Code" : "MomPartNumber",
        "Name" : "部件号",
        "MDataType" : "String",
        "Length" : 50,
        "EnableRtrim" : true
      }, {
        "ID" : "e8564878-3c65-4d62-a4a1-c7eab495dfc6",
        "LabelID" : "MomComponentNum",
        "ChildAssociations" : [ ],
        "ColumnID" : "8752d48e-e2f2-4069-be8d-6df05efe347c",
        "Code" : "MomComponentNum",
        "Name" : "零件图号",
        "MDataType" : "String",
        "Length" : 50,
        "EnableRtrim" : true
      }, {
        "ID" : "25e277b9-7792-45f9-b97d-7bc77bbd8fe9",
        "LabelID" : "MomProcessNumber",
        "ChildAssociations" : [ ],
        "ColumnID" : "cc43a31e-2280-4ce2-b488-3dde75543106",
        "Code" : "MomProcessNumber",
        "Name" : "工序序号",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "fb4a68d7-9550-4cb9-bfd5-f81991484921",
        "LabelID" : "MomChecker",
        "ChildAssociations" : [ ],
        "ColumnID" : "c68a9a9c-1afb-4bfa-9dbf-c495f79a8b05",
        "Code" : "MomChecker",
        "Name" : "检查人员",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "8e703692-5e0c-4cf2-af2b-86821c6a4b4e",
        "LabelID" : "MomCheckTime",
        "ChildAssociations" : [ ],
        "ColumnID" : "ca1f0d47-8656-45bc-b0cb-f980069d1591",
        "Code" : "MomCheckTime",
        "Name" : "检查时间",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "de63899c-91f4-454f-b274-e10e6193f233",
        "LabelID" : "MomFormName",
        "ChildAssociations" : [ ],
        "ColumnID" : "30a47018-576e-4044-ac8b-fbd1af6cf197",
        "Code" : "MomFormName",
        "Name" : "表单名称",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "77fef0ad-89b6-4468-8cf4-86d0a4f506f5",
        "LabelID" : "MomConfirmBy",
        "ChildAssociations" : [ ],
        "ColumnID" : "09552e05-ed10-4cc4-bab2-6f367d4079a5",
        "Code" : "MomConfirmBy",
        "Name" : "确认人",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "12d086c8-1dbb-4630-a20d-a5c877c9ec68",
        "LabelID" : "MomConfirmTime",
        "ChildAssociations" : [ ],
        "ColumnID" : "85edc16e-9757-42d6-b51f-4a8b015d3134",
        "Code" : "MomConfirmTime",
        "Name" : "确认时间",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      } ],
      "RefObjectName" : "aa97de27-dcd6-441b-baf4-3ab3a1a77329",
      "LogicDeleteControlInfo" : {
        "EnableLogicDelete" : true,
        "LogicDeleteControlElementId" : "42e388bb-5a8c-4f30-a1d4-83e4e6b56562"
      },
      "ColumnGenerateID" : {
        "ColumnParameters" : [ ],
        "ElementID" : "5092d630-2b7e-4370-a732-2229aea65bc8",
        "GenerateType" : "Guid"
      },
      "BelongModelID" : "04c4a722-dc1b-4249-aade-e61c7004acf9"
    },
    "Variables" : {
      "ID" : "45a4350c-14b2-4cdd-ad87-e9e2cf73e92a",
      "Code" : "DGMOMGLSYMBDSPVariable",
      "Name" : "表单审批变量",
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