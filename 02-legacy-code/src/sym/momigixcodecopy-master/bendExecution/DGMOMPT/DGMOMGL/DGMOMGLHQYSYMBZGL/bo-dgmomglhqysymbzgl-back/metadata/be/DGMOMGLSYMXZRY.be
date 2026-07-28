{
  "Header" : {
    "Code" : "DGMOMGLSYMXZRY",
    "Type" : "GSPBusinessEntity",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSYMBZGL.DGMOMGLHQYSYMBZGL.Back",
    "CertId" : null,
    "Name" : "协作人员",
    "FileName" : "DGMOMGLSYMXZRY.be",
    "BizobjectID" : "48ad40ac-bad5-bfdc-b9aa-a8bc0864dc39",
    "Language" : null,
    "Extendable" : false,
    "ID" : "b3a43e6f-d6a8-4f96-bdf4-7b9431c8a4b2",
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
      "ID" : "c31ae4d9-8ee1-43ec-a526-09720fb3f4c9",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.Gsp.Sys.User",
      "Code" : "GspUser",
      "Name" : "用户",
      "Type" : "GSPBusinessEntity",
      "BizobjectID" : "User"
    }
  }, {
    "DependentMetadata" : {
      "ID" : "6747efdd-d6f6-4fc8-9bef-8c129a22c5b0",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSYMBZGL.DGMOMGLHQYSYMBZGL.Back",
      "Code" : "DGMOMGLSYMXZRY.be",
      "Name" : "DGMOMGLSYMXZRY.be",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "48ad40ac-bad5-bfdc-b9aa-a8bc0864dc39"
    }
  } ],
  "Content" : {
    "ID" : "b3a43e6f-d6a8-4f96-bdf4-7b9431c8a4b2",
    "Code" : "DGMOMGLSYMXZRY",
    "Name" : "协作人员",
    "GeneratingAssembly" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSYMBZGL.DGMOMGLHQYSYMBZGL.Back",
    "IsUseNamespaceConfig" : true,
    "VersionControlInfo" : {
      "VersionControlElementId" : "813bd5d9-4024-4d44-b98c-aa167b4ac4bb"
    },
    "IsSimplifyGen" : true,
    "MainObject" : {
      "ID" : "2041bff3-a67b-4ff7-a953-b5f92685bbb8",
      "Code" : "DGMOMGLSYMXZRY",
      "Name" : "协作人员",
      "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSYMBZGL.DGMOMGLHQYSYMBZGL.Back.DGMOMGLSYMXZRY.DGMOMGLSYMXZRY",
      "ContainElements" : [ {
        "ID" : "46bbf381-5837-4b4e-8da0-89df1effa6c2",
        "LabelID" : "ID",
        "ChildAssociations" : [ ],
        "ColumnID" : "0cabe5f1-51c8-4d6e-bab2-96a714668d3e",
        "Code" : "ID",
        "Name" : "主键",
        "MDataType" : "String",
        "Length" : 36,
        "IsRequire" : true,
        "EnableRtrim" : true
      }, {
        "ID" : "813bd5d9-4024-4d44-b98c-aa167b4ac4bb",
        "LabelID" : "Version",
        "ChildAssociations" : [ ],
        "ColumnID" : "44a093f3-f2fe-47bb-8714-64be0c63a8e9",
        "Code" : "Version",
        "Name" : "版本",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "c09d78fe-987a-47de-9221-200174225772",
        "LabelID" : "MomCreateEdit",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "8ab1a1d6-1918-443e-b016-24dde13699cb",
          "LabelID" : "MomCreateEdit_CreatedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "32c32b2d-1730-4536-a772-c69522864a29",
          "Code" : "MomCreateEdit_CreatedBy",
          "Name" : "创建人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "4688190d-ade8-467b-b410-40e823f0423d",
          "LabelID" : "MomCreateEdit_CreatedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "cda1913f-9489-4c70-a4f4-a0c1d282a7a5",
          "Code" : "MomCreateEdit_CreatedOn",
          "Name" : "创建时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "10192108-4dd9-42e1-8bcd-c18d5d9fbff5",
          "LabelID" : "MomCreateEdit_LastChangedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "ee664701-9865-40b2-b7c0-1ca46139785c",
          "Code" : "MomCreateEdit_LastChangedBy",
          "Name" : "最后修改人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "c1bc6df2-a100-464a-a3a0-2b037e293468",
          "LabelID" : "MomCreateEdit_LastChangedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "648d9dba-8ce4-4357-ae13-ad36406eb184",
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
          "c1bc6df2-a100-464a-a3a0-2b037e293468" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
        }, {
          "10192108-4dd9-42e1-8bcd-c18d5d9fbff5" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
        }, {
          "8ab1a1d6-1918-443e-b016-24dde13699cb" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
        }, {
          "4688190d-ade8-467b-b410-40e823f0423d" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
        } ]
      }, {
        "ID" : "973a11ce-7e69-44c1-8b9e-a9a28b34a598",
        "LabelID" : "MomDataState",
        "ChildAssociations" : [ ],
        "ColumnID" : "aa21c71d-f036-462c-982b-90d991880582",
        "Code" : "MomDataState",
        "Name" : "数据状态(0:有效，1:无效)----",
        "MDataType" : "Boolean",
        "Length" : 1,
        "EnableRtrim" : true
      }, {
        "ID" : "69b1da68-c61e-4801-88bc-feee20c23b22",
        "LabelID" : "CollaboratingPersonnel",
        "ChildAssociations" : [ {
          "ID" : "0d64d109-d2c1-46a4-b137-252efa9cc124",
          "RefElementCollection" : [ {
            "ID" : "fecacd5b-9f56-4092-a944-173595b1274c",
            "LabelID" : "CollaboratingPersonnel_ID",
            "ChildAssociations" : [ ],
            "ColumnID" : "634b6100-feab-41e0-be8f-6f30987ac7fd",
            "Code" : "ID",
            "Name" : "ID",
            "MDataType" : "String",
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "82e52824-f8e1-46a1-841f-0f65582eafac",
            "EnableRtrim" : true
          }, {
            "ID" : "0e1519ae-6ca3-412a-945f-06dac017d7d1",
            "LabelID" : "CollaboratingPersonnel_Code",
            "ChildAssociations" : [ ],
            "ColumnID" : "3c737876-3ae5-4018-960e-b9337a0afb94",
            "Code" : "Code",
            "Name" : "编号",
            "MDataType" : "String",
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "9d25e0d7-0fb7-435f-a2de-438d371b97e4",
            "EnableRtrim" : true
          }, {
            "ID" : "7ad51ba9-eb4f-4bf7-84e4-1b509b1a2408",
            "LabelID" : "CollaboratingPersonnel_Name",
            "ChildAssociations" : [ ],
            "ColumnID" : "55569631-de1d-46a5-bf27-2d9663989d58",
            "Code" : "Name",
            "Name" : "名称",
            "MDataType" : "String",
            "Length" : 36,
            "IsMultiLanguage" : true,
            "IsRefElement" : true,
            "RefElementID" : "94fd1572-613c-4973-bf79-12e33c16a9ec",
            "EnableRtrim" : true
          } ],
          "RefModelID" : "c31ae4d9-8ee1-43ec-a526-09720fb3f4c9",
          "RefModelName" : "用户",
          "RefModelCode" : "GspUser",
          "RefModelPkgName" : "Inspur.GS.Gsp.Sys.User",
          "RefObjectID" : "c8b9b61f-fc8b-4d5f-921b-4f56a3b00a08",
          "RefObjectCode" : "GspUser",
          "RefObjectName" : "用户",
          "KeyCollection" : [ {
            "RefDataModelName" : "",
            "SourceElement" : "82e52824-f8e1-46a1-841f-0f65582eafac",
            "SourceElementDisplay" : "ID",
            "TargetElement" : "69b1da68-c61e-4801-88bc-feee20c23b22",
            "TargetElementDisplay" : "协作人员id"
          } ],
          "ForeignKeyConstraintType" : 0,
          "DeleteRuleType" : 1,
          "AssoModelInfo" : {
            "MainObjCode" : "GspUser",
            "ModelConfigId" : "GspUser"
          }
        } ],
        "ColumnID" : "f68c510d-b6df-4fb5-8d19-d229637303ce",
        "Code" : "CollaboratingPersonnel",
        "Name" : "协作人员id",
        "ObjectType" : "Association",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "dcae3c9c-5d1f-4f13-9c13-973ce1628193",
        "LabelID" : "EmployeeId",
        "ChildAssociations" : [ {
          "ID" : "9773568f-05ca-46eb-9782-4e8e52a3bcd4",
          "RefElementCollection" : [ {
            "ID" : "84824c18-d66e-4f1c-92a0-20b5776f4d15",
            "LabelID" : "EmployeeId_ID",
            "ChildAssociations" : [ ],
            "ColumnID" : "634b6100-feab-41e0-be8f-6f30987ac7fd",
            "Code" : "ID",
            "Name" : "ID",
            "MDataType" : "String",
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "82e52824-f8e1-46a1-841f-0f65582eafac",
            "EnableRtrim" : true
          }, {
            "ID" : "4cf0fef8-997e-4b9f-bafe-d640473bf4dd",
            "LabelID" : "EmployeeId_Code",
            "ChildAssociations" : [ ],
            "ColumnID" : "3c737876-3ae5-4018-960e-b9337a0afb94",
            "Code" : "Code",
            "Name" : "编号",
            "MDataType" : "String",
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "9d25e0d7-0fb7-435f-a2de-438d371b97e4",
            "EnableRtrim" : true
          }, {
            "ID" : "8a195823-171e-411f-9581-fa394011f82b",
            "LabelID" : "EmployeeId_Name",
            "ChildAssociations" : [ ],
            "ColumnID" : "55569631-de1d-46a5-bf27-2d9663989d58",
            "Code" : "Name",
            "Name" : "名称",
            "MDataType" : "String",
            "Length" : 36,
            "IsMultiLanguage" : true,
            "IsRefElement" : true,
            "RefElementID" : "94fd1572-613c-4973-bf79-12e33c16a9ec",
            "EnableRtrim" : true
          } ],
          "RefModelID" : "c31ae4d9-8ee1-43ec-a526-09720fb3f4c9",
          "RefModelName" : "用户",
          "RefModelCode" : "GspUser",
          "RefModelPkgName" : "Inspur.GS.Gsp.Sys.User",
          "RefObjectID" : "c8b9b61f-fc8b-4d5f-921b-4f56a3b00a08",
          "RefObjectCode" : "GspUser",
          "RefObjectName" : "用户",
          "KeyCollection" : [ {
            "RefDataModelName" : "",
            "SourceElement" : "82e52824-f8e1-46a1-841f-0f65582eafac",
            "SourceElementDisplay" : "ID",
            "TargetElement" : "dcae3c9c-5d1f-4f13-9c13-973ce1628193",
            "TargetElementDisplay" : "当前登录人Id"
          } ],
          "ForeignKeyConstraintType" : 0,
          "DeleteRuleType" : 1,
          "AssoModelInfo" : {
            "MainObjCode" : "GspUser",
            "ModelConfigId" : "GspUser"
          }
        } ],
        "ColumnID" : "ca9cd068-136a-4195-b9c0-f596b9c88037",
        "Code" : "EmployeeId",
        "Name" : "当前登录人Id",
        "ObjectType" : "Association",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      } ],
      "RefObjectName" : "a929cdb4-4907-4139-9e32-eaab9881f3c4",
      "LogicDeleteControlInfo" : {
        "EnableLogicDelete" : true,
        "LogicDeleteControlElementId" : "973a11ce-7e69-44c1-8b9e-a9a28b34a598"
      },
      "ColumnGenerateID" : {
        "ColumnParameters" : [ ],
        "ElementID" : "46bbf381-5837-4b4e-8da0-89df1effa6c2",
        "GenerateType" : "Guid"
      },
      "BelongModelID" : "b3a43e6f-d6a8-4f96-bdf4-7b9431c8a4b2"
    },
    "Variables" : {
      "ID" : "6c96f670-50e3-4065-903b-9168787e8b0f",
      "Code" : "DGMOMGLSYMXZRYVariable",
      "Name" : "协作人员变量",
      "I18nResourceInfoPrefix" : ""
    },
    "ComponentAssemblyName" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSYMBZGL.DGMOMGLHQYSYMBZGL.Back"
  },
  "ExtendRule" : null,
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYSYMBZGL/bo-dgmomglhqysymbzgl-back/metadata/be",
  "ExtendProperty" : "{\"enableEntryBills\":false}",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}