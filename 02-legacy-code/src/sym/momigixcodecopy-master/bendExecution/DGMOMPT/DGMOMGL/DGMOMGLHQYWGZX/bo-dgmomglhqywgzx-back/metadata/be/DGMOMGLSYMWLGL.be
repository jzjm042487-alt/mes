{
  "Header" : {
    "Code" : "DGMOMGLSYMWLGL",
    "Type" : "GSPBusinessEntity",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back",
    "CertId" : null,
    "Name" : "物流管理",
    "FileName" : "DGMOMGLSYMWLGL.be",
    "BizobjectID" : "b8480bfb-4ebb-acd3-87e3-547a1fcb44de",
    "Language" : null,
    "Extendable" : false,
    "NameLanguage" : null,
    "ID" : "081562b6-d196-4756-9fcd-6221508072a6",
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
      "ID" : "f41d552e-0be5-4284-abcc-0c6c8dbd94c5",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back",
      "Code" : "DGMOMGLSYMWLGL.be",
      "Name" : "DGMOMGLSYMWLGL.be",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "b8480bfb-4ebb-acd3-87e3-547a1fcb44de"
    }
  } ],
  "Content" : {
    "ID" : "081562b6-d196-4756-9fcd-6221508072a6",
    "Code" : "DGMOMGLSYMWLGL",
    "Name" : "物流管理",
    "GeneratingAssembly" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back",
    "JavaGeneratingAssembly" : "com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.back",
    "IsUseNamespaceConfig" : true,
    "VersionControlInfo" : {
      "VersionControlElementId" : "8be1db31-800f-4f60-8c87-52df0b7d1aaf"
    },
    "IsSimplifyGen" : true,
    "MainObject" : {
      "ID" : "c296d8e9-a16a-47e6-adc2-465cf6e22deb",
      "Code" : "DGMOMGLSYMWLGL",
      "Name" : "物流管理",
      "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMWLGL.DGMOMGLSYMWLGL",
      "ContainElements" : [ {
        "ID" : "1a840c11-6e46-43b9-86b8-f9aa38f734a9",
        "LabelID" : "ID",
        "ChildAssociations" : [ ],
        "ColumnID" : "102b4f4d-f0cf-43a3-88cb-d460727ad343",
        "Code" : "ID",
        "Name" : "主键",
        "MDataType" : "String",
        "Length" : 36,
        "IsRequire" : true,
        "EnableRtrim" : true
      }, {
        "ID" : "8be1db31-800f-4f60-8c87-52df0b7d1aaf",
        "LabelID" : "Version",
        "ChildAssociations" : [ ],
        "ColumnID" : "045cbebb-f1f3-436b-a6d8-8bfc4d123c4a",
        "Code" : "Version",
        "Name" : "版本",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "88f7e429-5ba8-4ba2-9c7e-51c56d7b0602",
        "LabelID" : "BillStatus",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "a563a8be-64f7-4c53-8b48-8b3dad274c49",
          "LabelID" : "BillStatus_BillStatus",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "79dd64f3-02ee-48e0-a574-41e639d1879c",
          "Code" : "BillStatus_BillStatus",
          "Name" : "状态",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        } ],
        "ColumnID" : "79dd64f3-02ee-48e0-a574-41e639d1879c",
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
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMWLGL.DGMOMGLSYMWLGL.BillStatus.Billing",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "",
          "Value" : "Billing",
          "Name" : "制单"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMWLGL.DGMOMGLSYMWLGL.BillStatus.SubmitApproval",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "",
          "Value" : "SubmitApproval",
          "Name" : "提交审批"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMWLGL.DGMOMGLSYMWLGL.BillStatus.Approved",
          "Index" : 2,
          "IsDefaultEnum" : false,
          "StringIndex" : "",
          "Value" : "Approved",
          "Name" : "审批通过"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMWLGL.DGMOMGLSYMWLGL.BillStatus.ApprovalNotPassed",
          "Index" : 3,
          "IsDefaultEnum" : false,
          "StringIndex" : "",
          "Value" : "ApprovalNotPassed",
          "Name" : "审批不通过"
        } ],
        "MappingRelation" : [ {
          "a563a8be-64f7-4c53-8b48-8b3dad274c49" : "a0b19650-0101-468f-ae3f-40c76c0f06b0"
        } ]
      }, {
        "ID" : "2eb55ac4-9f8d-43fa-bec1-b509efc7aac1",
        "LabelID" : "ProcessInstance",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "ad33ec78-4606-47c8-952e-e5e5caa1f9ec",
          "LabelID" : "ProcessInstance_ProcessInstance",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "e3606d09-2ec3-434a-bed7-46aaecc72e8b",
          "Code" : "ProcessInstance_ProcessInstance",
          "Name" : "",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        } ],
        "ColumnID" : "e3606d09-2ec3-434a-bed7-46aaecc72e8b",
        "Code" : "ProcessInstance",
        "Name" : "流程实例",
        "MDataType" : "String",
        "Length" : 36,
        "IsUdt" : true,
        "EnableRtrim" : true,
        "UdtID" : "2e1beb7d-ad8f-4da3-a430-c8a7f2162135",
        "UdtName" : "流程实例",
        "MappingRelation" : [ {
          "ad33ec78-4606-47c8-952e-e5e5caa1f9ec" : "2e1beb7d-ad8f-4da3-a430-c8a7f2162135"
        } ]
      }, {
        "ID" : "fb0831ef-ec7c-4f41-b28a-6f3176a02618",
        "LabelID" : "MomCreateEdit",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "e775baa5-02ac-4855-bdbf-cc9814df3a79",
          "LabelID" : "MomCreateEdit_CreatedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "eb33faab-0cf0-4f2b-b9c4-46314fbb292b",
          "Code" : "MomCreateEdit_CreatedBy",
          "Name" : "创建人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "c1eb60e7-b4fe-4aac-be4e-fd1c43e1575c",
          "LabelID" : "MomCreateEdit_CreatedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "2e5b87db-137a-4a64-b6a1-f6e041073ee9",
          "Code" : "MomCreateEdit_CreatedOn",
          "Name" : "创建时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "d1ec2b79-a9e9-444f-b27b-7304ecc1efed",
          "LabelID" : "MomCreateEdit_LastChangedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "afb1cd0a-9b7d-46ff-a4e7-b8b564431e60",
          "Code" : "MomCreateEdit_LastChangedBy",
          "Name" : "最后修改人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "af4bddc4-ec9e-4268-a93a-758d8125e808",
          "LabelID" : "MomCreateEdit_LastChangedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "63b67a3d-64ce-4184-985a-ae561e73be85",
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
          "e775baa5-02ac-4855-bdbf-cc9814df3a79" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
        }, {
          "af4bddc4-ec9e-4268-a93a-758d8125e808" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
        }, {
          "c1eb60e7-b4fe-4aac-be4e-fd1c43e1575c" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
        }, {
          "d1ec2b79-a9e9-444f-b27b-7304ecc1efed" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
        } ]
      }, {
        "ID" : "5c5d06f3-5522-4dcb-8c6c-bf612b8a3e89",
        "LabelID" : "MomDataState",
        "ChildAssociations" : [ ],
        "ColumnID" : "d76bd6a6-a707-4a74-b72f-ea245e8070e5",
        "Code" : "MomDataState",
        "Name" : "数据状态(0:有效，1:无效)",
        "MDataType" : "Boolean",
        "Length" : 1,
        "EnableRtrim" : true
      }, {
        "ID" : "298babf4-0c1d-45b9-b6f0-0e72de45b455",
        "LabelID" : "MomDispatcher",
        "ChildAssociations" : [ ],
        "ColumnID" : "de8249c3-4be2-41ec-a18d-1cb836d406ee",
        "Code" : "MomDispatcher",
        "Name" : "发货单位",
        "MDataType" : "String",
        "Length" : 200,
        "EnableRtrim" : true
      }, {
        "ID" : "b161fb06-292a-45eb-a262-ef392d937759",
        "LabelID" : "MomDeliveryTime",
        "ChildAssociations" : [ ],
        "ColumnID" : "60f679a5-5ab1-4f5c-bf82-310533dcee75",
        "Code" : "MomDeliveryTime",
        "Name" : "发货时间",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "2d0d5333-095d-41cc-ab77-1aab5aa526a2",
        "LabelID" : "MomShipper",
        "ChildAssociations" : [ ],
        "ColumnID" : "a4828d1e-5c14-48d7-877c-94a142db9e9a",
        "Code" : "MomShipper",
        "Name" : "发货人",
        "MDataType" : "String",
        "Length" : 200,
        "EnableRtrim" : true
      }, {
        "ID" : "bc98eaa0-f14b-4ee1-8f91-269260e2d360",
        "LabelID" : "MomShipperID",
        "ChildAssociations" : [ ],
        "ColumnID" : "4bde58ad-1b4e-4afb-b7fc-e0d0a55e9367",
        "Code" : "MomShipperID",
        "Name" : "发货人ID",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "03d2f50d-d3ae-4b09-ab49-baa143fed639",
        "LabelID" : "MomDispatcherID",
        "ChildAssociations" : [ ],
        "ColumnID" : "ee8f8dde-5fe8-45f2-8c9d-ad9d9295cc6e",
        "Code" : "MomDispatcherID",
        "Name" : "发货单位ID",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "30ee0959-8097-4ded-8d90-309e25130a5e",
        "LabelID" : "MomConsignee",
        "ChildAssociations" : [ ],
        "ColumnID" : "e3f14cf2-c372-429c-a2af-855130c0536d",
        "Code" : "MomConsignee",
        "Name" : "收货单位",
        "MDataType" : "String",
        "Length" : 200,
        "EnableRtrim" : true
      }, {
        "ID" : "8f43dfc4-e755-4666-885b-32508ff4c12b",
        "LabelID" : "MomConsigneeID",
        "ChildAssociations" : [ ],
        "ColumnID" : "a61e3d1a-5698-4d68-a0df-1bb5cc04a7d4",
        "Code" : "MomConsigneeID",
        "Name" : "收货单位ID",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "f509beb5-f347-4deb-a1d7-58b0fe88565b",
        "LabelID" : "MomConsigneeTime",
        "ChildAssociations" : [ ],
        "ColumnID" : "65e6afd9-68ae-4bf4-9f6f-4b7a531dc90d",
        "Code" : "MomConsigneeTime",
        "Name" : "收货时间",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "f21b344a-e4bf-4cd4-82f9-4b00673ff80c",
        "LabelID" : "MomConsigneeUser",
        "ChildAssociations" : [ ],
        "ColumnID" : "666cbcd8-f50e-4725-a781-a295ea1eee0e",
        "Code" : "MomConsigneeUser",
        "Name" : "收货人",
        "MDataType" : "String",
        "Length" : 200,
        "EnableRtrim" : true
      }, {
        "ID" : "3ea0f09e-a4ed-4027-b9ab-16a5ca6c7b90",
        "LabelID" : "MomConsigneeUserId",
        "ChildAssociations" : [ ],
        "ColumnID" : "db39d7f0-1206-419d-b636-bef4acc6f77f",
        "Code" : "MomConsigneeUserId",
        "Name" : "收货人ID",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "a5b96e25-86ca-4f98-8a29-1a29d7063d77",
        "LabelID" : "MomTransferNumber",
        "ChildAssociations" : [ ],
        "ColumnID" : "0d0fb0e1-023b-427c-9a91-4d3838d8e5c6",
        "Code" : "MomTransferNumber",
        "Name" : "转运单号",
        "MDataType" : "String",
        "Length" : 100,
        "EnableRtrim" : true
      }, {
        "ID" : "570c2e87-1e80-4ea5-ab74-558905e83ea8",
        "LabelID" : "MomLogisticsStatus",
        "ChildAssociations" : [ ],
        "ColumnID" : "495eb600-c9a3-4e91-bbd2-2ff182ed4fa1",
        "Code" : "MomLogisticsStatus",
        "Name" : "物流状态",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMWLGL.DGMOMGLSYMWLGL.MomLogisticsStatus.0",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "0",
          "Value" : "0",
          "Name" : "未发货"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMWLGL.DGMOMGLSYMWLGL.MomLogisticsStatus.1",
          "Index" : 2,
          "IsDefaultEnum" : false,
          "StringIndex" : "1",
          "Value" : "1",
          "Name" : "已发货"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMWLGL.DGMOMGLSYMWLGL.MomLogisticsStatus.2",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "2",
          "Value" : "2",
          "Name" : "已收货"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMWLGL.DGMOMGLSYMWLGL.MomLogisticsStatus.3",
          "Index" : 3,
          "IsDefaultEnum" : false,
          "StringIndex" : "3",
          "Value" : "3",
          "Name" : "部分收货"
        } ]
      }, {
        "ID" : "64c25ebe-349f-4f1a-88d4-6d72fe0064b3",
        "LabelID" : "MomShipperUrl",
        "ChildAssociations" : [ ],
        "ColumnID" : "2e7bcf9f-b464-4b0f-92ce-04d7c495c05c",
        "Code" : "MomShipperUrl",
        "Name" : "发货人签名url",
        "MDataType" : "String",
        "Length" : 500,
        "EnableRtrim" : true
      }, {
        "ID" : "ecf5b6bc-7097-47e9-815d-40cfef528bc6",
        "LabelID" : "MomConsigneeUserUrl",
        "ChildAssociations" : [ ],
        "ColumnID" : "5a083e7c-14b6-483d-80bb-7dd186a547e5",
        "Code" : "MomConsigneeUserUrl",
        "Name" : "收货人签名url",
        "MDataType" : "String",
        "Length" : 500,
        "EnableRtrim" : true
      }, {
        "ID" : "7f54d74c-510d-4722-b486-a193f5820727",
        "LabelID" : "MomType",
        "ChildAssociations" : [ ],
        "ColumnID" : "366efef8-ef9c-4768-84d1-3227205025a6",
        "Code" : "MomType",
        "Name" : "业务区分",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMWLGL.DGMOMGLSYMWLGL.MomType.0",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "0",
          "Value" : "0",
          "Name" : "零件库"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMWLGL.DGMOMGLSYMWLGL.MomType.1",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "1",
          "Value" : "1",
          "Name" : "工具库"
        } ]
      } ],
      "ContainChildObjects" : [ {
        "ID" : "08a94fdd-d7ea-464c-955c-7f61f7cf6de0",
        "Code" : "DGMOMGLSYMWLGLMX",
        "Name" : "物流管理明细",
        "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMWLGL.DGMOMGLSYMWLGLMX",
        "ContainElements" : [ {
          "ID" : "4fb3e7bc-195e-4633-9a9a-2eeef73ed4fe",
          "LabelID" : "ID",
          "ChildAssociations" : [ ],
          "ColumnID" : "6b1ca709-a109-4bdc-aa77-61b6700f2198",
          "Code" : "ID",
          "Name" : "主键",
          "MDataType" : "String",
          "Length" : 36,
          "IsRequire" : true,
          "EnableRtrim" : true
        }, {
          "ID" : "76adf9f6-7392-4257-9483-f214747dd3dd",
          "LabelID" : "ParentID",
          "ChildAssociations" : [ ],
          "ColumnID" : "25affe90-2c0e-4e65-b4e1-85389ed66425",
          "Code" : "ParentID",
          "Name" : "上级对象主键",
          "MDataType" : "String",
          "Length" : 36,
          "IsRequire" : true,
          "EnableRtrim" : true
        }, {
          "ID" : "0be02098-454b-4e56-8507-bd813d825d35",
          "LabelID" : "MomCreateEdit",
          "ChildAssociations" : [ ],
          "ChildElements" : [ {
            "ID" : "5e1de21e-90d7-43b0-904d-ec5123ba188f",
            "LabelID" : "MomCreateEdit_CreatedBy",
            "I18nResourceInfoPrefix" : "",
            "ChildAssociations" : [ ],
            "ColumnID" : "17dada65-e9eb-42b4-945a-fc8e146242c8",
            "Code" : "MomCreateEdit_CreatedBy",
            "Name" : "创建人",
            "MDataType" : "String",
            "Length" : 256,
            "EnableRtrim" : true
          }, {
            "ID" : "379ae9e8-7425-4800-a107-dd34d2e6e8cc",
            "LabelID" : "MomCreateEdit_CreatedOn",
            "I18nResourceInfoPrefix" : "",
            "ChildAssociations" : [ ],
            "ColumnID" : "0c0c24e5-5f9a-4abb-8853-c2687e4a5066",
            "Code" : "MomCreateEdit_CreatedOn",
            "Name" : "创建时间",
            "MDataType" : "DateTime",
            "EnableRtrim" : true
          }, {
            "ID" : "813a2a04-1b79-4f59-857d-09195e4bd7cd",
            "LabelID" : "MomCreateEdit_LastChangedBy",
            "I18nResourceInfoPrefix" : "",
            "ChildAssociations" : [ ],
            "ColumnID" : "fa0168da-71e3-484c-838c-1c6d1c96d5b7",
            "Code" : "MomCreateEdit_LastChangedBy",
            "Name" : "最后修改人",
            "MDataType" : "String",
            "Length" : 256,
            "EnableRtrim" : true
          }, {
            "ID" : "fd7a7536-e175-42df-a53a-c4fe76d587d4",
            "LabelID" : "MomCreateEdit_LastChangedOn",
            "I18nResourceInfoPrefix" : "",
            "ChildAssociations" : [ ],
            "ColumnID" : "ac51c78d-5850-4fa3-a1f3-fddb14272bee",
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
            "379ae9e8-7425-4800-a107-dd34d2e6e8cc" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
          }, {
            "5e1de21e-90d7-43b0-904d-ec5123ba188f" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
          }, {
            "fd7a7536-e175-42df-a53a-c4fe76d587d4" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
          }, {
            "813a2a04-1b79-4f59-857d-09195e4bd7cd" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
          } ]
        }, {
          "ID" : "357e3e16-abe1-4eae-a300-d09861de2a96",
          "LabelID" : "MomDataState",
          "ChildAssociations" : [ ],
          "ColumnID" : "651abd8c-6adb-4bb4-8b7e-7211c5ab1c6b",
          "Code" : "MomDataState",
          "Name" : "数据状态(0:有效，1:无效)",
          "MDataType" : "Boolean",
          "Length" : 1,
          "EnableRtrim" : true
        }, {
          "ID" : "21f50c79-3405-4b0d-9730-e9dd9d813414",
          "LabelID" : "MomJobNumber",
          "ChildAssociations" : [ ],
          "ColumnID" : "153ada61-e69b-4aef-8242-40e116fa09d6",
          "Code" : "MomJobNumber",
          "Name" : "工号",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "9ea13de3-5822-4c27-9527-ca7788a3d09e",
          "LabelID" : "MomPartDrawingNumber",
          "ChildAssociations" : [ ],
          "ColumnID" : "9981b68b-0417-4d93-b16b-82d38919037f",
          "Code" : "MomPartDrawingNumber",
          "Name" : "部件图号",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "2399f132-917e-4a94-8719-8a31e0b6d72c",
          "LabelID" : "MomComponentDrawing",
          "ChildAssociations" : [ ],
          "ColumnID" : "1eb5d440-341c-46a3-a657-41c904de5f6c",
          "Code" : "MomComponentDrawing",
          "Name" : "零件图号",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "6297329b-3c84-4f80-b4ba-8bcf91849cdc",
          "LabelID" : "MomXBKId",
          "ChildAssociations" : [ ],
          "ColumnID" : "c37eec91-2744-4e50-bd63-8973b37c1558",
          "Code" : "MomXBKId",
          "Name" : "线边库ID",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "4dccc20e-3c53-4c70-b4bb-784752683d11",
          "LabelID" : "MomShipmentQuantity",
          "ChildAssociations" : [ ],
          "ColumnID" : "b30f7f0c-e426-412b-9e2c-b2f2b8d5a37d",
          "Code" : "MomShipmentQuantity",
          "Name" : "发货数量",
          "MDataType" : "Decimal",
          "Length" : 18,
          "Precision" : 2,
          "EnableRtrim" : true
        }, {
          "ID" : "3c91bc17-aa9e-44f6-9173-c05c07fb6a6b",
          "LabelID" : "MomReceivedQuantity",
          "ChildAssociations" : [ ],
          "ColumnID" : "c540a446-82a0-4b80-a49e-e1c469ebcbca",
          "Code" : "MomReceivedQuantity",
          "Name" : "收货数量",
          "MDataType" : "Decimal",
          "Length" : 18,
          "Precision" : 2,
          "EnableRtrim" : true
        }, {
          "ID" : "1d4149bc-e015-4b8f-8e29-f1d84039b9a4",
          "LabelID" : "MomBatchId",
          "ChildAssociations" : [ ],
          "ColumnID" : "a8da8cb1-8201-4a2f-a935-3749447d531c",
          "Code" : "MomBatchId",
          "Name" : "订单分批ID",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "1b3fa581-3ffc-4b81-b0b2-7aa70a08c309",
          "LabelID" : "MomComponentId",
          "ChildAssociations" : [ ],
          "ColumnID" : "34c3e5e6-ffef-4d59-83a2-20c0fcb3f062",
          "Code" : "MomComponentId",
          "Name" : "零件Id",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "158319ab-8c1a-4887-94a8-3156c60405d9",
          "LabelID" : "MomProcess",
          "ChildAssociations" : [ ],
          "ColumnID" : "639a5e85-62eb-4782-a474-f2ab9d4ad4d4",
          "Code" : "MomProcess",
          "Name" : "工序",
          "MDataType" : "String",
          "Length" : 1000,
          "EnableRtrim" : true
        }, {
          "ID" : "ad5b3644-3857-4864-921b-4b41fc68de4a",
          "LabelID" : "MomComponentName",
          "ChildAssociations" : [ ],
          "ColumnID" : "77f03660-d086-4e8b-b8e2-db1abfceb78e",
          "Code" : "MomComponentName",
          "Name" : "零件名称",
          "MDataType" : "String",
          "Length" : 50,
          "EnableRtrim" : true
        }, {
          "ID" : "95db8dc7-d252-4c55-9cf4-05067d7d5a86",
          "LabelID" : "MomPartPlanId",
          "ChildAssociations" : [ ],
          "ColumnID" : "930931ca-cd43-4f6c-8f76-a55cc06031c7",
          "Code" : "MomPartPlanId",
          "Name" : "部件订单Id",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "3f035926-59a5-4ad8-ab70-cefa0d662e7c",
          "LabelID" : "QualityInspectionStatus",
          "ChildAssociations" : [ ],
          "ColumnID" : "19fc2532-343b-425c-bb96-5a6f0f29d70d",
          "Code" : "QualityInspectionStatus",
          "Name" : "质检检测状态",
          "ObjectType" : "Enum",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true,
          "EnumIndexType" : 1,
          "ContainEnumValues" : [ {
            "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMWLGL.DGMOMGLSYMWLGLMX.QualityInspectionStatus.0",
            "Index" : 0,
            "IsDefaultEnum" : true,
            "StringIndex" : "0",
            "Value" : "0",
            "Name" : "未检测"
          }, {
            "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMWLGL.DGMOMGLSYMWLGLMX.QualityInspectionStatus.1",
            "Index" : 1,
            "IsDefaultEnum" : false,
            "StringIndex" : "1",
            "Value" : "1",
            "Name" : "已检测"
          }, {
            "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMWLGL.DGMOMGLSYMWLGLMX.QualityInspectionStatus.2",
            "Index" : 2,
            "IsDefaultEnum" : false,
            "StringIndex" : "2",
            "Value" : "2",
            "Name" : "驳回"
          } ]
        }, {
          "ID" : "a03f3b92-dc9e-4056-be76-ece9eb40da7b",
          "LabelID" : "MomConsignee",
          "ChildAssociations" : [ ],
          "ColumnID" : "bceda6dc-f28d-4325-ba07-e4da2dae5e68",
          "Code" : "MomConsignee",
          "Name" : "收货单位",
          "MDataType" : "String",
          "Length" : 200,
          "EnableRtrim" : true
        }, {
          "ID" : "d540667e-c153-4075-9bb4-d69e4acdd47e",
          "LabelID" : "MomConsigneeID",
          "ChildAssociations" : [ ],
          "ColumnID" : "739a671b-7f93-40b2-a214-a37bb27e337f",
          "Code" : "MomConsigneeID",
          "Name" : "收货单位ID",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "df5432e7-c92d-4c25-ba1a-eb6d22913d9f",
          "LabelID" : "MomConsigneeTime",
          "ChildAssociations" : [ ],
          "ColumnID" : "29c959d7-ddc3-467f-b40f-ecd348e63d0c",
          "Code" : "MomConsigneeTime",
          "Name" : "收货时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "9844ed9f-c156-4c4f-944e-29bf0fcc4391",
          "LabelID" : "MomConsigneeUser",
          "ChildAssociations" : [ ],
          "ColumnID" : "e512c05c-1837-4457-a997-9cb93e45f591",
          "Code" : "MomConsigneeUser",
          "Name" : "收货人",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "1b892610-30be-400a-b12c-d1aa9107a74b",
          "LabelID" : "MomConsigneeUserId",
          "ChildAssociations" : [ ],
          "ColumnID" : "ebc50c69-9ca2-4c63-a821-df6a1353e99c",
          "Code" : "MomConsigneeUserId",
          "Name" : "收货人ID",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "df4794e4-d031-4059-84b0-eb1e0e429a47",
          "LabelID" : "MomConsigneeUserUrl",
          "ChildAssociations" : [ ],
          "ColumnID" : "ae72f736-0ba9-4cc2-a8c6-74226c278c4d",
          "Code" : "MomConsigneeUserUrl",
          "Name" : "收货人签名url",
          "MDataType" : "String",
          "Length" : 500,
          "EnableRtrim" : true
        } ],
        "RefObjectName" : "2386a0be-acf5-4a8d-b451-9045f9f2e309",
        "ObjectType" : 1,
        "LogicDeleteControlInfo" : {
          "EnableLogicDelete" : true,
          "LogicDeleteControlElementId" : "357e3e16-abe1-4eae-a300-d09861de2a96"
        },
        "ColumnGenerateID" : {
          "ColumnParameters" : [ ],
          "ElementID" : "4fb3e7bc-195e-4633-9a9a-2eeef73ed4fe",
          "GenerateType" : "Guid"
        },
        "BelongModelID" : "081562b6-d196-4756-9fcd-6221508072a6",
        "Keys" : [ {
          "RefDataModelName" : "",
          "SourceElement" : "76adf9f6-7392-4257-9483-f214747dd3dd",
          "SourceElementDisplay" : "上级对象主键",
          "TargetElement" : "1a840c11-6e46-43b9-86b8-f9aa38f734a9",
          "TargetElementDisplay" : "主键"
        } ],
        "ParentObjectID" : "c296d8e9-a16a-47e6-adc2-465cf6e22deb"
      } ],
      "RefObjectName" : "25884a1f-8276-43c1-9e08-2c13e1e7dc66",
      "LogicDeleteControlInfo" : {
        "EnableLogicDelete" : true,
        "LogicDeleteControlElementId" : "5c5d06f3-5522-4dcb-8c6c-bf612b8a3e89"
      },
      "ColumnGenerateID" : {
        "ColumnParameters" : [ ],
        "ElementID" : "1a840c11-6e46-43b9-86b8-f9aa38f734a9",
        "GenerateType" : "Guid"
      },
      "BelongModelID" : "081562b6-d196-4756-9fcd-6221508072a6"
    },
    "Variables" : {
      "ID" : "b128b685-882c-482d-aa70-515e0b1585db",
      "Code" : "DGMOMGLSYMWLGLVariable",
      "Name" : "物流管理变量",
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