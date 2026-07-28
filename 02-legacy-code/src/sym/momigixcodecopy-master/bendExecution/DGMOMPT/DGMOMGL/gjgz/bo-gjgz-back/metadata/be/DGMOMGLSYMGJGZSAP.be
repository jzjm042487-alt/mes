{
  "Header" : {
    "Code" : "DGMOMGLSYMGJGZSAP",
    "Type" : "GSPBusinessEntity",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.gjgz.gjgz.Back",
    "CertId" : null,
    "Name" : "工具工装sap推送记录表",
    "FileName" : "DGMOMGLSYMGJGZSAP.be",
    "BizobjectID" : "92125331-279e-9490-a9e7-3fbe92c72eed",
    "Language" : null,
    "Extendable" : false,
    "NameLanguage" : {
      "zh-CHS" : "工具工装sap推送记录表",
      "en" : "",
      "zh-CHT" : ""
    },
    "ID" : "d8579a70-daab-4caf-bdc6-3b6af5ebca09",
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
      "ID" : "c26081ef-cfea-4e09-8d12-4fbb965d2ed0",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.gjgz.gjgz.Back",
      "Code" : "DGMOMGLSYMGJGZSAP.be",
      "Name" : "DGMOMGLSYMGJGZSAP.be",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "92125331-279e-9490-a9e7-3fbe92c72eed"
    }
  } ],
  "Content" : {
    "ID" : "d8579a70-daab-4caf-bdc6-3b6af5ebca09",
    "Code" : "DGMOMGLSYMGJGZSAP",
    "Name" : "工具工装sap推送记录表",
    "GeneratingAssembly" : "Inspur.GS.DGMOMPT.DGMOMGL.gjgz.gjgz.Back",
    "JavaGeneratingAssembly" : "com.inspur.gs.dgmompt.dgmomgl.gjgz.gjgz.back",
    "IsUseNamespaceConfig" : true,
    "VersionControlInfo" : {
      "VersionControlElementId" : "ea44a0f0-88a1-4f53-bec2-c4e5ef4a7f2f"
    },
    "IsSimplifyGen" : true,
    "MainObject" : {
      "ID" : "843d4202-a629-404f-b95b-f424c06c089b",
      "Code" : "DGMOMGLSYMGJGZSAP",
      "Name" : "工具工装sap推送记录表",
      "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.gjgz.gjgz.Back.DGMOMGLSYMGJGZSAP.DGMOMGLSYMGJGZSAP",
      "ContainElements" : [ {
        "ID" : "88f5a389-e798-48f5-b131-0d6c5e6a3a26",
        "LabelID" : "ID",
        "ChildAssociations" : [ ],
        "ColumnID" : "cad91f2c-bec1-4d46-a0aa-44042d46c5d9",
        "Code" : "ID",
        "Name" : "主键",
        "MDataType" : "String",
        "Length" : 36,
        "IsRequire" : true,
        "EnableRtrim" : true
      }, {
        "ID" : "ea44a0f0-88a1-4f53-bec2-c4e5ef4a7f2f",
        "LabelID" : "Version",
        "ChildAssociations" : [ ],
        "ColumnID" : "a38cfdf1-d941-4957-b526-369182ed7aed",
        "Code" : "Version",
        "Name" : "版本",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "60b36f07-5238-4c36-9d34-bf80031537a2",
        "LabelID" : "BillStatus",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "8c05e065-c717-41b9-84be-02630d86ef77",
          "LabelID" : "BillStatus_BillStatus",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "32e51a6e-91b9-46af-b417-cc0171da904d",
          "Code" : "BillStatus_BillStatus",
          "Name" : "状态",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        } ],
        "ColumnID" : "32e51a6e-91b9-46af-b417-cc0171da904d",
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
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.gjgz.gjgz.Back.DGMOMGLSYMGJGZSAP.DGMOMGLSYMGJGZSAP.BillStatus.Billing",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "",
          "Value" : "Billing",
          "Name" : "制单"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.gjgz.gjgz.Back.DGMOMGLSYMGJGZSAP.DGMOMGLSYMGJGZSAP.BillStatus.SubmitApproval",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "",
          "Value" : "SubmitApproval",
          "Name" : "提交审批"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.gjgz.gjgz.Back.DGMOMGLSYMGJGZSAP.DGMOMGLSYMGJGZSAP.BillStatus.Approved",
          "Index" : 2,
          "IsDefaultEnum" : false,
          "StringIndex" : "",
          "Value" : "Approved",
          "Name" : "审批通过"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.gjgz.gjgz.Back.DGMOMGLSYMGJGZSAP.DGMOMGLSYMGJGZSAP.BillStatus.ApprovalNotPassed",
          "Index" : 3,
          "IsDefaultEnum" : false,
          "StringIndex" : "",
          "Value" : "ApprovalNotPassed",
          "Name" : "审批不通过"
        } ],
        "MappingRelation" : [ {
          "8c05e065-c717-41b9-84be-02630d86ef77" : "a0b19650-0101-468f-ae3f-40c76c0f06b0"
        } ]
      }, {
        "ID" : "b84d883b-7608-41e6-9f0d-a42732c2ecd7",
        "LabelID" : "ProcessInstance",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "2954d377-f966-4aff-85a4-2de32d643406",
          "LabelID" : "ProcessInstance_ProcessInstance",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "d32445bc-46dc-49c4-be06-be9123f24ff6",
          "Code" : "ProcessInstance_ProcessInstance",
          "Name" : "",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        } ],
        "ColumnID" : "d32445bc-46dc-49c4-be06-be9123f24ff6",
        "Code" : "ProcessInstance",
        "Name" : "流程实例",
        "MDataType" : "String",
        "Length" : 36,
        "IsUdt" : true,
        "EnableRtrim" : true,
        "UdtID" : "2e1beb7d-ad8f-4da3-a430-c8a7f2162135",
        "UdtName" : "流程实例",
        "MappingRelation" : [ {
          "2954d377-f966-4aff-85a4-2de32d643406" : "2e1beb7d-ad8f-4da3-a430-c8a7f2162135"
        } ]
      }, {
        "ID" : "7d437046-9ac2-43aa-adf4-6982f52d7cae",
        "LabelID" : "MomDataState",
        "ChildAssociations" : [ ],
        "ColumnID" : "842febd8-b0d0-48de-bba6-5339c6551869",
        "Code" : "MomDataState",
        "Name" : "数据状态(0:有效，1:无效)",
        "MDataType" : "Boolean",
        "Length" : 1,
        "EnableRtrim" : true
      }, {
        "ID" : "29181aa3-096d-4b0a-9e0e-ad2185f3f498",
        "LabelID" : "MomCreateEdit",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "5f9e23f1-5cf2-4edc-968b-02789b892789",
          "LabelID" : "MomCreateEdit_CreatedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "31c23e30-c675-4aba-a7e7-d2d2a9229b64",
          "Code" : "MomCreateEdit_CreatedBy",
          "Name" : "创建人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "9e750b8c-905e-4e16-b00b-9936359ed681",
          "LabelID" : "MomCreateEdit_CreatedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "8052486c-2995-43b5-8007-fd3ae0edc5e0",
          "Code" : "MomCreateEdit_CreatedOn",
          "Name" : "创建时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "c9be357b-ab7e-40dd-b830-6a5c9aee561e",
          "LabelID" : "MomCreateEdit_LastChangedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "e5fedcb3-70ff-498c-b1ca-2f029e9e9751",
          "Code" : "MomCreateEdit_LastChangedBy",
          "Name" : "最后修改人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "509a78a2-6bd5-4bc5-8078-3a03eda67a2c",
          "LabelID" : "MomCreateEdit_LastChangedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "6b108031-b082-4ced-b9b1-ad22a5219e96",
          "Code" : "MomCreateEdit_LastChangedOn",
          "Name" : "最后修改时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "0d02464c-fbfe-40f3-b088-5f83a41ad3b7",
          "LabelID" : "MomCreateEdit_CreatedById",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "3d1275f4-4f65-4ce1-94fd-eaf457a44da8",
          "Code" : "MomCreateEdit_CreatedById",
          "Name" : "创建人ID",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "471e7fe6-7998-46bd-8d8d-855745fd5d29",
          "LabelID" : "MomCreateEdit_LastChangedById",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "0e49b84f-e472-4bea-abac-0db90d526cf5",
          "Code" : "MomCreateEdit_LastChangedById",
          "Name" : "最后修改人ID",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        } ],
        "Code" : "MomCreateEdit",
        "Name" : "更新信息",
        "MDataType" : "String",
        "Length" : 36,
        "IsUdt" : true,
        "EnableRtrim" : true,
        "UdtID" : "21a5a440-523f-4558-a432-7d71b5e19dfe",
        "UdtName" : "更新信息",
        "MappingRelation" : [ {
          "9e750b8c-905e-4e16-b00b-9936359ed681" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
        }, {
          "509a78a2-6bd5-4bc5-8078-3a03eda67a2c" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
        }, {
          "5f9e23f1-5cf2-4edc-968b-02789b892789" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
        }, {
          "471e7fe6-7998-46bd-8d8d-855745fd5d29" : "5001a33f-bc80-478d-a669-a4728588686c"
        }, {
          "c9be357b-ab7e-40dd-b830-6a5c9aee561e" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
        }, {
          "0d02464c-fbfe-40f3-b088-5f83a41ad3b7" : "cd3da972-a671-4a90-82ba-273972ffa1ab"
        } ]
      }, {
        "ID" : "1652bc5d-b4d6-4eb3-81fe-3e30b79f8340",
        "LabelID" : "MomWorkShopId",
        "ChildAssociations" : [ ],
        "ColumnID" : "c46fc938-6ab9-4487-9922-883e03b20fcf",
        "Code" : "MomWorkShopId",
        "Name" : "车间id",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "c43671c2-210e-4047-bf60-3c9f3c3d164e",
        "LabelID" : "MomMaterialCode",
        "ChildAssociations" : [ ],
        "ColumnID" : "9c5a3aef-1978-4b6b-b9dc-b0dd12004dc4",
        "Code" : "MomMaterialCode",
        "Name" : "物料编码",
        "MDataType" : "String",
        "Length" : 100,
        "EnableRtrim" : true
      }, {
        "ID" : "dbc2910b-eed1-409e-8465-d0528c4dc5fa",
        "LabelID" : "MomMaterialName",
        "ChildAssociations" : [ ],
        "ColumnID" : "3c18a620-b196-46d7-a3d8-0beb428fe21e",
        "Code" : "MomMaterialName",
        "Name" : "物料名称",
        "MDataType" : "String",
        "Length" : 100,
        "EnableRtrim" : true
      }, {
        "ID" : "6f823968-49d3-4a66-8d49-2f1e5f810925",
        "LabelID" : "MomSpecification",
        "ChildAssociations" : [ ],
        "ColumnID" : "15e4d7b0-6f30-41c3-8413-ad432618b0bd",
        "Code" : "MomSpecification",
        "Name" : "规格",
        "MDataType" : "String",
        "Length" : 100,
        "EnableRtrim" : true
      } ],
      "RefObjectName" : "8baf0032-bac9-4351-9ec4-a0060341f5fb",
      "LogicDeleteControlInfo" : {
        "EnableLogicDelete" : true,
        "LogicDeleteControlElementId" : "7d437046-9ac2-43aa-adf4-6982f52d7cae"
      },
      "ColumnGenerateID" : {
        "ColumnParameters" : [ ],
        "ElementID" : "88f5a389-e798-48f5-b131-0d6c5e6a3a26",
        "GenerateType" : "Guid"
      },
      "BelongModelID" : "d8579a70-daab-4caf-bdc6-3b6af5ebca09"
    },
    "Variables" : {
      "ID" : "7ce63f25-2f33-4456-9028-400de3f5c6eb",
      "Code" : "DGMOMGLSYMGJGZSAPVariable",
      "Name" : "工具工装sap推送记录表变量",
      "I18nResourceInfoPrefix" : ""
    },
    "ComponentAssemblyName" : "Inspur.GS.DGMOMPT.DGMOMGL.gjgz.gjgz.Back",
    "EnableApproval" : true
  },
  "ExtendRule" : null,
  "RelativePath" : "DGMOMPT/DGMOMGL/gjgz/bo-gjgz-back/metadata/be",
  "ExtendProperty" : "{\"enableEntryBills\":true}",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}