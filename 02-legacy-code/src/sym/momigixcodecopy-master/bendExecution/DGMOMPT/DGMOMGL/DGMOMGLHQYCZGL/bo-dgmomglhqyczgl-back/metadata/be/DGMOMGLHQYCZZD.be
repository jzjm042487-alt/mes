{
  "Header" : {
    "Code" : "DGMOMGLHQYCZZD",
    "Type" : "GSPBusinessEntity",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYCZGL.DGMOMGLHQYCZGL.Back",
    "CertId" : null,
    "Name" : "材质管理字典",
    "FileName" : "DGMOMGLHQYCZZD.be",
    "BizobjectID" : "7537d44a-c3b7-86bb-8dbe-7d812c3a728b",
    "Language" : null,
    "Extendable" : false,
    "ID" : "a78657a6-c7c0-4bfa-bfc7-e8589fe23b93",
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
      "ID" : "8a7e016d-2320-467a-a551-d6cfb876db2c",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYCZGL.DGMOMGLHQYCZGL.Back",
      "Code" : "DGMOMGLHQYCZZD.be",
      "Name" : "DGMOMGLHQYCZZD.be",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "7537d44a-c3b7-86bb-8dbe-7d812c3a728b"
    }
  } ],
  "Content" : {
    "ID" : "a78657a6-c7c0-4bfa-bfc7-e8589fe23b93",
    "Code" : "DGMOMGLHQYCZZD",
    "Name" : "材质管理字典",
    "GeneratingAssembly" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYCZGL.DGMOMGLHQYCZGL.Back",
    "IsUseNamespaceConfig" : true,
    "VersionControlInfo" : {
      "VersionControlElementId" : "c9d2e435-8948-46ff-80b2-7afd3107de22"
    },
    "IsSimplifyGen" : true,
    "MainObject" : {
      "ID" : "e04edd2e-7a57-410a-bae5-3381ba138110",
      "Code" : "DGMOMGLHQYCZZD",
      "Name" : "材质管理字典",
      "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYCZGL.DGMOMGLHQYCZGL.Back.DGMOMGLHQYCZZD.DGMOMGLHQYCZZD",
      "ContainElements" : [ {
        "ID" : "f282dfd2-239a-45f8-96c5-92d0724331b0",
        "LabelID" : "ID",
        "ChildAssociations" : [ ],
        "ColumnID" : "522e86fb-e9dc-4f62-a1c6-2902932b5e79",
        "Code" : "ID",
        "Name" : "主键",
        "MDataType" : "String",
        "Length" : 36,
        "IsRequire" : true,
        "EnableRtrim" : true
      }, {
        "ID" : "c9d2e435-8948-46ff-80b2-7afd3107de22",
        "LabelID" : "Version",
        "ChildAssociations" : [ ],
        "ColumnID" : "75f57246-654d-4c53-8169-ad8274def26e",
        "Code" : "Version",
        "Name" : "版本",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "e5350fd4-7cc6-4335-83ca-bb51c5133f6b",
        "LabelID" : "MomMaterialPage",
        "ChildAssociations" : [ ],
        "ColumnID" : "8df3e0a4-eb11-4475-ae19-542393cb59cc",
        "Code" : "MomMaterialPage",
        "Name" : "材质分类",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "889cf31b-9956-406f-8e48-01047f5b53ba",
        "LabelID" : "MomCreateEdit",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "0913e000-ea51-4441-9c4e-b7fcd1935944",
          "LabelID" : "MomCreateEdit_CreatedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "31f8c82a-55af-4bf6-b420-b0edc1133a60",
          "Code" : "MomCreateEdit_CreatedBy",
          "Name" : "创建人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "2fbf708e-d920-4cfe-9d8e-22e3b68cba9a",
          "LabelID" : "MomCreateEdit_CreatedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "9058e393-bf23-4215-ac4d-7239eaa35a4e",
          "Code" : "MomCreateEdit_CreatedOn",
          "Name" : "创建时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "fd73c3f5-0a53-4184-bef3-e6c65cac40cb",
          "LabelID" : "MomCreateEdit_LastChangedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "4c90f5f5-26f3-404a-897f-8815ce324744",
          "Code" : "MomCreateEdit_LastChangedBy",
          "Name" : "最后修改人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "63ab7c8e-326e-4bbb-8e1f-8c4495e47e84",
          "LabelID" : "MomCreateEdit_LastChangedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "585a45b5-e564-4152-8287-14e54c9375ac",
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
          "0913e000-ea51-4441-9c4e-b7fcd1935944" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
        }, {
          "fd73c3f5-0a53-4184-bef3-e6c65cac40cb" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
        }, {
          "63ab7c8e-326e-4bbb-8e1f-8c4495e47e84" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
        }, {
          "2fbf708e-d920-4cfe-9d8e-22e3b68cba9a" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
        } ]
      }, {
        "ID" : "c7facdc5-b243-4988-930a-e6c74fba06c4",
        "LabelID" : "MomDataState",
        "ChildAssociations" : [ ],
        "ColumnID" : "573896a6-d8d6-43e0-bfec-eed440c18bf6",
        "Code" : "MomDataState",
        "Name" : "数据状态(0:有效，1:无效)",
        "MDataType" : "Boolean",
        "Length" : 1,
        "EnableRtrim" : true
      } ],
      "RefObjectName" : "cf7afc31-7dfe-4d49-a372-bc4adbbe25fb",
      "LogicDeleteControlInfo" : {
        "EnableLogicDelete" : true,
        "LogicDeleteControlElementId" : "c7facdc5-b243-4988-930a-e6c74fba06c4"
      },
      "ColumnGenerateID" : {
        "ColumnParameters" : [ ],
        "ElementID" : "f282dfd2-239a-45f8-96c5-92d0724331b0",
        "GenerateType" : "Guid"
      },
      "ContainConstraints" : [ {
        "ID" : "744710b9-a35d-4275-b150-08d54bfc2d94",
        "Code" : "czglzd",
        "Name" : "材质管理字典",
        "ConstraintMessage" : "材质分类不能重复",
        "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYCZGL.DGMOMGLHQYCZGL.Back.DGMOMGLHQYCZZD.DGMOMGLHQYCZZD.czglzd",
        "ElementList" : [ {
          "ID" : "f282dfd2-239a-45f8-96c5-92d0724331b0",
          "LabelID" : "ID",
          "ChildAssociations" : [ ],
          "ColumnID" : "522e86fb-e9dc-4f62-a1c6-2902932b5e79",
          "Code" : "ID",
          "Name" : "主键",
          "MDataType" : "String",
          "Length" : 36,
          "IsRequire" : true,
          "EnableRtrim" : true
        }, {
          "ID" : "e5350fd4-7cc6-4335-83ca-bb51c5133f6b",
          "LabelID" : "MomMaterialPage",
          "ChildAssociations" : [ ],
          "ColumnID" : "8df3e0a4-eb11-4475-ae19-542393cb59cc",
          "Code" : "MomMaterialPage",
          "Name" : "材质分类",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "c7facdc5-b243-4988-930a-e6c74fba06c4",
          "LabelID" : "MomDataState",
          "ChildAssociations" : [ ],
          "ColumnID" : "573896a6-d8d6-43e0-bfec-eed440c18bf6",
          "Code" : "MomDataState",
          "Name" : "数据状态(0:有效，1:无效)",
          "MDataType" : "Boolean",
          "Length" : 1,
          "EnableRtrim" : true
        } ]
      } ],
      "BelongModelID" : "a78657a6-c7c0-4bfa-bfc7-e8589fe23b93"
    },
    "Variables" : {
      "ID" : "2ab54d0e-8561-4f77-8dab-31830b897ea1",
      "Code" : "DGMOMGLHQYCZZDVariable",
      "Name" : "材质管理字典变量",
      "I18nResourceInfoPrefix" : ""
    },
    "ComponentAssemblyName" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYCZGL.DGMOMGLHQYCZGL.Back"
  },
  "ExtendRule" : null,
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYCZGL/bo-dgmomglhqyczgl-back/metadata/be",
  "ExtendProperty" : "{\"enableEntryBills\":false}",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}