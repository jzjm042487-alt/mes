{
  "Header" : {
    "Code" : "DGMOMGLSYMXTSJSBLX",
    "Type" : "GSPBusinessEntity",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMXTSJSBLX.DGMOMGLSYMXTSJSBLX.Back",
    "CertId" : null,
    "Name" : "设备类型",
    "FileName" : "DGMOMGLSYMXTSJSBLX.be",
    "BizobjectID" : "6412523c-ca77-55aa-946e-4752a00e22bb",
    "Language" : null,
    "Extendable" : false,
    "ID" : "388e9569-669c-45e9-926a-2eebb7ad2f56",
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
      "ID" : "030c9f80-7cb0-465d-95a0-9de1e8171df8",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMXTSJSBLX.DGMOMGLSYMXTSJSBLX.Back",
      "Code" : "DGMOMGLSYMXTSJSBLX.be",
      "Name" : "DGMOMGLSYMXTSJSBLX.be",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "6412523c-ca77-55aa-946e-4752a00e22bb"
    }
  } ],
  "Content" : {
    "ID" : "388e9569-669c-45e9-926a-2eebb7ad2f56",
    "Code" : "DGMOMGLSYMXTSJSBLX",
    "Name" : "设备类型",
    "GeneratingAssembly" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMXTSJSBLX.DGMOMGLSYMXTSJSBLX.Back",
    "IsUseNamespaceConfig" : true,
    "VersionControlInfo" : {
      "VersionControlElementId" : "00f41d8e-f0db-45bd-abaa-29b04eb166ff"
    },
    "IsSimplifyGen" : true,
    "MainObject" : {
      "ID" : "76e5b710-22b3-43b1-ae18-7fc6a793b8f5",
      "Code" : "DGMOMGLSYMXTSJSBLX",
      "Name" : "设备类型",
      "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMXTSJSBLX.DGMOMGLSYMXTSJSBLX.Back.DGMOMGLSYMXTSJSBLX.DGMOMGLSYMXTSJSBLX",
      "ContainElements" : [ {
        "ID" : "4cc38082-716d-4809-ab31-6e0f1e8d136d",
        "LabelID" : "ID",
        "ChildAssociations" : [ ],
        "ColumnID" : "010d71d2-d23e-4e21-9035-9743bd87c5fe",
        "Code" : "ID",
        "Name" : "主键",
        "MDataType" : "String",
        "Length" : 36,
        "IsRequire" : true,
        "EnableRtrim" : true
      }, {
        "ID" : "00f41d8e-f0db-45bd-abaa-29b04eb166ff",
        "LabelID" : "Version",
        "ChildAssociations" : [ ],
        "ColumnID" : "90653ce6-7b17-4b7d-a70b-ff00cbd68d62",
        "Code" : "Version",
        "Name" : "版本",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "b0697ff9-d2fb-4b89-bc9c-771ad5b35133",
        "LabelID" : "BillStatus",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "86ac743a-50f0-4308-9ee8-3179d69ea591",
          "LabelID" : "BillStatus_BillStatus",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "b63df7c5-9510-4932-9141-21ae4ad6bcdd",
          "Code" : "BillStatus_BillStatus",
          "Name" : "状态",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        } ],
        "ColumnID" : "b63df7c5-9510-4932-9141-21ae4ad6bcdd",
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
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMXTSJSBLX.DGMOMGLSYMXTSJSBLX.Back.DGMOMGLSYMXTSJSBLX.DGMOMGLSYMXTSJSBLX.BillStatus.Billing",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "Name" : "制单",
          "StringIndex" : "",
          "Value" : "Billing"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMXTSJSBLX.DGMOMGLSYMXTSJSBLX.Back.DGMOMGLSYMXTSJSBLX.DGMOMGLSYMXTSJSBLX.BillStatus.SubmitApproval",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "Name" : "提交审批",
          "StringIndex" : "",
          "Value" : "SubmitApproval"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMXTSJSBLX.DGMOMGLSYMXTSJSBLX.Back.DGMOMGLSYMXTSJSBLX.DGMOMGLSYMXTSJSBLX.BillStatus.Approved",
          "Index" : 2,
          "IsDefaultEnum" : false,
          "Name" : "审批通过",
          "StringIndex" : "",
          "Value" : "Approved"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMXTSJSBLX.DGMOMGLSYMXTSJSBLX.Back.DGMOMGLSYMXTSJSBLX.DGMOMGLSYMXTSJSBLX.BillStatus.ApprovalNotPassed",
          "Index" : 3,
          "IsDefaultEnum" : false,
          "Name" : "审批不通过",
          "StringIndex" : "",
          "Value" : "ApprovalNotPassed"
        } ],
        "MappingRelation" : [ {
          "86ac743a-50f0-4308-9ee8-3179d69ea591" : "a0b19650-0101-468f-ae3f-40c76c0f06b0"
        } ]
      }, {
        "ID" : "7da084d3-a135-4fde-b92b-23ddd1669299",
        "LabelID" : "ProcessInstance",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "496c5152-a5e9-43b2-a2fa-e5bbe82b18b0",
          "LabelID" : "ProcessInstance_ProcessInstance",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "2923245d-9b05-4608-b448-eedfb7533ff8",
          "Code" : "ProcessInstance_ProcessInstance",
          "Name" : "",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        } ],
        "ColumnID" : "2923245d-9b05-4608-b448-eedfb7533ff8",
        "Code" : "ProcessInstance",
        "Name" : "流程实例",
        "MDataType" : "String",
        "Length" : 36,
        "IsUdt" : true,
        "EnableRtrim" : true,
        "UdtID" : "2e1beb7d-ad8f-4da3-a430-c8a7f2162135",
        "UdtName" : "流程实例",
        "MappingRelation" : [ {
          "496c5152-a5e9-43b2-a2fa-e5bbe82b18b0" : "2e1beb7d-ad8f-4da3-a430-c8a7f2162135"
        } ]
      }, {
        "ID" : "3f551ee3-cee3-4630-826e-51082970bfa4",
        "LabelID" : "MomCategoryCode",
        "ChildAssociations" : [ ],
        "ColumnID" : "33bf9bff-0788-4c69-983a-62361e758fc1",
        "Code" : "MomCategoryCode",
        "Name" : "类别编码",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "b9f5425a-1167-4b6d-ad06-e821fc1cf1ae",
        "LabelID" : "MomCategoryName",
        "ChildAssociations" : [ ],
        "ColumnID" : "4bff2098-84dc-4c67-a85a-466f04e28d39",
        "Code" : "MomCategoryName",
        "Name" : "类别名称",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "37cc6ec7-7802-4874-aaec-ed59fd7a488b",
        "LabelID" : "MomFactory",
        "ChildAssociations" : [ ],
        "ColumnID" : "c88b54ed-bee1-4352-905d-54422457bc23",
        "Code" : "MomFactory",
        "Name" : "工厂",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "e013ac2e-50d5-4bd0-9b04-ace71218f5bb",
        "LabelID" : "MomBy1",
        "ChildAssociations" : [ ],
        "ColumnID" : "7cb29b1f-c193-47a3-98c6-c0b36d3c550f",
        "Code" : "MomBy1",
        "Name" : "备用字段1",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "c74458eb-ec46-4e3c-a246-f696d3a2e13d",
        "LabelID" : "MomBy2",
        "ChildAssociations" : [ ],
        "ColumnID" : "0bfbfce3-3a7f-4a2c-b8a2-ba35a1a4a6b9",
        "Code" : "MomBy2",
        "Name" : "备用字段2",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "c0a8e56b-bebc-406d-8090-cef0e60830c7",
        "LabelID" : "MomBy3",
        "ChildAssociations" : [ ],
        "ColumnID" : "21d90709-6498-435a-ac78-bae36a2301a6",
        "Code" : "MomBy3",
        "Name" : "备用字段3",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "6b2256e8-2571-4c54-b3f3-014c1b405f50",
        "LabelID" : "MomBy4",
        "ChildAssociations" : [ ],
        "ColumnID" : "a9111aa5-9956-4203-a7dc-e337fdc87815",
        "Code" : "MomBy4",
        "Name" : "备用字段4",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "007032e4-808c-4ce9-8f1f-a6a6bc2942f8",
        "LabelID" : "MomBy5",
        "ChildAssociations" : [ ],
        "ColumnID" : "007b951c-e348-4bdd-be06-3fb5352e180a",
        "Code" : "MomBy5",
        "Name" : "备用字段5",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "6d8bdcfa-4941-4eea-ac6d-1adea93fc0a2",
        "LabelID" : "MomBy6",
        "ChildAssociations" : [ ],
        "ColumnID" : "cf6b8c29-3059-4168-a267-a7a61b603397",
        "Code" : "MomBy6",
        "Name" : "备用字段6",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "416eab30-7baf-45f2-96c4-74788c875843",
        "LabelID" : "MomBy7",
        "ChildAssociations" : [ ],
        "ColumnID" : "8c451a0c-25da-4d9e-9d42-6d3ce3ca0e0c",
        "Code" : "MomBy7",
        "Name" : "备用字段7",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "8140bc85-526e-4822-8a04-8723e6ce1937",
        "LabelID" : "MomBy8",
        "ChildAssociations" : [ ],
        "ColumnID" : "f18e0bfc-b9e0-48e9-aac2-0aae6e88b84a",
        "Code" : "MomBy8",
        "Name" : "备用字段8",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "80f1ea17-e4a8-4941-a87b-3e6d7554d6eb",
        "LabelID" : "MomBy9",
        "ChildAssociations" : [ ],
        "ColumnID" : "d52e704a-f01e-47e2-a57c-82de4ee52b1f",
        "Code" : "MomBy9",
        "Name" : "备用字段9",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "5201d80f-b4d4-4d3e-b05a-cadbe30d0911",
        "LabelID" : "MomBy10",
        "ChildAssociations" : [ ],
        "ColumnID" : "6df3266e-9755-437e-82d1-5401fee8e185",
        "Code" : "MomBy10",
        "Name" : "备用字段10",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "e5ff0440-50ef-4c6a-9e2e-932f4586b304",
        "LabelID" : "MomCreateEdit",
        "ChildAssociations" : [ ],
        "ColumnID" : "1449f77e-6a6a-404c-acff-b32333238be4",
        "Code" : "MomCreateEdit",
        "Name" : "数据新增和更新的人和时间",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "b227a911-1c47-440e-8fe7-66be810d8119",
        "LabelID" : "MomlsAbandon",
        "ChildAssociations" : [ ],
        "ColumnID" : "0aeaa9fa-0792-4daf-9ade-35ae94348e8c",
        "Code" : "MomlsAbandon",
        "Name" : "是否弃用(0:否，1: 是)",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "d85eeaa7-b2e6-479c-9b5e-096681879898",
        "LabelID" : "MomDataState",
        "ChildAssociations" : [ ],
        "ColumnID" : "29aac7d1-477a-4a42-a1e6-8d1523e11503",
        "Code" : "MomDataState",
        "Name" : "数据状态(0:有效，1:无效)",
        "MDataType" : "Integer",
        "EnableRtrim" : true
      } ],
      "RefObjectName" : "8025600d-cfeb-495d-8b49-6939eb1d336f",
      "ColumnGenerateID" : {
        "ColumnParameters" : [ ],
        "ElementID" : "4cc38082-716d-4809-ab31-6e0f1e8d136d",
        "GenerateType" : "Guid"
      },
      "BelongModelID" : "388e9569-669c-45e9-926a-2eebb7ad2f56"
    },
    "Variables" : {
      "ID" : "13ac1954-ec6c-470d-99d8-0c771d63c5e5",
      "Code" : "DGMOMGLSYMXTSJSBLXVariable",
      "Name" : "设备类型变量",
      "I18nResourceInfoPrefix" : ""
    },
    "ComponentAssemblyName" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMXTSJSBLX.DGMOMGLSYMXTSJSBLX.Back",
    "EnableApproval" : true
  },
  "ExtendRule" : null,
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLSYMXTSJSBLX/bo-dgmomglsymxtsjsblx-back/metadata/be",
  "ExtendProperty" : "{\"enableEntryBills\":true}",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}