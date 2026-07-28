{
  "Header" : {
    "Code" : "DGMOMGLHQYSCZXBHBZ",
    "Type" : "GSPBusinessEntity",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSCZXBZBG.DGMOMGLHQYSCZXBZBG.Back",
    "CertId" : null,
    "Name" : "编号编制",
    "FileName" : "DGMOMGLHQYSCZXBHBZ.be",
    "BizobjectID" : "ee632341-a8c6-d43d-8963-cf7fe9d53d82",
    "Language" : null,
    "Extendable" : false,
    "NameLanguage" : null,
    "ID" : "92b33341-8dda-4725-8227-d16eebd1fb0a",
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
      "ID" : "1fb93672-efab-4417-9aca-453fffc6d824",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSCZXBZBG.DGMOMGLHQYSCZXBZBG.Back",
      "Code" : "DGMOMGLHQYSCZXBHBZ.be",
      "Name" : "DGMOMGLHQYSCZXBHBZ.be",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "ee632341-a8c6-d43d-8963-cf7fe9d53d82"
    }
  } ],
  "Content" : {
    "ID" : "92b33341-8dda-4725-8227-d16eebd1fb0a",
    "Code" : "DGMOMGLHQYSCZXBHBZ",
    "Name" : "编号编制",
    "GeneratingAssembly" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSCZXBZBG.DGMOMGLHQYSCZXBZBG.Back",
    "JavaGeneratingAssembly" : "com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzbg.dgmomglhqysczxbzbg.back",
    "IsUseNamespaceConfig" : true,
    "VersionControlInfo" : {
      "VersionControlElementId" : "decd5176-3258-4d68-ac47-9ebd660bd62e"
    },
    "IsSimplifyGen" : true,
    "MainObject" : {
      "ID" : "79103a6d-4aea-4885-849b-1b7c31b6522c",
      "Code" : "DGMOMGLHQYSCZXBHBZ",
      "Name" : "编号编制",
      "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSCZXBZBG.DGMOMGLHQYSCZXBZBG.Back.DGMOMGLHQYSCZXBHBZ.DGMOMGLHQYSCZXBHBZ",
      "ContainElements" : [ {
        "ID" : "77d60fa3-c080-4f54-b477-df44ab5bfcab",
        "LabelID" : "ID",
        "ChildAssociations" : [ ],
        "ColumnID" : "6e5f5a37-6f72-4aee-af43-f51640c66ecf",
        "Code" : "ID",
        "Name" : "主键",
        "MDataType" : "String",
        "Length" : 36,
        "IsRequire" : true,
        "EnableRtrim" : true
      }, {
        "ID" : "decd5176-3258-4d68-ac47-9ebd660bd62e",
        "LabelID" : "Version",
        "ChildAssociations" : [ ],
        "ColumnID" : "48285ee2-79c7-4936-b9a4-c0bc18c85cdf",
        "Code" : "Version",
        "Name" : "版本",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "371a4c0b-e962-4677-9d40-1a2e8828550c",
        "LabelID" : "ProductionOrderID",
        "ChildAssociations" : [ ],
        "ColumnID" : "7b56e73d-4b5c-4d3c-9d68-caed41e7578f",
        "Code" : "ProductionOrderID",
        "Name" : "生产订单id",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "60d6765b-3369-4089-b3db-0333e59d997c",
        "LabelID" : "MomMatchrOrNot",
        "ChildAssociations" : [ ],
        "ColumnID" : "b25b4ef8-1da7-49ef-8caa-aaf2efa89ceb",
        "Code" : "MomMatchrOrNot",
        "Name" : "是否匹配（0：否 1：是）",
        "MDataType" : "Boolean",
        "DefaultValue" : "false",
        "Length" : 1,
        "EnableRtrim" : true
      }, {
        "ID" : "83a6db87-f0df-479b-b4f4-76f92c03534b",
        "LabelID" : "MomFactoryId",
        "ChildAssociations" : [ ],
        "ColumnID" : "508a28d3-2243-48a5-a369-a60838504441",
        "Code" : "MomFactoryId",
        "Name" : "工厂id",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "0b741928-c47d-4870-92f4-e19e7c9fae58",
        "LabelID" : "MomNotes",
        "ChildAssociations" : [ ],
        "ColumnID" : "496d8dd1-8936-48c6-8fce-d125706e316a",
        "Code" : "MomNotes",
        "Name" : "备注",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "b72f6d4f-f3e9-4eb1-b81b-f01bae4a594a",
        "LabelID" : "MomDataState",
        "ChildAssociations" : [ ],
        "ColumnID" : "37e20c70-792b-47aa-9685-139f1ace3c86",
        "Code" : "MomDataState",
        "Name" : "数据状态（0：有效 1：无效）",
        "MDataType" : "Boolean",
        "Length" : 1,
        "EnableRtrim" : true
      }, {
        "ID" : "377c9e23-4728-4389-9f88-1d2d522bf831",
        "LabelID" : "MomCreateEdit",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "cbe3521b-2cdc-4532-8ee4-0ea06246a166",
          "LabelID" : "MomCreateEdit_CreatedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "f01b21bf-ba1d-44e3-927d-b505059f81ca",
          "Code" : "MomCreateEdit_CreatedBy",
          "Name" : "创建人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "748f2df4-e59a-4155-a91b-5514e219a66d",
          "LabelID" : "MomCreateEdit_CreatedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "d49cce52-b5aa-4189-b406-d8c3035a62f9",
          "Code" : "MomCreateEdit_CreatedOn",
          "Name" : "创建时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "e12728ed-5dd4-4a9e-8dad-03aebc1dba70",
          "LabelID" : "MomCreateEdit_LastChangedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "73ca80bd-7410-4903-ac1a-ce52d0f5b32d",
          "Code" : "MomCreateEdit_LastChangedBy",
          "Name" : "最后修改人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "f8b6c9d2-8828-41be-b018-b7978f6f92f4",
          "LabelID" : "MomCreateEdit_LastChangedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "ea16242f-d620-48cb-b31b-2e5d6b98444e",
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
          "748f2df4-e59a-4155-a91b-5514e219a66d" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
        }, {
          "cbe3521b-2cdc-4532-8ee4-0ea06246a166" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
        }, {
          "e12728ed-5dd4-4a9e-8dad-03aebc1dba70" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
        }, {
          "f8b6c9d2-8828-41be-b018-b7978f6f92f4" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
        } ]
      }, {
        "ID" : "d379e12c-b25f-419c-a125-d307c49028e7",
        "LabelID" : "MomJobNumber",
        "ChildAssociations" : [ ],
        "ColumnID" : "a0873eda-676e-4834-a2ac-7fd92ea15045",
        "Code" : "MomJobNumber",
        "Name" : "工号",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "99891102-8e59-4e57-9b32-42ef9b98d690",
        "LabelID" : "MomPartsDrawingNumber",
        "ChildAssociations" : [ ],
        "ColumnID" : "b1b44ff9-f205-43ac-9203-ee8b301b2405",
        "Code" : "MomPartsDrawingNumber",
        "Name" : "部件号",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      } ],
      "ContainChildObjects" : [ {
        "ID" : "76a44b4f-e5df-40ad-9700-87f7fb42fa2d",
        "Code" : "DGMOMGLHQYSCZXBHBZMX",
        "Name" : "编号编制明细",
        "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSCZXBZBG.DGMOMGLHQYSCZXBZBG.Back.DGMOMGLHQYSCZXBHBZ.DGMOMGLHQYSCZXBHBZMX",
        "ContainElements" : [ {
          "ID" : "910abc82-e012-4cae-a0ef-9a39d0c97ee4",
          "LabelID" : "ID",
          "ChildAssociations" : [ ],
          "ColumnID" : "38f39488-2bbf-4d5f-895d-794efd8a952f",
          "Code" : "ID",
          "Name" : "主键",
          "MDataType" : "String",
          "Length" : 36,
          "IsRequire" : true,
          "EnableRtrim" : true
        }, {
          "ID" : "35eefcf3-1de0-4e40-833c-300c989085f4",
          "LabelID" : "ParentID",
          "ChildAssociations" : [ ],
          "ColumnID" : "495cc5ad-2a4d-4d8b-828a-f0fdcf3c3c1f",
          "Code" : "ParentID",
          "Name" : "上级对象主键",
          "MDataType" : "String",
          "Length" : 36,
          "IsRequire" : true,
          "EnableRtrim" : true
        }, {
          "ID" : "59ec4ad9-bd02-4352-bfe5-db768954cba4",
          "LabelID" : "MomComponentId",
          "ChildAssociations" : [ ],
          "ColumnID" : "6c624101-7ed7-4cb7-94d2-533811110577",
          "Code" : "MomComponentId",
          "Name" : "零件ID(关联DgFgmComponent : 零件清单实体 的ID)",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "e588114b-5d65-45bc-8dd8-568628cb5cfd",
          "LabelID" : "MomComponentBatchId",
          "ChildAssociations" : [ ],
          "ColumnID" : "bef760bb-2e4a-4ad7-908a-af10f5ac0380",
          "Code" : "MomComponentBatchId",
          "Name" : "零件分批订单id",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "f4be60f4-ee12-4f27-b5eb-be9048a3c15b",
          "LabelID" : "MomNotes",
          "ChildAssociations" : [ ],
          "ColumnID" : "c1cd2538-ea70-4c70-84b0-c358c68d0084",
          "Code" : "MomNotes",
          "Name" : "备注",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "72301662-ec9a-49bb-bfc1-072427d23c3a",
          "LabelID" : "MomDataState",
          "ChildAssociations" : [ ],
          "ColumnID" : "c3d34baf-dd4f-4619-9ae5-79902e1696c3",
          "Code" : "MomDataState",
          "Name" : "数据状态（0：有效 1：无效）",
          "MDataType" : "Boolean",
          "Length" : 1,
          "EnableRtrim" : true
        }, {
          "ID" : "79dedc53-388e-4cf3-8659-f5b077b3a466",
          "LabelID" : "MomCodeNumber",
          "ChildAssociations" : [ ],
          "ColumnID" : "88df8729-4885-4c0e-8897-b8bbfd8a006d",
          "Code" : "MomCodeNumber",
          "Name" : "编号",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "50e8d98a-2758-4807-930b-515eeeb9751a",
          "LabelID" : "MomComponentOrderId",
          "ChildAssociations" : [ ],
          "ColumnID" : "4e3af48f-5eb6-444f-b063-edb943da4f34",
          "Code" : "MomComponentOrderId",
          "Name" : "零件订单id",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "bfe28290-c7a0-42b4-b772-1f0215ec3430",
          "LabelID" : "MomCreateEdit",
          "ChildAssociations" : [ ],
          "ChildElements" : [ {
            "ID" : "d6a24d73-462b-4019-aa48-aff1bd397599",
            "LabelID" : "MomCreateEdit_CreatedBy",
            "I18nResourceInfoPrefix" : "",
            "ChildAssociations" : [ ],
            "ColumnID" : "70e9e1d3-fdaf-49a1-873f-4f24b1a0c814",
            "Code" : "MomCreateEdit_CreatedBy",
            "Name" : "创建人",
            "MDataType" : "String",
            "Length" : 256,
            "EnableRtrim" : true
          }, {
            "ID" : "947b9cf9-960d-48fb-805e-e30ab3053892",
            "LabelID" : "MomCreateEdit_CreatedOn",
            "I18nResourceInfoPrefix" : "",
            "ChildAssociations" : [ ],
            "ColumnID" : "f94bc2ff-7f4e-4a4c-ab19-268cf1364fe7",
            "Code" : "MomCreateEdit_CreatedOn",
            "Name" : "创建时间",
            "MDataType" : "DateTime",
            "EnableRtrim" : true
          }, {
            "ID" : "1b1c693c-b896-4ac0-b0a3-ec029b560378",
            "LabelID" : "MomCreateEdit_LastChangedBy",
            "I18nResourceInfoPrefix" : "",
            "ChildAssociations" : [ ],
            "ColumnID" : "1fd46353-2b18-4dc0-8fa8-a871a150ac93",
            "Code" : "MomCreateEdit_LastChangedBy",
            "Name" : "最后修改人",
            "MDataType" : "String",
            "Length" : 256,
            "EnableRtrim" : true
          }, {
            "ID" : "27765222-c044-4c4d-ba13-fd8103add937",
            "LabelID" : "MomCreateEdit_LastChangedOn",
            "I18nResourceInfoPrefix" : "",
            "ChildAssociations" : [ ],
            "ColumnID" : "ec0efc36-0e45-4124-9735-41b891218173",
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
            "1b1c693c-b896-4ac0-b0a3-ec029b560378" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
          }, {
            "947b9cf9-960d-48fb-805e-e30ab3053892" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
          }, {
            "27765222-c044-4c4d-ba13-fd8103add937" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
          }, {
            "d6a24d73-462b-4019-aa48-aff1bd397599" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
          } ]
        }, {
          "ID" : "e72d1229-4834-4216-b760-056f97bb1c92",
          "LabelID" : "MomXBKId",
          "ChildAssociations" : [ ],
          "ColumnID" : "9aa5b9ef-fbf7-4f0c-956a-a35db0f5cf43",
          "Code" : "MomXBKId",
          "Name" : "线边库ID",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "030b4a38-aa70-4d8b-978d-4c160a56d2f8",
          "LabelID" : "MomDrawing",
          "ChildAssociations" : [ ],
          "ColumnID" : "256376bc-995d-4244-8a0a-426f607739b3",
          "Code" : "MomDrawing",
          "Name" : "零件图号",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "4a898209-30dc-4fee-94dd-6d0ea6a79a9c",
          "LabelID" : "MomMaterial",
          "ChildAssociations" : [ ],
          "ColumnID" : "1843797f-40e8-4b6f-87db-982da762fe65",
          "Code" : "MomMaterial",
          "Name" : "材质",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "694f7a1f-3380-4daa-975f-407d3e90859e",
          "LabelID" : "MomSpecifications",
          "ChildAssociations" : [ ],
          "ColumnID" : "38756ab2-71b5-49f6-bcce-1f3e5ff1780e",
          "Code" : "MomSpecifications",
          "Name" : "规格",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "48fbd237-69ab-48f6-aedc-95c7c88d0c28",
          "LabelID" : "MomBuildType",
          "ChildAssociations" : [ ],
          "ColumnID" : "85a5b461-893d-4a3a-b770-3bff41a1af0a",
          "Code" : "MomBuildType",
          "Name" : "生成类型",
          "ObjectType" : "Enum",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true,
          "EnumIndexType" : 1,
          "ContainEnumValues" : [ {
            "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSCZXBZBG.DGMOMGLHQYSCZXBZBG.Back.DGMOMGLHQYSCZXBHBZ.DGMOMGLHQYSCZXBHBZMX.MomBuildType.0",
            "Index" : 0,
            "IsDefaultEnum" : true,
            "StringIndex" : "0",
            "Value" : "0",
            "Name" : "编制生成"
          }, {
            "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSCZXBZBG.DGMOMGLHQYSCZXBZBG.Back.DGMOMGLHQYSCZXBHBZ.DGMOMGLHQYSCZXBHBZMX.MomBuildType.1",
            "Index" : 1,
            "IsDefaultEnum" : false,
            "StringIndex" : "1",
            "Value" : "1",
            "Name" : "排料生成"
          }, {
            "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSCZXBZBG.DGMOMGLHQYSCZXBZBG.Back.DGMOMGLHQYSCZXBHBZ.DGMOMGLHQYSCZXBHBZMX.MomBuildType.2",
            "Index" : 2,
            "IsDefaultEnum" : false,
            "StringIndex" : "2",
            "Value" : "2",
            "Name" : "其它生成"
          } ]
        }, {
          "ID" : "aa25293f-77d6-4cf1-830c-92c8de39ad01",
          "LabelID" : "MomTaskStatus",
          "ChildAssociations" : [ ],
          "ColumnID" : "19dbda35-abce-4964-86bb-aa391f4639a4",
          "Code" : "MomTaskStatus",
          "Name" : "任务状态",
          "ObjectType" : "Enum",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true,
          "EnumIndexType" : 1,
          "ContainEnumValues" : [ {
            "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSCZXBZBG.DGMOMGLHQYSCZXBZBG.Back.DGMOMGLHQYSCZXBHBZ.DGMOMGLHQYSCZXBHBZMX.MomTaskStatus.0",
            "Index" : 0,
            "IsDefaultEnum" : true,
            "StringIndex" : "0",
            "Value" : "0",
            "Name" : "未完成"
          }, {
            "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSCZXBZBG.DGMOMGLHQYSCZXBZBG.Back.DGMOMGLHQYSCZXBHBZ.DGMOMGLHQYSCZXBHBZMX.MomTaskStatus.1",
            "Index" : 1,
            "IsDefaultEnum" : false,
            "StringIndex" : "1",
            "Value" : "1",
            "Name" : "已完成"
          } ]
        } ],
        "RefObjectName" : "441e2be7-2b16-4122-8304-26613e1aae28",
        "ObjectType" : 1,
        "LogicDeleteControlInfo" : {
          "EnableLogicDelete" : true,
          "LogicDeleteControlElementId" : "72301662-ec9a-49bb-bfc1-072427d23c3a"
        },
        "ColumnGenerateID" : {
          "ColumnParameters" : [ ],
          "ElementID" : "910abc82-e012-4cae-a0ef-9a39d0c97ee4",
          "GenerateType" : "Guid"
        },
        "BelongModelID" : "92b33341-8dda-4725-8227-d16eebd1fb0a",
        "Keys" : [ {
          "RefDataModelName" : "",
          "SourceElement" : "35eefcf3-1de0-4e40-833c-300c989085f4",
          "SourceElementDisplay" : "上级对象主键",
          "TargetElement" : "77d60fa3-c080-4f54-b477-df44ab5bfcab",
          "TargetElementDisplay" : "主键"
        } ],
        "ParentObjectID" : "79103a6d-4aea-4885-849b-1b7c31b6522c"
      } ],
      "RefObjectName" : "8a221c0d-8212-4f24-bfda-06df9c683f18",
      "LogicDeleteControlInfo" : {
        "EnableLogicDelete" : true,
        "LogicDeleteControlElementId" : "b72f6d4f-f3e9-4eb1-b81b-f01bae4a594a"
      },
      "ColumnGenerateID" : {
        "ColumnParameters" : [ ],
        "ElementID" : "77d60fa3-c080-4f54-b477-df44ab5bfcab",
        "GenerateType" : "Guid"
      },
      "BelongModelID" : "92b33341-8dda-4725-8227-d16eebd1fb0a"
    },
    "Variables" : {
      "ID" : "4004196a-0220-44f9-8ceb-d9229537ebfb",
      "Code" : "DGMOMGLHQYSCZXBHBZVariable",
      "Name" : "编号编制变量",
      "I18nResourceInfoPrefix" : ""
    },
    "ComponentAssemblyName" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSCZXBZBG.DGMOMGLHQYSCZXBZBG.Back"
  },
  "ExtendRule" : null,
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYSCZXBZBG/bo-dgmomglhqysczxbzbg-back/metadata/be",
  "ExtendProperty" : "{\"enableEntryBills\":false}",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}