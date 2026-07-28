{
  "Header" : {
    "Code" : "DGMOMGLSYMHCGYB106",
    "Type" : "GSPBusinessEntity",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back",
    "CertId" : null,
    "Name" : "焊材工艺表106",
    "FileName" : "DGMOMGLSYMHCGYB106.be",
    "BizobjectID" : "b8480bfb-4ebb-acd3-87e3-547a1fcb44de",
    "Language" : null,
    "Extendable" : false,
    "NameLanguage" : {
      "zh-CHS" : "焊材工艺表106",
      "en" : "",
      "zh-CHT" : ""
    },
    "ID" : "3fda7063-5807-444d-aca6-5b7ac163bb22",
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
      "ID" : "70bd35ce-79e3-4cf7-bf8d-97816c67f0dc",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back",
      "Code" : "DGMOMGLSYMHCGYB106.be",
      "Name" : "DGMOMGLSYMHCGYB106.be",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "b8480bfb-4ebb-acd3-87e3-547a1fcb44de"
    }
  } ],
  "Content" : {
    "ID" : "3fda7063-5807-444d-aca6-5b7ac163bb22",
    "Code" : "DGMOMGLSYMHCGYB106",
    "Name" : "焊材工艺表106",
    "GeneratingAssembly" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back",
    "JavaGeneratingAssembly" : "com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.back",
    "IsUseNamespaceConfig" : true,
    "VersionControlInfo" : {
      "VersionControlElementId" : "aa71a6ed-849a-4f9e-ba8f-d1272b0d904d"
    },
    "IsSimplifyGen" : true,
    "MainObject" : {
      "ID" : "0c4abcf1-7c97-4c07-9ea6-8987e7c7efe1",
      "Code" : "DGMOMGLSYMHCGYB106",
      "Name" : "焊材工艺表106",
      "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMHCGYB106.DGMOMGLSYMHCGYB106",
      "ContainElements" : [ {
        "ID" : "2c8a9e86-987b-469d-81b4-9cd3a4ec7c32",
        "LabelID" : "ID",
        "ChildAssociations" : [ ],
        "ColumnID" : "2e7d26b2-403f-4480-86d0-865a023720c9",
        "Code" : "ID",
        "Name" : "主键",
        "MDataType" : "String",
        "Length" : 36,
        "IsRequire" : true,
        "EnableRtrim" : true
      }, {
        "ID" : "aa71a6ed-849a-4f9e-ba8f-d1272b0d904d",
        "LabelID" : "Version",
        "ChildAssociations" : [ ],
        "ColumnID" : "7f3ba25f-bc06-4b3d-abfe-039f997c7d9a",
        "Code" : "Version",
        "Name" : "版本",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "ec7eb4d5-0d88-411c-8609-31e48279148d",
        "LabelID" : "BillStatus",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "5b4bffff-c56e-43e3-bc37-b46fcf561d7a",
          "LabelID" : "BillStatus_BillStatus",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "1461e4df-8798-47d0-b3ba-c038cbcbd5bc",
          "Code" : "BillStatus_BillStatus",
          "Name" : "状态",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        } ],
        "ColumnID" : "1461e4df-8798-47d0-b3ba-c038cbcbd5bc",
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
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMHCGYB106.DGMOMGLSYMHCGYB106.BillStatus.Billing",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "",
          "Value" : "Billing",
          "Name" : "制单"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMHCGYB106.DGMOMGLSYMHCGYB106.BillStatus.SubmitApproval",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "",
          "Value" : "SubmitApproval",
          "Name" : "提交审批"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMHCGYB106.DGMOMGLSYMHCGYB106.BillStatus.Approved",
          "Index" : 2,
          "IsDefaultEnum" : false,
          "StringIndex" : "",
          "Value" : "Approved",
          "Name" : "审批通过"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMHCGYB106.DGMOMGLSYMHCGYB106.BillStatus.ApprovalNotPassed",
          "Index" : 3,
          "IsDefaultEnum" : false,
          "StringIndex" : "",
          "Value" : "ApprovalNotPassed",
          "Name" : "审批不通过"
        } ],
        "MappingRelation" : [ {
          "5b4bffff-c56e-43e3-bc37-b46fcf561d7a" : "a0b19650-0101-468f-ae3f-40c76c0f06b0"
        } ]
      }, {
        "ID" : "0ac2dac0-f5c6-4d0d-8e8b-478b0fd5cc51",
        "LabelID" : "ProcessInstance",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "f88c36e0-bc12-43cc-9bea-cbea6e38ea7a",
          "LabelID" : "ProcessInstance_ProcessInstance",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "c6f8d9d0-9ce6-4065-bb01-88395860f621",
          "Code" : "ProcessInstance_ProcessInstance",
          "Name" : "",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        } ],
        "ColumnID" : "c6f8d9d0-9ce6-4065-bb01-88395860f621",
        "Code" : "ProcessInstance",
        "Name" : "流程实例",
        "MDataType" : "String",
        "Length" : 36,
        "IsUdt" : true,
        "EnableRtrim" : true,
        "UdtID" : "2e1beb7d-ad8f-4da3-a430-c8a7f2162135",
        "UdtName" : "流程实例",
        "MappingRelation" : [ {
          "f88c36e0-bc12-43cc-9bea-cbea6e38ea7a" : "2e1beb7d-ad8f-4da3-a430-c8a7f2162135"
        } ]
      }, {
        "ID" : "b2608fa2-cdaa-4962-891d-0d229ac7c6c7",
        "LabelID" : "MomCreateEdit",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "69b27b2f-0ad3-4372-8b4d-370f85e6b04e",
          "LabelID" : "MomCreateEdit_CreatedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "65fd7ee5-9d63-466f-b690-6233e8dc5e39",
          "Code" : "MomCreateEdit_CreatedBy",
          "Name" : "创建人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "d4568328-4282-43d2-8e19-4b43a5b145bb",
          "LabelID" : "MomCreateEdit_CreatedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "81fca1d3-9b9d-4e52-b47f-c61a35e7a0ab",
          "Code" : "MomCreateEdit_CreatedOn",
          "Name" : "创建时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "929171dd-678d-41c9-93ae-476c6e29e63a",
          "LabelID" : "MomCreateEdit_LastChangedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "510c5376-c3d8-42fa-b82a-cfea2988e3ee",
          "Code" : "MomCreateEdit_LastChangedBy",
          "Name" : "最后修改人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "9a0259a0-c827-43b4-b057-73af577ccc36",
          "LabelID" : "MomCreateEdit_LastChangedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "23dbb5ad-a626-4838-84a9-19095c46b8fe",
          "Code" : "MomCreateEdit_LastChangedOn",
          "Name" : "最后修改时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "0bca68d9-10d9-4524-a469-59d49e8cb8b6",
          "LabelID" : "MomCreateEdit_CreatedById",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "b51c4521-ccf9-425e-9fd5-2d84376daf59",
          "Code" : "MomCreateEdit_CreatedById",
          "Name" : "创建人ID",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "fff60561-e9b9-4da7-86cb-513e8333be22",
          "LabelID" : "MomCreateEdit_LastChangedById",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "658e3a33-561d-43cd-9405-0f7b389481a7",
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
          "69b27b2f-0ad3-4372-8b4d-370f85e6b04e" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
        }, {
          "fff60561-e9b9-4da7-86cb-513e8333be22" : "5001a33f-bc80-478d-a669-a4728588686c"
        }, {
          "0bca68d9-10d9-4524-a469-59d49e8cb8b6" : "cd3da972-a671-4a90-82ba-273972ffa1ab"
        }, {
          "d4568328-4282-43d2-8e19-4b43a5b145bb" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
        }, {
          "9a0259a0-c827-43b4-b057-73af577ccc36" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
        }, {
          "929171dd-678d-41c9-93ae-476c6e29e63a" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
        } ]
      }, {
        "ID" : "f4be8589-5bd8-4677-a917-0a0424ede588",
        "LabelID" : "MomDataState",
        "ChildAssociations" : [ ],
        "ColumnID" : "e0100da4-f2a3-4442-b642-5799ea465a07",
        "Code" : "MomDataState",
        "Name" : "数据状态(0:有效，1:无效)",
        "MDataType" : "Boolean",
        "Length" : 1,
        "EnableRtrim" : true
      }, {
        "ID" : "5af4a3eb-9fdc-4e0a-af5c-491b703c66fb",
        "LabelID" : "StructuralComponent",
        "ChildAssociations" : [ ],
        "ColumnID" : "fb3dbe97-4b58-4bb3-a514-9b64ab0474fd",
        "Code" : "StructuralComponent",
        "Name" : "结构件",
        "MDataType" : "String",
        "Length" : 100,
        "EnableRtrim" : true
      }, {
        "ID" : "9703c52d-0cbf-4fdb-b021-a1d651db1173",
        "LabelID" : "BaseMaterial1",
        "ChildAssociations" : [ ],
        "ColumnID" : "d8cb1ee2-22c7-427a-835c-7dd176fb3c81",
        "Code" : "BaseMaterial1",
        "Name" : "母材材质1",
        "MDataType" : "String",
        "Length" : 100,
        "EnableRtrim" : true
      }, {
        "ID" : "1799010b-91ce-44e7-9d8d-e14e6abd0268",
        "LabelID" : "BaseMaterial2",
        "ChildAssociations" : [ ],
        "ColumnID" : "e71a035f-4a63-4508-8b64-974dcd55ec58",
        "Code" : "BaseMaterial2",
        "Name" : "母材材质2",
        "MDataType" : "String",
        "Length" : 100,
        "EnableRtrim" : true
      }, {
        "ID" : "7c19ba97-d624-40dc-a391-17b311bc486b",
        "LabelID" : "WeldingMethod",
        "ChildAssociations" : [ ],
        "ColumnID" : "5b851238-07b8-4da2-86c5-e6dfc2f31a7a",
        "Code" : "WeldingMethod",
        "Name" : "焊接方法",
        "MDataType" : "String",
        "Length" : 100,
        "EnableRtrim" : true
      }, {
        "ID" : "26667000-9c80-41af-8a5a-9196883aae30",
        "LabelID" : "WeldingMaterialGrade",
        "ChildAssociations" : [ ],
        "ColumnID" : "e9af1f68-f5a6-4136-9b70-50bb18f3a532",
        "Code" : "WeldingMaterialGrade",
        "Name" : "焊材牌号",
        "MDataType" : "String",
        "Length" : 100,
        "EnableRtrim" : true
      }, {
        "ID" : "3447efc2-5307-427a-ad13-0632129bb026",
        "LabelID" : "Specifications",
        "ChildAssociations" : [ ],
        "ColumnID" : "b42f1601-cc7c-41db-bef4-1cee8f2075ba",
        "Code" : "Specifications",
        "Name" : "焊材规格",
        "MDataType" : "String",
        "Length" : 100,
        "EnableRtrim" : true
      }, {
        "ID" : "0092a187-4b20-41fb-b0bc-e5a88f1809bf",
        "LabelID" : "WeldingCurrent",
        "ChildAssociations" : [ ],
        "ColumnID" : "b9da6fa8-d7bf-49a1-9621-0db0985847d2",
        "Code" : "WeldingCurrent",
        "Name" : "焊接电流",
        "MDataType" : "String",
        "Length" : 100,
        "EnableRtrim" : true
      }, {
        "ID" : "e6f08f8c-1ebe-4ee3-a865-188152067a07",
        "LabelID" : "WeldingVoltage",
        "ChildAssociations" : [ ],
        "ColumnID" : "d578f6f9-72d6-47cc-9e58-0edbc9a25e08",
        "Code" : "WeldingVoltage",
        "Name" : "焊接电压",
        "MDataType" : "String",
        "Length" : 100,
        "EnableRtrim" : true
      }, {
        "ID" : "2aa0f2d2-c789-4bf4-88f0-579021115569",
        "LabelID" : "WeldingSpeed",
        "ChildAssociations" : [ ],
        "ColumnID" : "1bfe5a39-7890-4bad-88b1-3d0e9bfce606",
        "Code" : "WeldingSpeed",
        "Name" : "焊接速度",
        "MDataType" : "String",
        "Length" : 100,
        "EnableRtrim" : true
      }, {
        "ID" : "023c012c-0470-4925-a880-3419a824b33f",
        "LabelID" : "PreheatingTemperature",
        "ChildAssociations" : [ ],
        "ColumnID" : "b9397edb-0d52-4982-84dc-d47ef65b1290",
        "Code" : "PreheatingTemperature",
        "Name" : "预热温度",
        "MDataType" : "String",
        "Length" : 100,
        "EnableRtrim" : true
      }, {
        "ID" : "0920cc94-8d76-4c9e-9e6b-dbcba49b83bf",
        "LabelID" : "InterpassTemperature",
        "ChildAssociations" : [ ],
        "ColumnID" : "7045bfbb-d4f5-4848-ad23-58c12682540e",
        "Code" : "InterpassTemperature",
        "Name" : "层间温度",
        "MDataType" : "String",
        "Length" : 100,
        "EnableRtrim" : true
      }, {
        "ID" : "19ca0d2b-3d66-464c-80f8-9f754a2cff32",
        "LabelID" : "MomNotes",
        "ChildAssociations" : [ ],
        "ColumnID" : "32ef9f3c-c3df-4319-ac85-02f7a32ad0e1",
        "Code" : "MomNotes",
        "Name" : "备注",
        "MDataType" : "String",
        "Length" : 500,
        "EnableRtrim" : true
      } ],
      "RefObjectName" : "7cd1c046-da71-4373-bfc7-cd195f32a30a",
      "LogicDeleteControlInfo" : {
        "EnableLogicDelete" : true,
        "LogicDeleteControlElementId" : "f4be8589-5bd8-4677-a917-0a0424ede588"
      },
      "ColumnGenerateID" : {
        "ColumnParameters" : [ ],
        "ElementID" : "2c8a9e86-987b-469d-81b4-9cd3a4ec7c32",
        "GenerateType" : "Guid"
      },
      "BelongModelID" : "3fda7063-5807-444d-aca6-5b7ac163bb22"
    },
    "Variables" : {
      "ID" : "5dbcdced-bc53-46d7-9a70-095181e5b61e",
      "Code" : "DGMOMGLSYMHCGYB106Variable",
      "Name" : "焊材工艺表106变量",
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