{
  "Header" : {
    "Code" : "DGMOMGLSYMTKB",
    "Type" : "GSPBusinessEntity",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.tk.tk.Back",
    "CertId" : null,
    "Name" : "题库主表",
    "FileName" : "DGMOMGLSYMTKB.be",
    "BizobjectID" : "0efdf4bc-f3ee-f3ff-ad81-f67c55826012",
    "Language" : null,
    "Extendable" : false,
    "NameLanguage" : {
      "zh-CHS" : "题库主表",
      "en" : "",
      "zh-CHT" : ""
    },
    "ID" : "04aae71b-9993-48ab-8b6d-2fc3b937f577",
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
      "ID" : "728a40a5-1d88-46de-afa8-b88ee4bcfe74",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.tk.tk.Back",
      "Code" : "DGMOMGLSYMTKB.be",
      "Name" : "DGMOMGLSYMTKB.be",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "0efdf4bc-f3ee-f3ff-ad81-f67c55826012"
    }
  } ],
  "Content" : {
    "ID" : "04aae71b-9993-48ab-8b6d-2fc3b937f577",
    "Code" : "DGMOMGLSYMTKB",
    "Name" : "题库主表",
    "GeneratingAssembly" : "Inspur.GS.DGMOMPT.DGMOMGL.tk.tk.Back",
    "JavaGeneratingAssembly" : "com.inspur.gs.dgmompt.dgmomgl.tk.tk.back",
    "IsUseNamespaceConfig" : true,
    "VersionControlInfo" : {
      "VersionControlElementId" : "89aaca11-5793-4a04-b72f-a32cb29a117c"
    },
    "IsSimplifyGen" : true,
    "MainObject" : {
      "ID" : "7134897b-e6a5-43df-9452-ac485f0ddb6e",
      "Code" : "DGMOMGLSYMTKB",
      "Name" : "题库主表",
      "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.tk.tk.Back.DGMOMGLSYMTKB.DGMOMGLSYMTKB",
      "ContainElements" : [ {
        "ID" : "3d2730a2-40b6-451e-8abb-065a96ab3527",
        "LabelID" : "ID",
        "ChildAssociations" : [ ],
        "ColumnID" : "4bd5e0d1-8ecb-4d3f-abbb-6a13ff805c18",
        "Code" : "ID",
        "Name" : "主键",
        "MDataType" : "String",
        "Length" : 36,
        "IsRequire" : true,
        "EnableRtrim" : true
      }, {
        "ID" : "89aaca11-5793-4a04-b72f-a32cb29a117c",
        "LabelID" : "Version",
        "ChildAssociations" : [ ],
        "ColumnID" : "00dee1ba-4879-4cf3-883e-d8c4f70c3db8",
        "Code" : "Version",
        "Name" : "版本",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "af4a7b51-10c4-457f-a7d0-5e3a726c5499",
        "LabelID" : "MomCreateEdit",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "1e19537d-4aa4-460a-a7eb-7f78f34eeb2d",
          "LabelID" : "MomCreateEdit_CreatedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "91356250-5e91-47a2-bd98-68c779b36c42",
          "Code" : "MomCreateEdit_CreatedBy",
          "Name" : "创建人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "21a3345d-8818-486b-ab1c-4ae025d731a9",
          "LabelID" : "MomCreateEdit_CreatedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "3ead0b91-ed9d-4599-8b24-74c8ce4935df",
          "Code" : "MomCreateEdit_CreatedOn",
          "Name" : "创建时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "5beafeb0-e657-4c99-82e7-57ea8b9a95ff",
          "LabelID" : "MomCreateEdit_LastChangedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "d0be0c82-a638-42fd-a5c0-f1733c580dfe",
          "Code" : "MomCreateEdit_LastChangedBy",
          "Name" : "最后修改人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "8562792a-a7e2-4cfc-b69b-068dc92d966e",
          "LabelID" : "MomCreateEdit_LastChangedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "679aedb0-df59-412e-9a7d-8c05410ac840",
          "Code" : "MomCreateEdit_LastChangedOn",
          "Name" : "最后修改时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "b91abaae-6706-493b-9db3-99b93a6be1eb",
          "LabelID" : "MomCreateEdit_CreatedById",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "19ee1078-a1dd-44aa-89c5-b6f94ce7ecab",
          "Code" : "MomCreateEdit_CreatedById",
          "Name" : "创建人ID",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "59619f0a-a7d2-4682-9221-14909d198919",
          "LabelID" : "MomCreateEdit_LastChangedById",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "8a2193cf-fa36-449e-9d7f-44b79c52823a",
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
          "21a3345d-8818-486b-ab1c-4ae025d731a9" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
        }, {
          "b91abaae-6706-493b-9db3-99b93a6be1eb" : "cd3da972-a671-4a90-82ba-273972ffa1ab"
        }, {
          "8562792a-a7e2-4cfc-b69b-068dc92d966e" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
        }, {
          "1e19537d-4aa4-460a-a7eb-7f78f34eeb2d" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
        }, {
          "5beafeb0-e657-4c99-82e7-57ea8b9a95ff" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
        }, {
          "59619f0a-a7d2-4682-9221-14909d198919" : "5001a33f-bc80-478d-a669-a4728588686c"
        } ]
      }, {
        "ID" : "3f8e1d32-8ded-411f-abc6-b5dae91862f0",
        "LabelID" : "MomDataState",
        "ChildAssociations" : [ ],
        "ColumnID" : "397544ef-f132-4999-b09e-ffc2ed5aa8d4",
        "Code" : "MomDataState",
        "Name" : "数据状态(0:有效，1:无效)",
        "MDataType" : "Boolean",
        "Length" : 1,
        "EnableRtrim" : true
      }, {
        "ID" : "734b52f7-8efb-4d77-9b00-e0bf0200bc77",
        "LabelID" : "topic",
        "ChildAssociations" : [ ],
        "ColumnID" : "053f7b32-e6f9-4f5e-9409-65be6bd02d7f",
        "Code" : "topic",
        "Name" : "题目",
        "MDataType" : "String",
        "Length" : 1000,
        "EnableRtrim" : true
      }, {
        "ID" : "3db1e9e9-0f58-410f-9fef-0ecbfb09dd7a",
        "LabelID" : "topicType",
        "ChildAssociations" : [ ],
        "ColumnID" : "fe7dd68f-e656-4759-834d-c794324f592e",
        "Code" : "topicType",
        "Name" : "题目类型",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "70b6cdbc-070e-46cd-a65b-6461e5dc2811",
        "LabelID" : "grade",
        "ChildAssociations" : [ ],
        "ColumnID" : "72e1b8c3-1953-4165-91ca-2c452757acfe",
        "Code" : "grade",
        "Name" : "等级",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "252e2ae4-5e6a-4788-b926-a074b66135e0",
        "LabelID" : "knowledgePoints",
        "ChildAssociations" : [ ],
        "ColumnID" : "deac2fb3-85e2-4114-88c4-3dd6918821f7",
        "Code" : "knowledgePoints",
        "Name" : "知识点",
        "MDataType" : "String",
        "Length" : 500,
        "EnableRtrim" : true
      } ],
      "ContainChildObjects" : [ {
        "ID" : "6ebab0c9-482a-432c-aa5f-a7ce5deb8036",
        "Code" : "DGMOMGLSYMTKMXB",
        "Name" : "题库明细表",
        "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.tk.tk.Back.DGMOMGLSYMTKB.DGMOMGLSYMTKMXB",
        "ContainElements" : [ {
          "ID" : "29684f82-edf8-4fb5-b43b-e5214c4f3ddb",
          "LabelID" : "ID",
          "ChildAssociations" : [ ],
          "ColumnID" : "ac49fca9-1206-4eb1-948d-6496e7c5a0c8",
          "Code" : "ID",
          "Name" : "主键",
          "MDataType" : "String",
          "Length" : 36,
          "IsRequire" : true,
          "EnableRtrim" : true
        }, {
          "ID" : "4b550ee8-d5db-4f1b-b2f5-fec87f4c6d27",
          "LabelID" : "ParentID",
          "ChildAssociations" : [ ],
          "ColumnID" : "9d147499-cded-428e-b508-1ea353166984",
          "Code" : "ParentID",
          "Name" : "上级对象主键",
          "MDataType" : "String",
          "Length" : 36,
          "IsRequire" : true,
          "EnableRtrim" : true
        }, {
          "ID" : "9b93a1e6-fe10-4756-bc43-fe0e59c6cf61",
          "LabelID" : "MomCreateEdit",
          "ChildAssociations" : [ ],
          "ChildElements" : [ {
            "ID" : "2053deb1-308b-4bbf-8194-42575e20edc1",
            "LabelID" : "MomCreateEdit_CreatedBy",
            "I18nResourceInfoPrefix" : "",
            "ChildAssociations" : [ ],
            "ColumnID" : "4710f928-29d9-44b2-be6b-ae8ddf08b78d",
            "Code" : "MomCreateEdit_CreatedBy",
            "Name" : "创建人",
            "MDataType" : "String",
            "Length" : 256,
            "EnableRtrim" : true
          }, {
            "ID" : "4fe363d8-36d3-4709-aa9b-b80821638658",
            "LabelID" : "MomCreateEdit_CreatedOn",
            "I18nResourceInfoPrefix" : "",
            "ChildAssociations" : [ ],
            "ColumnID" : "5b109ef9-1658-4581-8db3-c8be679451af",
            "Code" : "MomCreateEdit_CreatedOn",
            "Name" : "创建时间",
            "MDataType" : "DateTime",
            "EnableRtrim" : true
          }, {
            "ID" : "bd50cf9c-31e8-46c5-8285-2eb42f824b75",
            "LabelID" : "MomCreateEdit_LastChangedBy",
            "I18nResourceInfoPrefix" : "",
            "ChildAssociations" : [ ],
            "ColumnID" : "211e4846-ea9e-469b-af5e-046f9697dfd0",
            "Code" : "MomCreateEdit_LastChangedBy",
            "Name" : "最后修改人",
            "MDataType" : "String",
            "Length" : 256,
            "EnableRtrim" : true
          }, {
            "ID" : "f30070b4-75a6-471b-8a8d-f256d9080898",
            "LabelID" : "MomCreateEdit_LastChangedOn",
            "I18nResourceInfoPrefix" : "",
            "ChildAssociations" : [ ],
            "ColumnID" : "1e642d17-22e0-4d93-8790-a06154ada995",
            "Code" : "MomCreateEdit_LastChangedOn",
            "Name" : "最后修改时间",
            "MDataType" : "DateTime",
            "EnableRtrim" : true
          }, {
            "ID" : "5dea5fc2-cbde-4ebd-8ae9-f75e34a8c115",
            "LabelID" : "MomCreateEdit_CreatedById",
            "I18nResourceInfoPrefix" : "",
            "ChildAssociations" : [ ],
            "ColumnID" : "0c359468-e592-4ae2-9026-b126326d7613",
            "Code" : "MomCreateEdit_CreatedById",
            "Name" : "创建人ID",
            "MDataType" : "String",
            "Length" : 36,
            "EnableRtrim" : true
          }, {
            "ID" : "f7737d56-61f7-413c-b8a9-f356dd2a592b",
            "LabelID" : "MomCreateEdit_LastChangedById",
            "I18nResourceInfoPrefix" : "",
            "ChildAssociations" : [ ],
            "ColumnID" : "8e26366a-6fe8-4fc5-8c5f-3b72f89973f2",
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
            "5dea5fc2-cbde-4ebd-8ae9-f75e34a8c115" : "cd3da972-a671-4a90-82ba-273972ffa1ab"
          }, {
            "2053deb1-308b-4bbf-8194-42575e20edc1" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
          }, {
            "bd50cf9c-31e8-46c5-8285-2eb42f824b75" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
          }, {
            "f7737d56-61f7-413c-b8a9-f356dd2a592b" : "5001a33f-bc80-478d-a669-a4728588686c"
          }, {
            "f30070b4-75a6-471b-8a8d-f256d9080898" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
          }, {
            "4fe363d8-36d3-4709-aa9b-b80821638658" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
          } ]
        }, {
          "ID" : "e905001c-c349-4956-bf4d-e2d5d2e7ddd6",
          "LabelID" : "MomDataState",
          "ChildAssociations" : [ ],
          "ColumnID" : "5069053e-45dd-479d-80be-a6fdaaf995ab",
          "Code" : "MomDataState",
          "Name" : "数据状态(0:有效，1:无效)",
          "MDataType" : "Boolean",
          "Length" : 1,
          "EnableRtrim" : true
        }, {
          "ID" : "37233cdb-2a67-4930-8c7c-0faac28823a9",
          "LabelID" : "MomOption",
          "ChildAssociations" : [ ],
          "ColumnID" : "295c176b-2e66-462a-9277-4c09f0233a1b",
          "Code" : "MomOption",
          "Name" : "选项",
          "MDataType" : "String",
          "Length" : 1000,
          "EnableRtrim" : true
        }, {
          "ID" : "f9fb04bd-ed2c-4ceb-80ea-21a92af88541",
          "LabelID" : "correctAnswer",
          "ChildAssociations" : [ ],
          "ColumnID" : "ef3cd7c8-8125-4c7c-a19a-d8e27786d0fd",
          "Code" : "correctAnswer",
          "Name" : "正确答案",
          "MDataType" : "String",
          "Length" : 500,
          "EnableRtrim" : true
        }, {
          "ID" : "bf00f80c-0b85-40ff-b656-a88923070c7b",
          "LabelID" : "analysis",
          "ChildAssociations" : [ ],
          "ColumnID" : "88f3487a-cb5c-4a58-a075-a5ce1fd130dd",
          "Code" : "analysis",
          "Name" : "解析",
          "MDataType" : "String",
          "Length" : 500,
          "EnableRtrim" : true
        } ],
        "RefObjectName" : "0d1974c3-5638-4227-8220-b73bcf09aa4e",
        "ObjectType" : 1,
        "LogicDeleteControlInfo" : {
          "EnableLogicDelete" : true,
          "LogicDeleteControlElementId" : "e905001c-c349-4956-bf4d-e2d5d2e7ddd6"
        },
        "ColumnGenerateID" : {
          "ColumnParameters" : [ ],
          "ElementID" : "29684f82-edf8-4fb5-b43b-e5214c4f3ddb",
          "GenerateType" : "Guid"
        },
        "BelongModelID" : "04aae71b-9993-48ab-8b6d-2fc3b937f577",
        "Keys" : [ {
          "RefDataModelName" : "",
          "SourceElement" : "4b550ee8-d5db-4f1b-b2f5-fec87f4c6d27",
          "SourceElementDisplay" : "上级对象主键",
          "TargetElement" : "3d2730a2-40b6-451e-8abb-065a96ab3527",
          "TargetElementDisplay" : "主键"
        } ],
        "ParentObjectID" : "7134897b-e6a5-43df-9452-ac485f0ddb6e"
      } ],
      "RefObjectName" : "3ff6771c-09f4-4c00-9af9-ded05e28afb1",
      "LogicDeleteControlInfo" : {
        "EnableLogicDelete" : true,
        "LogicDeleteControlElementId" : "3f8e1d32-8ded-411f-abc6-b5dae91862f0"
      },
      "ColumnGenerateID" : {
        "ColumnParameters" : [ ],
        "ElementID" : "3d2730a2-40b6-451e-8abb-065a96ab3527",
        "GenerateType" : "Guid"
      },
      "BelongModelID" : "04aae71b-9993-48ab-8b6d-2fc3b937f577"
    },
    "Variables" : {
      "ID" : "c538f8e3-2b23-4a20-bef2-066ca1e0acf4",
      "Code" : "DGMOMGLSYMTKBVariable",
      "Name" : "题库主表变量",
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