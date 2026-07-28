{
  "Header" : {
    "Code" : "DGMOMGLSYMWTQDFK104",
    "Type" : "GSPBusinessEntity",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back",
    "CertId" : null,
    "Name" : "104问题清单反馈表",
    "FileName" : "DGMOMGLSYMWTQDFK104.be",
    "BizobjectID" : "b8480bfb-4ebb-acd3-87e3-547a1fcb44de",
    "Language" : null,
    "Extendable" : false,
    "NameLanguage" : null,
    "ID" : "c4a386d3-e367-4c9e-866c-8cd977700e4e",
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
      "ID" : "1db7e42b-c6c4-4ea8-8c1d-120f11009e6e",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYXTSJGCJM.DGMOMGLHQYXTSJGCJM.Back",
      "Code" : "GCJMSYMGCGL",
      "Name" : "工厂管理",
      "Type" : "GSPBusinessEntity",
      "BizobjectID" : "2e2ccf34-0f08-1439-96bc-32e2296a3710"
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
      "ID" : "53793578-1c0a-4a25-a6f1-1afa464ccfcc",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back",
      "Code" : "DGMOMGLSYMWTQDFK104.be",
      "Name" : "DGMOMGLSYMWTQDFK104.be",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "b8480bfb-4ebb-acd3-87e3-547a1fcb44de"
    }
  } ],
  "Content" : {
    "ID" : "c4a386d3-e367-4c9e-866c-8cd977700e4e",
    "Code" : "DGMOMGLSYMWTQDFK104",
    "Name" : "104问题清单反馈表",
    "GeneratingAssembly" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back",
    "JavaGeneratingAssembly" : "com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.back",
    "IsUseNamespaceConfig" : true,
    "VersionControlInfo" : {
      "VersionControlElementId" : "b9f393df-45be-43df-a98c-6db7c55ddce5"
    },
    "IsSimplifyGen" : true,
    "MainObject" : {
      "ID" : "197aaf4e-352e-4a04-9dd1-ad07219bc052",
      "Code" : "DGMOMGLSYMWTQDFK104",
      "Name" : "104问题清单反馈表",
      "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMWTQDFK104.DGMOMGLSYMWTQDFK104",
      "ContainElements" : [ {
        "ID" : "96ff3748-57b6-46ff-b361-6f3959dfe5b9",
        "LabelID" : "ID",
        "ChildAssociations" : [ ],
        "ColumnID" : "d30213ec-ed39-411c-a97f-2e2726ef7421",
        "Code" : "ID",
        "Name" : "主键",
        "MDataType" : "String",
        "Length" : 36,
        "IsRequire" : true,
        "EnableRtrim" : true
      }, {
        "ID" : "b9f393df-45be-43df-a98c-6db7c55ddce5",
        "LabelID" : "Version",
        "ChildAssociations" : [ ],
        "ColumnID" : "7f95cdf1-7a60-496e-a62b-2ef2684035c0",
        "Code" : "Version",
        "Name" : "版本",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "ac0a1d96-9288-4005-81ab-c108d5f4fcac",
        "LabelID" : "BillStatus",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "718bf1db-1d31-44ed-a4ef-78abaf827ba1",
          "LabelID" : "BillStatus_BillStatus",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "8f0e66fa-bb80-451f-902c-820324c249cd",
          "Code" : "BillStatus_BillStatus",
          "Name" : "状态",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        } ],
        "ColumnID" : "8f0e66fa-bb80-451f-902c-820324c249cd",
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
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMWTQDFK104.DGMOMGLSYMWTQDFK104.BillStatus.Billing",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "",
          "Value" : "Billing",
          "Name" : "制单"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMWTQDFK104.DGMOMGLSYMWTQDFK104.BillStatus.SubmitApproval",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "",
          "Value" : "SubmitApproval",
          "Name" : "提交审批"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMWTQDFK104.DGMOMGLSYMWTQDFK104.BillStatus.Approved",
          "Index" : 2,
          "IsDefaultEnum" : false,
          "StringIndex" : "",
          "Value" : "Approved",
          "Name" : "审批通过"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMWTQDFK104.DGMOMGLSYMWTQDFK104.BillStatus.ApprovalNotPassed",
          "Index" : 3,
          "IsDefaultEnum" : false,
          "StringIndex" : "",
          "Value" : "ApprovalNotPassed",
          "Name" : "审批不通过"
        } ],
        "MappingRelation" : [ {
          "718bf1db-1d31-44ed-a4ef-78abaf827ba1" : "a0b19650-0101-468f-ae3f-40c76c0f06b0"
        } ]
      }, {
        "ID" : "170c71aa-7972-40e1-bb0a-53426f1793a1",
        "LabelID" : "ProcessInstance",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "afb3e8ee-e655-43cd-86c9-e0cb281d74ce",
          "LabelID" : "ProcessInstance_ProcessInstance",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "b77fd51a-cd29-42cc-9e14-8171dc8d6fc5",
          "Code" : "ProcessInstance_ProcessInstance",
          "Name" : "",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        } ],
        "ColumnID" : "b77fd51a-cd29-42cc-9e14-8171dc8d6fc5",
        "Code" : "ProcessInstance",
        "Name" : "流程实例",
        "MDataType" : "String",
        "Length" : 36,
        "IsUdt" : true,
        "EnableRtrim" : true,
        "UdtID" : "2e1beb7d-ad8f-4da3-a430-c8a7f2162135",
        "UdtName" : "流程实例",
        "MappingRelation" : [ {
          "afb3e8ee-e655-43cd-86c9-e0cb281d74ce" : "2e1beb7d-ad8f-4da3-a430-c8a7f2162135"
        } ]
      }, {
        "ID" : "593d99e5-8610-4ddf-a5a4-9c4fdbe33d85",
        "LabelID" : "MomCreateEdit",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "a87ad457-fec9-463a-ad15-abaa0d065765",
          "LabelID" : "MomCreateEdit_CreatedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "454ddd1f-7e73-4f8d-955b-47c71c7c192f",
          "Code" : "MomCreateEdit_CreatedBy",
          "Name" : "创建人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "4abc2ec2-3d71-48b6-bdc0-e7cd5b81d222",
          "LabelID" : "MomCreateEdit_CreatedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "b93e2735-1974-462e-98b9-2970e0462be3",
          "Code" : "MomCreateEdit_CreatedOn",
          "Name" : "创建时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "35649e89-16ed-433a-9356-47830f442e01",
          "LabelID" : "MomCreateEdit_LastChangedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "103c006f-39b4-419c-883f-341e87f53bc3",
          "Code" : "MomCreateEdit_LastChangedBy",
          "Name" : "最后修改人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "da0f0377-c75c-48e2-96dc-08e3185f897b",
          "LabelID" : "MomCreateEdit_LastChangedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "24db6516-8bac-4cb9-a570-6369d39a3a21",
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
          "35649e89-16ed-433a-9356-47830f442e01" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
        }, {
          "da0f0377-c75c-48e2-96dc-08e3185f897b" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
        }, {
          "a87ad457-fec9-463a-ad15-abaa0d065765" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
        }, {
          "4abc2ec2-3d71-48b6-bdc0-e7cd5b81d222" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
        } ]
      }, {
        "ID" : "7c5a8f09-e2a5-4fa7-9625-4254faf1abab",
        "LabelID" : "MomDataState",
        "ChildAssociations" : [ ],
        "ColumnID" : "1d88c5c3-0d36-4741-8770-37f60646b7cd",
        "Code" : "MomDataState",
        "Name" : "数据状态(0:有效，1:无效)",
        "MDataType" : "Boolean",
        "Length" : 1,
        "EnableRtrim" : true
      }, {
        "ID" : "b0b7c161-1b27-4b0a-a02d-7622cc649624",
        "LabelID" : "MomWorkshopId",
        "ChildAssociations" : [ {
          "ID" : "40a68c2e-d92b-47e6-b25e-df224b860bfc",
          "RefElementCollection" : [ {
            "ID" : "506508dd-d1cc-40ef-8f49-49f06e542869",
            "LabelID" : "MomWorkshopId_ID",
            "ChildAssociations" : [ ],
            "ColumnID" : "d8df55d8-5d2a-447e-92bb-c9a5a52cd738",
            "Code" : "ID",
            "Name" : "主键",
            "MDataType" : "String",
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "55d5d440-a95e-4878-88e9-8f43e5f85280",
            "EnableRtrim" : true
          }, {
            "ID" : "d7d7e731-1341-4432-865d-fe330d36a8c5",
            "LabelID" : "MomWorkshopId_MomFactoryCode",
            "ChildAssociations" : [ ],
            "ColumnID" : "6ec9c4c6-2e8e-45d3-94fb-07754ca182d8",
            "Code" : "MomFactoryCode",
            "Name" : "工厂编码",
            "MDataType" : "String",
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "8794af1c-33e6-4ae7-9466-3feaed5d47e9",
            "EnableRtrim" : true,
            "BillCodeConfig" : {
              "CanBillCode" : true,
              "CodeGenerateOccasion" : "SavingTime",
              "BillCodeName" : "工厂编码",
              "BillCodeID" : "e58944cc-c240-458b-8288-ee85ad2c0bf8"
            }
          }, {
            "ID" : "f35279f9-bf84-42af-8463-b499bc5d7abe",
            "LabelID" : "MomWorkshopId_MomFactoryName",
            "ChildAssociations" : [ ],
            "ColumnID" : "0addebcb-fa9e-41c7-b902-0f6ca067fa88",
            "Code" : "MomFactoryName",
            "Name" : "工厂名称",
            "MDataType" : "String",
            "Length" : 36,
            "IsMultiLanguage" : true,
            "IsRefElement" : true,
            "RefElementID" : "535bc732-8cbd-499c-8e1c-1d2cb443c02b",
            "EnableRtrim" : true
          }, {
            "ID" : "db830de0-3899-4d57-9943-67ce3e5edbf5",
            "LabelID" : "MomWorkshopId_MomFactoryShortName",
            "ChildAssociations" : [ ],
            "ColumnID" : "5f886ec4-4345-4f97-8a44-fb57019f90fc",
            "Code" : "MomFactoryShortName",
            "Name" : "工厂短名",
            "MDataType" : "String",
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "4c27d6ed-a05c-4f67-a613-aba1fbaf205b",
            "EnableRtrim" : true
          } ],
          "RefModelID" : "1db7e42b-c6c4-4ea8-8c1d-120f11009e6e",
          "RefModelName" : "工厂管理",
          "RefModelCode" : "GCJMSYMGCGL",
          "RefModelPkgName" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYXTSJGCJM.DGMOMGLHQYXTSJGCJM.Back",
          "RefObjectID" : "add5bdfa-28a1-48a9-b1f5-71ca2b98d325",
          "RefObjectCode" : "GCJMSYMGCGL",
          "RefObjectName" : "工厂管理",
          "KeyCollection" : [ {
            "RefDataModelName" : "",
            "SourceElement" : "55d5d440-a95e-4878-88e9-8f43e5f85280",
            "SourceElementDisplay" : "主键",
            "TargetElement" : "b0b7c161-1b27-4b0a-a02d-7622cc649624",
            "TargetElementDisplay" : "车间id"
          } ],
          "ForeignKeyConstraintType" : 0,
          "DeleteRuleType" : 1,
          "AssoModelInfo" : {
            "MainObjCode" : "GCJMSYMGCGL",
            "ModelConfigId" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYXTSJGCJM.DGMOMGLHQYXTSJGCJM.Back.GCJMSYMGCGL"
          }
        } ],
        "ColumnID" : "ab28ef2f-2376-4210-9ec5-5a30df0d60c2",
        "Code" : "MomWorkshopId",
        "Name" : "车间id",
        "ObjectType" : "Association",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "7601da5e-4f2c-42aa-8d95-f373794fd132",
        "LabelID" : "MomCodeNumber",
        "ChildAssociations" : [ ],
        "ColumnID" : "03dc788d-4aeb-4b72-971f-5f710834fb29",
        "Code" : "MomCodeNumber",
        "Name" : "编号",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "dbd16e96-ea8b-42c7-a16f-a51693321508",
        "LabelID" : "MomJobNumber",
        "ChildAssociations" : [ ],
        "ColumnID" : "d6bd4487-914f-46c2-999c-9266c8ef1916",
        "Code" : "MomJobNumber",
        "Name" : "工号",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "9a08f137-4e7f-4f60-a938-86a166499d0d",
        "LabelID" : "MomPartNumber",
        "ChildAssociations" : [ ],
        "ColumnID" : "ddd2cb60-5322-4cbf-a896-d07001eeeda6",
        "Code" : "MomPartNumber",
        "Name" : "部件号",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "c06bea6f-0156-43b5-ad90-46be46c940fb",
        "LabelID" : "InspectionProcess",
        "ChildAssociations" : [ ],
        "ColumnID" : "907bfcfd-cb8c-4512-8aa6-4e2b79315452",
        "Code" : "InspectionProcess",
        "Name" : "检查工序",
        "MDataType" : "String",
        "Length" : 100,
        "EnableRtrim" : true
      }, {
        "ID" : "d822ad65-2651-4161-ad21-bd5b6d034916",
        "LabelID" : "ProblemDescription",
        "ChildAssociations" : [ ],
        "ColumnID" : "538cc7f0-87bf-42cd-b5e1-6186c568b72e",
        "Code" : "ProblemDescription",
        "Name" : "问题描述",
        "MDataType" : "Text",
        "EnableRtrim" : true
      }, {
        "ID" : "f309a0ba-1f9d-4d46-8ac7-92cae41330f6",
        "LabelID" : "MomChecker",
        "ChildAssociations" : [ ],
        "ColumnID" : "bea0127c-4ba9-4af3-8c7b-863fe8c8c7dc",
        "Code" : "MomChecker",
        "Name" : "检查人",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "99ae1837-6737-4919-9ecd-f9dbd420d6b5",
        "LabelID" : "MomCheckTime",
        "ChildAssociations" : [ ],
        "ColumnID" : "826fd47e-4fc9-4b0e-9357-7f1af2113106",
        "Code" : "MomCheckTime",
        "Name" : "检查时间",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "f595a436-796c-4682-91d1-23fb7cef028f",
        "LabelID" : "MomConfirmTime",
        "ChildAssociations" : [ ],
        "ColumnID" : "b514f6cc-19f7-4fd4-a3d4-c6e592b12d13",
        "Code" : "MomConfirmTime",
        "Name" : "确认时间",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "84116752-b9a1-4446-9f74-ee53262627e9",
        "LabelID" : "MomConfirmUser",
        "ChildAssociations" : [ ],
        "ColumnID" : "20fdeb78-8e1a-417f-b4d3-892d6d1c53df",
        "Code" : "MomConfirmUser",
        "Name" : "确认人",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "e9bdab1a-dc49-4582-9a34-2d46969674d7",
        "LabelID" : "HandlingSituation",
        "ChildAssociations" : [ ],
        "ColumnID" : "d8f92a77-e3d4-4460-90ce-d1ac0a8494df",
        "Code" : "HandlingSituation",
        "Name" : "处理情况",
        "MDataType" : "Text",
        "EnableRtrim" : true
      }, {
        "ID" : "6528efcf-18e9-4835-859c-e13b5882951d",
        "LabelID" : "CJShortName",
        "ChildAssociations" : [ ],
        "ColumnID" : "9b55f4d3-5927-4a96-b2a5-30e2e8da693a",
        "Code" : "CJShortName",
        "Name" : "车间短名",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "a5b60300-fe1d-4cbb-8b0d-e51ff62f1dba",
        "LabelID" : "RectificationMeasures",
        "ChildAssociations" : [ ],
        "ColumnID" : "c45f7b18-c1bc-4f4c-b319-8b9439cd12cd",
        "Code" : "RectificationMeasures",
        "Name" : "整改措施",
        "MDataType" : "Text",
        "EnableRtrim" : true
      } ],
      "ContainChildObjects" : [ {
        "ID" : "19a75a66-6d16-4e80-a5e2-0308ff670e1d",
        "Code" : "PictureBefore",
        "Name" : "整改前图片",
        "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMWTQDFK104.PictureBefore",
        "ContainElements" : [ {
          "ID" : "afe10d44-866b-461b-8679-5603e4028898",
          "LabelID" : "ID",
          "ChildAssociations" : [ ],
          "ColumnID" : "3e2bbc70-d146-4582-ac67-1bb16ba1d316",
          "Code" : "ID",
          "Name" : "主键",
          "MDataType" : "String",
          "Length" : 36,
          "IsRequire" : true,
          "EnableRtrim" : true
        }, {
          "ID" : "204134a0-2e2b-4847-80da-f0f2eeb5185c",
          "LabelID" : "ParentID",
          "ChildAssociations" : [ ],
          "ColumnID" : "fe5a0e7f-91c1-4693-beaf-83e1f3b257a8",
          "Code" : "ParentID",
          "Name" : "上级对象主键",
          "MDataType" : "String",
          "Length" : 36,
          "IsRequire" : true,
          "EnableRtrim" : true
        }, {
          "ID" : "b3915757-c809-45e7-a7f2-75fc4f41d7a8",
          "LabelID" : "FileInfo",
          "ChildAssociations" : [ ],
          "ChildElements" : [ {
            "ID" : "f3ce6143-2961-4d44-bde3-2301a1dbece5",
            "LabelID" : "FileInfo_AttachmentInfo",
            "I18nResourceInfoPrefix" : "",
            "ChildAssociations" : [ ],
            "ColumnID" : "a5db1779-70a6-4aed-aecc-a54791135e23",
            "Code" : "FileInfo_AttachmentInfo",
            "Name" : "附件信息",
            "MDataType" : "String",
            "EnableRtrim" : true
          } ],
          "ColumnID" : "a5db1779-70a6-4aed-aecc-a54791135e23",
          "Code" : "FileInfo",
          "Name" : "附件信息",
          "MDataType" : "Text",
          "IsUdt" : true,
          "EnableRtrim" : true,
          "UdtID" : "ee86e96e-6d51-48c7-9e92-9b7dfe3b43b6",
          "UdtName" : "附件信息",
          "MappingRelation" : [ {
            "f3ce6143-2961-4d44-bde3-2301a1dbece5" : "ee86e96e-6d51-48c7-9e92-9b7dfe3b43b6"
          } ]
        } ],
        "RefObjectName" : "bf6d45bf-765e-487d-81d3-314184ccaa93",
        "ObjectType" : 1,
        "ColumnGenerateID" : {
          "ColumnParameters" : [ ],
          "ElementID" : "afe10d44-866b-461b-8679-5603e4028898",
          "GenerateType" : "Guid"
        },
        "BelongModelID" : "c4a386d3-e367-4c9e-866c-8cd977700e4e",
        "Keys" : [ {
          "RefDataModelName" : "",
          "SourceElement" : "204134a0-2e2b-4847-80da-f0f2eeb5185c",
          "SourceElementDisplay" : "上级对象主键",
          "TargetElement" : "96ff3748-57b6-46ff-b361-6f3959dfe5b9",
          "TargetElementDisplay" : "主键"
        } ],
        "ParentObjectID" : "197aaf4e-352e-4a04-9dd1-ad07219bc052"
      }, {
        "ID" : "680eefa8-40d2-429a-8e77-9ae3252514a2",
        "Code" : "PictureAfter",
        "Name" : "整改后图片",
        "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMWTQDFK104.PictureAfter",
        "ContainElements" : [ {
          "ID" : "afb95ccc-908b-48e9-88a0-752c21c1b7d0",
          "LabelID" : "ID",
          "ChildAssociations" : [ ],
          "ColumnID" : "37212cdf-19a9-4f6d-a08f-3bcede43e9cf",
          "Code" : "ID",
          "Name" : "主键",
          "MDataType" : "String",
          "Length" : 36,
          "IsRequire" : true,
          "EnableRtrim" : true
        }, {
          "ID" : "677dcd3f-f7d1-4146-aacf-4f95b16cb824",
          "LabelID" : "ParentID",
          "ChildAssociations" : [ ],
          "ColumnID" : "12ce0656-808d-4982-b5e1-8acc1e021a84",
          "Code" : "ParentID",
          "Name" : "上级对象主键",
          "MDataType" : "String",
          "Length" : 36,
          "IsRequire" : true,
          "EnableRtrim" : true
        }, {
          "ID" : "6692ab0a-3941-4968-809c-b266361acb91",
          "LabelID" : "FileInfo",
          "ChildAssociations" : [ ],
          "ChildElements" : [ {
            "ID" : "877cc101-808d-4a6f-a4fb-8c35f3f0fc28",
            "LabelID" : "FileInfo_AttachmentInfo",
            "I18nResourceInfoPrefix" : "",
            "ChildAssociations" : [ ],
            "ColumnID" : "8247f17f-ec46-4d32-b3db-3e73370b9627",
            "Code" : "FileInfo_AttachmentInfo",
            "Name" : "附件信息",
            "MDataType" : "String",
            "EnableRtrim" : true
          } ],
          "ColumnID" : "8247f17f-ec46-4d32-b3db-3e73370b9627",
          "Code" : "FileInfo",
          "Name" : "附件信息",
          "MDataType" : "Text",
          "IsUdt" : true,
          "EnableRtrim" : true,
          "UdtID" : "ee86e96e-6d51-48c7-9e92-9b7dfe3b43b6",
          "UdtName" : "附件信息",
          "MappingRelation" : [ {
            "877cc101-808d-4a6f-a4fb-8c35f3f0fc28" : "ee86e96e-6d51-48c7-9e92-9b7dfe3b43b6"
          } ]
        } ],
        "RefObjectName" : "423f1033-b72c-4092-b819-6f08dc286fb3",
        "ObjectType" : 1,
        "ColumnGenerateID" : {
          "ColumnParameters" : [ ],
          "ElementID" : "afb95ccc-908b-48e9-88a0-752c21c1b7d0",
          "GenerateType" : "Guid"
        },
        "BelongModelID" : "c4a386d3-e367-4c9e-866c-8cd977700e4e",
        "Keys" : [ {
          "RefDataModelName" : "",
          "SourceElement" : "677dcd3f-f7d1-4146-aacf-4f95b16cb824",
          "SourceElementDisplay" : "上级对象主键",
          "TargetElement" : "96ff3748-57b6-46ff-b361-6f3959dfe5b9",
          "TargetElementDisplay" : "主键"
        } ],
        "ParentObjectID" : "197aaf4e-352e-4a04-9dd1-ad07219bc052"
      } ],
      "RefObjectName" : "53c778e1-316c-4b48-9fc5-aa4598d2c557",
      "LogicDeleteControlInfo" : {
        "EnableLogicDelete" : true,
        "LogicDeleteControlElementId" : "7c5a8f09-e2a5-4fa7-9625-4254faf1abab"
      },
      "ColumnGenerateID" : {
        "ColumnParameters" : [ ],
        "ElementID" : "96ff3748-57b6-46ff-b361-6f3959dfe5b9",
        "GenerateType" : "Guid"
      },
      "BelongModelID" : "c4a386d3-e367-4c9e-866c-8cd977700e4e"
    },
    "Variables" : {
      "ID" : "c0ff1c38-8376-489b-90ff-35a633ddc6dd",
      "Code" : "DGMOMGLSYMWTQDFK104Variable",
      "Name" : "104问题清单反馈表变量",
      "I18nResourceInfoPrefix" : ""
    },
    "BizMgrActions" : [ {
      "ID" : "f4adc67c-8588-4da4-bfe2-88a1ec13fbcd",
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
      "ID" : "ebc91a6c-ef4d-4e2a-ab5e-6802ac79fd56",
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