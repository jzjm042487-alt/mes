{
  "Header" : {
    "Code" : "DGMOMGLSYMZLJYBXCL",
    "Type" : "GSPBusinessEntity",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back",
    "CertId" : null,
    "Name" : "质量检验部宣传栏主表",
    "FileName" : "DGMOMGLSYMZLJYBXCL.be",
    "BizobjectID" : "b8480bfb-4ebb-acd3-87e3-547a1fcb44de",
    "Language" : null,
    "Extendable" : false,
    "NameLanguage" : {
      "zh-CHS" : "质量检验部宣传栏主表",
      "en" : "",
      "zh-CHT" : ""
    },
    "ID" : "ac93212d-c0a1-49c5-b0c8-0d53a791cef9",
    "IsTranslating" : false
  },
  "Refs" : [ {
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
      "ID" : "6120afdd-a38d-4593-ae95-c487c705e545",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back",
      "Code" : "DGMOMGLSYMZLJYBXCL.be",
      "Name" : "DGMOMGLSYMZLJYBXCL.be",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "b8480bfb-4ebb-acd3-87e3-547a1fcb44de"
    }
  } ],
  "Content" : {
    "ID" : "ac93212d-c0a1-49c5-b0c8-0d53a791cef9",
    "Code" : "DGMOMGLSYMZLJYBXCL",
    "Name" : "质量检验部宣传栏主表",
    "GeneratingAssembly" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back",
    "JavaGeneratingAssembly" : "com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.back",
    "IsUseNamespaceConfig" : true,
    "VersionControlInfo" : {
      "VersionControlElementId" : "2b35537a-6568-4490-9225-9a8415b204a5"
    },
    "IsSimplifyGen" : true,
    "MainObject" : {
      "ID" : "453ded59-f781-4134-9765-3b964825edb7",
      "Code" : "DGMOMGLSYMZLJYBXCL",
      "Name" : "质量检验部宣传栏主表",
      "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMZLJYBXCL.DGMOMGLSYMZLJYBXCL",
      "ContainElements" : [ {
        "ID" : "18d007cf-5389-433e-8ed0-65bf9cd7973f",
        "LabelID" : "ID",
        "ChildAssociations" : [ ],
        "ColumnID" : "63e1a748-a37d-4372-b8b3-8a9300aecca8",
        "Code" : "ID",
        "Name" : "主键",
        "MDataType" : "String",
        "Length" : 36,
        "IsRequire" : true,
        "EnableRtrim" : true
      }, {
        "ID" : "2b35537a-6568-4490-9225-9a8415b204a5",
        "LabelID" : "Version",
        "ChildAssociations" : [ ],
        "ColumnID" : "a6921c17-ea16-43b7-9ee0-4cc1d4e89103",
        "Code" : "Version",
        "Name" : "版本",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "7d7f86fb-4ee6-4af7-8211-a4c8e9750176",
        "LabelID" : "BillStatus",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "b94fd678-d3b4-4cc9-8306-462f885ddf42",
          "LabelID" : "BillStatus_BillStatus",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "2c3ce0da-d81c-4de4-9920-6c5dd6ae34e4",
          "Code" : "BillStatus_BillStatus",
          "Name" : "状态",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        } ],
        "ColumnID" : "2c3ce0da-d81c-4de4-9920-6c5dd6ae34e4",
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
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMZLJYBXCL.DGMOMGLSYMZLJYBXCL.BillStatus.Billing",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "",
          "Value" : "Billing",
          "Name" : "制单"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMZLJYBXCL.DGMOMGLSYMZLJYBXCL.BillStatus.SubmitApproval",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "",
          "Value" : "SubmitApproval",
          "Name" : "提交审批"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMZLJYBXCL.DGMOMGLSYMZLJYBXCL.BillStatus.Approved",
          "Index" : 2,
          "IsDefaultEnum" : false,
          "StringIndex" : "",
          "Value" : "Approved",
          "Name" : "审批通过"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMZLJYBXCL.DGMOMGLSYMZLJYBXCL.BillStatus.ApprovalNotPassed",
          "Index" : 3,
          "IsDefaultEnum" : false,
          "StringIndex" : "",
          "Value" : "ApprovalNotPassed",
          "Name" : "审批不通过"
        } ],
        "MappingRelation" : [ {
          "b94fd678-d3b4-4cc9-8306-462f885ddf42" : "a0b19650-0101-468f-ae3f-40c76c0f06b0"
        } ]
      }, {
        "ID" : "1b67cf62-2451-415c-a477-32c52c4152e6",
        "LabelID" : "ProcessInstance",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "473f43d2-d884-4888-ad01-41b2991b9c2f",
          "LabelID" : "ProcessInstance_ProcessInstance",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "e6adfb89-7cf6-4cdf-85ef-6a8bd2f37a03",
          "Code" : "ProcessInstance_ProcessInstance",
          "Name" : "",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        } ],
        "ColumnID" : "e6adfb89-7cf6-4cdf-85ef-6a8bd2f37a03",
        "Code" : "ProcessInstance",
        "Name" : "流程实例",
        "MDataType" : "String",
        "Length" : 36,
        "IsUdt" : true,
        "EnableRtrim" : true,
        "UdtID" : "2e1beb7d-ad8f-4da3-a430-c8a7f2162135",
        "UdtName" : "流程实例",
        "MappingRelation" : [ {
          "473f43d2-d884-4888-ad01-41b2991b9c2f" : "2e1beb7d-ad8f-4da3-a430-c8a7f2162135"
        } ]
      }, {
        "ID" : "9456cabf-e7e1-4cd6-8ba5-6ed96a0b696e",
        "LabelID" : "MomDataState",
        "ChildAssociations" : [ ],
        "ColumnID" : "b3ed39eb-5040-4e41-9650-7a81d0c74022",
        "Code" : "MomDataState",
        "Name" : "数据状态(0:有效，1:无效)",
        "MDataType" : "Boolean",
        "Length" : 1,
        "EnableRtrim" : true
      }, {
        "ID" : "36dfc9fb-5202-4cc7-b395-a276cafd8a8a",
        "LabelID" : "MomCreateEdit",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "cafbe2ae-3d3a-426d-b285-0eeb16b5ead3",
          "LabelID" : "MomCreateEdit_CreatedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "3a09fee6-5871-444a-8570-b746ff4c0690",
          "Code" : "MomCreateEdit_CreatedBy",
          "Name" : "创建人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "904b742f-880b-4ddc-8817-8bf97b971cac",
          "LabelID" : "MomCreateEdit_CreatedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "e2b34d35-ce62-44f0-a76d-15149161b6c4",
          "Code" : "MomCreateEdit_CreatedOn",
          "Name" : "创建时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "3b3467d4-b45b-4972-882a-76591e4c782d",
          "LabelID" : "MomCreateEdit_LastChangedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "bf1b7058-287b-49c4-a940-48b854c686e0",
          "Code" : "MomCreateEdit_LastChangedBy",
          "Name" : "最后修改人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "c4fe8848-4e98-4f83-bef1-735c9cdecc84",
          "LabelID" : "MomCreateEdit_LastChangedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "a16b08ea-ac09-4058-a6f2-5ed570543558",
          "Code" : "MomCreateEdit_LastChangedOn",
          "Name" : "最后修改时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "6cb467e6-8613-4a3c-917b-0a19488df120",
          "LabelID" : "MomCreateEdit_CreatedById",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "b73531e1-caae-4a54-bab1-b9b3766269e7",
          "Code" : "MomCreateEdit_CreatedById",
          "Name" : "创建人ID",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "e0022919-b1ce-4cad-8862-9c43c018852f",
          "LabelID" : "MomCreateEdit_LastChangedById",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "0631eed8-136e-4b1a-828f-135f61e053c5",
          "Code" : "MomCreateEdit_LastChangedById",
          "Name" : "最后修改人ID",
          "MDataType" : "String",
          "Length" : 36,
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
          "c4fe8848-4e98-4f83-bef1-735c9cdecc84" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
        }, {
          "cafbe2ae-3d3a-426d-b285-0eeb16b5ead3" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
        }, {
          "904b742f-880b-4ddc-8817-8bf97b971cac" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
        }, {
          "3b3467d4-b45b-4972-882a-76591e4c782d" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
        }, {
          "e0022919-b1ce-4cad-8862-9c43c018852f" : "5001a33f-bc80-478d-a669-a4728588686c"
        }, {
          "6cb467e6-8613-4a3c-917b-0a19488df120" : "cd3da972-a671-4a90-82ba-273972ffa1ab"
        } ]
      }, {
        "ID" : "4f9865bb-57f4-462b-8a6f-8094a77a8df1",
        "LabelID" : "MomTitle",
        "ChildAssociations" : [ ],
        "ColumnID" : "47f3bef5-35b4-4ab9-987d-ede739a54d71",
        "Code" : "MomTitle",
        "Name" : "标题",
        "MDataType" : "String",
        "Length" : 100,
        "EnableRtrim" : true
      }, {
        "ID" : "97043b5f-a3df-4612-b580-dd78d02d13e6",
        "LabelID" : "MomModelSort",
        "ChildAssociations" : [ ],
        "ColumnID" : "fb724176-5185-47fa-9e14-473e3bfc220e",
        "Code" : "MomModelSort",
        "Name" : "模块标识",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      } ],
      "ContainChildObjects" : [ {
        "ID" : "c061354c-5542-4fff-9dca-b6b2e2a2462a",
        "Code" : "DGMOMGLSYMZLJYBXCLMX",
        "Name" : "宣传栏明细表",
        "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMZLJYBXCL.DGMOMGLSYMZLJYBXCLMX",
        "ContainElements" : [ {
          "ID" : "ed0d2895-1b4f-43c9-80ba-6b7cff48a1b2",
          "LabelID" : "ID",
          "ChildAssociations" : [ ],
          "ColumnID" : "0e185d1d-eaea-489b-9192-1e94e6862bf5",
          "Code" : "ID",
          "Name" : "主键",
          "MDataType" : "String",
          "Length" : 36,
          "IsRequire" : true,
          "EnableRtrim" : true
        }, {
          "ID" : "fe0eef92-12ad-40c0-8571-420f9d3b0e5c",
          "LabelID" : "ParentID",
          "ChildAssociations" : [ ],
          "ColumnID" : "a127d3f1-df7b-446a-888c-03750a5b6a0a",
          "Code" : "ParentID",
          "Name" : "上级对象主键",
          "MDataType" : "String",
          "Length" : 36,
          "IsRequire" : true,
          "EnableRtrim" : true
        }, {
          "ID" : "ebfaa855-b94a-44e4-8850-9f30704f547e",
          "LabelID" : "MomDataState",
          "ChildAssociations" : [ ],
          "ColumnID" : "f04cb871-0a04-404b-8d24-57ab592e4c3f",
          "Code" : "MomDataState",
          "Name" : "数据状态(0:有效，1:无效)",
          "MDataType" : "Boolean",
          "Length" : 1,
          "EnableRtrim" : true
        }, {
          "ID" : "aa7de9a1-0898-4f68-9c78-5b3135c06202",
          "LabelID" : "MomCreateEdit",
          "ChildAssociations" : [ ],
          "ChildElements" : [ {
            "ID" : "23362de5-ab5d-48a0-afd2-f47af4305799",
            "LabelID" : "MomCreateEdit_CreatedBy",
            "I18nResourceInfoPrefix" : "",
            "ChildAssociations" : [ ],
            "ColumnID" : "9666b666-98e8-46d5-b141-48ee794d354b",
            "Code" : "MomCreateEdit_CreatedBy",
            "Name" : "创建人",
            "MDataType" : "String",
            "Length" : 256,
            "EnableRtrim" : true
          }, {
            "ID" : "c843f6c3-3dee-4290-a3b3-95bc504a9fcb",
            "LabelID" : "MomCreateEdit_CreatedOn",
            "I18nResourceInfoPrefix" : "",
            "ChildAssociations" : [ ],
            "ColumnID" : "a58af062-8d02-4f90-a995-fc2b4d13f801",
            "Code" : "MomCreateEdit_CreatedOn",
            "Name" : "创建时间",
            "MDataType" : "DateTime",
            "EnableRtrim" : true
          }, {
            "ID" : "72bcce6d-c2b4-4123-ba16-289455a53a26",
            "LabelID" : "MomCreateEdit_LastChangedBy",
            "I18nResourceInfoPrefix" : "",
            "ChildAssociations" : [ ],
            "ColumnID" : "222784dd-f39b-4269-96f7-76becef7be85",
            "Code" : "MomCreateEdit_LastChangedBy",
            "Name" : "最后修改人",
            "MDataType" : "String",
            "Length" : 256,
            "EnableRtrim" : true
          }, {
            "ID" : "60652d7d-6f80-4f18-a4a6-066ce7befe2d",
            "LabelID" : "MomCreateEdit_LastChangedOn",
            "I18nResourceInfoPrefix" : "",
            "ChildAssociations" : [ ],
            "ColumnID" : "82e8e4ed-0145-4881-8a57-14fbe47ed62e",
            "Code" : "MomCreateEdit_LastChangedOn",
            "Name" : "最后修改时间",
            "MDataType" : "DateTime",
            "EnableRtrim" : true
          }, {
            "ID" : "88d7313b-2cc2-477a-b34c-598645a1e0da",
            "LabelID" : "MomCreateEdit_CreatedById",
            "I18nResourceInfoPrefix" : "",
            "ChildAssociations" : [ ],
            "ColumnID" : "41154f1b-17ce-4738-90f1-fb5cbbe91e9b",
            "Code" : "MomCreateEdit_CreatedById",
            "Name" : "创建人ID",
            "MDataType" : "String",
            "Length" : 36,
            "EnableRtrim" : true
          }, {
            "ID" : "ca0b29ed-d965-4822-b74d-6389e49393d4",
            "LabelID" : "MomCreateEdit_LastChangedById",
            "I18nResourceInfoPrefix" : "",
            "ChildAssociations" : [ ],
            "ColumnID" : "6d107cd1-d148-4643-a404-c683bf5e575b",
            "Code" : "MomCreateEdit_LastChangedById",
            "Name" : "最后修改人ID",
            "MDataType" : "String",
            "Length" : 36,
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
            "72bcce6d-c2b4-4123-ba16-289455a53a26" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
          }, {
            "60652d7d-6f80-4f18-a4a6-066ce7befe2d" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
          }, {
            "88d7313b-2cc2-477a-b34c-598645a1e0da" : "cd3da972-a671-4a90-82ba-273972ffa1ab"
          }, {
            "23362de5-ab5d-48a0-afd2-f47af4305799" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
          }, {
            "ca0b29ed-d965-4822-b74d-6389e49393d4" : "5001a33f-bc80-478d-a669-a4728588686c"
          }, {
            "c843f6c3-3dee-4290-a3b3-95bc504a9fcb" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
          } ]
        }, {
          "ID" : "5b046746-2008-47aa-9ed7-b235ce235f9a",
          "LabelID" : "MomChildTitle",
          "ChildAssociations" : [ ],
          "ColumnID" : "dd948fed-2048-41a5-8c0e-68b8986474bf",
          "Code" : "MomChildTitle",
          "Name" : "子标题",
          "MDataType" : "String",
          "Length" : 100,
          "EnableRtrim" : true
        }, {
          "ID" : "8a0ca8da-4de8-4f44-afac-5952037d1f68",
          "LabelID" : "MomPictureId",
          "ChildAssociations" : [ ],
          "ChildElements" : [ {
            "ID" : "f2c64323-0062-41f3-ab5e-803a2f2682e8",
            "LabelID" : "MomPictureId_AttachmentInfo",
            "I18nResourceInfoPrefix" : "",
            "ChildAssociations" : [ ],
            "ColumnID" : "4bfa8a3e-05c2-4a16-9664-816719aa8f4a",
            "Code" : "MomPictureId_AttachmentInfo",
            "Name" : "附件信息",
            "MDataType" : "String",
            "EnableRtrim" : true
          } ],
          "ColumnID" : "4bfa8a3e-05c2-4a16-9664-816719aa8f4a",
          "Code" : "MomPictureId",
          "Name" : "图片信息json",
          "MDataType" : "Text",
          "IsUdt" : true,
          "EnableRtrim" : true,
          "UdtID" : "ee86e96e-6d51-48c7-9e92-9b7dfe3b43b6",
          "UdtName" : "附件信息",
          "MappingRelation" : [ {
            "f2c64323-0062-41f3-ab5e-803a2f2682e8" : "ee86e96e-6d51-48c7-9e92-9b7dfe3b43b6"
          } ]
        }, {
          "ID" : "39120c77-0323-4808-ae71-4a66995b972f",
          "LabelID" : "MomLinkInformation",
          "ChildAssociations" : [ ],
          "ColumnID" : "35f1832f-643c-41ec-83b9-4c7800b34b56",
          "Code" : "MomLinkInformation",
          "Name" : "链接信息",
          "MDataType" : "String",
          "Length" : 500,
          "EnableRtrim" : true
        } ],
        "RefObjectName" : "0272dffd-8f85-400c-974d-629cb0a1aee4",
        "ObjectType" : 1,
        "LogicDeleteControlInfo" : {
          "EnableLogicDelete" : true,
          "LogicDeleteControlElementId" : "ebfaa855-b94a-44e4-8850-9f30704f547e"
        },
        "ColumnGenerateID" : {
          "ColumnParameters" : [ ],
          "ElementID" : "ed0d2895-1b4f-43c9-80ba-6b7cff48a1b2",
          "GenerateType" : "Guid"
        },
        "BelongModelID" : "ac93212d-c0a1-49c5-b0c8-0d53a791cef9",
        "Keys" : [ {
          "RefDataModelName" : "",
          "SourceElement" : "fe0eef92-12ad-40c0-8571-420f9d3b0e5c",
          "SourceElementDisplay" : "上级对象主键",
          "TargetElement" : "18d007cf-5389-433e-8ed0-65bf9cd7973f",
          "TargetElementDisplay" : "主键"
        } ],
        "ParentObjectID" : "453ded59-f781-4134-9765-3b964825edb7"
      } ],
      "RefObjectName" : "e3cddaca-c89d-4308-972c-d67593c49f0e",
      "LogicDeleteControlInfo" : {
        "EnableLogicDelete" : true,
        "LogicDeleteControlElementId" : "9456cabf-e7e1-4cd6-8ba5-6ed96a0b696e"
      },
      "ColumnGenerateID" : {
        "ColumnParameters" : [ ],
        "ElementID" : "18d007cf-5389-433e-8ed0-65bf9cd7973f",
        "GenerateType" : "Guid"
      },
      "BelongModelID" : "ac93212d-c0a1-49c5-b0c8-0d53a791cef9"
    },
    "Variables" : {
      "ID" : "b0d8ac01-8b88-4c36-8905-7744fe1e6443",
      "Code" : "DGMOMGLSYMZLJYBXCLVariable",
      "Name" : "质量检验部宣传栏主表变量",
      "I18nResourceInfoPrefix" : ""
    },
    "ComponentAssemblyName" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back",
    "EnableApproval" : true
  },
  "ExtendRule" : null,
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYWGZX/bo-dgmomglhqywgzx-back/metadata/be",
  "ExtendProperty" : "{\"enableEntryBills\":true}",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}