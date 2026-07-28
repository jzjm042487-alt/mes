{
  "Header" : {
    "Code" : "DGMOMGLHqySBDirect",
    "Type" : "GSPBusinessEntity",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMXTSJSBGL.DGMOMGLSYMXTSJSBGL.Back",
    "CertId" : null,
    "Name" : "设备管理字典",
    "FileName" : "DGMOMGLHqySBDirect.be",
    "BizobjectID" : "6412523c-ca77-55aa-946e-4752a00e22bb",
    "Language" : null,
    "Extendable" : false,
    "ID" : "9c87d2c3-e40a-4e4c-bf81-b385ffc519fb",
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
      "ID" : "ab5fc4d4-1582-4ac9-b57d-5cdaf5248137",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMXTSJSBGL.DGMOMGLSYMXTSJSBGL.Back",
      "Code" : "DGMOMGLHqySBDirect.be",
      "Name" : "DGMOMGLHqySBDirect.be",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "6412523c-ca77-55aa-946e-4752a00e22bb"
    }
  } ],
  "Content" : {
    "ID" : "9c87d2c3-e40a-4e4c-bf81-b385ffc519fb",
    "Code" : "DGMOMGLHqySBDirect",
    "Name" : "设备管理字典",
    "GeneratingAssembly" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMXTSJSBGL.DGMOMGLSYMXTSJSBGL.Back",
    "IsUseNamespaceConfig" : true,
    "VersionControlInfo" : {
      "VersionControlElementId" : "c52ca046-c0cb-4c63-b951-cb55aa9f274c"
    },
    "IsSimplifyGen" : true,
    "MainObject" : {
      "ID" : "caff2bc4-a954-4d81-99f5-9879a47c9915",
      "Code" : "DGMOMGLHqySBDirect",
      "Name" : "设备管理字典",
      "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMXTSJSBGL.DGMOMGLSYMXTSJSBGL.Back.DGMOMGLHqySBDirect.DGMOMGLHqySBDirect",
      "ContainElements" : [ {
        "ID" : "a02b2d22-b944-44b4-8f1d-1b05f7e82ec2",
        "LabelID" : "ID",
        "ChildAssociations" : [ ],
        "ColumnID" : "18dcf9a2-1210-4e1f-88dd-4e7c9d1c96a0",
        "Code" : "ID",
        "Name" : "主键",
        "MDataType" : "String",
        "Length" : 36,
        "IsRequire" : true,
        "EnableRtrim" : true
      }, {
        "ID" : "c52ca046-c0cb-4c63-b951-cb55aa9f274c",
        "LabelID" : "Version",
        "ChildAssociations" : [ ],
        "ColumnID" : "fde745c9-ddf3-4793-a235-e80ac3e22fb0",
        "Code" : "Version",
        "Name" : "版本",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "de6225d8-3448-417a-8776-9d35f0404653",
        "LabelID" : "BillStatus",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "ca1ae43e-bd34-4e11-942e-6192966a9e63",
          "LabelID" : "BillStatus_BillStatus",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "3fcbf9a3-cd9c-4b08-97d9-671c7d5db987",
          "Code" : "BillStatus_BillStatus",
          "Name" : "状态",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        } ],
        "ColumnID" : "3fcbf9a3-cd9c-4b08-97d9-671c7d5db987",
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
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMXTSJSBGL.DGMOMGLSYMXTSJSBGL.Back.DGMOMGLHqySBDirect.DGMOMGLHqySBDirect.BillStatus.Billing",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "Name" : "制单",
          "StringIndex" : "",
          "Value" : "Billing"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMXTSJSBGL.DGMOMGLSYMXTSJSBGL.Back.DGMOMGLHqySBDirect.DGMOMGLHqySBDirect.BillStatus.SubmitApproval",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "Name" : "提交审批",
          "StringIndex" : "",
          "Value" : "SubmitApproval"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMXTSJSBGL.DGMOMGLSYMXTSJSBGL.Back.DGMOMGLHqySBDirect.DGMOMGLHqySBDirect.BillStatus.Approved",
          "Index" : 2,
          "IsDefaultEnum" : false,
          "Name" : "审批通过",
          "StringIndex" : "",
          "Value" : "Approved"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMXTSJSBGL.DGMOMGLSYMXTSJSBGL.Back.DGMOMGLHqySBDirect.DGMOMGLHqySBDirect.BillStatus.ApprovalNotPassed",
          "Index" : 3,
          "IsDefaultEnum" : false,
          "Name" : "审批不通过",
          "StringIndex" : "",
          "Value" : "ApprovalNotPassed"
        } ],
        "MappingRelation" : [ {
          "ca1ae43e-bd34-4e11-942e-6192966a9e63" : "a0b19650-0101-468f-ae3f-40c76c0f06b0"
        } ]
      }, {
        "ID" : "e64765ba-aff8-4113-a8e5-314e2c1712e9",
        "LabelID" : "ProcessInstance",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "154a5f03-ed17-4592-9d01-3cb14f62b231",
          "LabelID" : "ProcessInstance_ProcessInstance",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "03a702d1-8b9e-4e58-b44a-08bda2420649",
          "Code" : "ProcessInstance_ProcessInstance",
          "Name" : "",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        } ],
        "ColumnID" : "03a702d1-8b9e-4e58-b44a-08bda2420649",
        "Code" : "ProcessInstance",
        "Name" : "流程实例",
        "MDataType" : "String",
        "Length" : 36,
        "IsUdt" : true,
        "EnableRtrim" : true,
        "UdtID" : "2e1beb7d-ad8f-4da3-a430-c8a7f2162135",
        "UdtName" : "流程实例",
        "MappingRelation" : [ {
          "154a5f03-ed17-4592-9d01-3cb14f62b231" : "2e1beb7d-ad8f-4da3-a430-c8a7f2162135"
        } ]
      }, {
        "ID" : "77f37ca0-f5a1-4b8b-ad58-e57cb5fd0208",
        "LabelID" : "MomWorkOrder",
        "ChildAssociations" : [ ],
        "ColumnID" : "27b18bb0-b7fa-4226-b2a4-82e0a03a0dca",
        "Code" : "MomWorkOrder",
        "Name" : "工序",
        "MDataType" : "String",
        "Length" : 3600,
        "EnableRtrim" : true
      }, {
        "ID" : "dc8cdab5-1846-4928-ae7d-9f955b99a029",
        "LabelID" : "MomStatisticalDi",
        "ChildAssociations" : [ ],
        "ColumnID" : "70f0bb68-67f1-43d9-a078-2baa7d7b20e4",
        "Code" : "MomStatisticalDi",
        "Name" : "节拍维度",
        "MDataType" : "String",
        "Length" : 3600,
        "EnableRtrim" : true
      }, {
        "ID" : "c21ed411-da4b-46f8-aac5-25709db65fa4",
        "LabelID" : "MomInfoMaterial1",
        "ChildAssociations" : [ ],
        "ColumnID" : "f71b64b0-f825-46f7-9426-80d0b9853fee",
        "Code" : "MomInfoMaterial1",
        "Name" : "材质1",
        "MDataType" : "String",
        "Length" : 3600,
        "EnableRtrim" : true
      }, {
        "ID" : "d6f0b9d4-6c64-4e30-aad2-e921ccb38676",
        "LabelID" : "MomInfoMaterial2",
        "ChildAssociations" : [ ],
        "ColumnID" : "d373f27f-53db-4c3c-9802-d21fc797d0df",
        "Code" : "MomInfoMaterial2",
        "Name" : "材质2",
        "MDataType" : "String",
        "Length" : 3600,
        "EnableRtrim" : true
      } ],
      "RefObjectName" : "07779689-7fea-4bbb-ac62-527f7f7469d3",
      "ColumnGenerateID" : {
        "ColumnParameters" : [ ],
        "ElementID" : "a02b2d22-b944-44b4-8f1d-1b05f7e82ec2",
        "GenerateType" : "Guid"
      },
      "BelongModelID" : "9c87d2c3-e40a-4e4c-bf81-b385ffc519fb"
    },
    "Variables" : {
      "ID" : "cc738418-579f-443a-9ad0-a24980677792",
      "Code" : "DGMOMGLHqySBDirectVariable",
      "Name" : "设备管理字典变量",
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