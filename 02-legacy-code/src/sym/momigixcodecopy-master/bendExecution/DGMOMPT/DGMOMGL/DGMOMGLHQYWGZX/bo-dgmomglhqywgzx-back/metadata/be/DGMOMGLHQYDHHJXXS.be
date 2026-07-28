{
  "Header" : {
    "Code" : "DGMOMGLHQYDHHJXXS",
    "Type" : "GSPBusinessEntity",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back",
    "CertId" : null,
    "Name" : "固定焊绩效系数",
    "FileName" : "DGMOMGLHQYDHHJXXS.be",
    "BizobjectID" : "b8480bfb-4ebb-acd3-87e3-547a1fcb44de",
    "Language" : null,
    "Extendable" : false,
    "ID" : "62af0689-28ba-4f35-8911-3520d26651b5",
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
      "ID" : "41186760-e49c-400c-952b-4dc0073f8995",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back",
      "Code" : "DGMOMGLHQYDHHJXXS.be",
      "Name" : "DGMOMGLHQYDHHJXXS.be",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "b8480bfb-4ebb-acd3-87e3-547a1fcb44de"
    }
  } ],
  "Content" : {
    "ID" : "62af0689-28ba-4f35-8911-3520d26651b5",
    "Code" : "DGMOMGLHQYDHHJXXS",
    "Name" : "固定焊绩效系数",
    "GeneratingAssembly" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back",
    "IsUseNamespaceConfig" : true,
    "VersionControlInfo" : {
      "VersionControlElementId" : "8c630593-d4df-46f7-a3b4-74382b014d2f"
    },
    "IsSimplifyGen" : true,
    "MainObject" : {
      "ID" : "3d441b56-aacb-4e2f-8b74-b0be97986eb2",
      "Code" : "DGMOMGLHQYDHHJXXS",
      "Name" : "固定焊绩效系数",
      "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLHQYDHHJXXS.DGMOMGLHQYDHHJXXS",
      "ContainElements" : [ {
        "ID" : "15c992c1-d760-49ee-8f4e-570ce805627c",
        "LabelID" : "ID",
        "ChildAssociations" : [ ],
        "ColumnID" : "dc1ce6f8-f292-4196-849f-1264df184ca9",
        "Code" : "ID",
        "Name" : "主键",
        "MDataType" : "String",
        "Length" : 36,
        "IsRequire" : true,
        "EnableRtrim" : true
      }, {
        "ID" : "8c630593-d4df-46f7-a3b4-74382b014d2f",
        "LabelID" : "Version",
        "ChildAssociations" : [ ],
        "ColumnID" : "ebc5aa18-7da0-47b1-aa6e-3ae065e5d261",
        "Code" : "Version",
        "Name" : "版本",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "160a4148-8cf1-4a91-a291-37faf9b8da16",
        "LabelID" : "ExternalDiameter",
        "ChildAssociations" : [ ],
        "ColumnID" : "ff16830d-784e-4b8e-89d5-c9ef4a841f95",
        "Code" : "ExternalDiameter",
        "Name" : "外径",
        "MDataType" : "Decimal",
        "Length" : 18,
        "Precision" : 2,
        "EnableRtrim" : true
      }, {
        "ID" : "621ac1ec-38a1-42b2-9ba6-5db3feb67b83",
        "LabelID" : "WallThickness",
        "ChildAssociations" : [ ],
        "ColumnID" : "f0c5d472-3e03-4df8-97a8-b11d64e32d13",
        "Code" : "WallThickness",
        "Name" : "壁厚",
        "MDataType" : "Decimal",
        "Length" : 18,
        "Precision" : 2,
        "EnableRtrim" : true
      }, {
        "ID" : "72a434b9-6003-4cf9-aff0-458e64913cc9",
        "LabelID" : "Rounding",
        "ChildAssociations" : [ ],
        "ColumnID" : "02b400c3-3730-42e3-b6c5-6bac6e68da37",
        "Code" : "Rounding",
        "Name" : "取整",
        "MDataType" : "Decimal",
        "Length" : 18,
        "Precision" : 2,
        "EnableRtrim" : true
      }, {
        "ID" : "e8282244-0114-4da2-9526-e480e5ed9b63",
        "LabelID" : "MomCreateEdit",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "8a8e955d-267c-48bf-924c-f2cadffd3005",
          "LabelID" : "MomCreateEdit_CreatedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "01b97e18-8902-460d-b0e2-7e7988e9c530",
          "Code" : "MomCreateEdit_CreatedBy",
          "Name" : "创建人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "cf2e0f58-dc38-40c4-a1db-430b518e979f",
          "LabelID" : "MomCreateEdit_CreatedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "f7d73d97-2458-4d26-9b0d-df9a424b89e9",
          "Code" : "MomCreateEdit_CreatedOn",
          "Name" : "创建时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "98fd859e-27d5-4c28-bcef-ba60a2c5bc93",
          "LabelID" : "MomCreateEdit_LastChangedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "981994da-4ff0-4a1f-a9c4-35d83c66def0",
          "Code" : "MomCreateEdit_LastChangedBy",
          "Name" : "最后修改人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "feff202f-8251-4d85-ae37-50f47b857728",
          "LabelID" : "MomCreateEdit_LastChangedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "5b14eb25-7762-4a1c-8cbd-906e242bb938",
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
          "98fd859e-27d5-4c28-bcef-ba60a2c5bc93" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
        }, {
          "feff202f-8251-4d85-ae37-50f47b857728" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
        }, {
          "cf2e0f58-dc38-40c4-a1db-430b518e979f" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
        }, {
          "8a8e955d-267c-48bf-924c-f2cadffd3005" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
        } ]
      }, {
        "ID" : "2dd0b01c-c32a-4b98-9f49-98d54edf56cb",
        "LabelID" : "MomDataState",
        "ChildAssociations" : [ ],
        "ColumnID" : "bfb3dc0b-2253-4288-bc3d-a8a03066e760",
        "Code" : "MomDataState",
        "Name" : "数据状态(0:有效，1:无效)",
        "MDataType" : "Boolean",
        "Length" : 1,
        "EnableRtrim" : true
      } ],
      "RefObjectName" : "4ee7f2f4-0879-4ad2-a200-86ddacfd73e5",
      "LogicDeleteControlInfo" : {
        "EnableLogicDelete" : true,
        "LogicDeleteControlElementId" : "2dd0b01c-c32a-4b98-9f49-98d54edf56cb"
      },
      "ColumnGenerateID" : {
        "ColumnParameters" : [ ],
        "ElementID" : "15c992c1-d760-49ee-8f4e-570ce805627c",
        "GenerateType" : "Guid"
      },
      "ContainConstraints" : [ {
        "ID" : "30d2425e-872e-4069-b6a3-3ec27d9b98b7",
        "Code" : "gdhxs1",
        "Name" : "固定焊绩效系数",
        "ConstraintMessage" : "同一行外径,壁厚,取整不能重复!",
        "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLHQYDHHJXXS.DGMOMGLHQYDHHJXXS.gdhxs1",
        "ElementList" : [ {
          "ID" : "160a4148-8cf1-4a91-a291-37faf9b8da16",
          "LabelID" : "ExternalDiameter",
          "ChildAssociations" : [ ],
          "ColumnID" : "ff16830d-784e-4b8e-89d5-c9ef4a841f95",
          "Code" : "ExternalDiameter",
          "Name" : "外径",
          "MDataType" : "Decimal",
          "Length" : 18,
          "Precision" : 2,
          "EnableRtrim" : true
        }, {
          "ID" : "621ac1ec-38a1-42b2-9ba6-5db3feb67b83",
          "LabelID" : "WallThickness",
          "ChildAssociations" : [ ],
          "ColumnID" : "f0c5d472-3e03-4df8-97a8-b11d64e32d13",
          "Code" : "WallThickness",
          "Name" : "壁厚",
          "MDataType" : "Decimal",
          "Length" : 18,
          "Precision" : 2,
          "EnableRtrim" : true
        }, {
          "ID" : "72a434b9-6003-4cf9-aff0-458e64913cc9",
          "LabelID" : "Rounding",
          "ChildAssociations" : [ ],
          "ColumnID" : "02b400c3-3730-42e3-b6c5-6bac6e68da37",
          "Code" : "Rounding",
          "Name" : "取整",
          "MDataType" : "Decimal",
          "Length" : 18,
          "Precision" : 2,
          "EnableRtrim" : true
        }, {
          "ID" : "2dd0b01c-c32a-4b98-9f49-98d54edf56cb",
          "LabelID" : "MomDataState",
          "ChildAssociations" : [ ],
          "ColumnID" : "bfb3dc0b-2253-4288-bc3d-a8a03066e760",
          "Code" : "MomDataState",
          "Name" : "数据状态(0:有效，1:无效)",
          "MDataType" : "Boolean",
          "Length" : 1,
          "EnableRtrim" : true
        } ]
      } ],
      "BelongModelID" : "62af0689-28ba-4f35-8911-3520d26651b5"
    },
    "Variables" : {
      "ID" : "0e605cea-d73a-4700-8be5-a6f6d551ac17",
      "Code" : "DGMOMGLHQYDHHJXXSVariable",
      "Name" : "固定焊绩效系数变量",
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