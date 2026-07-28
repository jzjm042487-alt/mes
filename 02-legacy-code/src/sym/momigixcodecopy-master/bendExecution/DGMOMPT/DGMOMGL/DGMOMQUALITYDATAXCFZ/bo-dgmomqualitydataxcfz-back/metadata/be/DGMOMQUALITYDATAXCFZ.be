{
  "Header" : {
    "Code" : "DGMOMQUALITYDATAXCFZ",
    "Type" : "GSPBusinessEntity",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMQUALITYDATAXCFZ.DGMOMQUALITYDATAXCFZ.Back",
    "CertId" : null,
    "Name" : "项次分组",
    "FileName" : "DGMOMQUALITYDATAXCFZ.be",
    "BizobjectID" : "aefa2b78-cefa-72bc-9239-7d0f2f51184f",
    "Language" : null,
    "Extendable" : false,
    "ID" : "d5c9f241-8a79-4d97-a806-aa36686a086f",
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
      "ID" : "2ac9236c-fd87-4eda-8b77-8b6c02594e3f",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMQUALITYDATAXCFZ.DGMOMQUALITYDATAXCFZ.Back",
      "Code" : "DGMOMQUALITYDATAXCFZ.be",
      "Name" : "DGMOMQUALITYDATAXCFZ.be",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "aefa2b78-cefa-72bc-9239-7d0f2f51184f"
    }
  } ],
  "Content" : {
    "ID" : "d5c9f241-8a79-4d97-a806-aa36686a086f",
    "Code" : "DGMOMQUALITYDATAXCFZ",
    "Name" : "项次分组",
    "GeneratingAssembly" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMQUALITYDATAXCFZ.DGMOMQUALITYDATAXCFZ.Back",
    "IsUseNamespaceConfig" : true,
    "VersionControlInfo" : {
      "VersionControlElementId" : "b215b2ea-0e46-42be-a4ad-7744875319e4"
    },
    "IsSimplifyGen" : true,
    "MainObject" : {
      "ID" : "871fe77a-6792-4223-98ea-491cf4b62e76",
      "Code" : "DGMOMQUALITYDATAXCFZ",
      "Name" : "项次分组",
      "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMQUALITYDATAXCFZ.DGMOMQUALITYDATAXCFZ.Back.DGMOMQUALITYDATAXCFZ.DGMOMQUALITYDATAXCFZ",
      "ContainElements" : [ {
        "ID" : "bebf65ff-3d2f-4718-98d0-f7374c0d7953",
        "LabelID" : "ID",
        "ChildAssociations" : [ ],
        "ColumnID" : "36a4d337-9748-41af-992d-f2af7ee20c0e",
        "Code" : "ID",
        "Name" : "主键",
        "MDataType" : "String",
        "Length" : 36,
        "IsRequire" : true,
        "EnableRtrim" : true
      }, {
        "ID" : "b215b2ea-0e46-42be-a4ad-7744875319e4",
        "LabelID" : "Version",
        "ChildAssociations" : [ ],
        "ColumnID" : "9a9cf63b-612a-48e5-b598-08de4ec27e6a",
        "Code" : "Version",
        "Name" : "版本",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "a52eb9aa-6851-47f7-a1ca-1bb67ff19f6e",
        "LabelID" : "MomItemGrouping",
        "ChildAssociations" : [ ],
        "ColumnID" : "e4e4a38c-31d1-4ba7-8851-812a76435320",
        "Code" : "MomItemGrouping",
        "Name" : "项次分组",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "c7c05219-ac27-4f74-a6f7-a7dcc31116d6",
        "LabelID" : "MomNotes",
        "ChildAssociations" : [ ],
        "ColumnID" : "6b5ef641-96e5-4931-bdf4-0036b7666cce",
        "Code" : "MomNotes",
        "Name" : "备注",
        "MDataType" : "Text",
        "EnableRtrim" : true
      }, {
        "ID" : "7992bd05-602c-4fb4-9180-7641d630e561",
        "LabelID" : "MomGroupingType",
        "ChildAssociations" : [ ],
        "ColumnID" : "ed246a58-0538-464c-b83e-594ac0a5d92b",
        "Code" : "MomGroupingType",
        "Name" : "分组类型",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMQUALITYDATAXCFZ.DGMOMQUALITYDATAXCFZ.Back.DGMOMQUALITYDATAXCFZ.DGMOMQUALITYDATAXCFZ.MomGroupingType.1",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "1",
          "Value" : "1",
          "Name" : "检查项目分组"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMQUALITYDATAXCFZ.DGMOMQUALITYDATAXCFZ.Back.DGMOMQUALITYDATAXCFZ.DGMOMQUALITYDATAXCFZ.MomGroupingType.2",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "2",
          "Value" : "2",
          "Name" : "探伤项目分组"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMQUALITYDATAXCFZ.DGMOMQUALITYDATAXCFZ.Back.DGMOMQUALITYDATAXCFZ.DGMOMQUALITYDATAXCFZ.MomGroupingType.3",
          "Index" : 2,
          "IsDefaultEnum" : false,
          "StringIndex" : "3",
          "Value" : "3",
          "Name" : "生产项目分组"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMQUALITYDATAXCFZ.DGMOMQUALITYDATAXCFZ.Back.DGMOMQUALITYDATAXCFZ.DGMOMQUALITYDATAXCFZ.MomGroupingType.4",
          "Index" : 3,
          "IsDefaultEnum" : false,
          "StringIndex" : "4",
          "Value" : "4",
          "Name" : "缺陷项目分组"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMQUALITYDATAXCFZ.DGMOMQUALITYDATAXCFZ.Back.DGMOMQUALITYDATAXCFZ.DGMOMQUALITYDATAXCFZ.MomGroupingType.5",
          "Index" : 4,
          "IsDefaultEnum" : false,
          "StringIndex" : "5",
          "Value" : "5",
          "Name" : "评片项目分组"
        } ]
      }, {
        "ID" : "25f19bfa-c9da-4a08-bf19-df8a48551223",
        "LabelID" : "MomState",
        "ChildAssociations" : [ ],
        "ColumnID" : "fefae2a2-c5f6-4303-b3b3-5740acec7a52",
        "Code" : "MomState",
        "Name" : "启用停用状态",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMQUALITYDATAXCFZ.DGMOMQUALITYDATAXCFZ.Back.DGMOMQUALITYDATAXCFZ.DGMOMQUALITYDATAXCFZ.MomState.0",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "0",
          "Value" : "0",
          "Name" : "启用"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMQUALITYDATAXCFZ.DGMOMQUALITYDATAXCFZ.Back.DGMOMQUALITYDATAXCFZ.DGMOMQUALITYDATAXCFZ.MomState.1",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "1",
          "Value" : "1",
          "Name" : "停用"
        } ]
      }, {
        "ID" : "f2b13491-95c1-4220-863f-8508d6beb954",
        "LabelID" : "MomCreateEdit",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "1b9e9617-c4c4-4846-a7b2-d115f6c855a8",
          "LabelID" : "MomCreateEdit_CreatedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "e2124776-3963-4641-83b1-da8b8d957e20",
          "Code" : "MomCreateEdit_CreatedBy",
          "Name" : "创建人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "5c5598f2-83e3-4f2a-a2b1-96b0ba0c7fda",
          "LabelID" : "MomCreateEdit_CreatedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "31b1b82d-8c14-4261-9823-fff4e5584be4",
          "Code" : "MomCreateEdit_CreatedOn",
          "Name" : "创建时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "52b13cbb-ec54-4ceb-b545-71d1009ee063",
          "LabelID" : "MomCreateEdit_LastChangedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "0a3af549-1368-44fe-b4a3-d3cc72830ccc",
          "Code" : "MomCreateEdit_LastChangedBy",
          "Name" : "最后修改人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "49f32066-ea32-4cae-be94-85b775640112",
          "LabelID" : "MomCreateEdit_LastChangedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "38ffdcfe-8aa0-4b29-adc7-6f4a6de519c0",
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
          "49f32066-ea32-4cae-be94-85b775640112" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
        }, {
          "52b13cbb-ec54-4ceb-b545-71d1009ee063" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
        }, {
          "1b9e9617-c4c4-4846-a7b2-d115f6c855a8" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
        }, {
          "5c5598f2-83e3-4f2a-a2b1-96b0ba0c7fda" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
        } ]
      }, {
        "ID" : "2369b095-c994-48ad-8d09-3ac7ff63c0d8",
        "LabelID" : "MomDataState",
        "ChildAssociations" : [ ],
        "ColumnID" : "bb45a2cc-64fd-477a-a20d-4a535dbbf639",
        "Code" : "MomDataState",
        "Name" : "数据状态(0:有效，1:无效)",
        "MDataType" : "Boolean",
        "Length" : 1,
        "EnableRtrim" : true
      } ],
      "RefObjectName" : "d46492a1-f51e-4a93-a6b6-23483d809151",
      "LogicDeleteControlInfo" : {
        "EnableLogicDelete" : true,
        "LogicDeleteControlElementId" : "2369b095-c994-48ad-8d09-3ac7ff63c0d8"
      },
      "ColumnGenerateID" : {
        "ColumnParameters" : [ ],
        "ElementID" : "bebf65ff-3d2f-4718-98d0-f7374c0d7953",
        "GenerateType" : "Guid"
      },
      "ContainConstraints" : [ {
        "ID" : "b4752148-303b-4f48-9620-a62ac998c0c4",
        "Code" : "on",
        "Name" : "weiy",
        "ConstraintMessage" : "同分组类型下项次分组不能重复",
        "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMQUALITYDATAXCFZ.DGMOMQUALITYDATAXCFZ.Back.DGMOMQUALITYDATAXCFZ.DGMOMQUALITYDATAXCFZ.on",
        "ElementList" : [ {
          "ID" : "a52eb9aa-6851-47f7-a1ca-1bb67ff19f6e",
          "LabelID" : "MomItemGrouping",
          "ChildAssociations" : [ ],
          "ColumnID" : "e4e4a38c-31d1-4ba7-8851-812a76435320",
          "Code" : "MomItemGrouping",
          "Name" : "项次分组",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "7992bd05-602c-4fb4-9180-7641d630e561",
          "LabelID" : "MomGroupingType",
          "ChildAssociations" : [ ],
          "ColumnID" : "ed246a58-0538-464c-b83e-594ac0a5d92b",
          "Code" : "MomGroupingType",
          "Name" : "分组类型",
          "ObjectType" : "Enum",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true,
          "EnumIndexType" : 1,
          "ContainEnumValues" : [ {
            "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMQUALITYDATAXCFZ.DGMOMQUALITYDATAXCFZ.Back.DGMOMQUALITYDATAXCFZ.DGMOMQUALITYDATAXCFZ.MomGroupingType.1",
            "Index" : 0,
            "IsDefaultEnum" : true,
            "StringIndex" : "1",
            "Value" : "1",
            "Name" : "检查项目分组"
          }, {
            "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMQUALITYDATAXCFZ.DGMOMQUALITYDATAXCFZ.Back.DGMOMQUALITYDATAXCFZ.DGMOMQUALITYDATAXCFZ.MomGroupingType.2",
            "Index" : 1,
            "IsDefaultEnum" : false,
            "StringIndex" : "2",
            "Value" : "2",
            "Name" : "探伤项目分组"
          }, {
            "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMQUALITYDATAXCFZ.DGMOMQUALITYDATAXCFZ.Back.DGMOMQUALITYDATAXCFZ.DGMOMQUALITYDATAXCFZ.MomGroupingType.3",
            "Index" : 2,
            "IsDefaultEnum" : false,
            "StringIndex" : "3",
            "Value" : "3",
            "Name" : "生产项目分组"
          }, {
            "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMQUALITYDATAXCFZ.DGMOMQUALITYDATAXCFZ.Back.DGMOMQUALITYDATAXCFZ.DGMOMQUALITYDATAXCFZ.MomGroupingType.4",
            "Index" : 3,
            "IsDefaultEnum" : false,
            "StringIndex" : "4",
            "Value" : "4",
            "Name" : "缺陷项目分组"
          }, {
            "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMQUALITYDATAXCFZ.DGMOMQUALITYDATAXCFZ.Back.DGMOMQUALITYDATAXCFZ.DGMOMQUALITYDATAXCFZ.MomGroupingType.5",
            "Index" : 4,
            "IsDefaultEnum" : false,
            "StringIndex" : "5",
            "Value" : "5",
            "Name" : "评片项目分组"
          } ]
        } ]
      } ],
      "BelongModelID" : "d5c9f241-8a79-4d97-a806-aa36686a086f"
    },
    "Variables" : {
      "ID" : "dcd248e3-15a2-4b77-a5dd-658b8a9e02f1",
      "Code" : "DGMOMQUALITYDATAXCFZVariable",
      "Name" : "项次分组变量",
      "I18nResourceInfoPrefix" : ""
    },
    "ComponentAssemblyName" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMQUALITYDATAXCFZ.DGMOMQUALITYDATAXCFZ.Back"
  },
  "ExtendRule" : null,
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMQUALITYDATAXCFZ/bo-dgmomqualitydataxcfz-back/metadata/be",
  "ExtendProperty" : "{\"enableEntryBills\":false}",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}