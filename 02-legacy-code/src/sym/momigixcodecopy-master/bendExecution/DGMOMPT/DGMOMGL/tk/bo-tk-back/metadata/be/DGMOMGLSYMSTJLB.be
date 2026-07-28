{
  "Header" : {
    "Code" : "DGMOMGLSYMSTJLB",
    "Type" : "GSPBusinessEntity",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.tk.tk.Back",
    "CertId" : null,
    "Name" : "刷题记录表",
    "FileName" : "DGMOMGLSYMSTJLB.be",
    "BizobjectID" : "0efdf4bc-f3ee-f3ff-ad81-f67c55826012",
    "Language" : null,
    "Extendable" : false,
    "NameLanguage" : {
      "zh-CHS" : "刷题记录表",
      "en" : "",
      "zh-CHT" : ""
    },
    "ID" : "5e11e347-72e6-4e6d-b2a1-d942d0570cd6",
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
      "ID" : "04aae71b-9993-48ab-8b6d-2fc3b937f577",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.tk.tk.Back",
      "Code" : "DGMOMGLSYMTKB",
      "Name" : "题库主表",
      "Type" : "GSPBusinessEntity",
      "BizobjectID" : "0efdf4bc-f3ee-f3ff-ad81-f67c55826012"
    }
  }, {
    "DependentMetadata" : {
      "ID" : "10d4fb71-f566-4cc3-a557-78091db6305c",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.tk.tk.Back",
      "Code" : "DGMOMGLSYMSTJLB.be",
      "Name" : "DGMOMGLSYMSTJLB.be",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "0efdf4bc-f3ee-f3ff-ad81-f67c55826012"
    }
  } ],
  "Content" : {
    "ID" : "5e11e347-72e6-4e6d-b2a1-d942d0570cd6",
    "Code" : "DGMOMGLSYMSTJLB",
    "Name" : "刷题记录表",
    "GeneratingAssembly" : "Inspur.GS.DGMOMPT.DGMOMGL.tk.tk.Back",
    "JavaGeneratingAssembly" : "com.inspur.gs.dgmompt.dgmomgl.tk.tk.back",
    "IsUseNamespaceConfig" : true,
    "VersionControlInfo" : {
      "VersionControlElementId" : "0c11ca12-8aa8-4243-a834-7379cf4651f3"
    },
    "IsSimplifyGen" : true,
    "MainObject" : {
      "ID" : "61fee7b1-d627-4a7b-8d2c-c7a195d58e6b",
      "Code" : "DGMOMGLSYMSTJLB",
      "Name" : "刷题记录表",
      "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.tk.tk.Back.DGMOMGLSYMSTJLB.DGMOMGLSYMSTJLB",
      "ContainElements" : [ {
        "ID" : "3122899e-a9ad-4241-b8e2-cf4c31a8489e",
        "LabelID" : "ID",
        "ChildAssociations" : [ ],
        "ColumnID" : "bf9a2dd5-1103-440c-86ff-2a113295514d",
        "Code" : "ID",
        "Name" : "主键",
        "MDataType" : "String",
        "Length" : 36,
        "IsRequire" : true,
        "EnableRtrim" : true
      }, {
        "ID" : "0c11ca12-8aa8-4243-a834-7379cf4651f3",
        "LabelID" : "Version",
        "ChildAssociations" : [ ],
        "ColumnID" : "96cb9dd5-21be-4054-b06c-1e72ccd375ec",
        "Code" : "Version",
        "Name" : "版本",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "4e9b1669-1cbf-41cc-944f-9fb9b2bdf442",
        "LabelID" : "MomCreateEdit",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "a0e0c126-dbe3-4823-aa84-1b0d0328a6b6",
          "LabelID" : "MomCreateEdit_CreatedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "995022b3-404d-4c24-9be8-145fb9203cac",
          "Code" : "MomCreateEdit_CreatedBy",
          "Name" : "创建人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "b63d7593-8b6b-4cc2-916c-3bcad49c8e79",
          "LabelID" : "MomCreateEdit_CreatedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "55cb5cd3-85fe-4937-9f20-72365254268b",
          "Code" : "MomCreateEdit_CreatedOn",
          "Name" : "创建时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "0ad4f3db-7eb4-46eb-bf07-1dd6a845df6e",
          "LabelID" : "MomCreateEdit_LastChangedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "69cd59c8-01b9-456e-a701-2ba4558adb53",
          "Code" : "MomCreateEdit_LastChangedBy",
          "Name" : "最后修改人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "4078f804-18d6-4664-a74e-810b107fe9e4",
          "LabelID" : "MomCreateEdit_LastChangedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "f246f9a3-13aa-4d04-926b-1cd0e580c759",
          "Code" : "MomCreateEdit_LastChangedOn",
          "Name" : "最后修改时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "d73d80a1-41e1-4b6b-a938-c0fa8af86fde",
          "LabelID" : "MomCreateEdit_CreatedById",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "ab9c6b86-2692-44a7-937a-d7131ba35dd7",
          "Code" : "MomCreateEdit_CreatedById",
          "Name" : "创建人ID",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "d668058a-9d30-4d63-825d-c65d985840de",
          "LabelID" : "MomCreateEdit_LastChangedById",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "60800c0a-0c5b-4c98-bd4a-2c8e067fa0e0",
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
          "b63d7593-8b6b-4cc2-916c-3bcad49c8e79" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
        }, {
          "0ad4f3db-7eb4-46eb-bf07-1dd6a845df6e" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
        }, {
          "4078f804-18d6-4664-a74e-810b107fe9e4" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
        }, {
          "d668058a-9d30-4d63-825d-c65d985840de" : "5001a33f-bc80-478d-a669-a4728588686c"
        }, {
          "d73d80a1-41e1-4b6b-a938-c0fa8af86fde" : "cd3da972-a671-4a90-82ba-273972ffa1ab"
        }, {
          "a0e0c126-dbe3-4823-aa84-1b0d0328a6b6" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
        } ]
      }, {
        "ID" : "dd110c35-328a-453f-a0c7-52ebef1f089c",
        "LabelID" : "MomDataState",
        "ChildAssociations" : [ ],
        "ColumnID" : "b4f84b02-91a2-4df6-9f32-9e742773a324",
        "Code" : "MomDataState",
        "Name" : "数据状态(0:有效，1:无效)",
        "MDataType" : "Boolean",
        "Length" : 1,
        "EnableRtrim" : true
      }, {
        "ID" : "f5b7995f-3600-4286-b8e2-38b3e5914cdf",
        "LabelID" : "taskNumber",
        "ChildAssociations" : [ ],
        "ColumnID" : "a69ed66f-412c-48ed-bc26-6dfddaf02a17",
        "Code" : "taskNumber",
        "Name" : "任务编号",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "BillCodeConfig" : {
          "CanBillCode" : true,
          "CodeGenerateOccasion" : "CreatingTime",
          "BillCodeName" : "刷题记录",
          "BillCodeID" : "d026cdad-a075-4e09-962a-05b9654e0b98"
        }
      }, {
        "ID" : "54f61298-d843-44fa-a5e3-19b697677bac",
        "LabelID" : "taskStatus",
        "ChildAssociations" : [ ],
        "ColumnID" : "c536f22c-9a79-4bbc-98fb-dd1a618f16c8",
        "Code" : "taskStatus",
        "Name" : "任务状态",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.tk.tk.Back.DGMOMGLSYMSTJLB.DGMOMGLSYMSTJLB.taskStatus.0",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "0",
          "Value" : "0",
          "Name" : "进行中"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.tk.tk.Back.DGMOMGLSYMSTJLB.DGMOMGLSYMSTJLB.taskStatus.1",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "1",
          "Value" : "1",
          "Name" : "已完成"
        } ]
      }, {
        "ID" : "57d2baab-d58d-41c4-a172-4d455a82edb8",
        "LabelID" : "userId",
        "ChildAssociations" : [ ],
        "ColumnID" : "153ac487-4330-4459-849c-5cf654a0f1eb",
        "Code" : "userId",
        "Name" : "刷题人Id",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "3d7d892a-eafc-4ff1-a798-e8f6508e24c4",
        "LabelID" : "stUser",
        "ChildAssociations" : [ ],
        "ColumnID" : "f4fcdfb1-2fd5-4903-8958-1e0c24c5469c",
        "Code" : "stUser",
        "Name" : "刷题人",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "6d2a2f8f-afe9-4386-a81f-06d0a7e9f89c",
        "LabelID" : "startTime",
        "ChildAssociations" : [ ],
        "ColumnID" : "c9a0e02d-e46b-4b93-8ccf-6c60dda9f235",
        "Code" : "startTime",
        "Name" : "开始时间",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "6c97a6ce-9edd-4016-a935-9137c294de42",
        "LabelID" : "endTime",
        "ChildAssociations" : [ ],
        "ColumnID" : "582a5d62-1301-4dda-a471-cd377d3f9cc3",
        "Code" : "endTime",
        "Name" : "结束时间",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      } ],
      "ContainChildObjects" : [ {
        "ID" : "ecbec112-9d5a-4968-a6b7-e281639e2480",
        "Code" : "DGMOMGLSYMSTJLMXB",
        "Name" : "刷题记录明细表",
        "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.tk.tk.Back.DGMOMGLSYMSTJLB.DGMOMGLSYMSTJLMXB",
        "ContainElements" : [ {
          "ID" : "d7e7479a-a24b-4fff-a36a-d47b529fa3c9",
          "LabelID" : "ID",
          "ChildAssociations" : [ ],
          "ColumnID" : "af1b3229-31ee-4296-a791-4898b0ccce8f",
          "Code" : "ID",
          "Name" : "主键",
          "MDataType" : "String",
          "Length" : 36,
          "IsRequire" : true,
          "EnableRtrim" : true
        }, {
          "ID" : "15df80cf-147f-4bcf-818c-d8f0d25558ef",
          "LabelID" : "ParentID",
          "ChildAssociations" : [ ],
          "ColumnID" : "81cb9322-0ed2-49d6-bcaf-d1c55d4ac3c6",
          "Code" : "ParentID",
          "Name" : "上级对象主键",
          "MDataType" : "String",
          "Length" : 36,
          "IsRequire" : true,
          "EnableRtrim" : true
        }, {
          "ID" : "c88cd1d2-da8b-4bd1-aaf2-070e10faae99",
          "LabelID" : "MomCreateEdit",
          "ChildAssociations" : [ ],
          "ChildElements" : [ {
            "ID" : "dd3e85d8-28b5-42b4-8a19-d5238d5938e5",
            "LabelID" : "MomCreateEdit_CreatedBy",
            "I18nResourceInfoPrefix" : "",
            "ChildAssociations" : [ ],
            "ColumnID" : "9703336d-d678-496e-b633-50bf074cc08a",
            "Code" : "MomCreateEdit_CreatedBy",
            "Name" : "创建人",
            "MDataType" : "String",
            "Length" : 256,
            "EnableRtrim" : true
          }, {
            "ID" : "ad450670-9d4c-4f2d-84bc-dea4badd62f0",
            "LabelID" : "MomCreateEdit_CreatedOn",
            "I18nResourceInfoPrefix" : "",
            "ChildAssociations" : [ ],
            "ColumnID" : "f8edb352-3e40-4799-a4f6-d4f492617f7e",
            "Code" : "MomCreateEdit_CreatedOn",
            "Name" : "创建时间",
            "MDataType" : "DateTime",
            "EnableRtrim" : true
          }, {
            "ID" : "85dc8213-ed20-4e13-a11a-8b84278f0145",
            "LabelID" : "MomCreateEdit_LastChangedBy",
            "I18nResourceInfoPrefix" : "",
            "ChildAssociations" : [ ],
            "ColumnID" : "518a1fdd-f30a-4bfc-a91e-da29853ca472",
            "Code" : "MomCreateEdit_LastChangedBy",
            "Name" : "最后修改人",
            "MDataType" : "String",
            "Length" : 256,
            "EnableRtrim" : true
          }, {
            "ID" : "7bfa4050-dd1a-4d61-bd89-89738b2fa04d",
            "LabelID" : "MomCreateEdit_LastChangedOn",
            "I18nResourceInfoPrefix" : "",
            "ChildAssociations" : [ ],
            "ColumnID" : "b42abf91-4261-4669-92d2-5a4fe7fc596a",
            "Code" : "MomCreateEdit_LastChangedOn",
            "Name" : "最后修改时间",
            "MDataType" : "DateTime",
            "EnableRtrim" : true
          }, {
            "ID" : "93e1f9bd-e049-4760-8433-133ef70a053d",
            "LabelID" : "MomCreateEdit_CreatedById",
            "I18nResourceInfoPrefix" : "",
            "ChildAssociations" : [ ],
            "ColumnID" : "dade2bbb-d256-4d9b-bcbf-697d45c3b481",
            "Code" : "MomCreateEdit_CreatedById",
            "Name" : "创建人ID",
            "MDataType" : "String",
            "Length" : 36,
            "EnableRtrim" : true
          }, {
            "ID" : "8798d898-a249-4929-8a4c-95796afe2301",
            "LabelID" : "MomCreateEdit_LastChangedById",
            "I18nResourceInfoPrefix" : "",
            "ChildAssociations" : [ ],
            "ColumnID" : "2de13ae1-618e-4741-b821-8d0600d264ad",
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
            "85dc8213-ed20-4e13-a11a-8b84278f0145" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
          }, {
            "93e1f9bd-e049-4760-8433-133ef70a053d" : "cd3da972-a671-4a90-82ba-273972ffa1ab"
          }, {
            "7bfa4050-dd1a-4d61-bd89-89738b2fa04d" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
          }, {
            "ad450670-9d4c-4f2d-84bc-dea4badd62f0" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
          }, {
            "dd3e85d8-28b5-42b4-8a19-d5238d5938e5" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
          }, {
            "8798d898-a249-4929-8a4c-95796afe2301" : "5001a33f-bc80-478d-a669-a4728588686c"
          } ]
        }, {
          "ID" : "cf04b42a-6f9c-4bfb-b5fa-4eb7419648a9",
          "LabelID" : "MomDataState",
          "ChildAssociations" : [ ],
          "ColumnID" : "82ac4364-9e6c-4a94-9e7d-b3fb9b55a065",
          "Code" : "MomDataState",
          "Name" : "数据状态(0:有效，1:无效)",
          "MDataType" : "Boolean",
          "Length" : 1,
          "EnableRtrim" : true
        }, {
          "ID" : "0e43fddc-ec55-4613-b0a6-af0a71d45a92",
          "LabelID" : "tkMainId",
          "ChildAssociations" : [ {
            "ID" : "54cea667-8b49-4e22-ac34-25c23ba8c2b7",
            "RefElementCollection" : [ {
              "ID" : "0e2274ed-12bf-4371-a145-757a883a79e0",
              "LabelID" : "tkMainId_ID",
              "ChildAssociations" : [ ],
              "ColumnID" : "4bd5e0d1-8ecb-4d3f-abbb-6a13ff805c18",
              "Code" : "ID",
              "Name" : "主键",
              "MDataType" : "String",
              "Length" : 36,
              "IsRefElement" : true,
              "RefElementID" : "3d2730a2-40b6-451e-8abb-065a96ab3527",
              "EnableRtrim" : true
            }, {
              "ID" : "16892cfd-42bf-4d15-bbb2-4b53bfd24dd4",
              "LabelID" : "tkMainId_topic",
              "ChildAssociations" : [ ],
              "ColumnID" : "053f7b32-e6f9-4f5e-9409-65be6bd02d7f",
              "Code" : "topic",
              "Name" : "题目",
              "MDataType" : "String",
              "Length" : 500,
              "IsRefElement" : true,
              "RefElementID" : "734b52f7-8efb-4d77-9b00-e0bf0200bc77",
              "EnableRtrim" : true
            }, {
              "ID" : "5919a955-cee6-4915-b701-bab70cc496d2",
              "LabelID" : "tkMainId_topicType",
              "ChildAssociations" : [ ],
              "ColumnID" : "fe7dd68f-e656-4759-834d-c794324f592e",
              "Code" : "topicType",
              "Name" : "题目类型",
              "MDataType" : "String",
              "Length" : 36,
              "IsRefElement" : true,
              "RefElementID" : "3db1e9e9-0f58-410f-9fef-0ecbfb09dd7a",
              "EnableRtrim" : true
            }, {
              "ID" : "a816c901-902c-447e-8a31-b8c5961fa4c5",
              "LabelID" : "tkMainId_grade",
              "ChildAssociations" : [ ],
              "ColumnID" : "72e1b8c3-1953-4165-91ca-2c452757acfe",
              "Code" : "grade",
              "Name" : "等级",
              "MDataType" : "String",
              "Length" : 36,
              "IsRefElement" : true,
              "RefElementID" : "70b6cdbc-070e-46cd-a65b-6461e5dc2811",
              "EnableRtrim" : true
            }, {
              "ID" : "8e8b21cc-dbde-4c50-a301-1870f5aae86b",
              "LabelID" : "tkMainId_knowledgePoints",
              "ChildAssociations" : [ ],
              "ColumnID" : "deac2fb3-85e2-4114-88c4-3dd6918821f7",
              "Code" : "knowledgePoints",
              "Name" : "知识点",
              "MDataType" : "String",
              "Length" : 500,
              "IsRefElement" : true,
              "RefElementID" : "252e2ae4-5e6a-4788-b926-a074b66135e0",
              "EnableRtrim" : true
            } ],
            "RefModelID" : "04aae71b-9993-48ab-8b6d-2fc3b937f577",
            "RefModelName" : "题库主表",
            "RefModelCode" : "DGMOMGLSYMTKB",
            "RefObjectID" : "7134897b-e6a5-43df-9452-ac485f0ddb6e",
            "RefObjectCode" : "DGMOMGLSYMTKB",
            "RefObjectName" : "题库主表",
            "KeyCollection" : [ {
              "RefDataModelName" : "",
              "SourceElement" : "3d2730a2-40b6-451e-8abb-065a96ab3527",
              "SourceElementDisplay" : "主键",
              "TargetElement" : "0e43fddc-ec55-4613-b0a6-af0a71d45a92",
              "TargetElementDisplay" : "题库主表Id"
            } ],
            "ForeignKeyConstraintType" : 0,
            "DeleteRuleType" : 1,
            "AssoModelInfo" : {
              "MainObjCode" : "DGMOMGLSYMTKB",
              "ModelConfigId" : "Inspur.GS.DGMOMPT.DGMOMGL.tk.tk.Back.DGMOMGLSYMTKB"
            }
          } ],
          "ColumnID" : "f86a70ba-6afb-439a-8af8-0479aba6d2e0",
          "Code" : "tkMainId",
          "Name" : "题库主表Id",
          "ObjectType" : "Association",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "8985f77b-0841-492e-9d75-176736452160",
          "LabelID" : "bcChooseAnswer",
          "ChildAssociations" : [ ],
          "ColumnID" : "ace6bf61-eab0-4885-b9e5-aaa2137cf1dc",
          "Code" : "bcChooseAnswer",
          "Name" : "本次答案",
          "MDataType" : "String",
          "Length" : 500,
          "EnableRtrim" : true
        }, {
          "ID" : "3d99b1d5-aaa7-4740-82ce-9385e7e53ef7",
          "LabelID" : "tkChildId",
          "ChildAssociations" : [ {
            "ID" : "9bfda0fb-7ccd-456e-ad4a-3137f4c0aa60",
            "RefElementCollection" : [ {
              "ID" : "37376b33-515a-490a-a247-4a1b92e193b1",
              "LabelID" : "tkChildId_ID",
              "ChildAssociations" : [ ],
              "ColumnID" : "ac49fca9-1206-4eb1-948d-6496e7c5a0c8",
              "Code" : "ID",
              "Name" : "主键",
              "MDataType" : "String",
              "Length" : 36,
              "IsRefElement" : true,
              "RefElementID" : "29684f82-edf8-4fb5-b43b-e5214c4f3ddb",
              "EnableRtrim" : true
            }, {
              "ID" : "337b7c56-2825-4e22-97cd-0c5d616d93b1",
              "LabelID" : "tkChildId_MomOption",
              "ChildAssociations" : [ ],
              "ColumnID" : "295c176b-2e66-462a-9277-4c09f0233a1b",
              "Code" : "MomOption",
              "Name" : "选项",
              "MDataType" : "String",
              "Length" : 36,
              "IsRefElement" : true,
              "RefElementID" : "37233cdb-2a67-4930-8c7c-0faac28823a9",
              "EnableRtrim" : true
            }, {
              "ID" : "90a25b21-784e-428e-b31e-3225f608900f",
              "LabelID" : "tkChildId_correctAnswer",
              "ChildAssociations" : [ ],
              "ColumnID" : "ef3cd7c8-8125-4c7c-a19a-d8e27786d0fd",
              "Code" : "correctAnswer",
              "Name" : "正确答案",
              "MDataType" : "String",
              "Length" : 500,
              "IsRefElement" : true,
              "RefElementID" : "f9fb04bd-ed2c-4ceb-80ea-21a92af88541",
              "EnableRtrim" : true
            }, {
              "ID" : "91bdbfc8-d8e2-4255-88a3-3dc462f89a8c",
              "LabelID" : "tkChildId_analysis",
              "ChildAssociations" : [ ],
              "ColumnID" : "88f3487a-cb5c-4a58-a075-a5ce1fd130dd",
              "Code" : "analysis",
              "Name" : "解析",
              "MDataType" : "String",
              "Length" : 500,
              "IsRefElement" : true,
              "RefElementID" : "bf00f80c-0b85-40ff-b656-a88923070c7b",
              "EnableRtrim" : true
            } ],
            "RefModelID" : "04aae71b-9993-48ab-8b6d-2fc3b937f577",
            "RefModelName" : "题库主表",
            "RefModelCode" : "DGMOMGLSYMTKB",
            "RefObjectID" : "6ebab0c9-482a-432c-aa5f-a7ce5deb8036",
            "RefObjectCode" : "DGMOMGLSYMTKMXB",
            "RefObjectName" : "题库明细表",
            "KeyCollection" : [ {
              "RefDataModelName" : "",
              "SourceElement" : "29684f82-edf8-4fb5-b43b-e5214c4f3ddb",
              "SourceElementDisplay" : "主键",
              "TargetElement" : "3d99b1d5-aaa7-4740-82ce-9385e7e53ef7",
              "TargetElementDisplay" : "题库子表Id"
            } ],
            "ForeignKeyConstraintType" : 0,
            "DeleteRuleType" : 1,
            "AssoModelInfo" : {
              "MainObjCode" : "DGMOMGLSYMTKB",
              "ModelConfigId" : "Inspur.GS.DGMOMPT.DGMOMGL.tk.tk.Back.DGMOMGLSYMTKB"
            }
          } ],
          "ColumnID" : "0fcb0499-5101-4d66-b329-e629839eb579",
          "Code" : "tkChildId",
          "Name" : "题库子表Id",
          "ObjectType" : "Association",
          "MDataType" : "String",
          "Length" : 500,
          "EnableRtrim" : true
        }, {
          "ID" : "72d66fa1-35ff-45c5-85de-09a2e04e63cc",
          "LabelID" : "stNumber",
          "ChildAssociations" : [ ],
          "ColumnID" : "71ed46c3-e63c-4877-9a03-4d444188dd22",
          "Code" : "stNumber",
          "Name" : "刷题次数",
          "MDataType" : "Integer",
          "EnableRtrim" : true
        }, {
          "ID" : "bf97ee70-42f8-41f1-ba84-4e7ea1cc24d8",
          "LabelID" : "isCorrect",
          "ChildAssociations" : [ ],
          "ColumnID" : "f69590ab-3834-4964-9437-4201ecf8b584",
          "Code" : "isCorrect",
          "Name" : "是否正确",
          "ObjectType" : "Enum",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true,
          "EnumIndexType" : 1,
          "ContainEnumValues" : [ {
            "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.tk.tk.Back.DGMOMGLSYMSTJLB.DGMOMGLSYMSTJLMXB.isCorrect.0",
            "Index" : 2,
            "IsDefaultEnum" : true,
            "StringIndex" : "0",
            "Value" : "0",
            "Name" : " "
          }, {
            "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.tk.tk.Back.DGMOMGLSYMSTJLB.DGMOMGLSYMSTJLMXB.isCorrect.1",
            "Index" : 0,
            "IsDefaultEnum" : false,
            "StringIndex" : "1",
            "Value" : "1",
            "Name" : "正确"
          }, {
            "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.tk.tk.Back.DGMOMGLSYMSTJLB.DGMOMGLSYMSTJLMXB.isCorrect.2",
            "Index" : 1,
            "IsDefaultEnum" : false,
            "StringIndex" : "2",
            "Value" : "2",
            "Name" : "错误"
          } ]
        } ],
        "RefObjectName" : "42218993-45a4-4cc0-b64e-c11d909cb0ed",
        "ObjectType" : 1,
        "LogicDeleteControlInfo" : {
          "EnableLogicDelete" : true,
          "LogicDeleteControlElementId" : "cf04b42a-6f9c-4bfb-b5fa-4eb7419648a9"
        },
        "ColumnGenerateID" : {
          "ColumnParameters" : [ ],
          "ElementID" : "d7e7479a-a24b-4fff-a36a-d47b529fa3c9",
          "GenerateType" : "Guid"
        },
        "BelongModelID" : "5e11e347-72e6-4e6d-b2a1-d942d0570cd6",
        "Keys" : [ {
          "RefDataModelName" : "",
          "SourceElement" : "15df80cf-147f-4bcf-818c-d8f0d25558ef",
          "SourceElementDisplay" : "上级对象主键",
          "TargetElement" : "3122899e-a9ad-4241-b8e2-cf4c31a8489e",
          "TargetElementDisplay" : "主键"
        } ],
        "ParentObjectID" : "61fee7b1-d627-4a7b-8d2c-c7a195d58e6b"
      } ],
      "RefObjectName" : "d181b0f6-e80b-4645-bd7f-cbcf5b571d25",
      "LogicDeleteControlInfo" : {
        "EnableLogicDelete" : true,
        "LogicDeleteControlElementId" : "dd110c35-328a-453f-a0c7-52ebef1f089c"
      },
      "ColumnGenerateID" : {
        "ColumnParameters" : [ ],
        "ElementID" : "3122899e-a9ad-4241-b8e2-cf4c31a8489e",
        "GenerateType" : "Guid"
      },
      "BelongModelID" : "5e11e347-72e6-4e6d-b2a1-d942d0570cd6"
    },
    "Variables" : {
      "ID" : "9ccc115d-683b-455c-9b43-dd14c9842095",
      "Code" : "DGMOMGLSYMSTJLBVariable",
      "Name" : "刷题记录表变量",
      "I18nResourceInfoPrefix" : ""
    },
    "ComponentAssemblyName" : "Inspur.GS.DGMOMPT.DGMOMGL.tk.tk.Back"
  },
  "ExtendRule" : null,
  "RelativePath" : "DGMOMPT/DGMOMGL/tk/bo-tk-back/metadata/be",
  "ExtendProperty" : "{\"enableEntryBills\":false}",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}