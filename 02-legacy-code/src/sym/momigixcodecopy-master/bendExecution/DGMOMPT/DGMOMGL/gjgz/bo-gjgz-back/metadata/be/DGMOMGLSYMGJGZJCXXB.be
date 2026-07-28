{
  "Header" : {
    "Code" : "DGMOMGLSYMGJGZJCXXB",
    "Type" : "GSPBusinessEntity",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.gjgz.gjgz.Back",
    "CertId" : null,
    "Name" : "工具工装基础信息表",
    "FileName" : "DGMOMGLSYMGJGZJCXXB.be",
    "BizobjectID" : "f4b65009-e10c-f902-8b42-0e336d36c074",
    "Language" : null,
    "Extendable" : false,
    "ID" : "0e2ccb7f-31e7-4f8c-9ef2-36c1a809bd68",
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
      "ID" : "40144cd9-9572-4587-ad57-a726c6a20d7e",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.gjgz.gjgz.Back",
      "Code" : "DGMOMGLSYMGJGZJCXXB.be",
      "Name" : "DGMOMGLSYMGJGZJCXXB.be",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "f4b65009-e10c-f902-8b42-0e336d36c074"
    }
  } ],
  "Content" : {
    "ID" : "0e2ccb7f-31e7-4f8c-9ef2-36c1a809bd68",
    "Code" : "DGMOMGLSYMGJGZJCXXB",
    "Name" : "工具工装基础信息表",
    "GeneratingAssembly" : "Inspur.GS.DGMOMPT.DGMOMGL.gjgz.gjgz.Back",
    "IsUseNamespaceConfig" : true,
    "VersionControlInfo" : {
      "VersionControlElementId" : "7135789c-dcb8-4e10-a9a9-161581f10c3c"
    },
    "IsSimplifyGen" : true,
    "MainObject" : {
      "ID" : "c28fec20-c2c0-4879-8d91-d774040f5e7f",
      "Code" : "DGMOMGLSYMGJGZJCXXB",
      "Name" : "工具工装基础信息表",
      "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.gjgz.gjgz.Back.DGMOMGLSYMGJGZJCXXB.DGMOMGLSYMGJGZJCXXB",
      "ContainElements" : [ {
        "ID" : "7c89a493-a100-4a02-a1f2-12645d48cb29",
        "LabelID" : "ID",
        "ChildAssociations" : [ ],
        "ColumnID" : "ff4dd6a3-730d-4e08-a522-b1a0dc73d2e3",
        "Code" : "ID",
        "Name" : "主键",
        "MDataType" : "String",
        "Length" : 36,
        "IsRequire" : true,
        "EnableRtrim" : true
      }, {
        "ID" : "7135789c-dcb8-4e10-a9a9-161581f10c3c",
        "LabelID" : "Version",
        "ChildAssociations" : [ ],
        "ColumnID" : "ed431c65-8828-43cc-99f6-1f3114aae542",
        "Code" : "Version",
        "Name" : "版本",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "dd2ca3d3-438a-44c9-bf6d-bd3383c13093",
        "LabelID" : "MomMaterialCode",
        "ChildAssociations" : [ ],
        "ColumnID" : "9b1ebe78-a15d-4d6d-ac33-4139454f36cc",
        "Code" : "MomMaterialCode",
        "Name" : "物料编码/图号",
        "MDataType" : "String",
        "Length" : 100,
        "EnableRtrim" : true
      }, {
        "ID" : "4d9e7d08-412d-4b63-aad3-c848d3cf38fa",
        "LabelID" : "MomMaterialName",
        "ChildAssociations" : [ ],
        "ColumnID" : "81deb3de-9999-4b43-bc9f-7d46ef5b0030",
        "Code" : "MomMaterialName",
        "Name" : "物料名称",
        "MDataType" : "String",
        "Length" : 100,
        "EnableRtrim" : true
      }, {
        "ID" : "e528b403-ec3c-4272-8d66-7de7dd82ac67",
        "LabelID" : "MomMaterialType",
        "ChildAssociations" : [ ],
        "ColumnID" : "96e10509-121d-4991-8d3b-d0692c37b4e0",
        "Code" : "MomMaterialType",
        "Name" : "物料类型",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "2c7614b7-4404-4000-a2c5-4480602fa7fb",
        "LabelID" : "MomModelNumber",
        "ChildAssociations" : [ ],
        "ColumnID" : "e6c7f02a-e7cb-4a20-9f80-be768e96b64a",
        "Code" : "MomModelNumber",
        "Name" : "型号",
        "MDataType" : "String",
        "Length" : 100,
        "EnableRtrim" : true
      }, {
        "ID" : "ae5e7354-8c74-458e-9098-98c4d0971e16",
        "LabelID" : "MomSpecification",
        "ChildAssociations" : [ ],
        "ColumnID" : "cd010bbe-46d3-4e11-8295-c1d1132cfbdb",
        "Code" : "MomSpecification",
        "Name" : "规格",
        "MDataType" : "String",
        "Length" : 100,
        "EnableRtrim" : true
      }, {
        "ID" : "ec6e2e6e-a926-41af-89ad-ea167ad50f39",
        "LabelID" : "MomType",
        "ChildAssociations" : [ ],
        "ColumnID" : "2f768cad-0cec-4430-968e-9f09b342f689",
        "Code" : "MomType",
        "Name" : "分类",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "1d6b03be-e6d5-4e05-8990-dca4aee239ff",
        "LabelID" : "MomUnit",
        "ChildAssociations" : [ ],
        "ColumnID" : "ef16221d-2e7e-462c-9cde-3fded9be0d53",
        "Code" : "MomUnit",
        "Name" : "单位",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "572366ea-6a55-491a-96ca-92cab1771769",
        "LabelID" : "MomRemark",
        "ChildAssociations" : [ ],
        "ColumnID" : "476570a7-7bae-4a56-918b-c1ece5ec6c8d",
        "Code" : "MomRemark",
        "Name" : "备注",
        "MDataType" : "String",
        "Length" : 1000,
        "EnableRtrim" : true
      }, {
        "ID" : "1aff2805-0320-47ca-8011-d0ed0f06acab",
        "LabelID" : "MomDataState",
        "ChildAssociations" : [ ],
        "ColumnID" : "d0894e78-03f6-4f24-8d23-6986bd4a7965",
        "Code" : "MomDataState",
        "Name" : "数据状态（0：有效 1：无效）",
        "MDataType" : "Boolean",
        "Length" : 1,
        "EnableRtrim" : true
      }, {
        "ID" : "bc870918-1835-4941-ad2c-e267b9ab61d6",
        "LabelID" : "MomCreateEdit",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "93b6fe76-d5c2-4249-9340-7b2567d289c0",
          "LabelID" : "MomCreateEdit_CreatedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "3f958ea1-ed60-4ebf-ba03-0a021b0abaec",
          "Code" : "MomCreateEdit_CreatedBy",
          "Name" : "创建人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "644dce7a-de0c-46e7-9b57-7f8e51e8631d",
          "LabelID" : "MomCreateEdit_CreatedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "3bd2858c-de77-447a-8ae0-659903632322",
          "Code" : "MomCreateEdit_CreatedOn",
          "Name" : "创建时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "ccb513c1-5836-4cd7-a69d-a36d428c1838",
          "LabelID" : "MomCreateEdit_LastChangedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "cb5de47c-f461-4fe5-90ff-fdaf1705aeec",
          "Code" : "MomCreateEdit_LastChangedBy",
          "Name" : "最后修改人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "1538c578-9734-43ec-b465-b946fea787bc",
          "LabelID" : "MomCreateEdit_LastChangedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "391db7ee-3e35-4e9f-b00f-d48f40d52f31",
          "Code" : "MomCreateEdit_LastChangedOn",
          "Name" : "最后修改时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        } ],
        "Code" : "MomCreateEdit",
        "Name" : "更新信息",
        "MDataType" : "String",
        "Length" : 36,
        "IsUdt" : true,
        "EnableRtrim" : true,
        "UdtID" : "21a5a440-523f-4558-a432-7d71b5e19dfe",
        "UdtName" : "更新信息",
        "MappingRelation" : [ {
          "644dce7a-de0c-46e7-9b57-7f8e51e8631d" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
        }, {
          "1538c578-9734-43ec-b465-b946fea787bc" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
        }, {
          "ccb513c1-5836-4cd7-a69d-a36d428c1838" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
        }, {
          "93b6fe76-d5c2-4249-9340-7b2567d289c0" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
        } ]
      }, {
        "ID" : "3bcfe87e-2e5e-4b91-a59c-1b7fb9a656c8",
        "LabelID" : "MomTypeNew",
        "ChildAssociations" : [ ],
        "ColumnID" : "98068f17-b506-46eb-81c8-5c8308b5c1a5",
        "Code" : "MomTypeNew",
        "Name" : "类型（工具工装、劳保）",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.gjgz.gjgz.Back.DGMOMGLSYMGJGZJCXXB.DGMOMGLSYMGJGZJCXXB.MomTypeNew.0",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "0",
          "Value" : "0",
          "Name" : "工具工装"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.gjgz.gjgz.Back.DGMOMGLSYMGJGZJCXXB.DGMOMGLSYMGJGZJCXXB.MomTypeNew.1",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "1",
          "Value" : "1",
          "Name" : "劳保"
        } ]
      }, {
        "ID" : "d33bbd94-31b5-45a2-a99d-e23002e42747",
        "LabelID" : "MomWorkShopId",
        "ChildAssociations" : [ ],
        "ColumnID" : "5126266c-09f5-4f03-b31a-0f368def19fd",
        "Code" : "MomWorkShopId",
        "Name" : "车间信息",
        "MDataType" : "String",
        "Length" : 100,
        "EnableRtrim" : true
      } ],
      "RefObjectName" : "9ed20457-d2a9-45a0-b0c9-67f89a90c685",
      "LogicDeleteControlInfo" : {
        "EnableLogicDelete" : true,
        "LogicDeleteControlElementId" : "1aff2805-0320-47ca-8011-d0ed0f06acab"
      },
      "ColumnGenerateID" : {
        "ColumnParameters" : [ ],
        "ElementID" : "7c89a493-a100-4a02-a1f2-12645d48cb29",
        "GenerateType" : "Guid"
      },
      "BelongModelID" : "0e2ccb7f-31e7-4f8c-9ef2-36c1a809bd68"
    },
    "Variables" : {
      "ID" : "bb1ee43e-d1bc-4467-a549-9979c9b702ff",
      "Code" : "DGMOMGLSYMGJGZJCXXBVariable",
      "Name" : "工具工装基础信息表变量",
      "I18nResourceInfoPrefix" : ""
    },
    "ComponentAssemblyName" : "Inspur.GS.DGMOMPT.DGMOMGL.gjgz.gjgz.Back"
  },
  "ExtendRule" : null,
  "RelativePath" : "DGMOMPT/DGMOMGL/gjgz/bo-gjgz-back/metadata/be",
  "ExtendProperty" : "{\"enableEntryBills\":false}",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}