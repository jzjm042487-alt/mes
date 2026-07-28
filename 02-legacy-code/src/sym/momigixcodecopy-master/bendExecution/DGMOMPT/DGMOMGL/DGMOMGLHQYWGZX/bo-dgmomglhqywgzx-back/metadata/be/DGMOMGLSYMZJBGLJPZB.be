{
  "Header" : {
    "Code" : "DGMOMGLSYMZJBGLJPZB",
    "Type" : "GSPBusinessEntity",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back",
    "CertId" : null,
    "Name" : "质检报告路径配置表",
    "FileName" : "DGMOMGLSYMZJBGLJPZB.be",
    "BizobjectID" : "b8480bfb-4ebb-acd3-87e3-547a1fcb44de",
    "Language" : null,
    "Extendable" : false,
    "ID" : "3f925af7-1a83-475f-9fbc-da03c87c2549",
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
      "ID" : "395251ae-fe1b-4b11-9120-c956b3cd69d9",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back",
      "Code" : "DGMOMGLSYMZJBGLJPZB.be",
      "Name" : "DGMOMGLSYMZJBGLJPZB.be",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "b8480bfb-4ebb-acd3-87e3-547a1fcb44de"
    }
  } ],
  "Content" : {
    "ID" : "3f925af7-1a83-475f-9fbc-da03c87c2549",
    "Code" : "DGMOMGLSYMZJBGLJPZB",
    "Name" : "质检报告路径配置表",
    "GeneratingAssembly" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back",
    "IsUseNamespaceConfig" : true,
    "VersionControlInfo" : {
      "VersionControlElementId" : "b59fe738-29b1-4ad6-910c-c8576430eba7"
    },
    "IsSimplifyGen" : true,
    "MainObject" : {
      "ID" : "7f37d1c5-49ad-4554-86cf-3c6913a7272d",
      "Code" : "DGMOMGLSYMZJBGLJPZB",
      "Name" : "质检报告路径配置表",
      "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMZJBGLJPZB.DGMOMGLSYMZJBGLJPZB",
      "ContainElements" : [ {
        "ID" : "7b3935c6-81fa-4a87-885e-acc48ce35ff8",
        "LabelID" : "ID",
        "ChildAssociations" : [ ],
        "ColumnID" : "02edd771-bcf2-44eb-8ae7-4fe7df52c267",
        "Code" : "ID",
        "Name" : "主键",
        "MDataType" : "String",
        "Length" : 36,
        "IsRequire" : true,
        "EnableRtrim" : true
      }, {
        "ID" : "b59fe738-29b1-4ad6-910c-c8576430eba7",
        "LabelID" : "Version",
        "ChildAssociations" : [ ],
        "ColumnID" : "ef2cdc23-61ae-4074-97ee-fa7f5841fdbe",
        "Code" : "Version",
        "Name" : "版本",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "dea579b6-b1b6-4f86-94a6-7e4f3d0f828d",
        "LabelID" : "MomCreateEdit",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "1a3d184b-cc02-4288-8da1-9f19aef6e159",
          "LabelID" : "MomCreateEdit_CreatedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "16fc9770-5814-4513-b3b8-c79a3f8319dd",
          "Code" : "MomCreateEdit_CreatedBy",
          "Name" : "创建人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "f3fc756b-1497-4dc9-a940-4b5bcb5b2546",
          "LabelID" : "MomCreateEdit_CreatedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "ffefad85-0b36-4e22-9a92-087c63154f15",
          "Code" : "MomCreateEdit_CreatedOn",
          "Name" : "创建时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "8d34fe94-0a1c-49ab-986f-1386bfe0785d",
          "LabelID" : "MomCreateEdit_LastChangedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "4619306a-f37b-4edd-a929-807b09fd4e5e",
          "Code" : "MomCreateEdit_LastChangedBy",
          "Name" : "最后修改人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "f8882fad-37b0-4524-8f79-eb8d8491d431",
          "LabelID" : "MomCreateEdit_LastChangedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "008daed3-1c17-4325-9b98-bba92f3ee138",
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
          "1a3d184b-cc02-4288-8da1-9f19aef6e159" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
        }, {
          "f3fc756b-1497-4dc9-a940-4b5bcb5b2546" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
        }, {
          "f8882fad-37b0-4524-8f79-eb8d8491d431" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
        }, {
          "8d34fe94-0a1c-49ab-986f-1386bfe0785d" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
        } ]
      }, {
        "ID" : "9a522a0d-75ce-43e0-90ff-181a70e545ea",
        "LabelID" : "MomDataState",
        "ChildAssociations" : [ ],
        "ColumnID" : "49d4bc58-8acd-4012-becc-a971fddcb1d3",
        "Code" : "MomDataState",
        "Name" : "数据状态(0:有效，1:无效)",
        "MDataType" : "Boolean",
        "Length" : 1,
        "EnableRtrim" : true
      }, {
        "ID" : "7d939aea-4c98-4f14-9f90-bbb2f2840bc5",
        "LabelID" : "MomQcFormId",
        "ChildAssociations" : [ ],
        "ColumnID" : "0a56d3f8-b4bf-4495-a9d2-d36dc1b06eb5",
        "Code" : "MomQcFormId",
        "Name" : "质检表单ID",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "40fe8be7-3165-4681-9c28-d16910727c04",
        "LabelID" : "MomQcFormName",
        "ChildAssociations" : [ ],
        "ColumnID" : "d2c5dd01-269b-4252-9f55-84258f7318ff",
        "Code" : "MomQcFormName",
        "Name" : "质检表单名称",
        "MDataType" : "String",
        "Length" : 100,
        "EnableRtrim" : true
      }, {
        "ID" : "fcf2fac5-8900-461f-b39c-fcd6ba0390e2",
        "LabelID" : "MomVisitUrl",
        "ChildAssociations" : [ ],
        "ColumnID" : "98cdcb41-bc19-45e0-858b-9d16cc401806",
        "Code" : "MomVisitUrl",
        "Name" : "访问路径",
        "MDataType" : "String",
        "Length" : 1000,
        "EnableRtrim" : true
      } ],
      "RefObjectName" : "ef588e71-0b7f-4129-8b55-391a913dea57",
      "LogicDeleteControlInfo" : {
        "EnableLogicDelete" : true,
        "LogicDeleteControlElementId" : "9a522a0d-75ce-43e0-90ff-181a70e545ea"
      },
      "ColumnGenerateID" : {
        "ColumnParameters" : [ ],
        "ElementID" : "7b3935c6-81fa-4a87-885e-acc48ce35ff8",
        "GenerateType" : "Guid"
      },
      "BelongModelID" : "3f925af7-1a83-475f-9fbc-da03c87c2549"
    },
    "Variables" : {
      "ID" : "4bd90049-3506-4f41-9bd3-b40f0c22453a",
      "Code" : "DGMOMGLSYMZJBGLJPZBVariable",
      "Name" : "质检报告路径配置表变量",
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