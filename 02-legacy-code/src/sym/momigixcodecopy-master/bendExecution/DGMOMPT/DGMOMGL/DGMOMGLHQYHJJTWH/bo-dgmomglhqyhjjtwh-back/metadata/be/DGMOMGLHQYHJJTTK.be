{
  "Header" : {
    "Code" : "DGMOMGLHQYHJJTTK",
    "Type" : "GSPBusinessEntity",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJJTWH.DGMOMGLHQYHJJTWH.Back",
    "CertId" : null,
    "Name" : "焊接简图图库",
    "FileName" : "DGMOMGLHQYHJJTTK.be",
    "BizobjectID" : "fd347d3a-a2c3-70ec-bfee-ee052dfa8132",
    "Language" : null,
    "Extendable" : false,
    "ID" : "f1288fc5-e5ad-47f8-8ab2-5a87610d2d95",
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
      "ID" : "465fef24-bfba-433c-8e9c-1ebdbb881dbf",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJJTWH.DGMOMGLHQYHJJTWH.Back",
      "Code" : "DGMOMGLHQYHJJTTK.be",
      "Name" : "DGMOMGLHQYHJJTTK.be",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "fd347d3a-a2c3-70ec-bfee-ee052dfa8132"
    }
  } ],
  "Content" : {
    "ID" : "f1288fc5-e5ad-47f8-8ab2-5a87610d2d95",
    "Code" : "DGMOMGLHQYHJJTTK",
    "Name" : "焊接简图图库",
    "GeneratingAssembly" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJJTWH.DGMOMGLHQYHJJTWH.Back",
    "IsUseNamespaceConfig" : true,
    "VersionControlInfo" : {
      "VersionControlElementId" : "ef1e0a42-ec50-47d8-9012-2a0e5b5431ab"
    },
    "IsSimplifyGen" : true,
    "MainObject" : {
      "ID" : "4b707fcf-99d1-48d2-94ef-15c2eea681f2",
      "Code" : "DGMOMGLHQYHJJTTK",
      "Name" : "焊接简图图库",
      "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJJTWH.DGMOMGLHQYHJJTWH.Back.DGMOMGLHQYHJJTTK.DGMOMGLHQYHJJTTK",
      "ContainElements" : [ {
        "ID" : "5782ec6c-3b0b-44ad-b6b3-93a652b5d466",
        "LabelID" : "ID",
        "ChildAssociations" : [ ],
        "ColumnID" : "85f6bae7-7d7b-47fd-9ce1-255d0a7b8222",
        "Code" : "ID",
        "Name" : "主键",
        "MDataType" : "String",
        "Length" : 36,
        "IsRequire" : true,
        "EnableRtrim" : true
      }, {
        "ID" : "ef1e0a42-ec50-47d8-9012-2a0e5b5431ab",
        "LabelID" : "Version",
        "ChildAssociations" : [ ],
        "ColumnID" : "4d47dea7-0e6a-4b42-8135-9a056b697a15",
        "Code" : "Version",
        "Name" : "版本",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "b7b7536c-1b46-415f-a191-9b2c4296e62f",
        "LabelID" : "DiagramName",
        "ChildAssociations" : [ ],
        "ColumnID" : "f279b1a2-ca9c-4635-b016-d513515e4140",
        "Code" : "DiagramName",
        "Name" : "简图名称",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "38e0d792-d8dc-47fe-88a0-8817250f7fac",
        "LabelID" : "DiagramCode",
        "ChildAssociations" : [ ],
        "ColumnID" : "9c01abdf-96d7-4224-ba1d-da881011264d",
        "Code" : "DiagramCode",
        "Name" : "简图编号",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "97e48012-dd8b-4dbf-bae7-c042b3200a5f",
        "LabelID" : "DiagramFileUP",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "62d494d6-146d-425b-b07d-87a38a3637f1",
          "LabelID" : "DiagramFileUP_AttachmentInfo",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "2129788a-690e-43f5-9d0c-40ab20422f4a",
          "Code" : "DiagramFileUP_AttachmentInfo",
          "Name" : "附件信息",
          "MDataType" : "String",
          "EnableRtrim" : true
        } ],
        "ColumnID" : "2129788a-690e-43f5-9d0c-40ab20422f4a",
        "Code" : "DiagramFileUP",
        "Name" : "简图上传",
        "MDataType" : "Text",
        "IsUdt" : true,
        "EnableRtrim" : true,
        "UdtID" : "ee86e96e-6d51-48c7-9e92-9b7dfe3b43b6",
        "UdtName" : "附件信息",
        "MappingRelation" : [ {
          "62d494d6-146d-425b-b07d-87a38a3637f1" : "ee86e96e-6d51-48c7-9e92-9b7dfe3b43b6"
        } ]
      }, {
        "ID" : "d6397715-2f68-45d4-b6a9-48d07114502b",
        "LabelID" : "DiagramFileimg",
        "ChildAssociations" : [ ],
        "ColumnID" : "6bec511b-f313-4fd2-9c69-8f607fb04a84",
        "Code" : "DiagramFileimg",
        "Name" : "简图图片",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "69e7c86a-13f0-4ca6-af1c-030a71e4d7f6",
        "LabelID" : "MomISendVal",
        "ChildAssociations" : [ ],
        "ColumnID" : "2cf66213-bdf9-474d-9f76-cd00b36718d7",
        "Code" : "MomISendVal",
        "Name" : "是否传值(弃用)",
        "MDataType" : "Boolean",
        "Length" : 1,
        "EnableRtrim" : true
      }, {
        "ID" : "8a14adc2-717c-44b9-8fff-6ab26b84ad01",
        "LabelID" : "MomCreateEdit",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "983b75bb-5687-4b16-9d2f-b4bdddfbb6c1",
          "LabelID" : "MomCreateEdit_CreatedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "8dc2d4e0-fd97-435c-b3b3-be31e8b4f4d9",
          "Code" : "MomCreateEdit_CreatedBy",
          "Name" : "创建人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "ef22eb1b-4ce2-4ab8-914e-e9926e42566b",
          "LabelID" : "MomCreateEdit_CreatedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "7125c201-3ac3-4af3-aa5c-024e29fa9062",
          "Code" : "MomCreateEdit_CreatedOn",
          "Name" : "创建时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "8105d455-0646-451f-ad4b-70c44db2a1cd",
          "LabelID" : "MomCreateEdit_LastChangedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "e2d2b2f5-ef7d-434a-a578-7b3172d54a7a",
          "Code" : "MomCreateEdit_LastChangedBy",
          "Name" : "最后修改人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "e32eafe6-31b8-4cec-bc0a-7565e23bd94f",
          "LabelID" : "MomCreateEdit_LastChangedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "a1c7fb05-0a73-44ce-9af1-c890d725873b",
          "Code" : "MomCreateEdit_LastChangedOn",
          "Name" : "最后修改时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        } ],
        "ColumnID" : "7ecf99ef-5b42-4896-869d-9eea96cd1c2b",
        "Code" : "MomCreateEdit",
        "Name" : "数据新增和更新的人和时间",
        "MDataType" : "String",
        "Length" : 36,
        "IsUdt" : true,
        "EnableRtrim" : true,
        "UdtID" : "21a5a440-523f-4558-a432-7d71b5e19dfe",
        "UdtName" : "更新信息",
        "MappingRelation" : [ {
          "e32eafe6-31b8-4cec-bc0a-7565e23bd94f" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
        }, {
          "983b75bb-5687-4b16-9d2f-b4bdddfbb6c1" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
        }, {
          "8105d455-0646-451f-ad4b-70c44db2a1cd" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
        }, {
          "ef22eb1b-4ce2-4ab8-914e-e9926e42566b" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
        } ]
      }, {
        "ID" : "5550da37-b477-4bd2-a1ea-b80a09908830",
        "LabelID" : "MomlsAbandon",
        "ChildAssociations" : [ ],
        "ColumnID" : "b4fa52b6-ee1b-46f5-a50e-3acaa1ce07f0",
        "Code" : "MomlsAbandon",
        "Name" : "是否弃用(0:否，1: 是)",
        "MDataType" : "Boolean",
        "Length" : 1,
        "EnableRtrim" : true
      }, {
        "ID" : "4bcfdf95-8d7c-4bcf-a905-38235898ac1c",
        "LabelID" : "MomDataState",
        "ChildAssociations" : [ ],
        "ColumnID" : "5229aa71-4c1a-48a8-9f3b-0656fb3d3d78",
        "Code" : "MomDataState",
        "Name" : "数据状态(0:有效，1:无效)",
        "MDataType" : "Boolean",
        "Length" : 1,
        "EnableRtrim" : true
      }, {
        "ID" : "a2ce7666-e577-4061-a539-6c5efcc461fd",
        "LabelID" : "MomTemplateValue",
        "ChildAssociations" : [ ],
        "ColumnID" : "2cbf6a2a-e5d2-4baa-81a2-729b4b71d071",
        "Code" : "MomTemplateValue",
        "Name" : "模板取值",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJJTWH.DGMOMGLHQYHJJTWH.Back.DGMOMGLHQYHJJTTK.DGMOMGLHQYHJJTTK.MomTemplateValue.1",
          "Index" : 0,
          "IsDefaultEnum" : false,
          "StringIndex" : "1",
          "Value" : "1",
          "Name" : "是"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJJTWH.DGMOMGLHQYHJJTWH.Back.DGMOMGLHQYHJJTTK.DGMOMGLHQYHJJTTK.MomTemplateValue.0",
          "Index" : 1,
          "IsDefaultEnum" : true,
          "StringIndex" : "0",
          "Value" : "0",
          "Name" : "否"
        } ]
      } ],
      "RefObjectName" : "5859af83-fde8-47c0-b628-18d4e8aec802",
      "LogicDeleteControlInfo" : {
        "EnableLogicDelete" : true,
        "LogicDeleteControlElementId" : "4bcfdf95-8d7c-4bcf-a905-38235898ac1c"
      },
      "ColumnGenerateID" : {
        "ColumnParameters" : [ ],
        "ElementID" : "5782ec6c-3b0b-44ad-b6b3-93a652b5d466",
        "GenerateType" : "Guid"
      },
      "ContainConstraints" : [ {
        "ID" : "c5a83842-0e57-4c08-8e1b-208fe0655ce0",
        "Code" : "jt编号",
        "Name" : "简图编号",
        "ConstraintMessage" : "简图编号不能重复!",
        "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJJTWH.DGMOMGLHQYHJJTWH.Back.DGMOMGLHQYHJJTTK.DGMOMGLHQYHJJTTK.jt编号",
        "ElementList" : [ {
          "ID" : "38e0d792-d8dc-47fe-88a0-8817250f7fac",
          "LabelID" : "DiagramCode",
          "ChildAssociations" : [ ],
          "ColumnID" : "9c01abdf-96d7-4224-ba1d-da881011264d",
          "Code" : "DiagramCode",
          "Name" : "简图编号",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        } ]
      }, {
        "ID" : "6aa5fdbe-f01a-4258-8bf5-ab7dea6eaaf3",
        "Code" : "jtmc",
        "Name" : "简图名称",
        "ConstraintMessage" : "简图名称不能重复!",
        "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJJTWH.DGMOMGLHQYHJJTWH.Back.DGMOMGLHQYHJJTTK.DGMOMGLHQYHJJTTK.jtmc",
        "ElementList" : [ {
          "ID" : "b7b7536c-1b46-415f-a191-9b2c4296e62f",
          "LabelID" : "DiagramName",
          "ChildAssociations" : [ ],
          "ColumnID" : "f279b1a2-ca9c-4635-b016-d513515e4140",
          "Code" : "DiagramName",
          "Name" : "简图名称",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        } ]
      } ],
      "BelongModelID" : "f1288fc5-e5ad-47f8-8ab2-5a87610d2d95"
    },
    "Variables" : {
      "ID" : "c9c3c5f0-e94f-4bb7-8f88-ab7c4296af7a",
      "Code" : "DGMOMGLHQYHJJTTKVariable",
      "Name" : "焊接简图图库变量",
      "I18nResourceInfoPrefix" : ""
    },
    "BizMgrActions" : [ {
      "ID" : "0f05febd-4e63-4cf1-886f-6cf0ea243eba",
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
      "ID" : "d3c3510f-e592-49f1-8365-5c210657c2ac",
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
    "ComponentAssemblyName" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJJTWH.DGMOMGLHQYHJJTWH.Back"
  },
  "ExtendRule" : null,
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYHJJTWH/bo-dgmomglhqyhjjtwh-back/metadata/be",
  "ExtendProperty" : "{\"enableEntryBills\":false}",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}