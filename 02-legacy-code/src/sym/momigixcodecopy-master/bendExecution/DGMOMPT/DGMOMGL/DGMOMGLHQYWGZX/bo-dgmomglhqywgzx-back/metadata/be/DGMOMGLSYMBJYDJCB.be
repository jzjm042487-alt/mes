{
  "Header" : {
    "Code" : "DGMOMGLSYMBJYDJCB",
    "Type" : "GSPBusinessEntity",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back",
    "CertId" : null,
    "Name" : "部件硬度检测表",
    "FileName" : "DGMOMGLSYMBJYDJCB.be",
    "BizobjectID" : "b8480bfb-4ebb-acd3-87e3-547a1fcb44de",
    "Language" : null,
    "Extendable" : false,
    "ID" : "645ffa86-1939-4b80-923b-425ed9192a1f",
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
      "ID" : "bcaf577c-f098-4c0a-81d6-a61680db1e7e",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back",
      "Code" : "DGMOMGLSYMBJYDJCB.be",
      "Name" : "DGMOMGLSYMBJYDJCB.be",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "b8480bfb-4ebb-acd3-87e3-547a1fcb44de"
    }
  } ],
  "Content" : {
    "ID" : "645ffa86-1939-4b80-923b-425ed9192a1f",
    "Code" : "DGMOMGLSYMBJYDJCB",
    "Name" : "部件硬度检测表",
    "GeneratingAssembly" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back",
    "IsUseNamespaceConfig" : true,
    "VersionControlInfo" : {
      "VersionControlElementId" : "7e9cece3-adaf-4674-a9ed-85a2e75f00f8"
    },
    "IsSimplifyGen" : true,
    "MainObject" : {
      "ID" : "dfa2bb34-8584-4812-8b72-1326981153c1",
      "Code" : "DGMOMGLSYMBJYDJCB",
      "Name" : "部件硬度检测表",
      "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMBJYDJCB.DGMOMGLSYMBJYDJCB",
      "ContainElements" : [ {
        "ID" : "93c58377-b076-4dc2-b1fd-0bcbb9569b1b",
        "LabelID" : "ID",
        "ChildAssociations" : [ ],
        "ColumnID" : "42c686c0-3c7e-4b26-99db-2db59ff6549a",
        "Code" : "ID",
        "Name" : "主键",
        "MDataType" : "String",
        "Length" : 36,
        "IsRequire" : true,
        "EnableRtrim" : true
      }, {
        "ID" : "7e9cece3-adaf-4674-a9ed-85a2e75f00f8",
        "LabelID" : "Version",
        "ChildAssociations" : [ ],
        "ColumnID" : "03844ac7-c62d-4ddd-89b8-b743984e9016",
        "Code" : "Version",
        "Name" : "版本",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "f66b60c3-0a5b-43c8-ab4f-39f22185e5ba",
        "LabelID" : "MomJobNumber",
        "ChildAssociations" : [ ],
        "ColumnID" : "342787ff-d886-40d2-bb6b-f5a1c3b28977",
        "Code" : "MomJobNumber",
        "Name" : "工号",
        "MDataType" : "String",
        "Length" : 100,
        "EnableRtrim" : true
      }, {
        "ID" : "378b42a4-779c-4468-ba6d-f923a4648bee",
        "LabelID" : "MomPartNumber",
        "ChildAssociations" : [ ],
        "ColumnID" : "81f2e085-7ef6-4ba1-984d-dbfed54a4455",
        "Code" : "MomPartNumber",
        "Name" : "部件号",
        "MDataType" : "String",
        "Length" : 100,
        "EnableRtrim" : true
      }, {
        "ID" : "1470ff90-fe6d-469b-8ed2-cfc041236336",
        "LabelID" : "MomScreensChecked",
        "ChildAssociations" : [ ],
        "ColumnID" : "75a7a487-ef4e-46d6-9ab1-7e8d87037ef0",
        "Code" : "MomScreensChecked",
        "Name" : "已检屏数",
        "MDataType" : "Decimal",
        "Length" : 18,
        "Precision" : 2,
        "EnableRtrim" : true
      }, {
        "ID" : "0e7a167d-b5d2-439c-bf69-ef9bf5332935",
        "LabelID" : "MomHeatTreatedScreens",
        "ChildAssociations" : [ ],
        "ColumnID" : "10aafc99-6829-4895-bff0-2aea3901b6f3",
        "Code" : "MomHeatTreatedScreens",
        "Name" : "已热处理屏数",
        "MDataType" : "Decimal",
        "Length" : 18,
        "Precision" : 2,
        "EnableRtrim" : true
      }, {
        "ID" : "1520314b-880b-42fe-ae1b-f4f2614b71b0",
        "LabelID" : "MomWaterPessureScreens",
        "ChildAssociations" : [ ],
        "ColumnID" : "6248406f-dabb-4027-a215-1b7500f2af58",
        "Code" : "MomWaterPessureScreens",
        "Name" : "已水压屏数",
        "MDataType" : "Decimal",
        "Length" : 18,
        "Precision" : 2,
        "EnableRtrim" : true
      }, {
        "ID" : "3226c4bb-895d-4e19-8aea-ce032ffab47b",
        "LabelID" : "MomPaintedScreens",
        "ChildAssociations" : [ ],
        "ColumnID" : "0e8c2fce-f480-4b7c-86d6-fb1cb4935218",
        "Code" : "MomPaintedScreens",
        "Name" : "已油漆屏数",
        "MDataType" : "Decimal",
        "Length" : 18,
        "Precision" : 2,
        "EnableRtrim" : true
      }, {
        "ID" : "c0851311-923a-40fb-ac08-c3a386ad6d32",
        "LabelID" : "MomScreensTotal",
        "ChildAssociations" : [ ],
        "ColumnID" : "1fdf2379-d1ad-404d-b1a6-5f0ab67f24a7",
        "Code" : "MomScreensTotal",
        "Name" : "屏总数",
        "MDataType" : "Decimal",
        "Length" : 18,
        "Precision" : 2,
        "EnableRtrim" : true
      }, {
        "ID" : "d632ef7b-59a1-47c9-b881-310efd28ebe3",
        "LabelID" : "MomPartOrderId",
        "ChildAssociations" : [ ],
        "ColumnID" : "f3c6b28c-7515-4541-9b84-cb6a9d4a716d",
        "Code" : "MomPartOrderId",
        "Name" : "部件订单Id",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "39d4738e-1117-4096-a061-97151996584b",
        "LabelID" : "MomExecutionStatus",
        "ChildAssociations" : [ ],
        "ColumnID" : "4c2d7cc4-f672-456c-9503-eaa3dc9c365e",
        "Code" : "MomExecutionStatus",
        "Name" : "执行状态",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMBJYDJCB.DGMOMGLSYMBJYDJCB.MomExecutionStatus.0",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "0",
          "Value" : "0",
          "Name" : "待执行"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMBJYDJCB.DGMOMGLSYMBJYDJCB.MomExecutionStatus.1",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "1",
          "Value" : "1",
          "Name" : "已执行"
        } ]
      }, {
        "ID" : "2cfcb4a4-12d4-4a71-8912-154897131ca0",
        "LabelID" : "MomCheckType",
        "ChildAssociations" : [ ],
        "ColumnID" : "a8def49d-6a28-4a7a-8dfd-94b253ccade9",
        "Code" : "MomCheckType",
        "Name" : "检查类型",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMBJYDJCB.DGMOMGLSYMBJYDJCB.MomCheckType.0",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "0",
          "Value" : "0",
          "Name" : "硬度检查"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMBJYDJCB.DGMOMGLSYMBJYDJCB.MomCheckType.1",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "1",
          "Value" : "1",
          "Name" : "壁厚检查"
        } ]
      }, {
        "ID" : "ae15d0db-99c2-4d45-8c92-090aba84760c",
        "LabelID" : "MomCreateEdit",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "d4e02d34-b142-417f-83ed-be3dccfe6b93",
          "LabelID" : "MomCreateEdit_CreatedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "46f28c2a-d942-4dbc-b1cf-64d36d418025",
          "Code" : "MomCreateEdit_CreatedBy",
          "Name" : "创建人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "e9990cee-7507-402c-a229-15741a4d7c63",
          "LabelID" : "MomCreateEdit_CreatedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "e58bfec7-ebe0-42e3-9914-e7df506648d9",
          "Code" : "MomCreateEdit_CreatedOn",
          "Name" : "创建时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "52f1fca8-5f5b-4556-b5f2-f5e3f9fe35b9",
          "LabelID" : "MomCreateEdit_LastChangedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "1fa7f5e0-5efd-4a18-af58-0cf514fc38f2",
          "Code" : "MomCreateEdit_LastChangedBy",
          "Name" : "最后修改人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "1c4af6f3-8a2e-4a95-8009-b23b73c83fd7",
          "LabelID" : "MomCreateEdit_LastChangedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "d5303697-cc7c-4f7c-a116-89eb9657b906",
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
          "1c4af6f3-8a2e-4a95-8009-b23b73c83fd7" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
        }, {
          "52f1fca8-5f5b-4556-b5f2-f5e3f9fe35b9" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
        }, {
          "e9990cee-7507-402c-a229-15741a4d7c63" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
        }, {
          "d4e02d34-b142-417f-83ed-be3dccfe6b93" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
        } ]
      }, {
        "ID" : "c91c29e9-b715-4434-8231-c7c601a4bba5",
        "LabelID" : "MomDataState",
        "ChildAssociations" : [ ],
        "ColumnID" : "efe741a4-04e2-4093-aebe-9b8a9bd8564d",
        "Code" : "MomDataState",
        "Name" : "数据状态(0:有效，1:无效)",
        "MDataType" : "Boolean",
        "Length" : 1,
        "EnableRtrim" : true
      }, {
        "ID" : "10f2f962-4ff5-40e5-807b-26b86ae01b1b",
        "LabelID" : "MomWorkShopId",
        "ChildAssociations" : [ ],
        "ColumnID" : "8592a5bb-4e60-47b8-aa4e-bc5b6ac6651b",
        "Code" : "MomWorkShopId",
        "Name" : "车间ID",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      } ],
      "RefObjectName" : "65bba5fb-0fc8-4265-955d-76ff0ffe80a7",
      "LogicDeleteControlInfo" : {
        "EnableLogicDelete" : true,
        "LogicDeleteControlElementId" : "c91c29e9-b715-4434-8231-c7c601a4bba5"
      },
      "ColumnGenerateID" : {
        "ColumnParameters" : [ ],
        "ElementID" : "93c58377-b076-4dc2-b1fd-0bcbb9569b1b",
        "GenerateType" : "Guid"
      },
      "BelongModelID" : "645ffa86-1939-4b80-923b-425ed9192a1f"
    },
    "Variables" : {
      "ID" : "48ee55e5-6f80-430b-98e6-3f5d40d2a19f",
      "Code" : "DGMOMGLSYMBJYDJCBVariable",
      "Name" : "部件硬度检测表变量",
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