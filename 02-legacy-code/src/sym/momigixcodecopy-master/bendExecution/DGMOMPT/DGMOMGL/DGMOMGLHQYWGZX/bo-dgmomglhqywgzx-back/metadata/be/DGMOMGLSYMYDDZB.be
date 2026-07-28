{
  "Header" : {
    "Code" : "DGMOMGLSYMYDDZB",
    "Type" : "GSPBusinessEntity",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back",
    "CertId" : null,
    "Name" : "硬度对照表",
    "FileName" : "DGMOMGLSYMYDDZB.be",
    "BizobjectID" : "b8480bfb-4ebb-acd3-87e3-547a1fcb44de",
    "Language" : null,
    "Extendable" : false,
    "ID" : "7ac14739-a89b-4453-8666-6c97308e2997",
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
      "ID" : "0fceab28-0a33-4ff7-89f3-a21db4bb2876",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back",
      "Code" : "DGMOMGLSYMYDDZB.be",
      "Name" : "DGMOMGLSYMYDDZB.be",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "b8480bfb-4ebb-acd3-87e3-547a1fcb44de"
    }
  } ],
  "Content" : {
    "ID" : "7ac14739-a89b-4453-8666-6c97308e2997",
    "Code" : "DGMOMGLSYMYDDZB",
    "Name" : "硬度对照表",
    "GeneratingAssembly" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back",
    "IsUseNamespaceConfig" : true,
    "VersionControlInfo" : {
      "VersionControlElementId" : "2fc52ef2-8a8e-41bb-b567-ed51015cb082"
    },
    "IsSimplifyGen" : true,
    "MainObject" : {
      "ID" : "c3cf5f1a-f185-4aa0-98b9-dab649bfa7fc",
      "Code" : "DGMOMGLSYMYDDZB",
      "Name" : "硬度对照表",
      "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMYDDZB.DGMOMGLSYMYDDZB",
      "ContainElements" : [ {
        "ID" : "68ae8446-72ca-4cc8-b876-b4eaeb54976e",
        "LabelID" : "ID",
        "ChildAssociations" : [ ],
        "ColumnID" : "280063d9-5b78-4c34-af4c-874acacd7e5a",
        "Code" : "ID",
        "Name" : "主键",
        "MDataType" : "String",
        "Length" : 36,
        "IsRequire" : true,
        "EnableRtrim" : true
      }, {
        "ID" : "2fc52ef2-8a8e-41bb-b567-ed51015cb082",
        "LabelID" : "Version",
        "ChildAssociations" : [ ],
        "ColumnID" : "1ba48e29-25af-4f1c-9544-d59691795b69",
        "Code" : "Version",
        "Name" : "版本",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "ec21d7f7-d157-41f9-8e39-479c684977e7",
        "LabelID" : "MomPartNo",
        "ChildAssociations" : [ ],
        "ColumnID" : "c0191657-13b8-401a-8893-e3676449e4b5",
        "Code" : "MomPartNo",
        "Name" : "部件号",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "92462107-fbef-46c3-8aae-61e39ca34c85",
        "LabelID" : "MomMaterial",
        "ChildAssociations" : [ ],
        "ColumnID" : "0a45617d-977e-4473-9a68-3541ceade509",
        "Code" : "MomMaterial",
        "Name" : "材质规格",
        "MDataType" : "String",
        "Length" : 1000,
        "EnableRtrim" : true
      }, {
        "ID" : "de351587-65d7-4c8a-8cd0-52d0790f4301",
        "LabelID" : "MomMcscz1",
        "ChildAssociations" : [ ],
        "ColumnID" : "a2591f36-1da6-4058-a1d0-dc512bd1f0e2",
        "Code" : "MomMcscz1",
        "Name" : "母材实测值HB",
        "MDataType" : "String",
        "Length" : 1000,
        "EnableRtrim" : true
      }, {
        "ID" : "e907b98a-86a8-42d0-a753-273dc16bf634",
        "LabelID" : "MomMcpjz1",
        "ChildAssociations" : [ ],
        "ColumnID" : "b7be4f97-052d-4076-89c5-3a1f8c132481",
        "Code" : "MomMcpjz1",
        "Name" : "母材平均值HB",
        "MDataType" : "String",
        "Length" : 1000,
        "EnableRtrim" : true
      }, {
        "ID" : "e54a8109-82c0-4f33-b40e-cfc07960bb18",
        "LabelID" : "MomCorrectedValue",
        "ChildAssociations" : [ ],
        "ColumnID" : "b678ee3d-9642-4b3a-bb2f-57224859bb5e",
        "Code" : "MomCorrectedValue",
        "Name" : "修正值",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "808b55b4-5274-4912-8b4d-91686b753462",
        "LabelID" : "MomCreateEdit",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "3c9b9fd4-8468-480b-beb6-7fc74c42800b",
          "LabelID" : "MomCreateEdit_CreatedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "ff6b825d-30b5-4b7d-b5fe-2aa526ae5121",
          "Code" : "MomCreateEdit_CreatedBy",
          "Name" : "创建人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "dd47fbbb-3f89-415d-bdb0-c70a6b99ac21",
          "LabelID" : "MomCreateEdit_CreatedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "f9ca9912-8341-4b9c-91e1-d3befcdf429e",
          "Code" : "MomCreateEdit_CreatedOn",
          "Name" : "创建时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "0feb6677-b0be-4f30-b316-a363c36dfb0c",
          "LabelID" : "MomCreateEdit_LastChangedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "c69087a1-927e-411d-8e76-fb90a802f908",
          "Code" : "MomCreateEdit_LastChangedBy",
          "Name" : "最后修改人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "67ff80dc-a236-4cd3-a0a2-7e41001ffdd1",
          "LabelID" : "MomCreateEdit_LastChangedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "2ca32435-0df1-4880-9674-7637a835225c",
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
          "0feb6677-b0be-4f30-b316-a363c36dfb0c" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
        }, {
          "67ff80dc-a236-4cd3-a0a2-7e41001ffdd1" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
        }, {
          "3c9b9fd4-8468-480b-beb6-7fc74c42800b" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
        }, {
          "dd47fbbb-3f89-415d-bdb0-c70a6b99ac21" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
        } ]
      }, {
        "ID" : "fe973638-4d14-4a92-9292-78d14469eba8",
        "LabelID" : "MomDataState",
        "ChildAssociations" : [ ],
        "ColumnID" : "e6cf5cd9-40d9-4516-bf8a-01d0639f4f8d",
        "Code" : "MomDataState",
        "Name" : "数据状态(0:有效，1:无效)",
        "MDataType" : "Boolean",
        "Length" : 1,
        "EnableRtrim" : true
      }, {
        "ID" : "396e6086-f175-4281-8dcc-6cfc45f75f94",
        "LabelID" : "MomMcscz2",
        "ChildAssociations" : [ ],
        "ColumnID" : "c6b5490c-9671-4834-afe6-10e1755ea1c0",
        "Code" : "MomMcscz2",
        "Name" : "母材实测值HBHLD",
        "MDataType" : "String",
        "Length" : 1000,
        "EnableRtrim" : true
      }, {
        "ID" : "8cc0471f-db37-4649-bf15-a02d58ea3e90",
        "LabelID" : "MomMcpjz2",
        "ChildAssociations" : [ ],
        "ColumnID" : "4a478230-3c13-4436-a90d-3500f1365a05",
        "Code" : "MomMcpjz2",
        "Name" : "母材平均值HBHLD",
        "MDataType" : "String",
        "Length" : 1000,
        "EnableRtrim" : true
      } ],
      "RefObjectName" : "7a537a5f-06df-4917-b5f3-b1ef1e24c873",
      "LogicDeleteControlInfo" : {
        "EnableLogicDelete" : true,
        "LogicDeleteControlElementId" : "fe973638-4d14-4a92-9292-78d14469eba8"
      },
      "ColumnGenerateID" : {
        "ColumnParameters" : [ ],
        "ElementID" : "68ae8446-72ca-4cc8-b876-b4eaeb54976e",
        "GenerateType" : "Guid"
      },
      "BelongModelID" : "7ac14739-a89b-4453-8666-6c97308e2997"
    },
    "Variables" : {
      "ID" : "1ce9d58b-8869-46cd-85e6-0e5ace7f9b71",
      "Code" : "DGMOMGLSYMYDDZBVariable",
      "Name" : "硬度对照表变量",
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