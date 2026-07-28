{
  "Header" : {
    "Code" : "DGMOMGLHQYJCYQPZ",
    "Type" : "GSPBusinessEntity",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back",
    "CertId" : null,
    "Name" : "检测仪器配置",
    "FileName" : "DGMOMGLHQYJCYQPZ.be",
    "BizobjectID" : "b8480bfb-4ebb-acd3-87e3-547a1fcb44de",
    "Language" : null,
    "Extendable" : false,
    "ID" : "419af4aa-67e0-4154-85df-06f3d960f335",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "1db7e42b-c6c4-4ea8-8c1d-120f11009e6e",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYXTSJGCJM.DGMOMGLHQYXTSJGCJM.Back",
      "Code" : "GCJMSYMGCGL",
      "Name" : "工厂管理",
      "Type" : "GSPBusinessEntity",
      "BizobjectID" : "2e2ccf34-0f08-1439-96bc-32e2296a3710"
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
      "ID" : "6809393e-0bd1-4e66-bb13-09f7f76a01e9",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back",
      "Code" : "DGMOMGLHQYJCYQPZ.be",
      "Name" : "DGMOMGLHQYJCYQPZ.be",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "b8480bfb-4ebb-acd3-87e3-547a1fcb44de"
    }
  } ],
  "Content" : {
    "ID" : "419af4aa-67e0-4154-85df-06f3d960f335",
    "Code" : "DGMOMGLHQYJCYQPZ",
    "Name" : "检测仪器配置",
    "GeneratingAssembly" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back",
    "IsUseNamespaceConfig" : true,
    "VersionControlInfo" : {
      "VersionControlElementId" : "6c80e323-f61b-4411-aa3d-13cb24e7aa18"
    },
    "IsSimplifyGen" : true,
    "MainObject" : {
      "ID" : "75da13b7-f0d6-4c87-82d5-51a46e736e32",
      "Code" : "DGMOMGLHQYJCYQPZ",
      "Name" : "检测仪器配置",
      "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLHQYJCYQPZ.DGMOMGLHQYJCYQPZ",
      "ContainElements" : [ {
        "ID" : "c52f3048-841d-40c7-ab05-b815dd197e72",
        "LabelID" : "ID",
        "ChildAssociations" : [ ],
        "ColumnID" : "66f31753-b25e-4bbd-903d-803590daccb6",
        "Code" : "ID",
        "Name" : "主键",
        "MDataType" : "String",
        "Length" : 36,
        "IsRequire" : true,
        "EnableRtrim" : true
      }, {
        "ID" : "6c80e323-f61b-4411-aa3d-13cb24e7aa18",
        "LabelID" : "Version",
        "ChildAssociations" : [ ],
        "ColumnID" : "5d8f1163-928c-452b-b417-7fb58d5e9471",
        "Code" : "Version",
        "Name" : "版本",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "881a9e4a-2013-4e46-a6c9-ef0bf1a46531",
        "LabelID" : "workshop",
        "ChildAssociations" : [ {
          "ID" : "9b8544ac-c8da-4aee-8d11-a51570ac1575",
          "RefElementCollection" : [ {
            "ID" : "67bbbeb1-83a2-4692-a5d2-ff96cc432db3",
            "LabelID" : "workshop_ID",
            "ChildAssociations" : [ ],
            "ColumnID" : "d8df55d8-5d2a-447e-92bb-c9a5a52cd738",
            "Code" : "ID",
            "Name" : "主键",
            "MDataType" : "String",
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "55d5d440-a95e-4878-88e9-8f43e5f85280",
            "EnableRtrim" : true
          }, {
            "ID" : "8d858951-8825-475f-8580-3fb010bccf10",
            "LabelID" : "workshop_MomFactoryCode",
            "ChildAssociations" : [ ],
            "ColumnID" : "6ec9c4c6-2e8e-45d3-94fb-07754ca182d8",
            "Code" : "MomFactoryCode",
            "Name" : "工厂编码",
            "MDataType" : "String",
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "8794af1c-33e6-4ae7-9466-3feaed5d47e9",
            "EnableRtrim" : true,
            "BillCodeConfig" : {
              "CanBillCode" : true,
              "CodeGenerateOccasion" : "SavingTime",
              "BillCodeName" : "工厂编码",
              "BillCodeID" : "e58944cc-c240-458b-8288-ee85ad2c0bf8"
            }
          }, {
            "ID" : "1cd51b08-07e7-4e6c-b110-bf646ef37a08",
            "LabelID" : "workshop_MomFactoryName",
            "ChildAssociations" : [ ],
            "ColumnID" : "0addebcb-fa9e-41c7-b902-0f6ca067fa88",
            "Code" : "MomFactoryName",
            "Name" : "工厂名称",
            "MDataType" : "String",
            "Length" : 36,
            "IsMultiLanguage" : true,
            "IsRefElement" : true,
            "RefElementID" : "535bc732-8cbd-499c-8e1c-1d2cb443c02b",
            "EnableRtrim" : true
          } ],
          "RefModelID" : "1db7e42b-c6c4-4ea8-8c1d-120f11009e6e",
          "RefModelName" : "工厂管理",
          "RefModelCode" : "GCJMSYMGCGL",
          "RefModelPkgName" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYXTSJGCJM.DGMOMGLHQYXTSJGCJM.Back",
          "RefObjectID" : "add5bdfa-28a1-48a9-b1f5-71ca2b98d325",
          "RefObjectCode" : "GCJMSYMGCGL",
          "RefObjectName" : "工厂管理",
          "KeyCollection" : [ {
            "RefDataModelName" : "",
            "SourceElement" : "55d5d440-a95e-4878-88e9-8f43e5f85280",
            "SourceElementDisplay" : "主键",
            "TargetElement" : "881a9e4a-2013-4e46-a6c9-ef0bf1a46531",
            "TargetElementDisplay" : "车间"
          } ],
          "AssoModelInfo" : {
            "MainObjCode" : "GCJMSYMGCGL",
            "ModelConfigId" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYXTSJGCJM.DGMOMGLHQYXTSJGCJM.Back.GCJMSYMGCGL"
          }
        } ],
        "ColumnID" : "29e109f2-3a93-473d-a082-28c665749f0a",
        "Code" : "workshop",
        "Name" : "车间",
        "ObjectType" : "Association",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "8dc8102c-71a4-4452-9838-e4a55bc60df0",
        "LabelID" : "DetectionType",
        "ChildAssociations" : [ ],
        "ColumnID" : "171ad63c-ad9d-4adb-84e5-8b2c9c516d67",
        "Code" : "DetectionType",
        "Name" : "检测类型",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLHQYJCYQPZ.DGMOMGLHQYJCYQPZ.DetectionType.0",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "0",
          "Value" : "0",
          "Name" : "硬度"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLHQYJCYQPZ.DGMOMGLHQYJCYQPZ.DetectionType.1",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "1",
          "Value" : "1",
          "Name" : "壁厚"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLHQYJCYQPZ.DGMOMGLHQYJCYQPZ.DetectionType.2",
          "Index" : 2,
          "IsDefaultEnum" : false,
          "StringIndex" : "2",
          "Value" : "2",
          "Name" : "水压"
        } ]
      }, {
        "ID" : "c787a5ab-e84a-4529-8e50-bc8487ce1999",
        "LabelID" : "LastDetectionTime",
        "ChildAssociations" : [ ],
        "ColumnID" : "22805955-fd32-4c77-9b9b-b41ebad5bbda",
        "Code" : "LastDetectionTime",
        "Name" : "上次检定时间",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "b97813c6-b2e6-42cd-99ca-0ea971905ded",
        "LabelID" : "ValidityPeriod",
        "ChildAssociations" : [ ],
        "ColumnID" : "033880c6-7c47-4aae-8d33-a67533ea51b6",
        "Code" : "ValidityPeriod",
        "Name" : "有效期",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "e1b27a50-b8bd-4725-9688-82e2a9eb16e9",
        "LabelID" : "MomCreateEdit",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "7948744a-8d46-43c3-8120-2564a180c674",
          "LabelID" : "MomCreateEdit_CreatedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "7cf28a57-9acb-422e-9cbf-2d4468b3d1b0",
          "Code" : "MomCreateEdit_CreatedBy",
          "Name" : "创建人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "6c51bf7a-265a-40c2-97b3-9bf2e90ab0f2",
          "LabelID" : "MomCreateEdit_CreatedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "7c08eab0-5d57-4cac-850f-9109d62184e4",
          "Code" : "MomCreateEdit_CreatedOn",
          "Name" : "创建时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "c130ffb3-42ae-4ad2-9d09-c6acf4a2588b",
          "LabelID" : "MomCreateEdit_LastChangedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "f0f7d2d9-e948-47a5-a338-aaa663e7ace9",
          "Code" : "MomCreateEdit_LastChangedBy",
          "Name" : "最后修改人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "02d5f9b8-962f-460f-867e-805201738a55",
          "LabelID" : "MomCreateEdit_LastChangedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "1a152048-8851-4a00-a5f5-6ccb7a691cc4",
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
          "c130ffb3-42ae-4ad2-9d09-c6acf4a2588b" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
        }, {
          "02d5f9b8-962f-460f-867e-805201738a55" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
        }, {
          "7948744a-8d46-43c3-8120-2564a180c674" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
        }, {
          "6c51bf7a-265a-40c2-97b3-9bf2e90ab0f2" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
        } ]
      }, {
        "ID" : "30e9a449-d24c-41ec-837d-a668c827bebe",
        "LabelID" : "MomDataState",
        "ChildAssociations" : [ ],
        "ColumnID" : "77c3b7aa-0f47-4767-86e2-9957eed5e388",
        "Code" : "MomDataState",
        "Name" : "数据状态(0:有效，1:无效)",
        "MDataType" : "Boolean",
        "Length" : 1,
        "EnableRtrim" : true
      }, {
        "ID" : "08c76c97-8889-41e3-9959-1d6e607d4d2d",
        "LabelID" : "MomIsOverdue",
        "ChildAssociations" : [ ],
        "ColumnID" : "c30c464a-7897-4eb8-b997-b5cd2684121f",
        "Code" : "MomIsOverdue",
        "Name" : "是否超期",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLHQYJCYQPZ.DGMOMGLHQYJCYQPZ.MomIsOverdue.0",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "0",
          "Value" : "0",
          "Name" : "未超期"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLHQYJCYQPZ.DGMOMGLHQYJCYQPZ.MomIsOverdue.1",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "1",
          "Value" : "1",
          "Name" : "已超期"
        } ]
      }, {
        "ID" : "67192c75-28e5-46e8-93d1-97dbb17e6fbb",
        "LabelID" : "TestingInstrumCode",
        "ChildAssociations" : [ ],
        "ColumnID" : "9d848a4e-fc05-47c6-ab2c-b388a485ec4b",
        "Code" : "TestingInstrumCode",
        "Name" : "仪器编码",
        "MDataType" : "String",
        "Length" : 360,
        "EnableRtrim" : true
      }, {
        "ID" : "baab55a7-9464-463c-80aa-974ba0ba2ff4",
        "LabelID" : "TestingInstrumName",
        "ChildAssociations" : [ ],
        "ColumnID" : "166c6411-cb0b-4285-806e-f2cec6f9096b",
        "Code" : "TestingInstrumName",
        "Name" : "仪器名称",
        "MDataType" : "String",
        "Length" : 360,
        "EnableRtrim" : true
      }, {
        "ID" : "856b5d88-f28f-47d0-8cb0-a1fb02218f47",
        "LabelID" : "TestingInstrumType",
        "ChildAssociations" : [ ],
        "ColumnID" : "3e4a9711-5782-47d8-94e5-37164f36046f",
        "Code" : "TestingInstrumType",
        "Name" : "仪器型号",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "785f1fc5-964d-4de9-a84f-f97b0d1f4c8d",
        "LabelID" : "MomSerialNumber",
        "ChildAssociations" : [ ],
        "ColumnID" : "7945184d-2a55-452a-b751-d663e12a4600",
        "Code" : "MomSerialNumber",
        "Name" : "顺序号",
        "MDataType" : "String",
        "DefaultValue" : "0",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "d09a274f-9cd9-4341-82aa-9cc718d4d1f8",
        "LabelID" : "MomHardCompe",
        "ChildAssociations" : [ ],
        "ColumnID" : "a008bd62-a096-49f4-88b1-f8b759043693",
        "Code" : "MomHardCompe",
        "Name" : "是否硬度补偿",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLHQYJCYQPZ.DGMOMGLHQYJCYQPZ.MomHardCompe.0",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "0",
          "Value" : "0",
          "Name" : "否"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLHQYJCYQPZ.DGMOMGLHQYJCYQPZ.MomHardCompe.1",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "1",
          "Value" : "1",
          "Name" : "是"
        } ]
      }, {
        "ID" : "9e516297-0be2-48f2-9828-c4c78a6d4e5d",
        "LabelID" : "MomBPZJ",
        "ChildAssociations" : [ ],
        "ColumnID" : "2f287163-1140-4ccc-a790-5de20c436797",
        "Code" : "MomBPZJ",
        "Name" : "表盘直径",
        "MDataType" : "Decimal",
        "Length" : 18,
        "Precision" : 2,
        "EnableRtrim" : true
      }, {
        "ID" : "be3496bb-bc6d-493d-b425-b7b113a813f5",
        "LabelID" : "MomBPJD",
        "ChildAssociations" : [ ],
        "ColumnID" : "808a3d32-51b0-4c8f-978b-ca849bd69a02",
        "Code" : "MomBPJD",
        "Name" : "表盘精度",
        "MDataType" : "Decimal",
        "Length" : 18,
        "Precision" : 2,
        "EnableRtrim" : true
      }, {
        "ID" : "9e017994-d8a1-4058-a7ac-9a7f2b0813c3",
        "LabelID" : "MomYBLC",
        "ChildAssociations" : [ ],
        "ColumnID" : "11801a46-cb95-4446-adf6-1bc9c99b22d3",
        "Code" : "MomYBLC",
        "Name" : "仪表量程",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "15c3bb86-aa60-4284-ac11-0516324a5ffc",
        "LabelID" : "MomYDJLX",
        "ChildAssociations" : [ ],
        "ColumnID" : "817cae8c-d2c1-4b60-b773-7bedd5ae0778",
        "Code" : "MomYDJLX",
        "Name" : "硬度计类型",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLHQYJCYQPZ.DGMOMGLHQYJCYQPZ.MomYDJLX.0",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "0",
          "Value" : "0",
          "Name" : "里式"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLHQYJCYQPZ.DGMOMGLHQYJCYQPZ.MomYDJLX.1",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "1",
          "Value" : "1",
          "Name" : "布式"
        } ]
      } ],
      "RefObjectName" : "b8b74cde-9cee-45a9-8815-a4d48633799c",
      "LogicDeleteControlInfo" : {
        "EnableLogicDelete" : true,
        "LogicDeleteControlElementId" : "30e9a449-d24c-41ec-837d-a668c827bebe"
      },
      "ColumnGenerateID" : {
        "ColumnParameters" : [ ],
        "ElementID" : "c52f3048-841d-40c7-ab05-b815dd197e72",
        "GenerateType" : "Guid"
      },
      "BelongModelID" : "419af4aa-67e0-4154-85df-06f3d960f335"
    },
    "Variables" : {
      "ID" : "f449d3ae-f653-4b9e-8334-0be92643a912",
      "Code" : "DGMOMGLHQYJCYQPZVariable",
      "Name" : "检测仪器配置变量",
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