{
  "Header" : {
    "Code" : "DGMOMGLSYMWLGLGJK",
    "Type" : "GSPBusinessEntity",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back",
    "CertId" : null,
    "Name" : "物流管理工具库",
    "FileName" : "DGMOMGLSYMWLGLGJK.be",
    "BizobjectID" : "b8480bfb-4ebb-acd3-87e3-547a1fcb44de",
    "Language" : null,
    "Extendable" : false,
    "NameLanguage" : {
      "zh-CHS" : "物流管理工具库",
      "en" : "",
      "zh-CHT" : ""
    },
    "ID" : "1ee7fb0c-814c-4955-b609-00764601c8f3",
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
      "ID" : "89870140-a389-4b82-8feb-b5b421327362",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back",
      "Code" : "DGMOMGLSYMWLGLGJK.be",
      "Name" : "DGMOMGLSYMWLGLGJK.be",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "b8480bfb-4ebb-acd3-87e3-547a1fcb44de"
    }
  } ],
  "Content" : {
    "ID" : "1ee7fb0c-814c-4955-b609-00764601c8f3",
    "Code" : "DGMOMGLSYMWLGLGJK",
    "Name" : "物流管理工具库",
    "GeneratingAssembly" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back",
    "JavaGeneratingAssembly" : "com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.back",
    "IsUseNamespaceConfig" : true,
    "VersionControlInfo" : {
      "VersionControlElementId" : "ad845d10-fef9-4c99-bedf-971fa8e9600c"
    },
    "IsSimplifyGen" : true,
    "MainObject" : {
      "ID" : "84c5e921-0a82-4d3a-985a-b0ec74cfcf42",
      "Code" : "DGMOMGLSYMWLGLGJK",
      "Name" : "物流管理工具库",
      "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMWLGLGJK.DGMOMGLSYMWLGLGJK",
      "ContainElements" : [ {
        "ID" : "203b73d6-55f0-404c-a4ba-5f69a0751535",
        "LabelID" : "ID",
        "ChildAssociations" : [ ],
        "ColumnID" : "df2304b2-aa76-437c-b646-af414292623d",
        "Code" : "ID",
        "Name" : "主键",
        "MDataType" : "String",
        "Length" : 36,
        "IsRequire" : true,
        "EnableRtrim" : true
      }, {
        "ID" : "ad845d10-fef9-4c99-bedf-971fa8e9600c",
        "LabelID" : "Version",
        "ChildAssociations" : [ ],
        "ColumnID" : "0d9700a5-a6c7-405b-819d-2bbda1081bb2",
        "Code" : "Version",
        "Name" : "版本",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "93064afe-0f2b-45c3-bb63-7f5f835a87cb",
        "LabelID" : "BillStatus",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "8e9e8174-20c9-46d0-a1f8-cae1a85870fa",
          "LabelID" : "BillStatus_BillStatus",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "9d1ea6a3-fd70-478c-b924-98d0123aab78",
          "Code" : "BillStatus_BillStatus",
          "Name" : "状态",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        } ],
        "ColumnID" : "9d1ea6a3-fd70-478c-b924-98d0123aab78",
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
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMWLGLGJK.DGMOMGLSYMWLGLGJK.BillStatus.Billing",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "",
          "Value" : "Billing",
          "Name" : "制单"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMWLGLGJK.DGMOMGLSYMWLGLGJK.BillStatus.SubmitApproval",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "",
          "Value" : "SubmitApproval",
          "Name" : "提交审批"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMWLGLGJK.DGMOMGLSYMWLGLGJK.BillStatus.Approved",
          "Index" : 2,
          "IsDefaultEnum" : false,
          "StringIndex" : "",
          "Value" : "Approved",
          "Name" : "审批通过"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMWLGLGJK.DGMOMGLSYMWLGLGJK.BillStatus.ApprovalNotPassed",
          "Index" : 3,
          "IsDefaultEnum" : false,
          "StringIndex" : "",
          "Value" : "ApprovalNotPassed",
          "Name" : "审批不通过"
        } ],
        "MappingRelation" : [ {
          "8e9e8174-20c9-46d0-a1f8-cae1a85870fa" : "a0b19650-0101-468f-ae3f-40c76c0f06b0"
        } ]
      }, {
        "ID" : "a9475657-60cb-4075-890f-760d65880e5d",
        "LabelID" : "ProcessInstance",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "d60d846c-71e8-4fc0-8a7b-0d581a501ea0",
          "LabelID" : "ProcessInstance_ProcessInstance",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "7826252c-2011-4540-8573-d8504d8cd02d",
          "Code" : "ProcessInstance_ProcessInstance",
          "Name" : "",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        } ],
        "ColumnID" : "7826252c-2011-4540-8573-d8504d8cd02d",
        "Code" : "ProcessInstance",
        "Name" : "流程实例",
        "MDataType" : "String",
        "Length" : 36,
        "IsUdt" : true,
        "EnableRtrim" : true,
        "UdtID" : "2e1beb7d-ad8f-4da3-a430-c8a7f2162135",
        "UdtName" : "流程实例",
        "MappingRelation" : [ {
          "d60d846c-71e8-4fc0-8a7b-0d581a501ea0" : "2e1beb7d-ad8f-4da3-a430-c8a7f2162135"
        } ]
      }, {
        "ID" : "fe6e39cb-056a-4409-97f9-5ae0312c1fb5",
        "LabelID" : "MomCreateEdit",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "4d470dbc-a3d3-4a92-9ae9-7e0f5070f1ac",
          "LabelID" : "MomCreateEdit_CreatedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "4ffaa0c3-5444-4f43-ac87-053c74fbfdda",
          "Code" : "MomCreateEdit_CreatedBy",
          "Name" : "创建人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "0b765b48-f6ac-4794-b8d8-3bfee6117585",
          "LabelID" : "MomCreateEdit_CreatedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "2cd6ecd7-45fc-4eed-90f2-b003813ab03f",
          "Code" : "MomCreateEdit_CreatedOn",
          "Name" : "创建时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "d15e9cc6-eb0a-484d-a3fb-e94b617a7485",
          "LabelID" : "MomCreateEdit_LastChangedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "a9a4a77b-bdbc-42ce-9a1f-3cd6cd470725",
          "Code" : "MomCreateEdit_LastChangedBy",
          "Name" : "最后修改人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "b0d1ec23-bb30-42a9-87e3-7a37ef72303c",
          "LabelID" : "MomCreateEdit_LastChangedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "e8ba71c8-7d0a-414b-b430-48c53d1333a8",
          "Code" : "MomCreateEdit_LastChangedOn",
          "Name" : "最后修改时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "6dbcdb3e-2e90-4b21-a5ca-dc93252ee7f7",
          "LabelID" : "MomCreateEdit_CreatedById",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "826bf7c1-8ac2-441e-9c44-d8154893f1b9",
          "Code" : "MomCreateEdit_CreatedById",
          "Name" : "创建人ID",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "30f47fe7-ab6a-490f-8bc8-895cc739b313",
          "LabelID" : "MomCreateEdit_LastChangedById",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "f0355193-77ff-4e26-a08b-62560c980b84",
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
          "b0d1ec23-bb30-42a9-87e3-7a37ef72303c" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
        }, {
          "d15e9cc6-eb0a-484d-a3fb-e94b617a7485" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
        }, {
          "30f47fe7-ab6a-490f-8bc8-895cc739b313" : "5001a33f-bc80-478d-a669-a4728588686c"
        }, {
          "6dbcdb3e-2e90-4b21-a5ca-dc93252ee7f7" : "cd3da972-a671-4a90-82ba-273972ffa1ab"
        }, {
          "0b765b48-f6ac-4794-b8d8-3bfee6117585" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
        }, {
          "4d470dbc-a3d3-4a92-9ae9-7e0f5070f1ac" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
        } ]
      }, {
        "ID" : "a156bbbd-13ca-4214-8bad-f5f78c340492",
        "LabelID" : "MomDataState",
        "ChildAssociations" : [ ],
        "ColumnID" : "6f29cfd9-3f81-45b0-a743-1895c41551f3",
        "Code" : "MomDataState",
        "Name" : "数据状态(0:有效，1:无效)",
        "MDataType" : "Boolean",
        "Length" : 1,
        "EnableRtrim" : true
      }, {
        "ID" : "ef5a666a-18ba-4ae1-8c29-6d52812dd7d2",
        "LabelID" : "ParentID",
        "ChildAssociations" : [ ],
        "ColumnID" : "f7e65cab-e968-41b2-b815-f4ef77e96f97",
        "Code" : "ParentID",
        "Name" : "物流管理主表ID",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "b3302247-bb75-4e2d-8882-e2a34bb0c5fd",
        "LabelID" : "MomJobNumber",
        "ChildAssociations" : [ ],
        "ColumnID" : "3df8f622-db99-46d7-b9e8-61207e356ff2",
        "Code" : "MomJobNumber",
        "Name" : "工号",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "e1019151-0abd-4822-a0f7-ae548900c3ae",
        "LabelID" : "MomPartDrawingNumber",
        "ChildAssociations" : [ ],
        "ColumnID" : "e3bde5c3-fb01-4db6-bf3e-a48ba39fc06f",
        "Code" : "MomPartDrawingNumber",
        "Name" : "部件图号",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "c8847219-2ee4-4549-a752-65ce344b4e25",
        "LabelID" : "MomComponentDrawing",
        "ChildAssociations" : [ ],
        "ColumnID" : "7f9134e3-b8ec-4ef5-8271-ec9471407bce",
        "Code" : "MomComponentDrawing",
        "Name" : "零件图号",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "42b3f285-c76d-4bf0-a967-dbebfb07d454",
        "LabelID" : "MomComponentName",
        "ChildAssociations" : [ ],
        "ColumnID" : "5be8a2e3-70b9-41b2-9b92-0f20c2a4485e",
        "Code" : "MomComponentName",
        "Name" : "零件名称",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "18aba6a2-d655-4730-80e8-c58a0c6617ff",
        "LabelID" : "MomShipmentQuantity",
        "ChildAssociations" : [ ],
        "ColumnID" : "c85b4ca0-3796-4869-a01c-976937f2f41b",
        "Code" : "MomShipmentQuantity",
        "Name" : "发货数量",
        "MDataType" : "Integer",
        "EnableRtrim" : true
      }, {
        "ID" : "ff053c38-15b5-4a25-9d9c-3eaae43c2af4",
        "LabelID" : "MomReceivedQuantity",
        "ChildAssociations" : [ ],
        "ColumnID" : "63245b43-b7f5-4f34-92ed-7d7bb34fadba",
        "Code" : "MomReceivedQuantity",
        "Name" : "收货数量",
        "MDataType" : "Integer",
        "EnableRtrim" : true
      }, {
        "ID" : "cc3a4fb2-28f1-4196-97c7-19579c678a60",
        "LabelID" : "MomPlanId",
        "ChildAssociations" : [ ],
        "ColumnID" : "781ea383-bf39-45e0-a406-8439fd3f07ec",
        "Code" : "MomPlanId",
        "Name" : "厂商计划ID",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      } ],
      "RefObjectName" : "a81ec631-4be2-4c00-ab58-536057197fff",
      "LogicDeleteControlInfo" : {
        "EnableLogicDelete" : true,
        "LogicDeleteControlElementId" : "a156bbbd-13ca-4214-8bad-f5f78c340492"
      },
      "ColumnGenerateID" : {
        "ColumnParameters" : [ ],
        "ElementID" : "203b73d6-55f0-404c-a4ba-5f69a0751535",
        "GenerateType" : "Guid"
      },
      "BelongModelID" : "1ee7fb0c-814c-4955-b609-00764601c8f3"
    },
    "Variables" : {
      "ID" : "69bea5ac-bb46-4136-86df-eda46f0dad5a",
      "Code" : "DGMOMGLSYMWLGLGJKVariable",
      "Name" : "物流管理工具库变量",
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