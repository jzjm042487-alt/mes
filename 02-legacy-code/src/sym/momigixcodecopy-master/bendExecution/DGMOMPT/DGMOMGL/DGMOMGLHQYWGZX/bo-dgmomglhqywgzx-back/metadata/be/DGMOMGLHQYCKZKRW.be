{
  "Header" : {
    "Code" : "DGMOMGLHQYCKZKRW",
    "Type" : "GSPBusinessEntity",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back",
    "CertId" : null,
    "Name" : "出库转跨任务",
    "FileName" : "DGMOMGLHQYCKZKRW.be",
    "BizobjectID" : "b8480bfb-4ebb-acd3-87e3-547a1fcb44de",
    "Language" : null,
    "Extendable" : false,
    "ID" : "66ee1482-b4a6-4855-8de1-d5c54178b2f3",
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
      "ID" : "ecd16c33-6903-4626-8490-7ae3425ee28d",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back",
      "Code" : "DGMOMGLHQYCKZKRW.be",
      "Name" : "DGMOMGLHQYCKZKRW.be",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "b8480bfb-4ebb-acd3-87e3-547a1fcb44de"
    }
  } ],
  "Content" : {
    "ID" : "66ee1482-b4a6-4855-8de1-d5c54178b2f3",
    "Code" : "DGMOMGLHQYCKZKRW",
    "Name" : "出库转跨任务",
    "GeneratingAssembly" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back",
    "IsUseNamespaceConfig" : true,
    "VersionControlInfo" : {
      "VersionControlElementId" : "99b6ce0c-fefb-47ac-b06f-b3591728541c"
    },
    "IsSimplifyGen" : true,
    "MainObject" : {
      "ID" : "e9011a05-393f-4c82-803f-03ac4f9f5765",
      "Code" : "DGMOMGLHQYCKZKRW",
      "Name" : "出库转跨任务",
      "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLHQYCKZKRW.DGMOMGLHQYCKZKRW",
      "ContainElements" : [ {
        "ID" : "971b6e2b-3201-4317-b1ba-c94466448498",
        "LabelID" : "ID",
        "ChildAssociations" : [ ],
        "ColumnID" : "1bea75cc-ca9f-42ea-8b63-5eaf90713a9b",
        "Code" : "ID",
        "Name" : "主键",
        "MDataType" : "String",
        "Length" : 36,
        "IsRequire" : true,
        "EnableRtrim" : true
      }, {
        "ID" : "99b6ce0c-fefb-47ac-b06f-b3591728541c",
        "LabelID" : "Version",
        "ChildAssociations" : [ ],
        "ColumnID" : "7941be67-a91c-457f-b238-478d8e79034f",
        "Code" : "Version",
        "Name" : "版本",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "3db0f1b0-f5bf-4b26-b7d9-303e604cdc92",
        "LabelID" : "TaskID",
        "ChildAssociations" : [ ],
        "ColumnID" : "f2d40d20-4804-4624-8e23-affe4e29ff0d",
        "Code" : "TaskID",
        "Name" : "任务 ID(正在执行的转跨任务 ID)",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "8efd3c08-7f81-44a4-bbd9-e38c5d70d08a",
        "LabelID" : "MomState",
        "ChildAssociations" : [ ],
        "ColumnID" : "bd84e2b0-374f-49cd-b5b4-386afcc6d914",
        "Code" : "MomState",
        "Name" : "任务状态，0:未完成,1:完成",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLHQYCKZKRW.DGMOMGLHQYCKZKRW.MomState.0",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "0",
          "Value" : "0",
          "Name" : "未完成"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLHQYCKZKRW.DGMOMGLHQYCKZKRW.MomState.1",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "1",
          "Value" : "1",
          "Name" : "完成"
        } ]
      }, {
        "ID" : "93274fdd-de2b-42d8-aaf3-9056595fa063",
        "LabelID" : "Stops",
        "ChildAssociations" : [ ],
        "ColumnID" : "1831cd7f-1140-4839-b247-e7daadee6344",
        "Code" : "Stops",
        "Name" : "停靠点(1:南A,2:北 A,6:北 B)",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "3d5e0a70-ce8d-4c34-a852-b6de0f24cc03",
        "LabelID" : "PartNo",
        "ChildAssociations" : [ ],
        "ColumnID" : "789c38b7-ad39-485b-89aa-1c5abc9cac9f",
        "Code" : "PartNo",
        "Name" : "工号",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "c724a729-5ec5-43d7-a8cd-c83b88da4506",
        "LabelID" : "PartDrawingNo",
        "ChildAssociations" : [ ],
        "ColumnID" : "4be1f20d-5c97-46d2-a386-107775be96ba",
        "Code" : "PartDrawingNo",
        "Name" : "部件号",
        "MDataType" : "String",
        "Length" : 2000,
        "EnableRtrim" : true
      }, {
        "ID" : "b2538fb4-ca3e-4990-bb64-11e3a71027c6",
        "LabelID" : "MaterialQuality",
        "ChildAssociations" : [ ],
        "ColumnID" : "302d4fa9-f3e8-48c9-afa3-3dc3c38c0e4a",
        "Code" : "MaterialQuality",
        "Name" : "材质",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "3b0286e4-83fc-40d6-9654-de6f80b82b74",
        "LabelID" : "OutsideDiameter",
        "ChildAssociations" : [ ],
        "ColumnID" : "1612f546-e2c5-49ff-88da-9a1a88970e6d",
        "Code" : "OutsideDiameter",
        "Name" : "外径",
        "MDataType" : "Decimal",
        "Length" : 18,
        "Precision" : 2,
        "EnableRtrim" : true
      }, {
        "ID" : "d951514e-f726-4ace-9ba0-955398e4d5d8",
        "LabelID" : "WallThickness",
        "ChildAssociations" : [ ],
        "ColumnID" : "51a83ffc-a96a-4e4c-83fd-88a0a9121504",
        "Code" : "WallThickness",
        "Name" : "壁厚",
        "MDataType" : "Decimal",
        "Length" : 18,
        "Precision" : 2,
        "EnableRtrim" : true
      }, {
        "ID" : "bdb072b2-517d-4c16-a7bc-78fd90eb1262",
        "LabelID" : "MaterialLength",
        "ChildAssociations" : [ ],
        "ColumnID" : "f3b71477-def1-4ae1-8246-617e59d159c8",
        "Code" : "MaterialLength",
        "Name" : "理论长度 mm",
        "MDataType" : "Decimal",
        "Length" : 18,
        "Precision" : 2,
        "EnableRtrim" : true
      }, {
        "ID" : "c3e5a2e3-781a-41b0-8850-c03df3f8393b",
        "LabelID" : "MaterialReallength",
        "ChildAssociations" : [ ],
        "ColumnID" : "504f1347-eb62-4a19-a2d9-c194e39ca7ef",
        "Code" : "MaterialReallength",
        "Name" : "实际长度 mm",
        "MDataType" : "Decimal",
        "Length" : 18,
        "Precision" : 2,
        "EnableRtrim" : true
      }, {
        "ID" : "e37fb188-2651-49c3-b5e7-0f04d8616310",
        "LabelID" : "Splicing",
        "ChildAssociations" : [ ],
        "ColumnID" : "f83e76df-c561-4409-a17f-4715ad194bcd",
        "Code" : "Splicing",
        "Name" : "接长形式",
        "MDataType" : "String",
        "Length" : 500,
        "EnableRtrim" : true
      }, {
        "ID" : "15b64edb-0f87-4403-b910-edabbcb70cfe",
        "LabelID" : "broove1",
        "ChildAssociations" : [ ],
        "ColumnID" : "a5d6503d-6698-4f2f-ab3f-e20efcbaf038",
        "Code" : "broove1",
        "Name" : "坡口(左:0，1)",
        "MDataType" : "Integer",
        "EnableRtrim" : true
      }, {
        "ID" : "9580df15-3f5f-4570-987c-9c3d10990f73",
        "LabelID" : "broove2",
        "ChildAssociations" : [ ],
        "ColumnID" : "bf49c2f8-41f7-43c9-8029-b854dcbd553e",
        "Code" : "broove2",
        "Name" : "坡口(右:0，1)",
        "MDataType" : "Integer",
        "EnableRtrim" : true
      }, {
        "ID" : "0061a654-eaf8-40a0-96a8-1196042b185a",
        "LabelID" : "MaterialNumber",
        "ChildAssociations" : [ ],
        "ColumnID" : "a1a22a27-bbe4-442d-9cd1-131551d619c3",
        "Code" : "MaterialNumber",
        "Name" : "管子数量",
        "MDataType" : "Decimal",
        "Length" : 18,
        "Precision" : 2,
        "EnableRtrim" : true
      }, {
        "ID" : "698a643d-fa97-42ee-a5a8-664b5b064eb0",
        "LabelID" : "DemandQty",
        "ChildAssociations" : [ ],
        "ColumnID" : "c95c9dde-31ed-46c8-89f7-561dddfe6533",
        "Code" : "DemandQty",
        "Name" : "需求数量",
        "MDataType" : "Decimal",
        "Length" : 18,
        "Precision" : 2,
        "EnableRtrim" : true
      }, {
        "ID" : "e4845359-bf90-4da4-ae15-3200cc1a3114",
        "LabelID" : "ReturnQty",
        "ChildAssociations" : [ ],
        "ColumnID" : "cd705373-f1bf-4ef0-bdbe-f5fa647f4a1c",
        "Code" : "ReturnQty",
        "Name" : "返库数",
        "MDataType" : "Decimal",
        "Length" : 18,
        "Precision" : 2,
        "EnableRtrim" : true
      }, {
        "ID" : "9a38631b-49dd-457c-abdf-9a99bed70b81",
        "LabelID" : "MomCreateEdit",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "c7fa72a8-7767-47ca-895e-b43965bb8073",
          "LabelID" : "MomCreateEdit_CreatedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "6256fdf8-2841-43c1-8632-d8fd89741ba6",
          "Code" : "MomCreateEdit_CreatedBy",
          "Name" : "创建人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "1b228f69-c522-46d1-a0bf-e4a54a1651b9",
          "LabelID" : "MomCreateEdit_CreatedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "24d5f6ab-3186-4471-86c4-ad4b19d238f9",
          "Code" : "MomCreateEdit_CreatedOn",
          "Name" : "创建时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "574bda32-2ea6-4898-9c47-503bea44e3c5",
          "LabelID" : "MomCreateEdit_LastChangedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "88a86de9-f2c4-42c4-add4-b62dace78a85",
          "Code" : "MomCreateEdit_LastChangedBy",
          "Name" : "最后修改人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "037db1c7-6aee-4258-93ab-4f8bc6ed39ba",
          "LabelID" : "MomCreateEdit_LastChangedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "5e731859-6d2c-46a2-9864-4277001f03e5",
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
          "037db1c7-6aee-4258-93ab-4f8bc6ed39ba" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
        }, {
          "c7fa72a8-7767-47ca-895e-b43965bb8073" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
        }, {
          "1b228f69-c522-46d1-a0bf-e4a54a1651b9" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
        }, {
          "574bda32-2ea6-4898-9c47-503bea44e3c5" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
        } ]
      }, {
        "ID" : "b4a61dd6-c82f-4ea0-901f-8b806f097e09",
        "LabelID" : "MomDataState",
        "ChildAssociations" : [ ],
        "ColumnID" : "96e1740f-dfec-4cea-9297-2a5fb0afc103",
        "Code" : "MomDataState",
        "Name" : "数据状态(0:有效，1:无效)",
        "MDataType" : "Boolean",
        "Length" : 1,
        "EnableRtrim" : true
      }, {
        "ID" : "d039d8b0-c64e-4410-9305-329ee65d0caa",
        "LabelID" : "MomArrivalStatus",
        "ChildAssociations" : [ ],
        "ColumnID" : "5ec2c39a-00b8-4026-a95f-d30e9763fa3d",
        "Code" : "MomArrivalStatus",
        "Name" : "到达状态",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLHQYCKZKRW.DGMOMGLHQYCKZKRW.MomArrivalStatus.0",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "0",
          "Value" : "0",
          "Name" : "未到达"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLHQYCKZKRW.DGMOMGLHQYCKZKRW.MomArrivalStatus.1",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "1",
          "Value" : "1",
          "Name" : "已到达"
        } ]
      }, {
        "ID" : "1b14163f-2e0a-4e2c-b818-426594989f43",
        "LabelID" : "jcid",
        "ChildAssociations" : [ ],
        "ColumnID" : "7fd9fa5d-1266-4745-9600-3da1b4dce73b",
        "Code" : "jcid",
        "Name" : "接长计划ID",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "60b62d02-42a8-4bb8-a7ed-a9d7d5b8ab8c",
        "LabelID" : "MomBLTaskId",
        "ChildAssociations" : [ ],
        "ColumnID" : "42b259af-8d43-45e3-81f2-fa7fd683bd7c",
        "Code" : "MomBLTaskId",
        "Name" : "备料任务ID",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "05a30c82-5660-466a-b22a-301647b81a07",
        "LabelID" : "PrintTime",
        "ChildAssociations" : [ ],
        "ColumnID" : "f3b75d5e-8788-41bc-ab64-83bc91368251",
        "Code" : "PrintTime",
        "Name" : "打印时间",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "b524f42f-6b5e-4809-b829-01ff68a8f5dc",
        "LabelID" : "MomPhotoelectricSignal",
        "ChildAssociations" : [ ],
        "ColumnID" : "8e5cbdbc-4d66-4dbf-8b8d-3a6277a63146",
        "Code" : "MomPhotoelectricSignal",
        "Name" : "光电信号",
        "MDataType" : "String",
        "Length" : 200,
        "EnableRtrim" : true
      }, {
        "ID" : "978fd041-dad7-4e35-95fa-d60c5f3bf3ed",
        "LabelID" : "MomMaterialName",
        "ChildAssociations" : [ ],
        "ColumnID" : "4044f8f4-d747-4923-84c7-170c0e27eb22",
        "Code" : "MomMaterialName",
        "Name" : "物料名称",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "9dce482a-db73-4d34-9212-ebbd14a95876",
        "LabelID" : "Momzkid",
        "ChildAssociations" : [ ],
        "ColumnID" : "2e67711e-0676-4328-807e-f67b0f66be81",
        "Code" : "Momzkid",
        "Name" : "转跨任务id",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      } ],
      "RefObjectName" : "57161036-0d7f-45f3-bffe-8261c1c3e437",
      "LogicDeleteControlInfo" : {
        "EnableLogicDelete" : true,
        "LogicDeleteControlElementId" : "b4a61dd6-c82f-4ea0-901f-8b806f097e09"
      },
      "ColumnGenerateID" : {
        "ColumnParameters" : [ ],
        "ElementID" : "971b6e2b-3201-4317-b1ba-c94466448498",
        "GenerateType" : "Guid"
      },
      "BelongModelID" : "66ee1482-b4a6-4855-8de1-d5c54178b2f3"
    },
    "Variables" : {
      "ID" : "60f1879e-c7f7-496c-b748-95b93e324c0f",
      "Code" : "DGMOMGLHQYCKZKRWVariable",
      "Name" : "出库转跨任务变量",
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