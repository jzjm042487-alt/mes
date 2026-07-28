{
  "Header" : {
    "Code" : "DGMOMGLSYMGJGZKCMXB",
    "Type" : "GSPBusinessEntity",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.gjgz.gjgz.Back",
    "CertId" : null,
    "Name" : "工具工装库存明细表",
    "FileName" : "DGMOMGLSYMGJGZKCMXB.be",
    "BizobjectID" : "92125331-279e-9490-a9e7-3fbe92c72eed",
    "Language" : null,
    "Extendable" : false,
    "NameLanguage" : {
      "zh-CHS" : "工具工装库存明细表",
      "en" : "",
      "zh-CHT" : ""
    },
    "ID" : "2f16ea57-24cd-466d-8dc7-e2ad19163325",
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
      "ID" : "e9167d48-135e-4760-b2f3-5e7963997dc5",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.gjgz.gjgz.Back",
      "Code" : "DGMOMGLSYMGJGZKCMXB.be",
      "Name" : "DGMOMGLSYMGJGZKCMXB.be",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "92125331-279e-9490-a9e7-3fbe92c72eed"
    }
  } ],
  "Content" : {
    "ID" : "2f16ea57-24cd-466d-8dc7-e2ad19163325",
    "Code" : "DGMOMGLSYMGJGZKCMXB",
    "Name" : "工具工装库存明细表",
    "GeneratingAssembly" : "Inspur.GS.DGMOMPT.DGMOMGL.gjgz.gjgz.Back",
    "JavaGeneratingAssembly" : "com.inspur.gs.dgmompt.dgmomgl.gjgz.gjgz.back",
    "IsUseNamespaceConfig" : true,
    "IsSimplifyGen" : true,
    "MainObject" : {
      "ID" : "96276103-0612-4c55-ab22-c8da4786f773",
      "Code" : "DGMOMGLSYMGJGZKCMXB",
      "Name" : "工具工装库存明细表",
      "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.gjgz.gjgz.Back.DGMOMGLSYMGJGZKCMXB.DGMOMGLSYMGJGZKCMXB",
      "ContainElements" : [ {
        "ID" : "2d7e7296-bdb5-4bab-a004-bf7bf7ba9888",
        "LabelID" : "ID",
        "ChildAssociations" : [ ],
        "ColumnID" : "bb3665af-376b-47b9-a803-9cab1270298c",
        "Code" : "ID",
        "Name" : "ID",
        "MDataType" : "String",
        "Length" : 36,
        "IsRequire" : true,
        "EnableRtrim" : true
      }, {
        "ID" : "b1bb3ad6-f212-47c7-8948-adccb9907cbb",
        "LabelID" : "ParentID",
        "ChildAssociations" : [ ],
        "ColumnID" : "0fa06ab9-4883-45c7-ad46-b9227979cba1",
        "Code" : "ParentID",
        "Name" : "上级对象主键",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "3328f47d-ead8-4917-a4f9-a7f5443fe880",
        "LabelID" : "MomDataState",
        "ChildAssociations" : [ ],
        "ColumnID" : "d397e8b1-bf04-4d36-8186-8ce8fa8b2bf4",
        "Code" : "MomDataState",
        "Name" : "数据状态(0:有效，1:无效)",
        "MDataType" : "Boolean",
        "Length" : 1,
        "EnableRtrim" : true
      }, {
        "ID" : "3a1553f5-4f37-40bf-ad9f-0b2b6ecce62f",
        "LabelID" : "MomUniqueNumber",
        "ChildAssociations" : [ ],
        "ColumnID" : "688d4251-db7a-4b32-84a6-7e0409b79474",
        "Code" : "MomUniqueNumber",
        "Name" : "唯一编号",
        "MDataType" : "String",
        "Length" : 100,
        "EnableRtrim" : true
      }, {
        "ID" : "e1c6cc7b-1424-4143-a29a-928517d84b04",
        "LabelID" : "MomNumber",
        "ChildAssociations" : [ ],
        "ColumnID" : "12a92a64-444d-4426-af34-46e7f08a13e4",
        "Code" : "MomNumber",
        "Name" : "数量",
        "MDataType" : "Decimal",
        "Length" : 18,
        "Precision" : 2,
        "EnableRtrim" : true
      }, {
        "ID" : "91444516-3a45-4b0f-b56d-2352146562f0",
        "LabelID" : "MomCreateEdit",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "e1d257a3-a4e1-4869-bb88-930b701e7bca",
          "LabelID" : "MomCreateEdit_CreatedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "3a45f34d-1b74-494e-845a-d20635e1970d",
          "Code" : "MomCreateEdit_CreatedBy",
          "Name" : "创建人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "7f008886-7922-47e1-af88-efa874045366",
          "LabelID" : "MomCreateEdit_CreatedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "e1fc7c96-dac1-41b8-9cb2-c1d2b806b4f4",
          "Code" : "MomCreateEdit_CreatedOn",
          "Name" : "创建时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "13343578-789a-494c-9d11-70011ea932d8",
          "LabelID" : "MomCreateEdit_LastChangedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "1d64b319-d5e4-47df-8f00-220e92d8b1c6",
          "Code" : "MomCreateEdit_LastChangedBy",
          "Name" : "最后修改人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "52c44e61-9192-4e0d-a366-03859f1110cc",
          "LabelID" : "MomCreateEdit_LastChangedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "f010d1f0-7fd6-489e-9f6b-a5207e40f760",
          "Code" : "MomCreateEdit_LastChangedOn",
          "Name" : "最后修改时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "2d39601d-e43c-47d2-b54b-3083563c8f96",
          "LabelID" : "MomCreateEdit_CreatedById",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "ba0941ce-78d5-4197-8ea2-6cec762b7b48",
          "Code" : "MomCreateEdit_CreatedById",
          "Name" : "创建人ID",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "5a5ebdb8-f8e2-44e2-95a8-17c392549755",
          "LabelID" : "MomCreateEdit_LastChangedById",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "4448775e-3284-47d1-be56-6d79001e5027",
          "Code" : "MomCreateEdit_LastChangedById",
          "Name" : "最后修改人ID",
          "MDataType" : "String",
          "Length" : 36,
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
          "52c44e61-9192-4e0d-a366-03859f1110cc" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
        }, {
          "13343578-789a-494c-9d11-70011ea932d8" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
        }, {
          "5a5ebdb8-f8e2-44e2-95a8-17c392549755" : "5001a33f-bc80-478d-a669-a4728588686c"
        }, {
          "7f008886-7922-47e1-af88-efa874045366" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
        }, {
          "2d39601d-e43c-47d2-b54b-3083563c8f96" : "cd3da972-a671-4a90-82ba-273972ffa1ab"
        }, {
          "e1d257a3-a4e1-4869-bb88-930b701e7bca" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
        } ]
      }, {
        "ID" : "f18a627d-d193-423a-8350-28e6cd259599",
        "LabelID" : "MomLendingStatus",
        "ChildAssociations" : [ ],
        "ColumnID" : "ee9d7542-6e18-4bff-ac6c-3d709adf6ab1",
        "Code" : "MomLendingStatus",
        "Name" : "借出状态",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.gjgz.gjgz.Back.DGMOMGLSYMGJGZKCMXB.DGMOMGLSYMGJGZKCMXB.MomLendingStatus.0",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "0",
          "Value" : "0",
          "Name" : "已借出"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.gjgz.gjgz.Back.DGMOMGLSYMGJGZKCMXB.DGMOMGLSYMGJGZKCMXB.MomLendingStatus.1",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "1",
          "Value" : "1",
          "Name" : "待借出"
        } ]
      }, {
        "ID" : "38f9506d-286d-4271-a2e2-4da71084fdb0",
        "LabelID" : "MomIsScrapped",
        "ChildAssociations" : [ ],
        "ColumnID" : "eba3dcea-0c33-4dcf-a892-04233964dbb1",
        "Code" : "MomIsScrapped",
        "Name" : "是否报废",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.gjgz.gjgz.Back.DGMOMGLSYMGJGZKCMXB.DGMOMGLSYMGJGZKCMXB.MomIsScrapped.0",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "0",
          "Value" : "0",
          "Name" : "否"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.gjgz.gjgz.Back.DGMOMGLSYMGJGZKCMXB.DGMOMGLSYMGJGZKCMXB.MomIsScrapped.1",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "1",
          "Value" : "1",
          "Name" : "是"
        } ]
      }, {
        "ID" : "55b680ac-5b8d-4f9d-a2eb-b96116b0056c",
        "LabelID" : "MomCrkMxId",
        "ChildAssociations" : [ ],
        "ColumnID" : "1a114774-9432-4f2c-a8f3-6b9dbbaba71c",
        "Code" : "MomCrkMxId",
        "Name" : "发放记录的出入库明细Id",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "c49ca21a-b2a1-49fa-a1ba-1169e3dddcc7",
        "LabelID" : "VerificationDate",
        "ChildAssociations" : [ ],
        "ColumnID" : "1f6fe4e8-3564-4963-9645-1315e0b93b5a",
        "Code" : "VerificationDate",
        "Name" : "检定日期",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "825e59cc-ae34-466e-9d01-c5e4479ff08d",
        "LabelID" : "ValidityPeriod",
        "ChildAssociations" : [ ],
        "ColumnID" : "757f2c76-9e5c-4bf2-a043-048ba93df02e",
        "Code" : "ValidityPeriod",
        "Name" : "有效期",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "4469a125-acc4-40f0-9261-d0bd6ab55263",
        "LabelID" : "MomNotes",
        "ChildAssociations" : [ ],
        "ColumnID" : "d6d172fd-8945-41a1-a6e4-9cd6b715ab01",
        "Code" : "MomNotes",
        "Name" : "备注",
        "MDataType" : "String",
        "Length" : 500,
        "EnableRtrim" : true
      }, {
        "ID" : "6757d4b3-555d-473c-94d7-58c1591e1dd1",
        "LabelID" : "IsSentForInspection",
        "ChildAssociations" : [ ],
        "ColumnID" : "8b5eb9a7-f5f1-4bf3-ae85-7a2fafa30ad0",
        "Code" : "IsSentForInspection",
        "Name" : "是否已送检",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.gjgz.gjgz.Back.DGMOMGLSYMGJGZKCMXB.DGMOMGLSYMGJGZKCMXB.IsSentForInspection.0",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "0",
          "Value" : "0",
          "Name" : "未送检"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.gjgz.gjgz.Back.DGMOMGLSYMGJGZKCMXB.DGMOMGLSYMGJGZKCMXB.IsSentForInspection.1",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "1",
          "Value" : "1",
          "Name" : "已送检"
        } ]
      } ],
      "RefObjectName" : "d36a0307-0a99-4933-9990-722b8bc5af03",
      "LogicDeleteControlInfo" : {
        "EnableLogicDelete" : true,
        "LogicDeleteControlElementId" : "3328f47d-ead8-4917-a4f9-a7f5443fe880"
      },
      "ColumnGenerateID" : {
        "ColumnParameters" : [ ],
        "ElementID" : "2d7e7296-bdb5-4bab-a004-bf7bf7ba9888",
        "GenerateType" : ""
      },
      "BelongModelID" : "2f16ea57-24cd-466d-8dc7-e2ad19163325"
    },
    "Variables" : {
      "ID" : "b721e8fd-c4b5-4afa-bee3-b015805187d5",
      "Code" : "DGMOMGLSYMGJGZKCMXBVariable",
      "Name" : "工具工装库存明细表变量",
      "I18nResourceInfoPrefix" : ""
    },
    "ComponentAssemblyName" : "Inspur.GS.DGMOMPT.DGMOMGL.gjgz.gjgz.Back"
  },
  "ExtendRule" : null,
  "RelativePath" : "DGMOMPT/DGMOMGL/gjgz/bo-gjgz-back/metadata/be",
  "ExtendProperty" : "",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}