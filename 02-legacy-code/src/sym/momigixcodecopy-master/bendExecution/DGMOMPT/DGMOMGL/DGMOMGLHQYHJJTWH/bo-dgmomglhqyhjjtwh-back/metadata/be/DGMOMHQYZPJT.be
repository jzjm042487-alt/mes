{
  "Header" : {
    "Code" : "DGMOMHQYZPJT",
    "Type" : "GSPBusinessEntity",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJJTWH.DGMOMGLHQYHJJTWH.Back",
    "CertId" : null,
    "Name" : "装配简图",
    "FileName" : "DGMOMHQYZPJT.be",
    "BizobjectID" : "fd347d3a-a2c3-70ec-bfee-ee052dfa8132",
    "Language" : null,
    "Extendable" : false,
    "ID" : "9e0564f8-901e-43b4-9d6c-13b76af43ed9",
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
      "ID" : "f6a7f6a1-0417-49cc-a9fc-abd315c7f6f9",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJJTWH.DGMOMGLHQYHJJTWH.Back",
      "Code" : "DGMOMHQYZPJT.be",
      "Name" : "DGMOMHQYZPJT.be",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "fd347d3a-a2c3-70ec-bfee-ee052dfa8132"
    }
  } ],
  "Content" : {
    "ID" : "9e0564f8-901e-43b4-9d6c-13b76af43ed9",
    "Code" : "DGMOMHQYZPJT",
    "Name" : "装配简图",
    "GeneratingAssembly" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJJTWH.DGMOMGLHQYHJJTWH.Back",
    "IsUseNamespaceConfig" : true,
    "VersionControlInfo" : {
      "VersionControlElementId" : "5b4fc89a-4b4c-43d7-9e15-c94a2a480ddb"
    },
    "IsSimplifyGen" : true,
    "MainObject" : {
      "ID" : "b02204d0-cc2f-407e-afe4-ac59755eca87",
      "Code" : "DGMOMHQYZPJT",
      "Name" : "装配简图",
      "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJJTWH.DGMOMGLHQYHJJTWH.Back.DGMOMHQYZPJT.DGMOMHQYZPJT",
      "ContainElements" : [ {
        "ID" : "b831747f-8891-423d-9859-94833a36333a",
        "LabelID" : "ID",
        "ChildAssociations" : [ ],
        "ColumnID" : "dbb06c30-a188-4f79-8782-43783adf451d",
        "Code" : "ID",
        "Name" : "主键",
        "MDataType" : "String",
        "Length" : 36,
        "IsRequire" : true,
        "EnableRtrim" : true
      }, {
        "ID" : "5b4fc89a-4b4c-43d7-9e15-c94a2a480ddb",
        "LabelID" : "Version",
        "ChildAssociations" : [ ],
        "ColumnID" : "1df7061f-0ddb-45de-834b-918cd2804c88",
        "Code" : "Version",
        "Name" : "版本",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "41f9db99-82ef-4090-bb85-c12fddb11d98",
        "LabelID" : "DiagramName",
        "ChildAssociations" : [ ],
        "ColumnID" : "1ee6266d-f57b-49b4-bd26-dd08bca930b7",
        "Code" : "DiagramName",
        "Name" : "简图名称",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "c805b617-b7b5-43ef-8c1b-4cdb3ed8efd8",
        "LabelID" : "DiagramCode",
        "ChildAssociations" : [ ],
        "ColumnID" : "98689ff6-9602-43d6-a6a3-5b20143575d1",
        "Code" : "DiagramCode",
        "Name" : "简图编号",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "a7f89dbc-8a96-4c65-aa22-bb8e71d6ef49",
        "LabelID" : "DiagramFileUP",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "698e68fa-6144-484e-9bf3-99de693459e9",
          "LabelID" : "DiagramFileUP_AttachmentInfo",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "22cef0c1-5e6a-4729-ad00-9a6dca3002e6",
          "Code" : "DiagramFileUP_AttachmentInfo",
          "Name" : "附件信息",
          "MDataType" : "String",
          "EnableRtrim" : true
        } ],
        "ColumnID" : "22cef0c1-5e6a-4729-ad00-9a6dca3002e6",
        "Code" : "DiagramFileUP",
        "Name" : "简图上传",
        "MDataType" : "Text",
        "IsUdt" : true,
        "EnableRtrim" : true,
        "UdtID" : "ee86e96e-6d51-48c7-9e92-9b7dfe3b43b6",
        "UdtName" : "附件信息",
        "MappingRelation" : [ {
          "698e68fa-6144-484e-9bf3-99de693459e9" : "ee86e96e-6d51-48c7-9e92-9b7dfe3b43b6"
        } ]
      }, {
        "ID" : "b58d1af9-7f68-47dc-9052-d5a73d7f35af",
        "LabelID" : "DiagramFileimg",
        "ChildAssociations" : [ ],
        "ColumnID" : "de7c3fd5-d800-4725-b275-6bf4f3aac606",
        "Code" : "DiagramFileimg",
        "Name" : "简图图片",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "5fd1fe9f-095a-4e49-941e-67dd7007c7be",
        "LabelID" : "MomCreateEdit",
        "ChildAssociations" : [ ],
        "ColumnID" : "35e6424e-c623-4630-83d8-d7c4d4d5c4d8",
        "Code" : "MomCreateEdit",
        "Name" : "数据新增和更新的人和时间",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "d759372a-b423-4459-9fe4-972b1129baea",
        "LabelID" : "MomlsAbandon",
        "ChildAssociations" : [ ],
        "ColumnID" : "e0fe030f-acfb-48f1-adc5-699ab128afdb",
        "Code" : "MomlsAbandon",
        "Name" : "是否弃用(0:否，1: 是)",
        "MDataType" : "Boolean",
        "Length" : 1,
        "EnableRtrim" : true
      }, {
        "ID" : "b5474329-96d4-4221-a52b-9c638ed59842",
        "LabelID" : "MomDataState",
        "ChildAssociations" : [ ],
        "ColumnID" : "61e1d49c-e4d0-4a75-997c-07d6efbdb3b1",
        "Code" : "MomDataState",
        "Name" : "数据状态(0:有效，1:无效)",
        "MDataType" : "Boolean",
        "Length" : 1,
        "EnableRtrim" : true
      } ],
      "RefObjectName" : "a7bedaba-e826-4680-be83-8e1c887ffb07",
      "ColumnGenerateID" : {
        "ColumnParameters" : [ ],
        "ElementID" : "b831747f-8891-423d-9859-94833a36333a",
        "GenerateType" : "Guid"
      },
      "BelongModelID" : "9e0564f8-901e-43b4-9d6c-13b76af43ed9"
    },
    "Variables" : {
      "ID" : "e139c01f-4962-42a5-ac55-976ff8ef3f34",
      "Code" : "DGMOMHQYZPJTVariable",
      "Name" : "装配简图变量",
      "I18nResourceInfoPrefix" : ""
    },
    "BizMgrActions" : [ {
      "ID" : "2e9ce2b8-efb7-4ea8-91da-a9d6bdfc2d67",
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
      "ID" : "5faef06b-bb30-4d0c-a475-81e06b630292",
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