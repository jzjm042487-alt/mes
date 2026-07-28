{
  "Header" : {
    "Code" : "DGMOMGLSYMDGBLNEW",
    "Type" : "GSPBusinessEntity",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back",
    "CertId" : null,
    "Name" : "短管备料new",
    "FileName" : "DGMOMGLSYMDGBLNEW.be",
    "BizobjectID" : "b8480bfb-4ebb-acd3-87e3-547a1fcb44de",
    "Language" : null,
    "Extendable" : false,
    "ID" : "e13b4e08-d87f-458c-8ccb-50117af720f7",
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
      "ID" : "57594e9b-697f-498c-bdf3-066ec6898c5e",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back",
      "Code" : "DGMOMGLSYMDGBLNEW.be",
      "Name" : "DGMOMGLSYMDGBLNEW.be",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "b8480bfb-4ebb-acd3-87e3-547a1fcb44de"
    }
  } ],
  "Content" : {
    "ID" : "e13b4e08-d87f-458c-8ccb-50117af720f7",
    "Code" : "DGMOMGLSYMDGBLNEW",
    "Name" : "短管备料new",
    "GeneratingAssembly" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back",
    "IsUseNamespaceConfig" : true,
    "VersionControlInfo" : {
      "VersionControlElementId" : "6bde4e76-de57-46ce-8e78-4b143133f8c6"
    },
    "IsSimplifyGen" : true,
    "MainObject" : {
      "ID" : "27a568e2-7bf7-41be-9a69-44999b5a3b60",
      "Code" : "DGMOMGLSYMDGBLNEW",
      "Name" : "短管备料new",
      "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMDGBLNEW.DGMOMGLSYMDGBLNEW",
      "ContainElements" : [ {
        "ID" : "d9f2c127-652f-4987-b98d-33a984c2ea06",
        "LabelID" : "ID",
        "ChildAssociations" : [ ],
        "ColumnID" : "42b47811-117b-4e73-9bbd-2bac76c959e2",
        "Code" : "ID",
        "Name" : "主键",
        "MDataType" : "String",
        "Length" : 36,
        "IsRequire" : true,
        "EnableRtrim" : true
      }, {
        "ID" : "6bde4e76-de57-46ce-8e78-4b143133f8c6",
        "LabelID" : "Version",
        "ChildAssociations" : [ ],
        "ColumnID" : "633855a6-33de-416a-8a28-9fcb8304e8c2",
        "Code" : "Version",
        "Name" : "版本",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "b5c6b240-3e18-427a-8b78-883e93a5a33f",
        "LabelID" : "MomCreateEdit",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "ca13c7de-dd60-4302-bf14-b75d565a2128",
          "LabelID" : "MomCreateEdit_CreatedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "688c4d3b-ca2c-4009-9896-5742b4b6fcaa",
          "Code" : "MomCreateEdit_CreatedBy",
          "Name" : "创建人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "d159ec1b-bc49-4f17-a153-296f4ecac663",
          "LabelID" : "MomCreateEdit_CreatedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "95904c93-44a2-4b66-9ecb-d786a1395246",
          "Code" : "MomCreateEdit_CreatedOn",
          "Name" : "创建时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "fe4c3ba7-978f-4e0b-82ec-9be270d359fe",
          "LabelID" : "MomCreateEdit_LastChangedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "9cf282e4-9f2c-4ffd-bf78-b11aa73a5096",
          "Code" : "MomCreateEdit_LastChangedBy",
          "Name" : "最后修改人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "af1ecac8-35a3-40f0-9614-427b13df7304",
          "LabelID" : "MomCreateEdit_LastChangedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "75a655e4-3071-420e-85d5-297b8429f254",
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
          "af1ecac8-35a3-40f0-9614-427b13df7304" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
        }, {
          "ca13c7de-dd60-4302-bf14-b75d565a2128" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
        }, {
          "fe4c3ba7-978f-4e0b-82ec-9be270d359fe" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
        }, {
          "d159ec1b-bc49-4f17-a153-296f4ecac663" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
        } ]
      }, {
        "ID" : "48a39131-a76a-43bd-8240-cf8fb55cf2c9",
        "LabelID" : "MomDataState",
        "ChildAssociations" : [ ],
        "ColumnID" : "73dd0196-5193-43bd-8627-dde1fdfdb4db",
        "Code" : "MomDataState",
        "Name" : "数据状态(0:有效，1:无效)",
        "MDataType" : "Boolean",
        "Length" : 1,
        "EnableRtrim" : true
      }, {
        "ID" : "1da0ad55-c117-43fc-88c7-3ef32f6d40fc",
        "LabelID" : "WorkCenterID",
        "ChildAssociations" : [ ],
        "ColumnID" : "4e2cabf5-bf45-42f0-b74a-c2a804348144",
        "Code" : "WorkCenterID",
        "Name" : "工作中心Id",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "b2355746-e54c-478b-8bc5-47ca4d6e96af",
        "LabelID" : "InputRackid",
        "ChildAssociations" : [ ],
        "ColumnID" : "eb9e3ea6-5ce8-45b5-85a4-c6f4efd4ac62",
        "Code" : "InputRackid",
        "Name" : "短管产线Id",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "e34756f6-34be-4436-a4fd-6b6d3546e457",
        "LabelID" : "TaskID",
        "ChildAssociations" : [ ],
        "ColumnID" : "a2efaecc-dafe-4ec3-9606-427cda24789a",
        "Code" : "TaskID",
        "Name" : "短管备料任务ID",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "0919aac7-b5e1-4a21-9c92-ac67b74bae53",
        "LabelID" : "jcid",
        "ChildAssociations" : [ ],
        "ColumnID" : "9462d9a9-f33d-4257-b95c-790ebc7c4be4",
        "Code" : "jcid",
        "Name" : "接长计划ID",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "dbbb8bb6-06dd-423b-bb0b-182081b1eead",
        "LabelID" : "partNo",
        "ChildAssociations" : [ ],
        "ColumnID" : "5992cc6b-571f-44a5-8f8f-99787c7e11a6",
        "Code" : "partNo",
        "Name" : "工号",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "2ae69426-23bd-435c-9d21-8c24dfb2b533",
        "LabelID" : "partDrawingNo",
        "ChildAssociations" : [ ],
        "ColumnID" : "88a64abd-78c4-4a91-b1cf-76c103ca4d7d",
        "Code" : "partDrawingNo",
        "Name" : "部件图号",
        "MDataType" : "String",
        "Length" : 1000,
        "EnableRtrim" : true
      }, {
        "ID" : "32fa9847-aeb7-4279-aa12-20a4de1a7c40",
        "LabelID" : "componentNo",
        "ChildAssociations" : [ ],
        "ColumnID" : "10e5c2e2-b2de-4166-baeb-8b6e3a778fa0",
        "Code" : "componentNo",
        "Name" : "零件图号",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "0234d35c-4340-43d8-96c1-051fc56dbb03",
        "LabelID" : "materialLength",
        "ChildAssociations" : [ ],
        "ColumnID" : "17afbf01-4e1c-48e1-b282-a84e5c892088",
        "Code" : "materialLength",
        "Name" : "理论长度",
        "MDataType" : "Decimal",
        "Length" : 18,
        "Precision" : 2,
        "EnableRtrim" : true
      }, {
        "ID" : "c6d31038-62b0-42b3-9389-b4d29ffb7da2",
        "LabelID" : "materialQuality",
        "ChildAssociations" : [ ],
        "ColumnID" : "c247e67f-c22a-4cf8-a179-802f21ad7cca",
        "Code" : "materialQuality",
        "Name" : "材质",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "a980f539-2d7a-4eae-bab2-5f0f803cff9e",
        "LabelID" : "outsideDiameter",
        "ChildAssociations" : [ ],
        "ColumnID" : "ace76019-ea5d-4ebb-a2f6-bb467230a8db",
        "Code" : "outsideDiameter",
        "Name" : "外径",
        "MDataType" : "Decimal",
        "Length" : 18,
        "Precision" : 2,
        "EnableRtrim" : true
      }, {
        "ID" : "365cf7cb-bfc2-4cf4-9008-454161e6ad84",
        "LabelID" : "wallThickness",
        "ChildAssociations" : [ ],
        "ColumnID" : "dabc6a66-b059-469e-932d-17ba83411abf",
        "Code" : "wallThickness",
        "Name" : "壁厚",
        "MDataType" : "Decimal",
        "Length" : 18,
        "Precision" : 2,
        "EnableRtrim" : true
      }, {
        "ID" : "417baa14-bbe7-4f23-9ad8-820ebe50df44",
        "LabelID" : "broove1",
        "ChildAssociations" : [ ],
        "ColumnID" : "97293e9d-fa17-4793-9130-9e1b52288ef0",
        "Code" : "broove1",
        "Name" : "左坡口",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "716ecb90-dbaa-4dc6-9336-f649e1c54601",
        "LabelID" : "broove2",
        "ChildAssociations" : [ ],
        "ColumnID" : "d30bd31a-f716-4c8a-87d4-cbebd20359fb",
        "Code" : "broove2",
        "Name" : "右坡口",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "407cc8db-33fc-4da9-9022-6ba414ab3c00",
        "LabelID" : "materialNumber",
        "ChildAssociations" : [ ],
        "ColumnID" : "6483fea9-7d3e-4b5c-a18f-3e67f32a7c02",
        "Code" : "materialNumber",
        "Name" : "数量",
        "MDataType" : "Integer",
        "EnableRtrim" : true
      }, {
        "ID" : "7455af15-8047-4d46-973e-753f65a14703",
        "LabelID" : "taskStatus",
        "ChildAssociations" : [ ],
        "ColumnID" : "7b26875e-7417-4563-bb86-429c6b3756c9",
        "Code" : "taskStatus",
        "Name" : "任务状态",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMDGBLNEW.DGMOMGLSYMDGBLNEW.taskStatus.0",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "0",
          "Value" : "0",
          "Name" : "未完成"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMDGBLNEW.DGMOMGLSYMDGBLNEW.taskStatus.1",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "1",
          "Value" : "1",
          "Name" : "已完成"
        } ]
      } ],
      "RefObjectName" : "bc0ca592-b883-4570-b977-2ab4f3114199",
      "LogicDeleteControlInfo" : {
        "EnableLogicDelete" : true,
        "LogicDeleteControlElementId" : "48a39131-a76a-43bd-8240-cf8fb55cf2c9"
      },
      "ColumnGenerateID" : {
        "ColumnParameters" : [ ],
        "ElementID" : "d9f2c127-652f-4987-b98d-33a984c2ea06",
        "GenerateType" : "Guid"
      },
      "BelongModelID" : "e13b4e08-d87f-458c-8ccb-50117af720f7"
    },
    "Variables" : {
      "ID" : "5e7c247e-5a60-4672-8a80-9621e229dbb6",
      "Code" : "DGMOMGLSYMDGBLNEWVariable",
      "Name" : "短管备料new变量",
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