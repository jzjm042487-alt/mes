{
  "Header" : {
    "Code" : "DGMOMGLSYMPLGXXXJLB",
    "Type" : "GSPBusinessEntity",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back",
    "CertId" : null,
    "Name" : "排料工序信息记录表",
    "FileName" : "DGMOMGLSYMPLGXXXJLB.be",
    "BizobjectID" : "b8480bfb-4ebb-acd3-87e3-547a1fcb44de",
    "Language" : null,
    "Extendable" : false,
    "ID" : "0b9e47f3-b574-426e-ac90-53f0862890fd",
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
      "ID" : "cd2a86c3-b1ed-4ef9-b9cd-582add40b51f",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back",
      "Code" : "DGMOMGLSYMPLGXXXJLB.be",
      "Name" : "DGMOMGLSYMPLGXXXJLB.be",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "b8480bfb-4ebb-acd3-87e3-547a1fcb44de"
    }
  } ],
  "Content" : {
    "ID" : "0b9e47f3-b574-426e-ac90-53f0862890fd",
    "Code" : "DGMOMGLSYMPLGXXXJLB",
    "Name" : "排料工序信息记录表",
    "GeneratingAssembly" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back",
    "IsUseNamespaceConfig" : true,
    "VersionControlInfo" : {
      "VersionControlElementId" : "5408de4a-1ca7-4229-9322-153410910eef"
    },
    "IsSimplifyGen" : true,
    "MainObject" : {
      "ID" : "a7d3874a-9834-47d3-b935-fbabea2b7012",
      "Code" : "DGMOMGLSYMPLGXXXJLB",
      "Name" : "排料工序信息记录表",
      "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMPLGXXXJLB.DGMOMGLSYMPLGXXXJLB",
      "ContainElements" : [ {
        "ID" : "2943f8d9-3a10-45a7-b758-ae995f808e60",
        "LabelID" : "ID",
        "ChildAssociations" : [ ],
        "ColumnID" : "d1c25064-55bf-4083-8eaa-6801aebcbf60",
        "Code" : "ID",
        "Name" : "主键",
        "MDataType" : "String",
        "Length" : 36,
        "IsRequire" : true,
        "EnableRtrim" : true
      }, {
        "ID" : "5408de4a-1ca7-4229-9322-153410910eef",
        "LabelID" : "Version",
        "ChildAssociations" : [ ],
        "ColumnID" : "877431ca-d96a-45d1-9460-58ec287e43ad",
        "Code" : "Version",
        "Name" : "版本",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "4c9b382f-3032-463d-bda3-0e77bade867d",
        "LabelID" : "MomCreateEdit",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "1128da2c-395f-4ec7-98c2-e15b34877cd5",
          "LabelID" : "MomCreateEdit_CreatedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "43dca11b-06cc-4942-be3d-7b97f0832f1d",
          "Code" : "MomCreateEdit_CreatedBy",
          "Name" : "创建人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "219247dd-d853-4d50-9210-eca9077aec7e",
          "LabelID" : "MomCreateEdit_CreatedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "dee8fd89-e7a7-4ce9-aca8-8c8afcbd9e2c",
          "Code" : "MomCreateEdit_CreatedOn",
          "Name" : "创建时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "e9904e41-f760-416f-a34c-2a7cf3836ade",
          "LabelID" : "MomCreateEdit_LastChangedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "7534e601-59c4-4f57-a33c-c0ffef2e833a",
          "Code" : "MomCreateEdit_LastChangedBy",
          "Name" : "最后修改人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "39c2a6fa-8cac-400f-a728-6d322cc6b154",
          "LabelID" : "MomCreateEdit_LastChangedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "81a1975c-705f-4c53-937f-959420d63b52",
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
          "39c2a6fa-8cac-400f-a728-6d322cc6b154" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
        }, {
          "219247dd-d853-4d50-9210-eca9077aec7e" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
        }, {
          "1128da2c-395f-4ec7-98c2-e15b34877cd5" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
        }, {
          "e9904e41-f760-416f-a34c-2a7cf3836ade" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
        } ]
      }, {
        "ID" : "f520408e-42ca-45bf-b115-9c4e05ad24d9",
        "LabelID" : "MomDataState",
        "ChildAssociations" : [ ],
        "ColumnID" : "51a71b19-efad-46d7-96d9-bf4344a07b6c",
        "Code" : "MomDataState",
        "Name" : "数据状态(0:有效，1:无效)",
        "MDataType" : "Boolean",
        "Length" : 1,
        "EnableRtrim" : true
      }, {
        "ID" : "9f31d3f5-5925-44b7-bd81-9638049e1cad",
        "LabelID" : "MomProcessTemplateId",
        "ChildAssociations" : [ ],
        "ColumnID" : "3dc80bbb-31ba-4c65-907d-9e93a69bae5d",
        "Code" : "MomProcessTemplateId",
        "Name" : "工序模板ID",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "2c121f6b-b187-4a87-8a90-d1ef56f7fd56",
        "LabelID" : "MomScglId",
        "ChildAssociations" : [ ],
        "ColumnID" : "f1d8ffc7-7611-47a0-9c01-8989b561229a",
        "Code" : "MomScglId",
        "Name" : "生产管理ID",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "d452007d-43ce-4a91-8510-9a0fa09046b2",
        "LabelID" : "MomCompBatchId",
        "ChildAssociations" : [ ],
        "ColumnID" : "f562a982-3095-4c5d-9dae-a5216fccd68b",
        "Code" : "MomCompBatchId",
        "Name" : "零件分批ID",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "9a2e104d-f6a5-45ae-8af3-0b2e64666207",
        "LabelID" : "MomProcessTemplateMxId",
        "ChildAssociations" : [ ],
        "ColumnID" : "1982ce69-0e2d-4bf5-be16-871e9a337594",
        "Code" : "MomProcessTemplateMxId",
        "Name" : "工序模板明细ID",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "92e3eee8-712a-4ad6-a094-3805a6b72f6c",
        "LabelID" : "MomWorkingHours",
        "ChildAssociations" : [ ],
        "ColumnID" : "2acb054a-7ef4-45ea-bc38-dbd245157cb7",
        "Code" : "MomWorkingHours",
        "Name" : "合计工时",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "1eb6ef6b-a879-411f-b060-b5bce20aaab9",
        "LabelID" : "MomPfMxId",
        "ChildAssociations" : [ ],
        "ColumnID" : "e49bd5b6-ea9c-44f3-b6b7-d23857e02099",
        "Code" : "MomPfMxId",
        "Name" : "拼法明细ID",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      } ],
      "RefObjectName" : "aaf9df24-390d-49ed-86b8-2a0d157227c5",
      "LogicDeleteControlInfo" : {
        "EnableLogicDelete" : true,
        "LogicDeleteControlElementId" : "f520408e-42ca-45bf-b115-9c4e05ad24d9"
      },
      "ColumnGenerateID" : {
        "ColumnParameters" : [ ],
        "ElementID" : "2943f8d9-3a10-45a7-b758-ae995f808e60",
        "GenerateType" : "Guid"
      },
      "BelongModelID" : "0b9e47f3-b574-426e-ac90-53f0862890fd"
    },
    "Variables" : {
      "ID" : "14b1795a-41c0-4c20-ba13-31d8e63effa8",
      "Code" : "DGMOMGLSYMPLGXXXJLBVariable",
      "Name" : "排料工序信息记录表变量",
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