{
  "Header" : {
    "Code" : "DGMOMGLHQYZDSSC",
    "Type" : "GSPBusinessEntity",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGJTWH.DGMOMGLHQYWGJTWH.Back",
    "CertId" : null,
    "Name" : "指导书上传",
    "FileName" : "DGMOMGLHQYZDSSC.be",
    "BizobjectID" : "b5d61e11-9fd5-6b5b-8b99-294cdd84d856",
    "Language" : null,
    "Extendable" : false,
    "ID" : "1db5420c-1520-4da7-8bb6-f531b49b89b9",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "b5ce8542-7084-4bf1-ab00-eda1412efc5f",
      "CertId" : null,
      "NameSpace" : "Inspur.Gsp.Common.CommonCmp",
      "Code" : "UpdateAttachment",
      "Name" : "更新附件信息",
      "Type" : "BEMgrComponent",
      "BizobjectID" : "CommonCmp"
    }
  }, {
    "DependentMetadata" : {
      "ID" : "aa213406-922e-473b-997b-017a82321b4d",
      "CertId" : null,
      "NameSpace" : "Inspur.Gsp.Common.CommonCmp",
      "Code" : "BatchUploadAttachment",
      "Name" : "批量新增附件信息",
      "Type" : "BEMgrComponent",
      "BizobjectID" : "CommonCmp"
    }
  }, {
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
      "ID" : "c2c8ce88-484e-424f-9c18-f48e47f1529f",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMJCSJTSFS.DGMOMGLFGMJCSJTSFS.Back",
      "Code" : "DgMomFgmTSmethod",
      "Name" : "探伤方式BE",
      "Type" : "GSPBusinessEntity",
      "BizobjectID" : "eceaf148-b1cc-3e64-af10-1333b1b43459"
    }
  }, {
    "DependentMetadata" : {
      "ID" : "ee86e96e-6d51-48c7-9e92-9b7dfe3b43b6",
      "CertId" : null,
      "NameSpace" : "Inspur.Gsp.Common.CommonUdt",
      "Code" : "AttachmentInfo",
      "Name" : "附件信息",
      "Type" : "UnifiedDataType",
      "BizobjectID" : "CommonUdt"
    }
  }, {
    "DependentMetadata" : {
      "ID" : "209a460a-9486-46a8-91b2-9296434d2b08",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGJTWH.DGMOMGLHQYWGJTWH.Back",
      "Code" : "DGMOMGLHQYZDSSC.be",
      "Name" : "DGMOMGLHQYZDSSC.be",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "b5d61e11-9fd5-6b5b-8b99-294cdd84d856"
    }
  } ],
  "Content" : {
    "ID" : "1db5420c-1520-4da7-8bb6-f531b49b89b9",
    "Code" : "DGMOMGLHQYZDSSC",
    "Name" : "指导书上传",
    "GeneratingAssembly" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGJTWH.DGMOMGLHQYWGJTWH.Back",
    "IsUseNamespaceConfig" : true,
    "VersionControlInfo" : {
      "VersionControlElementId" : "cbad4ea6-25aa-4c11-9c21-f7157469f225"
    },
    "IsSimplifyGen" : true,
    "MainObject" : {
      "ID" : "3e9fa0d0-e36f-4d59-b4fc-8a5ea28b12b7",
      "Code" : "DGMOMGLHQYZDSSC",
      "Name" : "指导书上传",
      "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGJTWH.DGMOMGLHQYWGJTWH.Back.DGMOMGLHQYZDSSC.DGMOMGLHQYZDSSC",
      "ContainElements" : [ {
        "ID" : "aa36f936-2992-4c76-924a-8d6f558bd14f",
        "LabelID" : "ID",
        "ChildAssociations" : [ ],
        "ColumnID" : "89bfe3f2-4ad2-47bc-b93a-338d4ee1f6e0",
        "Code" : "ID",
        "Name" : "主键",
        "MDataType" : "String",
        "Length" : 36,
        "IsRequire" : true,
        "EnableRtrim" : true
      }, {
        "ID" : "cbad4ea6-25aa-4c11-9c21-f7157469f225",
        "LabelID" : "Version",
        "ChildAssociations" : [ ],
        "ColumnID" : "f026d171-5d78-4a16-96fb-895208f1df14",
        "Code" : "Version",
        "Name" : "版本",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "4d1c236f-892f-4d66-be40-1975aa239b06",
        "LabelID" : "InstructorCode",
        "ChildAssociations" : [ ],
        "ColumnID" : "dfd5d1c3-92f1-4d87-b19b-9fa7a36f470c",
        "Code" : "InstructorCode",
        "Name" : "指导书编号",
        "MDataType" : "String",
        "Length" : 360,
        "EnableRtrim" : true
      }, {
        "ID" : "c02f4dff-348c-4d0d-af1c-b559e39ebd12",
        "LabelID" : "InstructorName",
        "ChildAssociations" : [ ],
        "ColumnID" : "418e4422-bd0e-4068-8d06-7f4c6020a34d",
        "Code" : "InstructorName",
        "Name" : "指导书名称",
        "MDataType" : "String",
        "Length" : 360,
        "EnableRtrim" : true
      }, {
        "ID" : "f3756fa6-276c-4cc6-b887-c27f6a697b3a",
        "LabelID" : "CreateInfo",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "65399c71-9098-4488-bcff-1a68c509508c",
          "LabelID" : "CreateInfo_CreatedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "70bd3f72-95d0-4d9c-93c2-56e1b9ee38d5",
          "Code" : "CreateInfo_CreatedBy",
          "Name" : "创建人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "3686ef73-37b7-40f3-9c28-4cbcf965716e",
          "LabelID" : "CreateInfo_CreatedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "5d047f45-fc30-4633-a23d-2f1b7c1b9894",
          "Code" : "CreateInfo_CreatedOn",
          "Name" : "创建时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "e660c0b2-7603-40d3-8182-1f6818eda324",
          "LabelID" : "CreateInfo_LastChangedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "38e0ad3c-962d-4d1d-957a-830b5b845ec3",
          "Code" : "CreateInfo_LastChangedBy",
          "Name" : "最后修改人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "4ca9bc09-179f-4b45-bf84-9f5898b71161",
          "LabelID" : "CreateInfo_LastChangedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "bb7a8f1e-e25c-4380-a45d-1b33fe6aa080",
          "Code" : "CreateInfo_LastChangedOn",
          "Name" : "最后修改时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        } ],
        "Code" : "CreateInfo",
        "Name" : "创建人时间信息",
        "MDataType" : "String",
        "Length" : 36,
        "IsUdt" : true,
        "EnableRtrim" : true,
        "UdtID" : "21a5a440-523f-4558-a432-7d71b5e19dfe",
        "UdtName" : "更新信息",
        "MappingRelation" : [ {
          "65399c71-9098-4488-bcff-1a68c509508c" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
        }, {
          "e660c0b2-7603-40d3-8182-1f6818eda324" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
        }, {
          "4ca9bc09-179f-4b45-bf84-9f5898b71161" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
        }, {
          "3686ef73-37b7-40f3-9c28-4cbcf965716e" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
        } ]
      }, {
        "ID" : "a8395a75-76fa-4cf7-973a-599e38c46bad",
        "LabelID" : "FlawDetection",
        "ChildAssociations" : [ {
          "ID" : "c2ea06d9-1af4-4929-b0ef-dbbc4a85d973",
          "RefElementCollection" : [ {
            "ID" : "37b73b6a-0f08-44cc-a17e-aa666c6fe2a3",
            "LabelID" : "FlawDetection_ID",
            "ChildAssociations" : [ ],
            "ColumnID" : "de4aeb49-8cbd-47d1-be7c-20d53c6cac17",
            "Code" : "ID",
            "Name" : "主键",
            "MDataType" : "String",
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "4be05745-77fb-474a-8c60-87c64919667a",
            "EnableRtrim" : true
          }, {
            "ID" : "675e3a22-79fb-445a-b7a3-93948b491386",
            "LabelID" : "FlawDetection_MomTsMethod",
            "ChildAssociations" : [ ],
            "ColumnID" : "56023fd5-1225-4976-8f4a-9dc576ec6b4a",
            "Code" : "MomTsMethod",
            "Name" : "探伤方式",
            "MDataType" : "String",
            "Length" : 360,
            "IsRefElement" : true,
            "RefElementID" : "e9143f6d-93d8-4736-9193-0a6e2e4e61a5",
            "EnableRtrim" : true
          } ],
          "RefModelID" : "c2c8ce88-484e-424f-9c18-f48e47f1529f",
          "RefModelName" : "探伤方式BE",
          "RefModelCode" : "DgMomFgmTSmethod",
          "RefModelPkgName" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMJCSJTSFS.DGMOMGLFGMJCSJTSFS.Back",
          "RefObjectID" : "68af09b8-f9d7-4263-bd31-8cda4efd768c",
          "RefObjectCode" : "DgMomFgmTSmethod",
          "RefObjectName" : "探伤方式BE",
          "KeyCollection" : [ {
            "RefDataModelName" : "",
            "SourceElement" : "4be05745-77fb-474a-8c60-87c64919667a",
            "SourceElementDisplay" : "主键",
            "TargetElement" : "a8395a75-76fa-4cf7-973a-599e38c46bad",
            "TargetElementDisplay" : "探伤方式"
          } ],
          "AssoModelInfo" : {
            "MainObjCode" : "DgMomFgmTSmethod",
            "ModelConfigId" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMJCSJTSFS.DGMOMGLFGMJCSJTSFS.Back.DgMomFgmTSmethod"
          }
        } ],
        "ColumnID" : "4c5d5c76-ea14-41a6-8927-d9c608d4c298",
        "Code" : "FlawDetection",
        "Name" : "探伤方式",
        "ObjectType" : "Association",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "9d668b84-a036-49e0-a706-a089d21f7ce9",
        "LabelID" : "InstructorType",
        "ChildAssociations" : [ ],
        "ColumnID" : "1d34a47a-7565-4e7d-b650-7aa20780d7d8",
        "Code" : "InstructorType",
        "Name" : "指导书类型",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGJTWH.DGMOMGLHQYWGJTWH.Back.DGMOMGLHQYZDSSC.DGMOMGLHQYZDSSC.InstructorType.0",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "0",
          "Value" : "0",
          "Name" : "指导书"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGJTWH.DGMOMGLHQYWGJTWH.Back.DGMOMGLHQYZDSSC.DGMOMGLHQYZDSSC.InstructorType.1",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "1",
          "Value" : "1",
          "Name" : "示意图"
        } ]
      } ],
      "ContainChildObjects" : [ {
        "ID" : "05eb1581-e98f-49e0-9797-4f3fa3f0de87",
        "Code" : "datafiles",
        "Name" : "附件上传",
        "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGJTWH.DGMOMGLHQYWGJTWH.Back.DGMOMGLHQYZDSSC.datafiles",
        "ContainElements" : [ {
          "ID" : "b0091b4d-d64a-4832-b77e-63fadd24733a",
          "LabelID" : "ID",
          "ChildAssociations" : [ ],
          "ColumnID" : "c1cdcd6f-9ed7-42a5-a02d-648023402d5e",
          "Code" : "ID",
          "Name" : "主键",
          "MDataType" : "String",
          "Length" : 36,
          "IsRequire" : true,
          "EnableRtrim" : true
        }, {
          "ID" : "9378371a-a0ff-4ff2-951d-1c4fb6fb77d8",
          "LabelID" : "ParentID",
          "ChildAssociations" : [ ],
          "ColumnID" : "526b6be8-50ac-4161-8e44-6bdc1f1567a4",
          "Code" : "ParentID",
          "Name" : "上级对象主键",
          "MDataType" : "String",
          "Length" : 36,
          "IsRequire" : true,
          "EnableRtrim" : true
        }, {
          "ID" : "51628f34-29c5-4144-b6dd-66cb2b7b4700",
          "LabelID" : "FilesUP",
          "ChildAssociations" : [ ],
          "ChildElements" : [ {
            "ID" : "f9ea40dc-9b2d-4a82-89b5-927675449dae",
            "LabelID" : "FilesUP_AttachmentInfo",
            "I18nResourceInfoPrefix" : "",
            "ChildAssociations" : [ ],
            "ColumnID" : "eb9f4598-c3ec-4f6f-b8e2-af73969ab2c7",
            "Code" : "FilesUP_AttachmentInfo",
            "Name" : "附件信息",
            "MDataType" : "String",
            "EnableRtrim" : true
          } ],
          "ColumnID" : "eb9f4598-c3ec-4f6f-b8e2-af73969ab2c7",
          "Code" : "FilesUP",
          "Name" : "附件上传",
          "MDataType" : "Text",
          "IsUdt" : true,
          "EnableRtrim" : true,
          "UdtID" : "ee86e96e-6d51-48c7-9e92-9b7dfe3b43b6",
          "UdtName" : "附件信息",
          "MappingRelation" : [ {
            "f9ea40dc-9b2d-4a82-89b5-927675449dae" : "ee86e96e-6d51-48c7-9e92-9b7dfe3b43b6"
          } ]
        } ],
        "RefObjectName" : "0fd4e5db-d5c8-4d80-97e4-2cdf72a2ca57",
        "ObjectType" : 1,
        "ColumnGenerateID" : {
          "ColumnParameters" : [ ],
          "ElementID" : "b0091b4d-d64a-4832-b77e-63fadd24733a",
          "GenerateType" : "Guid"
        },
        "BelongModelID" : "1db5420c-1520-4da7-8bb6-f531b49b89b9",
        "Keys" : [ {
          "RefDataModelName" : "",
          "SourceElement" : "9378371a-a0ff-4ff2-951d-1c4fb6fb77d8",
          "SourceElementDisplay" : "上级对象主键",
          "TargetElement" : "aa36f936-2992-4c76-924a-8d6f558bd14f",
          "TargetElementDisplay" : "主键"
        } ],
        "ParentObjectID" : "3e9fa0d0-e36f-4d59-b4fc-8a5ea28b12b7"
      } ],
      "RefObjectName" : "4f936f8c-adf7-4281-93b1-f026ec37b927",
      "ColumnGenerateID" : {
        "ColumnParameters" : [ ],
        "ElementID" : "aa36f936-2992-4c76-924a-8d6f558bd14f",
        "GenerateType" : "Guid"
      },
      "BelongModelID" : "1db5420c-1520-4da7-8bb6-f531b49b89b9"
    },
    "Variables" : {
      "ID" : "010a62cd-2535-435d-8343-00c276881ee8",
      "Code" : "DGMOMGLHQYZDSSCVariable",
      "Name" : "指导书上传变量",
      "I18nResourceInfoPrefix" : ""
    },
    "BizMgrActions" : [ {
      "ID" : "28cc2efe-f767-4d17-9c5c-41f8186360e1",
      "Code" : "UpdateAttachment",
      "Name" : "更新附件信息",
      "ComponentId" : "b5ce8542-7084-4bf1-ab00-eda1412efc5f",
      "ComponentName" : "UpdateAttachment",
      "ComponentPkgName" : "Inspur.Gsp.Common.CommonCmp",
      "IsGenerateComponent" : false,
      "Parameters" : [ {
        "ID" : "a7ff2e59-dba8-4e6a-a5e6-cead4a98f856",
        "ParamCode" : "updateAttachInfo",
        "ParamName" : "更新附件信息",
        "ParameterType" : 7,
        "Assembly" : "Inspur.Gsp.Common.CommonCmp",
        "ClassName" : "Inspur.Gsp.Common.CommonCmp.Attachment.AttachInfo",
        "JavaClassName" : "com.inspur.edp.common.component.attachment.AttachInfo"
      } ],
      "ReturnValue" : {
        "ID" : "c17137b6-07d5-425c-b192-f4898316b059",
        "ParameterType" : 7,
        "Assembly" : "Inspur.Gsp.Cef.Entity",
        "ClassName" : "Inspur.Gsp.Cef.Entity.IEntityData",
        "JavaClassName" : "com.inspur.edp.cef.entity.entity.IEntityData",
        "Mode" : 1
      }
    }, {
      "ID" : "a077c11b-d1fa-492c-af66-61d1c1ccfcc8",
      "Code" : "BatchUploadAttachment",
      "Name" : "批量新增附件信息",
      "ComponentId" : "aa213406-922e-473b-997b-017a82321b4d",
      "ComponentName" : "BatchUploadAttachment",
      "ComponentPkgName" : "Inspur.Gsp.Common.CommonCmp",
      "IsGenerateComponent" : false,
      "Parameters" : [ {
        "ID" : "3a97e1ad-6f14-4a09-99fa-e6d37c82b486",
        "ParamCode" : "batchUploadInfo",
        "ParamName" : "批量上传参数信息",
        "ParameterType" : 7,
        "Assembly" : "Inspur.Gsp.Common.CommonCmp",
        "ClassName" : "Inspur.Gsp.Common.CommonCmp.Attachment.AttachInfo",
        "JavaClassName" : "com.inspur.edp.common.component.attachment.AttachInfo"
      } ],
      "ReturnValue" : {
        "ID" : "ad37d589-0416-4b58-8dc0-09aa6cbe3979",
        "ParameterType" : 7,
        "CollectionParameterType" : 1,
        "Assembly" : "Inspur.Gsp.Cef.Entity",
        "ClassName" : "Inspur.Gsp.Cef.Entity.IEntityData",
        "JavaClassName" : "com.inspur.edp.cef.entity.entity.IEntityData",
        "Mode" : 1
      }
    } ],
    "ComponentAssemblyName" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGJTWH.DGMOMGLHQYWGJTWH.Back"
  },
  "ExtendRule" : null,
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYWGJTWH/bo-dgmomglhqywgjtwh-back/metadata/be",
  "ExtendProperty" : "{\"enableEntryBills\":false}",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}