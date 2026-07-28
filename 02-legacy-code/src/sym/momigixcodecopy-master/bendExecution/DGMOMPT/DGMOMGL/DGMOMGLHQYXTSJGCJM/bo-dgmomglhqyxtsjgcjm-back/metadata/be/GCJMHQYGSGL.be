{
  "Header" : {
    "Code" : "GCJMHQYGSGL",
    "Type" : "GSPBusinessEntity",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYXTSJGCJM.DGMOMGLHQYXTSJGCJM.Back",
    "CertId" : null,
    "Name" : "公司管理",
    "FileName" : "GCJMHQYGSGL.be",
    "BizobjectID" : "2e2ccf34-0f08-1439-96bc-32e2296a3710",
    "Language" : null,
    "Extendable" : false,
    "ID" : "5e47bf79-fec3-41fd-a648-d3d536e01f4a",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "8cb133cc-8ff8-4d77-a544-37857dd4aba7",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYXTSJGCJM.DGMOMGLHQYXTSJGCJM.Back",
      "Code" : "GCJMHQYGSGLIsDeleteMgrActionController",
      "Name" : "GCJMHQYGSGLIsDeleteMgrActionController",
      "Type" : "BEMgrComponent",
      "BizobjectID" : "2e2ccf34-0f08-1439-96bc-32e2296a3710"
    }
  }, {
    "DependentMetadata" : {
      "ID" : "a0b19650-0101-468f-ae3f-40c76c0f06b0",
      "CertId" : null,
      "NameSpace" : "Inspur.Gsp.Common.CommonUdt",
      "Code" : "BillState",
      "Name" : "状态",
      "Type" : "UnifiedDataType",
      "BizobjectID" : "CommonUdt"
    }
  }, {
    "DependentMetadata" : {
      "ID" : "2e1beb7d-ad8f-4da3-a430-c8a7f2162135",
      "CertId" : null,
      "NameSpace" : "Inspur.Gsp.Common.CommonUdt",
      "Code" : "ProcessInstance",
      "Name" : "流程实例",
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
      "ID" : "651a3186-1a89-49a4-b174-b4d3f7ce83f4",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYXTSJGCJM.DGMOMGLHQYXTSJGCJM.Back",
      "Code" : "GCJMHQYGSGLIsDeleteActionController",
      "Name" : "GCJMHQYGSGLIsDeleteActionController",
      "Type" : "BEComponent",
      "BizobjectID" : "2e2ccf34-0f08-1439-96bc-32e2296a3710"
    }
  }, {
    "DependentMetadata" : {
      "ID" : "2165196c-ac98-416a-83e5-c2239ec704ec",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYXTSJGCJM.DGMOMGLHQYXTSJGCJM.Back",
      "Code" : "GCJMHQYGSGL.be",
      "Name" : "GCJMHQYGSGL.be",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "2e2ccf34-0f08-1439-96bc-32e2296a3710"
    }
  } ],
  "Content" : {
    "ID" : "5e47bf79-fec3-41fd-a648-d3d536e01f4a",
    "Code" : "GCJMHQYGSGL",
    "Name" : "公司管理",
    "GeneratingAssembly" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYXTSJGCJM.DGMOMGLHQYXTSJGCJM.Back",
    "IsUseNamespaceConfig" : true,
    "VersionControlInfo" : {
      "VersionControlElementId" : "ff20727c-9d01-44a5-8db5-528a7ca4eed2"
    },
    "IsSimplifyGen" : true,
    "MainObject" : {
      "ID" : "107d3b92-3942-45ef-b81b-af84b72d9958",
      "Code" : "GCJMHQYGSGL",
      "Name" : "公司管理",
      "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYXTSJGCJM.DGMOMGLHQYXTSJGCJM.Back.GCJMHQYGSGL.GCJMHQYGSGL",
      "ContainElements" : [ {
        "ID" : "b0207d1d-650c-451e-ac0d-748ddce70ade",
        "LabelID" : "ID",
        "ChildAssociations" : [ ],
        "ColumnID" : "be22b208-7a5b-486d-9228-262ccd647b5d",
        "Code" : "ID",
        "Name" : "主键",
        "MDataType" : "String",
        "Length" : 36,
        "IsRequire" : true,
        "EnableRtrim" : true
      }, {
        "ID" : "ff20727c-9d01-44a5-8db5-528a7ca4eed2",
        "LabelID" : "Version",
        "ChildAssociations" : [ ],
        "ColumnID" : "0e680f9c-c161-4c46-bfeb-1746ee947855",
        "Code" : "Version",
        "Name" : "版本",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "99a7f606-b9a2-4aef-83ce-b0c366e4e2a3",
        "LabelID" : "BillStatus",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "62e2eafe-fe30-4ad3-85cc-20dfc7bb2b96",
          "LabelID" : "BillStatus_BillStatus",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "ca8f4bd5-c386-47a3-8b87-6284cd05e11f",
          "Code" : "BillStatus_BillStatus",
          "Name" : "状态",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        } ],
        "ColumnID" : "ca8f4bd5-c386-47a3-8b87-6284cd05e11f",
        "Code" : "BillStatus",
        "Name" : "状态",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "IsUdt" : true,
        "EnableRtrim" : true,
        "UdtID" : "a0b19650-0101-468f-ae3f-40c76c0f06b0",
        "UdtName" : "状态",
        "EnumIndexType" : 0,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYXTSJGCJM.DGMOMGLHQYXTSJGCJM.Back.GCJMHQYGSGL.GCJMHQYGSGL.BillStatus.Billing",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "Name" : "制单",
          "StringIndex" : "",
          "Value" : "Billing"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYXTSJGCJM.DGMOMGLHQYXTSJGCJM.Back.GCJMHQYGSGL.GCJMHQYGSGL.BillStatus.SubmitApproval",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "Name" : "提交审批",
          "StringIndex" : "",
          "Value" : "SubmitApproval"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYXTSJGCJM.DGMOMGLHQYXTSJGCJM.Back.GCJMHQYGSGL.GCJMHQYGSGL.BillStatus.Approved",
          "Index" : 2,
          "IsDefaultEnum" : false,
          "Name" : "审批通过",
          "StringIndex" : "",
          "Value" : "Approved"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYXTSJGCJM.DGMOMGLHQYXTSJGCJM.Back.GCJMHQYGSGL.GCJMHQYGSGL.BillStatus.ApprovalNotPassed",
          "Index" : 3,
          "IsDefaultEnum" : false,
          "Name" : "审批不通过",
          "StringIndex" : "",
          "Value" : "ApprovalNotPassed"
        } ],
        "MappingRelation" : [ {
          "62e2eafe-fe30-4ad3-85cc-20dfc7bb2b96" : "a0b19650-0101-468f-ae3f-40c76c0f06b0"
        } ]
      }, {
        "ID" : "5cbdd5c7-91aa-45ef-9997-d33226435ec7",
        "LabelID" : "ProcessInstance",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "fae511a5-e519-4c64-843b-cdbb500d53c9",
          "LabelID" : "ProcessInstance_ProcessInstance",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "ffa0c1ac-2aab-4c19-b75d-bb84b1d2e03b",
          "Code" : "ProcessInstance_ProcessInstance",
          "Name" : "",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        } ],
        "ColumnID" : "ffa0c1ac-2aab-4c19-b75d-bb84b1d2e03b",
        "Code" : "ProcessInstance",
        "Name" : "流程实例",
        "MDataType" : "String",
        "Length" : 36,
        "IsUdt" : true,
        "EnableRtrim" : true,
        "UdtID" : "2e1beb7d-ad8f-4da3-a430-c8a7f2162135",
        "UdtName" : "流程实例",
        "MappingRelation" : [ {
          "fae511a5-e519-4c64-843b-cdbb500d53c9" : "2e1beb7d-ad8f-4da3-a430-c8a7f2162135"
        } ]
      }, {
        "ID" : "85b66117-929b-4b9c-bdaa-06b5481551a3",
        "LabelID" : "MomSerialNumber",
        "ChildAssociations" : [ ],
        "ColumnID" : "a0f9729f-4c5b-4f12-b8bc-f4a1bb79fb1b",
        "Code" : "MomSerialNumber",
        "Name" : "序号",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "9b58579b-11d5-4540-99c5-4e7f3f07e1e3",
        "LabelID" : "MomCompanyCode",
        "ChildAssociations" : [ ],
        "ColumnID" : "cf0c079b-f647-49fe-b48c-1effc693712f",
        "Code" : "MomCompanyCode",
        "Name" : "公司编码",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true,
        "BillCodeConfig" : {
          "CanBillCode" : true,
          "CodeGenerateOccasion" : "CreatingTime",
          "BillCodeName" : "公司管理编码规则",
          "BillCodeID" : "5ea6bc17-be96-4932-817c-cb85097e3874"
        }
      }, {
        "ID" : "a463d78d-593d-4daf-b828-3ae2cb8c26d6",
        "LabelID" : "MomCompanyName",
        "ChildAssociations" : [ ],
        "ColumnID" : "16a977e1-f4e7-4a84-925b-ff7374fd404b",
        "Code" : "MomCompanyName",
        "Name" : "公司名称",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "3aaf98f3-4b41-488f-a6ac-0606f25b6eef",
        "LabelID" : "MomCompanyAddress",
        "ChildAssociations" : [ ],
        "ColumnID" : "2d0227b9-b89e-45db-b844-54071d0a6cfb",
        "Code" : "MomCompanyAddress",
        "Name" : "公司地址",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "c4a140ee-7e75-46f5-ae4e-242c42592225",
        "LabelID" : "MomCompanyTel",
        "ChildAssociations" : [ ],
        "ColumnID" : "34505c57-04fb-440c-8d7c-3a4f9cbad6dd",
        "Code" : "MomCompanyTel",
        "Name" : "公司电话",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "8f97bf9d-2f22-4963-9868-df6580a2de2f",
        "LabelID" : "MomCompanyType",
        "ChildAssociations" : [ ],
        "ColumnID" : "9835dfeb-8326-49e1-acfc-40761aae7119",
        "Code" : "MomCompanyType",
        "Name" : "公司类型",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYXTSJGCJM.DGMOMGLHQYXTSJGCJM.Back.GCJMHQYGSGL.GCJMHQYGSGL.MomCompanyType.0",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "Name" : "核心公司",
          "StringIndex" : "0",
          "Value" : "0"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYXTSJGCJM.DGMOMGLHQYXTSJGCJM.Back.GCJMHQYGSGL.GCJMHQYGSGL.MomCompanyType.1",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "Name" : "外委公司",
          "StringIndex" : "1",
          "Value" : "1"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYXTSJGCJM.DGMOMGLHQYXTSJGCJM.Back.GCJMHQYGSGL.GCJMHQYGSGL.MomCompanyType.2",
          "Index" : 2,
          "IsDefaultEnum" : false,
          "Name" : "外协公司",
          "StringIndex" : "2",
          "Value" : "2"
        } ]
      }, {
        "ID" : "1118933b-5622-478e-834f-29d191dcf648",
        "LabelID" : "MomCreate",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "e9df5c62-cdb6-4734-8bb6-2ce9efef4dc7",
          "LabelID" : "MomCreate_CreatedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "a7f54cf9-175f-4858-bbd7-28598dd82a8c",
          "Code" : "MomCreate_CreatedBy",
          "Name" : "创建人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "35d28a79-2275-417d-967c-2234cf44ad28",
          "LabelID" : "MomCreate_CreatedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "3d0f6c28-0a21-419b-89f9-fe4ed3ecc6df",
          "Code" : "MomCreate_CreatedOn",
          "Name" : "创建时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "6042fdf5-44f7-45df-a1be-51bfc73beca7",
          "LabelID" : "MomCreate_LastChangedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "c76912f1-e482-40fd-a835-de833190d5b3",
          "Code" : "MomCreate_LastChangedBy",
          "Name" : "最后修改人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "c35b28dc-eb7e-4b3b-b3ba-27bbdbf0356a",
          "LabelID" : "MomCreate_LastChangedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "ec1e4651-16f7-47a5-adce-1beabd919e3b",
          "Code" : "MomCreate_LastChangedOn",
          "Name" : "最后修改时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        } ],
        "Code" : "MomCreate",
        "Name" : "创建人&更新人&更新数据",
        "MDataType" : "String",
        "Length" : 36,
        "IsUdt" : true,
        "EnableRtrim" : true,
        "UdtID" : "21a5a440-523f-4558-a432-7d71b5e19dfe",
        "UdtName" : "更新信息",
        "MappingRelation" : [ {
          "c35b28dc-eb7e-4b3b-b3ba-27bbdbf0356a" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
        }, {
          "6042fdf5-44f7-45df-a1be-51bfc73beca7" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
        }, {
          "e9df5c62-cdb6-4734-8bb6-2ce9efef4dc7" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
        }, {
          "35d28a79-2275-417d-967c-2234cf44ad28" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
        } ]
      }, {
        "ID" : "8093c0be-f8c8-4a3d-81bc-d31c933a269c",
        "LabelID" : "MomBy1",
        "ChildAssociations" : [ ],
        "ColumnID" : "b6e1914a-aaa4-49fa-9eeb-2e9aeefaab67",
        "Code" : "MomBy1",
        "Name" : "备用1",
        "MDataType" : "String",
        "Length" : 5000,
        "EnableRtrim" : true
      }, {
        "ID" : "7dd89c6f-f958-480a-9c8d-e00a446ec800",
        "LabelID" : "MomBy2",
        "ChildAssociations" : [ ],
        "ColumnID" : "3feed8b3-1761-473c-b990-d24c4be14dac",
        "Code" : "MomBy2",
        "Name" : "备用2",
        "MDataType" : "Text",
        "EnableRtrim" : true
      }, {
        "ID" : "26f6b626-8bb7-45e2-b7a7-00e436aa1be4",
        "LabelID" : "Momremarks",
        "ChildAssociations" : [ ],
        "ColumnID" : "740472ed-e8a1-475f-a9cd-50d88d81039d",
        "Code" : "Momremarks",
        "Name" : "备注",
        "MDataType" : "String",
        "Length" : 2000,
        "EnableRtrim" : true
      }, {
        "ID" : "9c13e38a-3678-47e3-a97d-558d55a1cf2f",
        "LabelID" : "MomIsAbandom",
        "ChildAssociations" : [ ],
        "ColumnID" : "4bdb37f1-130d-45de-9556-680893091859",
        "Code" : "MomIsAbandom",
        "Name" : "是否弃用(0否,1是)",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYXTSJGCJM.DGMOMGLHQYXTSJGCJM.Back.GCJMHQYGSGL.GCJMHQYGSGL.MomIsAbandom.Flase",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "Name" : "否",
          "StringIndex" : "0",
          "Value" : "Flase"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYXTSJGCJM.DGMOMGLHQYXTSJGCJM.Back.GCJMHQYGSGL.GCJMHQYGSGL.MomIsAbandom.True",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "Name" : "是",
          "StringIndex" : "1",
          "Value" : "True"
        } ]
      }, {
        "ID" : "5438b74d-f600-4afb-8d80-83b3fb82e913",
        "LabelID" : "MomDataState",
        "ChildAssociations" : [ ],
        "ColumnID" : "f0912d96-7880-48c5-9a7d-75d97b8cd525",
        "Code" : "MomDataState",
        "Name" : "数据状态(0有效1无效)",
        "MDataType" : "Integer",
        "EnableRtrim" : true
      }, {
        "ID" : "f850d10d-c2af-4f47-af6c-a2f9074f20b5",
        "LabelID" : "MomDataStatus",
        "ChildAssociations" : [ ],
        "ColumnID" : "9fac29c1-4b33-433d-8e01-91c56c1d8157",
        "Code" : "MomDataStatus",
        "Name" : "逻辑删除状态",
        "MDataType" : "Boolean",
        "Length" : 1,
        "EnableRtrim" : true
      } ],
      "RefObjectName" : "abb24818-78ac-437d-8439-3c8f514eb1a1",
      "BizActions" : [ {
        "ID" : "fa0db08a-db45-4868-b63b-7b3bacc8294f",
        "Code" : "IsDelete",
        "Name" : "逻辑删除",
        "ComponentId" : "651a3186-1a89-49a4-b174-b4d3f7ce83f4",
        "ComponentName" : "GCJMHQYGSGLIsDeleteActionController",
        "Parameters" : [ {
          "ID" : "c321b02d-d92b-4b75-ad9e-303e30fcfe47",
          "ParamCode" : "flag",
          "ParamName" : "parameter1",
          "ParameterType" : 0,
          "Assembly" : "mscorlib.dll",
          "ClassName" : "System.String",
          "JavaClassName" : "java.lang.String"
        } ],
        "ReturnValue" : {
          "ID" : "0bd270c7-367d-4b03-9b43-04245ab9e2cb",
          "ParameterType" : 0,
          "Assembly" : "mscorlib.dll",
          "ClassName" : "Void",
          "JavaClassName" : "void",
          "Mode" : 1
        }
      } ],
      "LogicDeleteControlInfo" : {
        "EnableLogicDelete" : true,
        "LogicDeleteControlElementId" : "f850d10d-c2af-4f47-af6c-a2f9074f20b5"
      },
      "ColumnGenerateID" : {
        "ColumnParameters" : [ ],
        "ElementID" : "b0207d1d-650c-451e-ac0d-748ddce70ade",
        "GenerateType" : "Guid"
      },
      "ContainConstraints" : [ {
        "ID" : "7a9c21f4-6633-4450-9097-bc011e0fe850",
        "Code" : "name",
        "Name" : "公司名称校验",
        "ConstraintMessage" : "已经存在相同的公司名称，请核对！",
        "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYXTSJGCJM.DGMOMGLHQYXTSJGCJM.Back.GCJMHQYGSGL.GCJMHQYGSGL.name",
        "ElementList" : [ {
          "ID" : "a463d78d-593d-4daf-b828-3ae2cb8c26d6",
          "LabelID" : "MomCompanyName",
          "ChildAssociations" : [ ],
          "ColumnID" : "16a977e1-f4e7-4a84-925b-ff7374fd404b",
          "Code" : "MomCompanyName",
          "Name" : "公司名称",
          "MDataType" : "String",
          "Length" : 255,
          "EnableRtrim" : true
        } ]
      } ],
      "BelongModelID" : "5e47bf79-fec3-41fd-a648-d3d536e01f4a"
    },
    "Variables" : {
      "ID" : "fd62c1c9-6b9c-4780-a189-a6791d491737",
      "Code" : "GCJMHQYGSGLVariable",
      "Name" : "公司管理变量",
      "I18nResourceInfoPrefix" : ""
    },
    "BizMgrActions" : [ {
      "ID" : "55df32c3-47cb-4381-895a-e7e546b775bc",
      "Code" : "IsDelete",
      "Name" : "是否删除",
      "ComponentId" : "8cb133cc-8ff8-4d77-a544-37857dd4aba7",
      "ComponentName" : "GCJMHQYGSGLIsDeleteMgrActionController",
      "Parameters" : [ {
        "ID" : "d01e960a-ae84-4ebb-bad8-faeff2ed15ca",
        "ParamCode" : "id",
        "ParamName" : "删除数据id",
        "ParameterType" : 0,
        "CollectionParameterType" : 2,
        "Assembly" : "mscorlib.dll",
        "ClassName" : "System.String",
        "JavaClassName" : "java.lang.String"
      }, {
        "ID" : "f0867675-a3cc-4d98-937b-db03bac8219a",
        "ParamCode" : "flag",
        "ParamName" : "删除数据标识",
        "ParameterType" : 0,
        "Assembly" : "mscorlib.dll",
        "ClassName" : "System.String",
        "JavaClassName" : "java.lang.String"
      }, {
        "ID" : "479a9755-e2d4-470e-b40d-1ec166ddb524",
        "ParamCode" : "momCompanyName",
        "ParamName" : "公司名称",
        "ParameterType" : 0,
        "CollectionParameterType" : 2,
        "Assembly" : "mscorlib.dll",
        "ClassName" : "System.String",
        "JavaClassName" : "java.lang.String"
      } ],
      "ReturnValue" : {
        "ID" : "59dd154c-28de-419d-95c3-507af58f1b47",
        "ParameterType" : 0,
        "Assembly" : "mscorlib.dll",
        "ClassName" : "Void",
        "JavaClassName" : "void",
        "Mode" : 1
      }
    } ],
    "ComponentAssemblyName" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYXTSJGCJM.DGMOMGLHQYXTSJGCJM.Back",
    "EnableApproval" : true
  },
  "ExtendRule" : null,
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYXTSJGCJM/bo-dgmomglhqyxtsjgcjm-back/metadata/be",
  "ExtendProperty" : "{\"enableEntryBills\":true}",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}