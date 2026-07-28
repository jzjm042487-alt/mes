{
  "Header" : {
    "Code" : "DGMOMGLHQYWGJTWH",
    "Type" : "GSPBusinessEntity",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGJTWH.DGMOMGLHQYWGJTWH.Back",
    "CertId" : null,
    "Name" : "弯管简图维护",
    "FileName" : "DGMOMGLHQYWGJTWH.be",
    "BizobjectID" : "b5d61e11-9fd5-6b5b-8b99-294cdd84d856",
    "Language" : null,
    "Extendable" : false,
    "ID" : "58b6edfa-f29e-44da-9c9b-6215f2908477",
    "IsTranslating" : false
  },
  "Refs" : [ {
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
      "ID" : "2b5d58bf-474a-4fa4-a842-fa2b8605171a",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGJTWH.DGMOMGLHQYWGJTWH.Back",
      "Code" : "DGMOMGLHQYWGJTWH.be",
      "Name" : "DGMOMGLHQYWGJTWH.be",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "b5d61e11-9fd5-6b5b-8b99-294cdd84d856"
    }
  } ],
  "Content" : {
    "ID" : "58b6edfa-f29e-44da-9c9b-6215f2908477",
    "Code" : "DGMOMGLHQYWGJTWH",
    "Name" : "弯管简图维护",
    "GeneratingAssembly" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGJTWH.DGMOMGLHQYWGJTWH.Back",
    "IsUseNamespaceConfig" : true,
    "VersionControlInfo" : {
      "VersionControlElementId" : "eff590bd-90e3-4be7-a708-f513b39cd50d"
    },
    "IsSimplifyGen" : true,
    "MainObject" : {
      "ID" : "849b8d99-c139-427d-8a58-2a9d18dcd29f",
      "Code" : "DGMOMGLHQYWGJTWH",
      "Name" : "弯管简图维护",
      "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGJTWH.DGMOMGLHQYWGJTWH.Back.DGMOMGLHQYWGJTWH.DGMOMGLHQYWGJTWH",
      "ContainElements" : [ {
        "ID" : "5201cd19-5605-4a91-b493-cd0e1bb4a441",
        "LabelID" : "ID",
        "ChildAssociations" : [ ],
        "ColumnID" : "4dfad2d2-1429-4309-b8ce-e5fb6433f7e5",
        "Code" : "ID",
        "Name" : "主键",
        "MDataType" : "String",
        "Length" : 36,
        "IsRequire" : true,
        "EnableRtrim" : true
      }, {
        "ID" : "eff590bd-90e3-4be7-a708-f513b39cd50d",
        "LabelID" : "Version",
        "ChildAssociations" : [ ],
        "ColumnID" : "59c86a0e-a50c-474a-80d0-9b8bf826923f",
        "Code" : "Version",
        "Name" : "版本",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "a5964f23-ef03-4442-ac57-716844669dcf",
        "LabelID" : "MombendCode",
        "ChildAssociations" : [ ],
        "ColumnID" : "b222ae77-c2a9-437b-b3ce-248134e46cea",
        "Code" : "MombendCode",
        "Name" : "简图编号",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "64e23acc-d0e2-451d-bb5f-841d1ad9caa9",
        "LabelID" : "MombendName",
        "ChildAssociations" : [ ],
        "ColumnID" : "e36d6cc3-1bf5-44fc-9ab9-414f3c2ce4ac",
        "Code" : "MombendName",
        "Name" : "简图名称",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "0cb85715-1f50-480c-9d42-c5c114675377",
        "LabelID" : "MomLeftStrSecLength",
        "ChildAssociations" : [ ],
        "ColumnID" : "7a8443d3-5f6f-489b-ad60-4c28494f172e",
        "Code" : "MomLeftStrSecLength",
        "Name" : "左侧直段长度",
        "MDataType" : "Decimal",
        "Length" : 18,
        "Precision" : 2,
        "EnableRtrim" : true
      }, {
        "ID" : "a114b48e-e9f6-4dd0-b343-e4eb1b745d73",
        "LabelID" : "MomRightStrSecLength",
        "ChildAssociations" : [ ],
        "ColumnID" : "af93eca4-6fe7-48be-9aa3-975a04697c11",
        "Code" : "MomRightStrSecLength",
        "Name" : "右侧直段长度",
        "MDataType" : "Decimal",
        "Length" : 18,
        "Precision" : 2,
        "EnableRtrim" : true
      }, {
        "ID" : "ff577b0a-c244-4394-882a-b7ede8aa18bf",
        "LabelID" : "MomBendingRadius",
        "ChildAssociations" : [ ],
        "ColumnID" : "16984c98-0a9f-4886-a248-ddfeefbd7726",
        "Code" : "MomBendingRadius",
        "Name" : "弯曲半径",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "6ca6ecd1-c806-4cef-affd-cdb3445f5609",
        "LabelID" : "MomCreateEdit",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "9381daa4-6da8-410a-95e7-af35409fdad5",
          "LabelID" : "MomCreateEdit_CreatedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "a73f0712-6b45-4271-a6af-be1e1accd61d",
          "Code" : "MomCreateEdit_CreatedBy",
          "Name" : "创建人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "2a9b5d51-af82-4429-9f3d-8b6583d9c7a5",
          "LabelID" : "MomCreateEdit_CreatedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "ca552a8e-ba3d-4485-a308-6b010412a591",
          "Code" : "MomCreateEdit_CreatedOn",
          "Name" : "创建时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "e002a736-0c71-40ae-8de7-80c173055673",
          "LabelID" : "MomCreateEdit_LastChangedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "0d6d8e45-ee0d-400f-b5e8-00a84beed6be",
          "Code" : "MomCreateEdit_LastChangedBy",
          "Name" : "最后修改人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "3f2364d1-cff7-4ea4-b8d9-24e08eef4060",
          "LabelID" : "MomCreateEdit_LastChangedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "fdf297ee-08c3-4ff3-9453-7bba6b213dad",
          "Code" : "MomCreateEdit_LastChangedOn",
          "Name" : "最后修改时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        } ],
        "ColumnID" : "a80b0d3e-a371-4a47-80f8-c98b5d82f70b",
        "Code" : "MomCreateEdit",
        "Name" : "数据新增和更新的人和时间",
        "MDataType" : "String",
        "Length" : 36,
        "IsUdt" : true,
        "EnableRtrim" : true,
        "UdtID" : "21a5a440-523f-4558-a432-7d71b5e19dfe",
        "UdtName" : "更新信息",
        "MappingRelation" : [ {
          "e002a736-0c71-40ae-8de7-80c173055673" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
        }, {
          "3f2364d1-cff7-4ea4-b8d9-24e08eef4060" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
        }, {
          "9381daa4-6da8-410a-95e7-af35409fdad5" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
        }, {
          "2a9b5d51-af82-4429-9f3d-8b6583d9c7a5" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
        } ]
      }, {
        "ID" : "48060af9-8dd4-4c38-963d-0282f1083961",
        "LabelID" : "MomlsAbandon",
        "ChildAssociations" : [ ],
        "ColumnID" : "d02dbf84-e862-401b-bacc-ef831704cf1e",
        "Code" : "MomlsAbandon",
        "Name" : "是否弃用(0:否，1: 是)",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "cd593686-885c-4f17-931b-aa9d863bdc4f",
        "LabelID" : "MomDataState",
        "ChildAssociations" : [ ],
        "ColumnID" : "993618fc-2124-4808-b6d9-d0d0b7c89860",
        "Code" : "MomDataState",
        "Name" : "数据状态(0:有效，1:无效)",
        "MDataType" : "Boolean",
        "Length" : 1,
        "EnableRtrim" : true
      }, {
        "ID" : "f535ee39-7e1d-4788-b1f2-71dc8fd50480",
        "LabelID" : "MomDrawFileUP",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "10411589-2c94-4b66-bd87-87ae30322d6b",
          "LabelID" : "MomDrawFileUP_AttachmentInfo",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "9da0fd67-ce90-494b-a6b7-2470b60ec7f9",
          "Code" : "MomDrawFileUP_AttachmentInfo",
          "Name" : "附件信息",
          "MDataType" : "String",
          "EnableRtrim" : true
        } ],
        "ColumnID" : "9da0fd67-ce90-494b-a6b7-2470b60ec7f9",
        "Code" : "MomDrawFileUP",
        "Name" : "简图上传",
        "MDataType" : "Text",
        "IsUdt" : true,
        "EnableRtrim" : true,
        "UdtID" : "ee86e96e-6d51-48c7-9e92-9b7dfe3b43b6",
        "UdtName" : "附件信息",
        "MappingRelation" : [ {
          "10411589-2c94-4b66-bd87-87ae30322d6b" : "ee86e96e-6d51-48c7-9e92-9b7dfe3b43b6"
        } ]
      }, {
        "ID" : "30d49d85-5fcc-4707-b59a-aab15165a701",
        "LabelID" : "MomImg",
        "ChildAssociations" : [ ],
        "ColumnID" : "64ef9f69-c3c9-415a-b395-fe51a316ae4a",
        "Code" : "MomImg",
        "Name" : "简图图片",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "29b425c3-9d52-4878-9ef1-376c0da4c6ce",
        "LabelID" : "MomTemplateValue",
        "ChildAssociations" : [ ],
        "ColumnID" : "698fe260-1007-46c7-b843-19532ed04cad",
        "Code" : "MomTemplateValue",
        "Name" : "模板取值",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGJTWH.DGMOMGLHQYWGJTWH.Back.DGMOMGLHQYWGJTWH.DGMOMGLHQYWGJTWH.MomTemplateValue.1",
          "Index" : 0,
          "IsDefaultEnum" : false,
          "StringIndex" : "1",
          "Value" : "1",
          "Name" : "是"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGJTWH.DGMOMGLHQYWGJTWH.Back.DGMOMGLHQYWGJTWH.DGMOMGLHQYWGJTWH.MomTemplateValue.0",
          "Index" : 1,
          "IsDefaultEnum" : true,
          "StringIndex" : "0",
          "Value" : "0",
          "Name" : "否"
        } ]
      } ],
      "RefObjectName" : "c793d118-15ca-4670-ab31-f2f687569c78",
      "LogicDeleteControlInfo" : {
        "EnableLogicDelete" : true,
        "LogicDeleteControlElementId" : "cd593686-885c-4f17-931b-aa9d863bdc4f"
      },
      "ColumnGenerateID" : {
        "ColumnParameters" : [ ],
        "ElementID" : "5201cd19-5605-4a91-b493-cd0e1bb4a441",
        "GenerateType" : "Guid"
      },
      "ContainConstraints" : [ {
        "ID" : "bbd8f095-fb31-4645-92f1-81208f77a3e2",
        "Code" : "wgjtbh",
        "Name" : "弯管简图编号",
        "ConstraintMessage" : "弯管简图编号不可重复!",
        "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGJTWH.DGMOMGLHQYWGJTWH.Back.DGMOMGLHQYWGJTWH.DGMOMGLHQYWGJTWH.wgjtbh",
        "ElementList" : [ {
          "ID" : "a5964f23-ef03-4442-ac57-716844669dcf",
          "LabelID" : "MombendCode",
          "ChildAssociations" : [ ],
          "ColumnID" : "b222ae77-c2a9-437b-b3ce-248134e46cea",
          "Code" : "MombendCode",
          "Name" : "简图编号",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        } ]
      } ],
      "BelongModelID" : "58b6edfa-f29e-44da-9c9b-6215f2908477"
    },
    "Variables" : {
      "ID" : "97a0659c-00e6-4c82-bb42-b7fa98927b67",
      "Code" : "DGMOMGLHQYWGJTWHVariable",
      "Name" : "弯管简图维护变量",
      "I18nResourceInfoPrefix" : ""
    },
    "BizMgrActions" : [ {
      "ID" : "0591015a-1a39-4140-80a2-e58d824559f1",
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
    }, {
      "ID" : "e64cc1c4-e09d-4fae-bd7a-08b4041ed3d7",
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