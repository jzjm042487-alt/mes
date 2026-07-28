{
  "Header" : {
    "Code" : "DGMOMGLSYMLJZSD",
    "Type" : "GSPBusinessEntity",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back",
    "CertId" : null,
    "Name" : "零件转送单",
    "FileName" : "DGMOMGLSYMLJZSD.be",
    "BizobjectID" : "b8480bfb-4ebb-acd3-87e3-547a1fcb44de",
    "Language" : null,
    "Extendable" : false,
    "NameLanguage" : {
      "zh-CHS" : "零件转送单",
      "en" : "",
      "zh-CHT" : ""
    },
    "ID" : "201a960e-addf-4adf-995e-9998ca594d20",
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
      "ID" : "606ca868-5600-460a-a2e3-e5f2e96ecb7b",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back",
      "Code" : "DGMOMGLSYMLJZSD.be",
      "Name" : "DGMOMGLSYMLJZSD.be",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "b8480bfb-4ebb-acd3-87e3-547a1fcb44de"
    }
  } ],
  "Content" : {
    "ID" : "201a960e-addf-4adf-995e-9998ca594d20",
    "Code" : "DGMOMGLSYMLJZSD",
    "Name" : "零件转送单",
    "GeneratingAssembly" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back",
    "JavaGeneratingAssembly" : "com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.back",
    "IsUseNamespaceConfig" : true,
    "VersionControlInfo" : {
      "VersionControlElementId" : "c9ed06c4-c437-4f3f-aaab-81c9d0391fff"
    },
    "IsSimplifyGen" : true,
    "MainObject" : {
      "ID" : "3dcc2332-edff-47bd-90c0-6b8c17909397",
      "Code" : "DGMOMGLSYMLJZSD",
      "Name" : "零件转送单",
      "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMLJZSD.DGMOMGLSYMLJZSD",
      "ContainElements" : [ {
        "ID" : "774cb93a-d28e-4f4b-ae13-ac1b1317591b",
        "LabelID" : "ID",
        "ChildAssociations" : [ ],
        "ColumnID" : "680a3ac4-eec6-48a8-af48-f7c82660f9d6",
        "Code" : "ID",
        "Name" : "主键",
        "MDataType" : "String",
        "Length" : 36,
        "IsRequire" : true,
        "EnableRtrim" : true
      }, {
        "ID" : "c9ed06c4-c437-4f3f-aaab-81c9d0391fff",
        "LabelID" : "Version",
        "ChildAssociations" : [ ],
        "ColumnID" : "28a16547-0e35-4cdf-ad49-c4d4b0f9c335",
        "Code" : "Version",
        "Name" : "版本",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "a52a7383-f58b-4227-9a7b-82381d883baa",
        "LabelID" : "BillStatus",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "597b5dac-61ec-4daf-bc50-e9a9beccb310",
          "LabelID" : "BillStatus_BillStatus",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "6e49ed8e-e94c-4ef3-9b36-40a9128cd268",
          "Code" : "BillStatus_BillStatus",
          "Name" : "状态",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        } ],
        "ColumnID" : "6e49ed8e-e94c-4ef3-9b36-40a9128cd268",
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
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMLJZSD.DGMOMGLSYMLJZSD.BillStatus.Billing",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "",
          "Value" : "Billing",
          "Name" : "制单"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMLJZSD.DGMOMGLSYMLJZSD.BillStatus.SubmitApproval",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "",
          "Value" : "SubmitApproval",
          "Name" : "提交审批"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMLJZSD.DGMOMGLSYMLJZSD.BillStatus.Approved",
          "Index" : 2,
          "IsDefaultEnum" : false,
          "StringIndex" : "",
          "Value" : "Approved",
          "Name" : "审批通过"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMLJZSD.DGMOMGLSYMLJZSD.BillStatus.ApprovalNotPassed",
          "Index" : 3,
          "IsDefaultEnum" : false,
          "StringIndex" : "",
          "Value" : "ApprovalNotPassed",
          "Name" : "审批不通过"
        } ],
        "MappingRelation" : [ {
          "597b5dac-61ec-4daf-bc50-e9a9beccb310" : "a0b19650-0101-468f-ae3f-40c76c0f06b0"
        } ]
      }, {
        "ID" : "44526e1a-ef79-4309-9cf0-494ae90e9ddd",
        "LabelID" : "ProcessInstance",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "1d7d1f24-9420-451c-a13b-ad66e0635f50",
          "LabelID" : "ProcessInstance_ProcessInstance",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "d8f608c8-0484-4a06-bd7c-d2eae3c5ee67",
          "Code" : "ProcessInstance_ProcessInstance",
          "Name" : "",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        } ],
        "ColumnID" : "d8f608c8-0484-4a06-bd7c-d2eae3c5ee67",
        "Code" : "ProcessInstance",
        "Name" : "流程实例",
        "MDataType" : "String",
        "Length" : 36,
        "IsUdt" : true,
        "EnableRtrim" : true,
        "UdtID" : "2e1beb7d-ad8f-4da3-a430-c8a7f2162135",
        "UdtName" : "流程实例",
        "MappingRelation" : [ {
          "1d7d1f24-9420-451c-a13b-ad66e0635f50" : "2e1beb7d-ad8f-4da3-a430-c8a7f2162135"
        } ]
      }, {
        "ID" : "2e84ce20-e40d-4ff4-a6d5-af5b3ab94efc",
        "LabelID" : "MomDataState",
        "ChildAssociations" : [ ],
        "ColumnID" : "6abc6620-b638-4703-bb0d-abb7e0fc2a02",
        "Code" : "MomDataState",
        "Name" : "数据状态(0:有效，1:无效)",
        "MDataType" : "Boolean",
        "Length" : 1,
        "EnableRtrim" : true
      }, {
        "ID" : "2f32e258-da1a-49d5-9d11-2e090a471367",
        "LabelID" : "MomCreateEdit",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "21743788-a9fa-4355-a460-c5ed350fcc3a",
          "LabelID" : "MomCreateEdit_CreatedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "387c5408-6f2e-4508-a24f-81e6f69b8e42",
          "Code" : "MomCreateEdit_CreatedBy",
          "Name" : "创建人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "2be9bf06-c900-45cb-8ddf-89109098f296",
          "LabelID" : "MomCreateEdit_CreatedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "172d2ab0-ea3b-4da4-a324-20095ee76a8f",
          "Code" : "MomCreateEdit_CreatedOn",
          "Name" : "创建时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "16935216-db2d-4b92-93c4-aca4c9a94acc",
          "LabelID" : "MomCreateEdit_LastChangedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "bceb4366-9589-4f5e-adce-9a8f61914811",
          "Code" : "MomCreateEdit_LastChangedBy",
          "Name" : "最后修改人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "b4b5eae5-a052-48b7-9ce2-1798b404cc8b",
          "LabelID" : "MomCreateEdit_LastChangedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "3444cfd1-dd1e-4d6d-884b-b5f7813dabab",
          "Code" : "MomCreateEdit_LastChangedOn",
          "Name" : "最后修改时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "7018e8d6-445b-4c6f-911f-add43fa046db",
          "LabelID" : "MomCreateEdit_CreatedById",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "fce9e8ac-d0d2-47c9-b9f4-3317ed584bb2",
          "Code" : "MomCreateEdit_CreatedById",
          "Name" : "创建人ID",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "14692f41-f0ce-421e-9f73-1c3d7955abf5",
          "LabelID" : "MomCreateEdit_LastChangedById",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "403c2a47-8b6a-441a-a405-5fae3724b303",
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
          "14692f41-f0ce-421e-9f73-1c3d7955abf5" : "5001a33f-bc80-478d-a669-a4728588686c"
        }, {
          "2be9bf06-c900-45cb-8ddf-89109098f296" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
        }, {
          "b4b5eae5-a052-48b7-9ce2-1798b404cc8b" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
        }, {
          "21743788-a9fa-4355-a460-c5ed350fcc3a" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
        }, {
          "16935216-db2d-4b92-93c4-aca4c9a94acc" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
        }, {
          "7018e8d6-445b-4c6f-911f-add43fa046db" : "cd3da972-a671-4a90-82ba-273972ffa1ab"
        } ]
      }, {
        "ID" : "cabca565-be20-4bd3-8807-5a805d05e29a",
        "LabelID" : "transferOutWorkshop",
        "ChildAssociations" : [ ],
        "ColumnID" : "114ee15e-92a2-4455-895f-95fb2655ebfd",
        "Code" : "transferOutWorkshop",
        "Name" : "转出车间",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "86f159ab-e7c8-4729-93d0-79ba20ca1dd0",
        "LabelID" : "transferOutWorkshopId",
        "ChildAssociations" : [ ],
        "ColumnID" : "de068663-d2a0-49f0-a398-6d0f4d4e6e01",
        "Code" : "transferOutWorkshopId",
        "Name" : "转出车间Id",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "2d1116cd-a846-4768-93cc-5e4828555f08",
        "LabelID" : "transferInWorkshop",
        "ChildAssociations" : [ ],
        "ColumnID" : "2aef25b9-6a2a-42ee-a35b-c2b16647f145",
        "Code" : "transferInWorkshop",
        "Name" : "转入车间",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "3642839b-1d6c-4c98-81f6-0180bf8a4346",
        "LabelID" : "transferInWorkshopId",
        "ChildAssociations" : [ ],
        "ColumnID" : "4ef4dc75-dfd9-4651-b37c-47400f115f8d",
        "Code" : "transferInWorkshopId",
        "Name" : "转入车间Id",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "21d3dc43-889b-4310-a91e-c90fe377d3c6",
        "LabelID" : "transferSlipCode",
        "ChildAssociations" : [ ],
        "ColumnID" : "058b6efa-9739-4ab9-8193-c9f4efb43dec",
        "Code" : "transferSlipCode",
        "Name" : "转送单编码",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "805e3d92-e175-4233-935c-889b160139c4",
        "LabelID" : "productionOrderId",
        "ChildAssociations" : [ ],
        "ColumnID" : "f0eda61c-5e3e-4ecb-ad6d-75ad3b8d4f8a",
        "Code" : "productionOrderId",
        "Name" : "生产订单id",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "81f10b3a-3e6f-4ff6-8df5-7e00ea1eef4c",
        "LabelID" : "momJobNumber",
        "ChildAssociations" : [ ],
        "ColumnID" : "54e5bbca-655f-4c5b-91c2-4cb3d775dc5a",
        "Code" : "momJobNumber",
        "Name" : "工号",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "52f6a123-d6df-4868-987b-02356a21835b",
        "LabelID" : "momPartsDrawingNumber",
        "ChildAssociations" : [ ],
        "ColumnID" : "cf1e81fc-9f7f-428b-ac04-2928dc51f269",
        "Code" : "momPartsDrawingNumber",
        "Name" : "部件图号",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "d7d9c6e7-5550-4cd5-b9be-4d6b2555175d",
        "LabelID" : "momPartsDrawingName",
        "ChildAssociations" : [ ],
        "ColumnID" : "d3d1a2a3-08ca-4c33-a72f-ffae0d5f4149",
        "Code" : "momPartsDrawingName",
        "Name" : "部件名称",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "c45fcd1a-7df0-4a08-8182-2d1912bf807a",
        "LabelID" : "transferUnit",
        "ChildAssociations" : [ ],
        "ColumnID" : "0d96d653-7b7c-464d-a8b7-e301a3379c40",
        "Code" : "transferUnit",
        "Name" : "转送单位",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "d0c354a3-9908-4d44-9df4-9b36c7974532",
        "LabelID" : "transferChecker",
        "ChildAssociations" : [ ],
        "ColumnID" : "286788b3-7b20-464f-a4d8-d0c2ceaa8152",
        "Code" : "transferChecker",
        "Name" : "转送检查人",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "9770d81d-f69a-43d0-94f5-6a7879d91970",
        "LabelID" : "transferCheckerId",
        "ChildAssociations" : [ ],
        "ColumnID" : "b8111cb4-0fa9-4fa1-bffb-96cc7c68118a",
        "Code" : "transferCheckerId",
        "Name" : "转送检查人Id",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "7dd4938f-0747-4bf9-9d6d-c637bd0f4108",
        "LabelID" : "transferDate",
        "ChildAssociations" : [ ],
        "ColumnID" : "e2cd1698-9755-4e80-956d-61ccd45acbc8",
        "Code" : "transferDate",
        "Name" : "转送时间",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "6e99835c-086a-41bb-b44e-bf14512ac005",
        "LabelID" : "consignee",
        "ChildAssociations" : [ ],
        "ColumnID" : "c94a64da-60e4-4277-9856-963db7c1100e",
        "Code" : "consignee",
        "Name" : "受货单位",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "6033bde7-59c9-4b25-a23e-824672569176",
        "LabelID" : "consigneeChecker",
        "ChildAssociations" : [ ],
        "ColumnID" : "6a323c15-0dfe-40cb-9267-424fbf8dcdae",
        "Code" : "consigneeChecker",
        "Name" : "受货检查人",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "07890581-435e-4b1e-a95f-da97d73fc0ab",
        "LabelID" : "consigneeCheckerId",
        "ChildAssociations" : [ ],
        "ColumnID" : "f495672c-e699-4ff2-a0b4-002f59e990fe",
        "Code" : "consigneeCheckerId",
        "Name" : "受货检查人Id",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "2d57f6d0-9f79-4faf-8673-5dd3bb5a710c",
        "LabelID" : "consigneeDate",
        "ChildAssociations" : [ ],
        "ColumnID" : "e0eae845-459c-43ba-9625-4650b0357c1d",
        "Code" : "consigneeDate",
        "Name" : "受货时间",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "3b653946-0a0b-4693-a72f-7873d0ac971b",
        "LabelID" : "MomType",
        "ChildAssociations" : [ ],
        "ColumnID" : "d70215d5-60f4-415f-9a3d-b4d83195d5fe",
        "Code" : "MomType",
        "Name" : "业务区分",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMLJZSD.DGMOMGLSYMLJZSD.MomType.0",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "0",
          "Value" : "0",
          "Name" : "零件库"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMLJZSD.DGMOMGLSYMLJZSD.MomType.1",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "1",
          "Value" : "1",
          "Name" : "工具库"
        } ]
      } ],
      "ContainChildObjects" : [ {
        "ID" : "8007e52d-8bf7-4230-a40e-532c404d3890",
        "Code" : "DGMOMGLSYMLJZSDMX",
        "Name" : "零件转送单明细",
        "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMLJZSD.DGMOMGLSYMLJZSDMX",
        "ContainElements" : [ {
          "ID" : "51aa13fc-d18d-4ee7-9013-723609dd532f",
          "LabelID" : "ID",
          "ChildAssociations" : [ ],
          "ColumnID" : "fa4db1e4-fcd5-4657-ba45-8a03ab17fd0a",
          "Code" : "ID",
          "Name" : "主键",
          "MDataType" : "String",
          "Length" : 36,
          "IsRequire" : true,
          "EnableRtrim" : true
        }, {
          "ID" : "8733716c-e1fe-445a-b09f-fb36c867fe76",
          "LabelID" : "ParentID",
          "ChildAssociations" : [ ],
          "ColumnID" : "3a689ee2-c08c-401c-84d9-5d039bfa2195",
          "Code" : "ParentID",
          "Name" : "上级对象主键",
          "MDataType" : "String",
          "Length" : 36,
          "IsRequire" : true,
          "EnableRtrim" : true
        }, {
          "ID" : "0e78f31d-0f40-42fc-9cee-b194ce4e167d",
          "LabelID" : "MomCreateEdit",
          "ChildAssociations" : [ ],
          "ChildElements" : [ {
            "ID" : "750e82ac-ea00-4a26-917a-7c1486329909",
            "LabelID" : "MomCreateEdit_CreatedBy",
            "I18nResourceInfoPrefix" : "",
            "ChildAssociations" : [ ],
            "ColumnID" : "ee1228dd-ace8-4b9d-aed4-db4b8862212e",
            "Code" : "MomCreateEdit_CreatedBy",
            "Name" : "创建人",
            "MDataType" : "String",
            "Length" : 256,
            "EnableRtrim" : true
          }, {
            "ID" : "84220037-c000-4cb9-b701-5f644fa84d39",
            "LabelID" : "MomCreateEdit_CreatedOn",
            "I18nResourceInfoPrefix" : "",
            "ChildAssociations" : [ ],
            "ColumnID" : "29641292-d902-441c-a387-2ecb47a72bb6",
            "Code" : "MomCreateEdit_CreatedOn",
            "Name" : "创建时间",
            "MDataType" : "DateTime",
            "EnableRtrim" : true
          }, {
            "ID" : "3b0aea15-5357-4720-806d-0224975d8954",
            "LabelID" : "MomCreateEdit_LastChangedBy",
            "I18nResourceInfoPrefix" : "",
            "ChildAssociations" : [ ],
            "ColumnID" : "676ea82e-e509-43b8-ae84-2c22586e9d34",
            "Code" : "MomCreateEdit_LastChangedBy",
            "Name" : "最后修改人",
            "MDataType" : "String",
            "Length" : 256,
            "EnableRtrim" : true
          }, {
            "ID" : "666f6353-871d-423a-8694-1bcdcebfa19e",
            "LabelID" : "MomCreateEdit_LastChangedOn",
            "I18nResourceInfoPrefix" : "",
            "ChildAssociations" : [ ],
            "ColumnID" : "d96f70d8-380e-4eda-a093-12100a61b4a7",
            "Code" : "MomCreateEdit_LastChangedOn",
            "Name" : "最后修改时间",
            "MDataType" : "DateTime",
            "EnableRtrim" : true
          }, {
            "ID" : "8b9e1325-1dcb-4d89-a6f5-1d9623312de2",
            "LabelID" : "MomCreateEdit_CreatedById",
            "I18nResourceInfoPrefix" : "",
            "ChildAssociations" : [ ],
            "ColumnID" : "e2b71008-63d5-46dc-be0e-73ea3abca549",
            "Code" : "MomCreateEdit_CreatedById",
            "Name" : "创建人ID",
            "MDataType" : "String",
            "Length" : 36,
            "EnableRtrim" : true
          }, {
            "ID" : "4d302de2-96a4-4053-80f7-bbd56da71672",
            "LabelID" : "MomCreateEdit_LastChangedById",
            "I18nResourceInfoPrefix" : "",
            "ChildAssociations" : [ ],
            "ColumnID" : "4625aed7-b73b-421f-80f3-5584eebc3112",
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
            "666f6353-871d-423a-8694-1bcdcebfa19e" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
          }, {
            "8b9e1325-1dcb-4d89-a6f5-1d9623312de2" : "cd3da972-a671-4a90-82ba-273972ffa1ab"
          }, {
            "84220037-c000-4cb9-b701-5f644fa84d39" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
          }, {
            "3b0aea15-5357-4720-806d-0224975d8954" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
          }, {
            "750e82ac-ea00-4a26-917a-7c1486329909" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
          }, {
            "4d302de2-96a4-4053-80f7-bbd56da71672" : "5001a33f-bc80-478d-a669-a4728588686c"
          } ]
        }, {
          "ID" : "22fff622-0e78-464f-9705-fe4e1c1f95f7",
          "LabelID" : "MomDataState",
          "ChildAssociations" : [ ],
          "ColumnID" : "98f3ad92-8f66-4136-8dfe-74ee5560c5ba",
          "Code" : "MomDataState",
          "Name" : "数据状态(0:有效，1:无效)",
          "MDataType" : "Boolean",
          "Length" : 1,
          "EnableRtrim" : true
        }, {
          "ID" : "406868e6-6e3d-45de-a044-c8220d2a0610",
          "LabelID" : "componentId",
          "ChildAssociations" : [ ],
          "ColumnID" : "6ef0d76e-75e1-49c4-8c0b-e6e98af81003",
          "Code" : "componentId",
          "Name" : "零件Id",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "402559d3-d2ad-4e29-96b5-fce4085fc65a",
          "LabelID" : "material",
          "ChildAssociations" : [ ],
          "ColumnID" : "251e9851-4ac4-4af2-b04b-017d87fa2fe7",
          "Code" : "material",
          "Name" : "材质",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "903f1b01-a54f-4df1-a929-1f21124456a9",
          "LabelID" : "specifications",
          "ChildAssociations" : [ ],
          "ColumnID" : "1255ae1f-8f86-4206-950b-e4da681f7871",
          "Code" : "specifications",
          "Name" : "规格",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "8d21f214-49d4-41a8-b018-0d208d8f7fad",
          "LabelID" : "length",
          "ChildAssociations" : [ ],
          "ColumnID" : "b030fe85-6520-47a7-ae83-acc6589deb32",
          "Code" : "length",
          "Name" : "长度",
          "MDataType" : "Decimal",
          "Length" : 18,
          "Precision" : 2,
          "EnableRtrim" : true
        }, {
          "ID" : "63146594-0880-4f55-a555-0dab4ee15bcd",
          "LabelID" : "momNumber",
          "ChildAssociations" : [ ],
          "ColumnID" : "4447e409-6508-4b5b-916b-80aec84ba9a6",
          "Code" : "momNumber",
          "Name" : "数量",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "bee6cdc5-2c6d-464a-83b2-186d83861c60",
          "LabelID" : "momNotes",
          "ChildAssociations" : [ ],
          "ColumnID" : "07747ead-f7cb-4425-929d-ba1a33bd4e7d",
          "Code" : "momNotes",
          "Name" : "备注",
          "MDataType" : "String",
          "Length" : 500,
          "EnableRtrim" : true
        }, {
          "ID" : "924a9451-4f76-4cfc-ab89-707e6bd298fb",
          "LabelID" : "wlmxId",
          "ChildAssociations" : [ ],
          "ColumnID" : "038b1be3-5ab9-42e8-a377-82491aada56a",
          "Code" : "wlmxId",
          "Name" : "物流明细id",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        } ],
        "RefObjectName" : "9288ddfa-cf34-4252-a764-fa7f6a5e18e9",
        "ObjectType" : 1,
        "LogicDeleteControlInfo" : {
          "EnableLogicDelete" : true,
          "LogicDeleteControlElementId" : "22fff622-0e78-464f-9705-fe4e1c1f95f7"
        },
        "ColumnGenerateID" : {
          "ColumnParameters" : [ ],
          "ElementID" : "51aa13fc-d18d-4ee7-9013-723609dd532f",
          "GenerateType" : "Guid"
        },
        "BelongModelID" : "201a960e-addf-4adf-995e-9998ca594d20",
        "Keys" : [ {
          "RefDataModelName" : "",
          "SourceElement" : "8733716c-e1fe-445a-b09f-fb36c867fe76",
          "SourceElementDisplay" : "上级对象主键",
          "TargetElement" : "774cb93a-d28e-4f4b-ae13-ac1b1317591b",
          "TargetElementDisplay" : "主键"
        } ],
        "ParentObjectID" : "3dcc2332-edff-47bd-90c0-6b8c17909397"
      } ],
      "RefObjectName" : "8f1406bc-605f-45ce-a18b-4b11464fd362",
      "LogicDeleteControlInfo" : {
        "EnableLogicDelete" : true,
        "LogicDeleteControlElementId" : "2e84ce20-e40d-4ff4-a6d5-af5b3ab94efc"
      },
      "ColumnGenerateID" : {
        "ColumnParameters" : [ ],
        "ElementID" : "774cb93a-d28e-4f4b-ae13-ac1b1317591b",
        "GenerateType" : "Guid"
      },
      "BelongModelID" : "201a960e-addf-4adf-995e-9998ca594d20"
    },
    "Variables" : {
      "ID" : "dd1436eb-a828-4395-91fa-31352d8eaa40",
      "Code" : "DGMOMGLSYMLJZSDVariable",
      "Name" : "零件转送单变量",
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