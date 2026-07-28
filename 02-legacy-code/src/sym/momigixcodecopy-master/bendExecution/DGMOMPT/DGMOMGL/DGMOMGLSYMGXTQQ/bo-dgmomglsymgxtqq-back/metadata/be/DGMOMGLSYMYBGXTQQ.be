{
  "Header" : {
    "Code" : "DGMOMGLSYMYBGXTQQ",
    "Type" : "GSPBusinessEntity",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMGXTQQ.DGMOMGLSYMGXTQQ.Back",
    "CertId" : null,
    "Name" : "油包工序提前期",
    "FileName" : "DGMOMGLSYMYBGXTQQ.be",
    "BizobjectID" : "67ea7515-dd9d-6934-9d9f-fa30c4fa4694",
    "Language" : null,
    "Extendable" : false,
    "ID" : "ee246a3b-1434-4e6e-8643-1bec0e88dece",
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
      "ID" : "9e1a6adb-43a7-4ff2-9d41-10945a234985",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMGXTQQ.DGMOMGLSYMGXTQQ.Back",
      "Code" : "DGMOMGLSYMYBGXTQQ.be",
      "Name" : "DGMOMGLSYMYBGXTQQ.be",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "67ea7515-dd9d-6934-9d9f-fa30c4fa4694"
    }
  } ],
  "Content" : {
    "ID" : "ee246a3b-1434-4e6e-8643-1bec0e88dece",
    "Code" : "DGMOMGLSYMYBGXTQQ",
    "Name" : "油包工序提前期",
    "GeneratingAssembly" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMGXTQQ.DGMOMGLSYMGXTQQ.Back",
    "IsUseNamespaceConfig" : true,
    "VersionControlInfo" : {
      "VersionControlElementId" : "f6720e29-3e40-4c2e-814d-856bf73272ff"
    },
    "IsSimplifyGen" : true,
    "MainObject" : {
      "ID" : "79d7a4ff-163a-4911-9cb2-f73bafe30814",
      "Code" : "DGMOMGLSYMYBGXTQQ",
      "Name" : "油包工序提前期",
      "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMGXTQQ.DGMOMGLSYMGXTQQ.Back.DGMOMGLSYMYBGXTQQ.DGMOMGLSYMYBGXTQQ",
      "ContainElements" : [ {
        "ID" : "e4a5ecb9-16e5-46b4-b9f4-8237fdc983b3",
        "LabelID" : "ID",
        "ChildAssociations" : [ ],
        "ColumnID" : "a4442caf-40df-4fea-94f3-c2513fc78004",
        "Code" : "ID",
        "Name" : "主键",
        "MDataType" : "String",
        "Length" : 36,
        "IsRequire" : true,
        "EnableRtrim" : true
      }, {
        "ID" : "f6720e29-3e40-4c2e-814d-856bf73272ff",
        "LabelID" : "Version",
        "ChildAssociations" : [ ],
        "ColumnID" : "6a8108f5-2844-462d-8c2b-26c478cca43b",
        "Code" : "Version",
        "Name" : "版本",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "cfe916a3-03dc-43cb-9d38-abe980db214e",
        "LabelID" : "MomMaterialnew",
        "ChildAssociations" : [ ],
        "ColumnID" : "a3117cf2-488d-43c4-ac0a-1e863f5b8e61",
        "Code" : "MomMaterialnew",
        "Name" : "材质",
        "MDataType" : "String",
        "Length" : 3600,
        "EnableRtrim" : true
      }, {
        "ID" : "8623278c-66b5-4922-badf-6792cba43184",
        "LabelID" : "MomUpperLimitWallThickness",
        "ChildAssociations" : [ ],
        "ColumnID" : "b47dc3c1-fd69-4d1b-9b37-569d758d8ce2",
        "Code" : "MomUpperLimitWallThickness",
        "Name" : "壁厚上限值",
        "MDataType" : "Decimal",
        "Length" : 18,
        "Precision" : 2,
        "EnableRtrim" : true
      }, {
        "ID" : "c8b1e835-8915-4409-8e85-2048c978a1b6",
        "LabelID" : "MomLowerLimitWallThickness",
        "ChildAssociations" : [ ],
        "ColumnID" : "9531beea-77d1-48b4-99c0-b2511650358c",
        "Code" : "MomLowerLimitWallThickness",
        "Name" : "壁厚下限值",
        "MDataType" : "Decimal",
        "Length" : 18,
        "Precision" : 2,
        "EnableRtrim" : true
      }, {
        "ID" : "554119d3-c8c6-42bf-b079-f8b3e8a622fb",
        "LabelID" : "MomUpperLimitOperator",
        "ChildAssociations" : [ ],
        "ColumnID" : "fb5317fd-5ddd-429e-b846-34f11266d928",
        "Code" : "MomUpperLimitOperator",
        "Name" : "壁厚上限值比较符",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMGXTQQ.DGMOMGLSYMGXTQQ.Back.DGMOMGLSYMYBGXTQQ.DGMOMGLSYMYBGXTQQ.MomUpperLimitOperator.0",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "0",
          "Value" : "0",
          "Name" : "<"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMGXTQQ.DGMOMGLSYMGXTQQ.Back.DGMOMGLSYMYBGXTQQ.DGMOMGLSYMYBGXTQQ.MomUpperLimitOperator.1",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "1",
          "Value" : "1",
          "Name" : "≤"
        } ]
      }, {
        "ID" : "c6afca39-53c1-4028-bf47-16277fb1d857",
        "LabelID" : "MomLowerLimitOperator",
        "ChildAssociations" : [ ],
        "ColumnID" : "0d87e62c-f6ee-4f7a-b42d-0be79b61234b",
        "Code" : "MomLowerLimitOperator",
        "Name" : "壁厚下限值比较符",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMGXTQQ.DGMOMGLSYMGXTQQ.Back.DGMOMGLSYMYBGXTQQ.DGMOMGLSYMYBGXTQQ.MomLowerLimitOperator.0",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "0",
          "Value" : "0",
          "Name" : ">"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMGXTQQ.DGMOMGLSYMGXTQQ.Back.DGMOMGLSYMYBGXTQQ.DGMOMGLSYMYBGXTQQ.MomLowerLimitOperator.1",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "1",
          "Value" : "1",
          "Name" : "≥"
        } ]
      }, {
        "ID" : "577267aa-2dc6-4f57-8f79-49114656d1ea",
        "LabelID" : "MomLeadTime",
        "ChildAssociations" : [ ],
        "ColumnID" : "b44d0b54-416e-4b38-bc9e-7f106e481b93",
        "Code" : "MomLeadTime",
        "Name" : "提前期(h)",
        "MDataType" : "Integer",
        "EnableRtrim" : true
      }, {
        "ID" : "0cd0acb6-4bc4-4ccd-96da-05a6661eda26",
        "LabelID" : "MomCreateEdit",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "5a99a96e-b9c2-4ba8-9c93-24407a163218",
          "LabelID" : "MomCreateEdit_CreatedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "d884e9a5-358d-4a55-970a-52247dca9754",
          "Code" : "MomCreateEdit_CreatedBy",
          "Name" : "创建人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "cfa9d14b-44a5-4489-b6bf-008dd68c6f9d",
          "LabelID" : "MomCreateEdit_CreatedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "9c3d15ff-5c08-4cd5-a769-cd9baf5d0dad",
          "Code" : "MomCreateEdit_CreatedOn",
          "Name" : "创建时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "4b16e6eb-357d-4eb9-aaad-5319c8087e29",
          "LabelID" : "MomCreateEdit_LastChangedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "f3d70b94-ecc4-49f1-bb44-d91b50791836",
          "Code" : "MomCreateEdit_LastChangedBy",
          "Name" : "最后修改人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "ae4a9e97-b3e9-492d-8647-db011e993e66",
          "LabelID" : "MomCreateEdit_LastChangedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "86378479-16e8-4ebe-9ff3-62093e7a2f70",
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
          "4b16e6eb-357d-4eb9-aaad-5319c8087e29" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
        }, {
          "ae4a9e97-b3e9-492d-8647-db011e993e66" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
        }, {
          "5a99a96e-b9c2-4ba8-9c93-24407a163218" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
        }, {
          "cfa9d14b-44a5-4489-b6bf-008dd68c6f9d" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
        } ]
      }, {
        "ID" : "c987796b-69b3-4e1e-941e-85dacb968a49",
        "LabelID" : "MomDataState",
        "ChildAssociations" : [ ],
        "ColumnID" : "b0ce6891-b694-4fc1-832b-8099960e8c0f",
        "Code" : "MomDataState",
        "Name" : "数据状态(0:有效，1:无效)",
        "MDataType" : "Boolean",
        "Length" : 1,
        "EnableRtrim" : true
      } ],
      "RefObjectName" : "2c1c43f8-ed80-451b-acd4-36fd14b3b64b",
      "LogicDeleteControlInfo" : {
        "EnableLogicDelete" : true,
        "LogicDeleteControlElementId" : "c987796b-69b3-4e1e-941e-85dacb968a49"
      },
      "ColumnGenerateID" : {
        "ColumnParameters" : [ ],
        "ElementID" : "e4a5ecb9-16e5-46b4-b9f4-8237fdc983b3",
        "GenerateType" : "Guid"
      },
      "BelongModelID" : "ee246a3b-1434-4e6e-8643-1bec0e88dece"
    },
    "Variables" : {
      "ID" : "225934c1-4075-4290-a05d-c8c8d2ac76fb",
      "Code" : "DGMOMGLSYMYBGXTQQVariable",
      "Name" : "油包工序提前期变量",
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