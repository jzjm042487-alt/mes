{
  "Header" : {
    "Code" : "DGMOMGLHQYZPGXTQQ",
    "Type" : "GSPBusinessEntity",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMGXTQQ.DGMOMGLSYMGXTQQ.Back",
    "CertId" : null,
    "Name" : "装配工序提前期",
    "FileName" : "DGMOMGLHQYZPGXTQQ.be",
    "BizobjectID" : "67ea7515-dd9d-6934-9d9f-fa30c4fa4694",
    "Language" : null,
    "Extendable" : false,
    "ID" : "52ea1647-8091-41ad-aff0-086eeaa327a8",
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
      "ID" : "24e82c13-8492-44e8-bd50-59d81b73600d",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMGXTQQ.DGMOMGLSYMGXTQQ.Back",
      "Code" : "DGMOMGLHQYZPGXTQQ.be",
      "Name" : "DGMOMGLHQYZPGXTQQ.be",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "67ea7515-dd9d-6934-9d9f-fa30c4fa4694"
    }
  } ],
  "Content" : {
    "ID" : "52ea1647-8091-41ad-aff0-086eeaa327a8",
    "Code" : "DGMOMGLHQYZPGXTQQ",
    "Name" : "装配工序提前期",
    "GeneratingAssembly" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMGXTQQ.DGMOMGLSYMGXTQQ.Back",
    "IsUseNamespaceConfig" : true,
    "VersionControlInfo" : {
      "VersionControlElementId" : "eb752ed1-ecf4-4eba-99cc-1adc1c5e853a"
    },
    "IsSimplifyGen" : true,
    "MainObject" : {
      "ID" : "d8cf7043-0451-4faf-899a-d2ffb6c776d3",
      "Code" : "DGMOMGLHQYZPGXTQQ",
      "Name" : "装配工序提前期",
      "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMGXTQQ.DGMOMGLSYMGXTQQ.Back.DGMOMGLHQYZPGXTQQ.DGMOMGLHQYZPGXTQQ",
      "ContainElements" : [ {
        "ID" : "d5caa4de-ac95-48f0-bf5e-a14d5ef10d59",
        "LabelID" : "ID",
        "ChildAssociations" : [ ],
        "ColumnID" : "5e60fabe-bbb3-4a75-9669-959a234f60f1",
        "Code" : "ID",
        "Name" : "主键",
        "MDataType" : "String",
        "Length" : 36,
        "IsRequire" : true,
        "EnableRtrim" : true
      }, {
        "ID" : "eb752ed1-ecf4-4eba-99cc-1adc1c5e853a",
        "LabelID" : "Version",
        "ChildAssociations" : [ ],
        "ColumnID" : "f4851d28-6fd6-4438-b8b1-f153695b5b94",
        "Code" : "Version",
        "Name" : "版本",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "9bb6ba9b-1184-416e-8900-b3b1e33eb977",
        "LabelID" : "MomLineType",
        "ChildAssociations" : [ ],
        "ColumnID" : "1c5bdd16-ea7a-4a9c-a8f3-2817b0660d27",
        "Code" : "MomLineType",
        "Name" : "线别",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMGXTQQ.DGMOMGLSYMGXTQQ.Back.DGMOMGLHQYZPGXTQQ.DGMOMGLHQYZPGXTQQ.MomLineType.0",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "0",
          "Value" : "0",
          "Name" : "自动线"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMGXTQQ.DGMOMGLSYMGXTQQ.Back.DGMOMGLHQYZPGXTQQ.DGMOMGLHQYZPGXTQQ.MomLineType.1",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "1",
          "Value" : "1",
          "Name" : "手工线"
        } ]
      }, {
        "ID" : "04e029ce-0cd2-4c69-9258-150318069bec",
        "LabelID" : "MomUpperLimitTurns",
        "ChildAssociations" : [ ],
        "ColumnID" : "e98e6cc9-9eb2-4654-b001-7129c11b37eb",
        "Code" : "MomUpperLimitTurns",
        "Name" : "圈数上限值",
        "MDataType" : "Decimal",
        "Length" : 18,
        "Precision" : 2,
        "EnableRtrim" : true
      }, {
        "ID" : "a4417650-1a35-4482-8ca0-2ea0f210b556",
        "LabelID" : "MomLowerLimitTurns",
        "ChildAssociations" : [ ],
        "ColumnID" : "8422adae-c436-4240-b0fc-9158cf77b824",
        "Code" : "MomLowerLimitTurns",
        "Name" : "圈数下限值",
        "MDataType" : "Decimal",
        "Length" : 18,
        "Precision" : 2,
        "EnableRtrim" : true
      }, {
        "ID" : "574389e1-9039-469a-9f6a-3782d77473b7",
        "LabelID" : "MomUpperLimitOperator",
        "ChildAssociations" : [ ],
        "ColumnID" : "07cbb1c8-e4cc-4fb9-b9f7-98de9bbd17ed",
        "Code" : "MomUpperLimitOperator",
        "Name" : "上限值比较符",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMGXTQQ.DGMOMGLSYMGXTQQ.Back.DGMOMGLHQYZPGXTQQ.DGMOMGLHQYZPGXTQQ.MomUpperLimitOperator.0",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "0",
          "Value" : "0",
          "Name" : "<"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMGXTQQ.DGMOMGLSYMGXTQQ.Back.DGMOMGLHQYZPGXTQQ.DGMOMGLHQYZPGXTQQ.MomUpperLimitOperator.1",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "1",
          "Value" : "1",
          "Name" : "≤"
        } ]
      }, {
        "ID" : "62b65114-a4fc-432d-b096-89f2185bd0dd",
        "LabelID" : "MomLowerLimitOperator",
        "ChildAssociations" : [ ],
        "ColumnID" : "62babe70-bb02-4b46-8555-dc49247284b1",
        "Code" : "MomLowerLimitOperator",
        "Name" : "下限值比较符",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMGXTQQ.DGMOMGLSYMGXTQQ.Back.DGMOMGLHQYZPGXTQQ.DGMOMGLHQYZPGXTQQ.MomLowerLimitOperator.0",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "0",
          "Value" : "0",
          "Name" : ">"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMGXTQQ.DGMOMGLSYMGXTQQ.Back.DGMOMGLHQYZPGXTQQ.DGMOMGLHQYZPGXTQQ.MomLowerLimitOperator.1",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "1",
          "Value" : "1",
          "Name" : "≥"
        } ]
      }, {
        "ID" : "1c5a39e4-979f-4ca5-b937-2daba85a0f9a",
        "LabelID" : "MomLeadTime",
        "ChildAssociations" : [ ],
        "ColumnID" : "c3321bae-1a7a-4c9c-b88e-1815417abca7",
        "Code" : "MomLeadTime",
        "Name" : "提前期(h)",
        "MDataType" : "Integer",
        "EnableRtrim" : true
      }, {
        "ID" : "89e5672e-d24e-428a-9a0e-ddeedb7ffbba",
        "LabelID" : "MomCreateEdit",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "4229ad1d-4448-482e-8739-7054143c7759",
          "LabelID" : "MomCreateEdit_CreatedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "6884a921-c382-451a-8d89-b8787588c7f2",
          "Code" : "MomCreateEdit_CreatedBy",
          "Name" : "创建人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "9f7cf2f8-0441-4903-8925-cb32f8217871",
          "LabelID" : "MomCreateEdit_CreatedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "26a7cb18-c877-4704-8c84-5ccdd1e8bc18",
          "Code" : "MomCreateEdit_CreatedOn",
          "Name" : "创建时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "732788b5-565b-4487-8627-177094ccddc6",
          "LabelID" : "MomCreateEdit_LastChangedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "d0551e01-ab00-4db7-acbb-6a18a81db7fa",
          "Code" : "MomCreateEdit_LastChangedBy",
          "Name" : "最后修改人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "5c8ce628-20f9-4e8b-9d46-9b205f25ee88",
          "LabelID" : "MomCreateEdit_LastChangedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "bbd66446-bb7a-41b8-94cc-1d8a687e2eb8",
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
          "732788b5-565b-4487-8627-177094ccddc6" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
        }, {
          "4229ad1d-4448-482e-8739-7054143c7759" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
        }, {
          "9f7cf2f8-0441-4903-8925-cb32f8217871" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
        }, {
          "5c8ce628-20f9-4e8b-9d46-9b205f25ee88" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
        } ]
      }, {
        "ID" : "cce26686-c591-470d-87a8-5095535d1834",
        "LabelID" : "MomDataState",
        "ChildAssociations" : [ ],
        "ColumnID" : "8ce5cb1d-7501-4e91-a8f6-8fcaf8498d97",
        "Code" : "MomDataState",
        "Name" : "数据状态(0:有效，1:无效)",
        "MDataType" : "Boolean",
        "Length" : 1,
        "EnableRtrim" : true
      } ],
      "RefObjectName" : "a3fff2ae-450f-4fe1-85f4-5e367a3d80cf",
      "LogicDeleteControlInfo" : {
        "EnableLogicDelete" : true,
        "LogicDeleteControlElementId" : "cce26686-c591-470d-87a8-5095535d1834"
      },
      "ColumnGenerateID" : {
        "ColumnParameters" : [ ],
        "ElementID" : "d5caa4de-ac95-48f0-bf5e-a14d5ef10d59",
        "GenerateType" : "Guid"
      },
      "BelongModelID" : "52ea1647-8091-41ad-aff0-086eeaa327a8"
    },
    "Variables" : {
      "ID" : "55256bb1-0bbf-4512-a401-0721588dffc0",
      "Code" : "DGMOMGLHQYZPGXTQQVariable",
      "Name" : "装配工序提前期变量",
      "I18nResourceInfoPrefix" : ""
    },
    "ComponentAssemblyName" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMGXTQQ.DGMOMGLSYMGXTQQ.Back"
  },
  "ExtendRule" : null,
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLSYMGXTQQ/bo-dgmomglsymgxtqq-back/metadata/be",
  "ExtendProperty" : "{\"enableEntryBills\":false}",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}