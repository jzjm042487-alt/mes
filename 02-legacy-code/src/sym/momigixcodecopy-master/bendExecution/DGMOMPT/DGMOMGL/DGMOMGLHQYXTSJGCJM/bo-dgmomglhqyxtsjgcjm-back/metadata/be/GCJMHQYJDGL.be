{
  "Header" : {
    "Code" : "GCJMHQYJDGL",
    "Type" : "GSPBusinessEntity",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYXTSJGCJM.DGMOMGLHQYXTSJGCJM.Back",
    "CertId" : null,
    "Name" : "基地管理",
    "FileName" : "GCJMHQYJDGL.be",
    "BizobjectID" : "2e2ccf34-0f08-1439-96bc-32e2296a3710",
    "Language" : null,
    "Extendable" : false,
    "ID" : "a8276b13-f1bc-4a36-a414-0ed58429717a",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "5655dee8-4b86-49cf-bb19-4bf3a90daa64",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYXTSJGCJM.DGMOMGLHQYXTSJGCJM.Back",
      "Code" : "GCJMHQYJDGLIsDeleteMgrActionController",
      "Name" : "GCJMHQYJDGLIsDeleteMgrActionController",
      "Type" : "BEMgrComponent",
      "BizobjectID" : "2e2ccf34-0f08-1439-96bc-32e2296a3710"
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
      "ID" : "5e47bf79-fec3-41fd-a648-d3d536e01f4a",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYXTSJGCJM.DGMOMGLHQYXTSJGCJM.Back",
      "Code" : "GCJMHQYGSGL",
      "Name" : "公司管理",
      "Type" : "GSPBusinessEntity",
      "BizobjectID" : "2e2ccf34-0f08-1439-96bc-32e2296a3710"
    }
  }, {
    "DependentMetadata" : {
      "ID" : "2d9fc3ab-3312-4321-b764-06ebe1b46a84",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYXTSJGCJM.DGMOMGLHQYXTSJGCJM.Back",
      "Code" : "GCJMHQYJDGLIsDeleteActionController",
      "Name" : "GCJMHQYJDGLIsDeleteActionController",
      "Type" : "BEComponent",
      "BizobjectID" : "2e2ccf34-0f08-1439-96bc-32e2296a3710"
    }
  }, {
    "DependentMetadata" : {
      "ID" : "440f3b58-de74-46d7-9ed9-f9749450c25e",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYXTSJGCJM.DGMOMGLHQYXTSJGCJM.Back",
      "Code" : "GCJMHQYJDGL.be",
      "Name" : "GCJMHQYJDGL.be",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "2e2ccf34-0f08-1439-96bc-32e2296a3710"
    }
  } ],
  "Content" : {
    "ID" : "a8276b13-f1bc-4a36-a414-0ed58429717a",
    "Code" : "GCJMHQYJDGL",
    "Name" : "基地管理",
    "GeneratingAssembly" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYXTSJGCJM.DGMOMGLHQYXTSJGCJM.Back",
    "IsUseNamespaceConfig" : true,
    "VersionControlInfo" : {
      "VersionControlElementId" : "141a2f7b-f264-48e6-bd40-34a06e8e38f1"
    },
    "IsSimplifyGen" : true,
    "MainObject" : {
      "ID" : "89cd2287-f73a-4d58-ac95-f60d93b38fd4",
      "Code" : "GCJMHQYJDGL",
      "Name" : "基地管理",
      "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYXTSJGCJM.DGMOMGLHQYXTSJGCJM.Back.GCJMHQYJDGL.GCJMHQYJDGL",
      "ContainElements" : [ {
        "ID" : "6cd20320-3b0d-4611-b9c9-d2e0f4077f0d",
        "LabelID" : "ID",
        "ChildAssociations" : [ ],
        "ColumnID" : "06e2c21a-9a3e-433b-b9c1-ba7425baacf9",
        "Code" : "ID",
        "Name" : "主键",
        "MDataType" : "String",
        "Length" : 36,
        "IsRequire" : true,
        "EnableRtrim" : true
      }, {
        "ID" : "141a2f7b-f264-48e6-bd40-34a06e8e38f1",
        "LabelID" : "Version",
        "ChildAssociations" : [ ],
        "ColumnID" : "20fc1a9d-a249-4be0-9389-9309e1082afa",
        "Code" : "Version",
        "Name" : "版本",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "f4e21eb0-0a91-49be-95a8-6b4bd803084e",
        "LabelID" : "MomBaseCode",
        "ChildAssociations" : [ ],
        "ColumnID" : "a608a72b-4311-467e-950f-bedd11b5dbbe",
        "Code" : "MomBaseCode",
        "Name" : "基地编码",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "BillCodeConfig" : {
          "CanBillCode" : true,
          "CodeGenerateOccasion" : "SavingTime",
          "BillCodeName" : "基地编码",
          "BillCodeID" : "8661d388-7149-42aa-bfe5-aacdb2e429f6"
        }
      }, {
        "ID" : "7110e077-f5f5-49a1-ad0e-b4f1d37c4ab3",
        "LabelID" : "MomBaseName",
        "ChildAssociations" : [ ],
        "ColumnID" : "ce8ebec7-139e-4ec5-b0df-b7ebe4f82b81",
        "Code" : "MomBaseName",
        "Name" : "基地名称",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "cbb13ddf-eca5-40fd-ae03-f2048547d95f",
        "LabelID" : "MomBaseAddress",
        "ChildAssociations" : [ ],
        "ColumnID" : "2cbc36c8-8579-4dbb-a7a7-333500ddd62d",
        "Code" : "MomBaseAddress",
        "Name" : "基地地址",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "23f86933-c94c-405f-97ef-4cfa2883450b",
        "LabelID" : "MomBaseLeader",
        "ChildAssociations" : [ {
          "ID" : "ad6c2488-3ac6-4d9f-8f58-565d5180495a",
          "RefElementCollection" : [ {
            "ID" : "8dae2b52-788b-4eb6-86ad-487f3d92dba2",
            "LabelID" : "MomBaseLeader_Code",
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
            "ID" : "c558bfa9-f7e9-4191-95a2-d03b6facb1a4",
            "LabelID" : "MomBaseLeader_Name",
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
          }, {
            "ID" : "10ecc58e-9e4e-4ad2-99ba-3d2429f8596c",
            "LabelID" : "MomBaseLeader_ID",
            "ChildAssociations" : [ ],
            "ColumnID" : "634b6100-feab-41e0-be8f-6f30987ac7fd",
            "Code" : "ID",
            "Name" : "ID",
            "MDataType" : "String",
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "82e52824-f8e1-46a1-841f-0f65582eafac",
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
            "TargetElement" : "23f86933-c94c-405f-97ef-4cfa2883450b",
            "TargetElementDisplay" : "基地负责人"
          } ],
          "AssoModelInfo" : {
            "MainObjCode" : "GspUser",
            "ModelConfigId" : "GspUser"
          }
        } ],
        "ColumnID" : "115f0972-6830-4826-a7a8-2ffe86fb8d7a",
        "Code" : "MomBaseLeader",
        "Name" : "基地负责人",
        "ObjectType" : "Association",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "2322e8ea-2bb8-4cd9-a3ad-f8ca3cbecc1c",
        "LabelID" : "MomBaseCompany",
        "ChildAssociations" : [ ],
        "ColumnID" : "c6125425-38f8-4537-800d-28b619c02709",
        "Code" : "MomBaseCompany",
        "Name" : "所属公司(弃用)",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "ddd7a6ca-971c-43db-8380-4348102cedaa",
        "LabelID" : "MomBy1",
        "ChildAssociations" : [ ],
        "ColumnID" : "2aff0890-bb10-4c79-8465-34d7171d2ca4",
        "Code" : "MomBy1",
        "Name" : "备用字段1",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "b5fc0f31-0b80-4e9e-8604-b742801e2d2e",
        "LabelID" : "MomBy2",
        "ChildAssociations" : [ ],
        "ColumnID" : "9d19ec30-0e41-4e06-8554-a893cd132f0b",
        "Code" : "MomBy2",
        "Name" : "备用字段2",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "0babdf00-7d3f-4009-a8b8-a6ffb7a46c5c",
        "LabelID" : "MomBy3",
        "ChildAssociations" : [ ],
        "ColumnID" : "73b6b648-5985-4f5e-8c51-ac962c17c0cd",
        "Code" : "MomBy3",
        "Name" : "备用字段3",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "6d58a4a2-53ce-4e34-8223-2ce6c4c29f5a",
        "LabelID" : "MomBy4",
        "ChildAssociations" : [ ],
        "ColumnID" : "d24cbb76-a555-445d-a16d-d73bf91fb910",
        "Code" : "MomBy4",
        "Name" : "备用字段4",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "c4fbc2ba-b2fa-43cb-a7b6-600de161fc83",
        "LabelID" : "MomBy5",
        "ChildAssociations" : [ ],
        "ColumnID" : "7523ea3d-84a4-46dc-815d-a681a3502b42",
        "Code" : "MomBy5",
        "Name" : "备用字段5",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "3ee3813b-a3d1-4cba-99b9-3f250f6f668e",
        "LabelID" : "MomBy6",
        "ChildAssociations" : [ ],
        "ColumnID" : "8a657ca5-4f9f-4132-9d75-a31dc118aac8",
        "Code" : "MomBy6",
        "Name" : "备用字段6",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "ef5569d3-48d0-4eb3-8f14-d05aae5fc14c",
        "LabelID" : "MomBy7",
        "ChildAssociations" : [ ],
        "ColumnID" : "a02cefdd-1ac0-4b2a-859e-b625f52d50ca",
        "Code" : "MomBy7",
        "Name" : "备用字段7",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "776e38cb-a1d6-42ad-a7b6-e84cfc70817c",
        "LabelID" : "MomBy8",
        "ChildAssociations" : [ ],
        "ColumnID" : "d86b1914-acd5-4bde-a09d-4ad6400c1fd5",
        "Code" : "MomBy8",
        "Name" : "备用字段8",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "20eaafec-809f-4e00-906d-702d84d44f09",
        "LabelID" : "MomBy9",
        "ChildAssociations" : [ ],
        "ColumnID" : "88107b88-4f87-4086-b4ce-f60c275052a5",
        "Code" : "MomBy9",
        "Name" : "备用字段9",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "16308b85-0528-4e48-9251-ec99b8eb03cf",
        "LabelID" : "MomBy10",
        "ChildAssociations" : [ ],
        "ColumnID" : "b3bd71a3-7044-4909-ac8e-4825ea5b03d8",
        "Code" : "MomBy10",
        "Name" : "备用字段10",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "a3f7b408-34da-4544-b013-82c97d57ac56",
        "LabelID" : "MomCreateEdit",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "86917fea-c4e2-43ac-bd33-64ff8a5c001a",
          "LabelID" : "MomCreateEdit_CreatedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "58ab6248-3f4d-48c0-8beb-755416357003",
          "Code" : "MomCreateEdit_CreatedBy",
          "Name" : "创建人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "d3c1bf9c-3be6-44b7-9a7f-f56b6af84a5e",
          "LabelID" : "MomCreateEdit_CreatedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "f2f86e66-d5b3-4b7c-81e5-69b4f004d9e3",
          "Code" : "MomCreateEdit_CreatedOn",
          "Name" : "创建时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "ce8f09dc-e62b-493b-a803-1afd79a74e24",
          "LabelID" : "MomCreateEdit_LastChangedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "5100c029-4375-4815-8653-6d5b96059c2f",
          "Code" : "MomCreateEdit_LastChangedBy",
          "Name" : "最后修改人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "24483b60-f1a0-4d4e-b900-4a8ef403fd9b",
          "LabelID" : "MomCreateEdit_LastChangedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "65a3764a-c062-42c5-9694-0c63d670ea81",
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
          "d3c1bf9c-3be6-44b7-9a7f-f56b6af84a5e" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
        }, {
          "24483b60-f1a0-4d4e-b900-4a8ef403fd9b" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
        }, {
          "ce8f09dc-e62b-493b-a803-1afd79a74e24" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
        }, {
          "86917fea-c4e2-43ac-bd33-64ff8a5c001a" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
        } ]
      }, {
        "ID" : "9f200e38-2d6a-4cf0-a92b-39233dfc0c7a",
        "LabelID" : "MomlsAbandon",
        "ChildAssociations" : [ ],
        "ColumnID" : "a42aa86d-21ac-4d6e-b4fc-21bcf82dff90",
        "Code" : "MomlsAbandon",
        "Name" : "是否弃用(0:否，1: 是)",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYXTSJGCJM.DGMOMGLHQYXTSJGCJM.Back.GCJMHQYJDGL.GCJMHQYJDGL.MomlsAbandon.0",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "Name" : "是",
          "StringIndex" : "0",
          "Value" : "0"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYXTSJGCJM.DGMOMGLHQYXTSJGCJM.Back.GCJMHQYJDGL.GCJMHQYJDGL.MomlsAbandon.1",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "Name" : "否",
          "StringIndex" : "1",
          "Value" : "1"
        } ]
      }, {
        "ID" : "3dc9b268-8a7e-43a4-a293-d05c667bfe31",
        "LabelID" : "MomDataState",
        "ChildAssociations" : [ ],
        "ColumnID" : "71d261eb-d825-4c80-b087-424ee62e738a",
        "Code" : "MomDataState",
        "Name" : "数据状态(0:有效，1:无效)",
        "MDataType" : "String",
        "DefaultValue" : "0",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "1549e5b3-437f-4295-b03b-ef7b4fde78f1",
        "LabelID" : "Momremarks",
        "ChildAssociations" : [ ],
        "ColumnID" : "078cff3e-e3c0-4eda-bde4-bc9d1f565766",
        "Code" : "Momremarks",
        "Name" : "备注",
        "MDataType" : "String",
        "Length" : 5200,
        "EnableRtrim" : true
      }, {
        "ID" : "9f476b0b-6425-46d6-bd30-43d5a75c4240",
        "LabelID" : "AssociatedCompony",
        "ChildAssociations" : [ {
          "ID" : "afff2a8e-5c16-4294-ac71-3dce5e3f860b",
          "RefElementCollection" : [ {
            "ID" : "c03df003-e4ad-41b6-a7a6-ea49d35f0dca",
            "LabelID" : "AssociatedCompony_ID",
            "ChildAssociations" : [ ],
            "ColumnID" : "be22b208-7a5b-486d-9228-262ccd647b5d",
            "Code" : "ID",
            "Name" : "主键",
            "MDataType" : "String",
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "b0207d1d-650c-451e-ac0d-748ddce70ade",
            "EnableRtrim" : true
          }, {
            "ID" : "872a210f-2e95-4e8d-a13e-def13c2d1829",
            "LabelID" : "AssociatedCompony_MomCompanyName",
            "ChildAssociations" : [ ],
            "ColumnID" : "16a977e1-f4e7-4a84-925b-ff7374fd404b",
            "Code" : "MomCompanyName",
            "Name" : "公司名称",
            "MDataType" : "String",
            "Length" : 255,
            "IsRefElement" : true,
            "RefElementID" : "a463d78d-593d-4daf-b828-3ae2cb8c26d6",
            "EnableRtrim" : true
          } ],
          "RefModelID" : "5e47bf79-fec3-41fd-a648-d3d536e01f4a",
          "RefModelName" : "公司管理",
          "RefModelCode" : "GCJMHQYGSGL",
          "RefObjectID" : "107d3b92-3942-45ef-b81b-af84b72d9958",
          "RefObjectCode" : "GCJMHQYGSGL",
          "RefObjectName" : "公司管理",
          "KeyCollection" : [ {
            "RefDataModelName" : "",
            "SourceElement" : "b0207d1d-650c-451e-ac0d-748ddce70ade",
            "SourceElementDisplay" : "主键",
            "TargetElement" : "9f476b0b-6425-46d6-bd30-43d5a75c4240",
            "TargetElementDisplay" : "关联公司"
          } ],
          "AssoModelInfo" : {
            "MainObjCode" : "GCJMHQYGSGL",
            "ModelConfigId" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYXTSJGCJM.DGMOMGLHQYXTSJGCJM.Back.GCJMHQYGSGL"
          }
        } ],
        "ColumnID" : "e5281992-6641-4dc4-9df9-52fb8d1a0122",
        "Code" : "AssociatedCompony",
        "Name" : "关联公司",
        "ObjectType" : "Association",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "ef620512-4abd-4077-8e92-8a766c1d5f17",
        "LabelID" : "MomDataStatus",
        "ChildAssociations" : [ ],
        "ColumnID" : "8881c68f-9fd5-4846-b26c-4393abf09a21",
        "Code" : "MomDataStatus",
        "Name" : "逻辑删除状态",
        "MDataType" : "Boolean",
        "Length" : 1,
        "EnableRtrim" : true
      } ],
      "RefObjectName" : "7c73e0fa-3ad0-46a4-95e2-66782efba81c",
      "BizActions" : [ {
        "ID" : "71076eb6-8a7e-46fe-82fa-1023a9fa6be3",
        "Code" : "IsDelete",
        "Name" : "逻辑删除",
        "ComponentId" : "2d9fc3ab-3312-4321-b764-06ebe1b46a84",
        "ComponentName" : "GCJMHQYJDGLIsDeleteActionController",
        "Parameters" : [ {
          "ID" : "8969bcda-6d41-42e1-8a20-2c2d9e7f0789",
          "ParamCode" : "flag",
          "ParamName" : "删除标识",
          "ParameterType" : 0,
          "Assembly" : "mscorlib.dll",
          "ClassName" : "System.String",
          "JavaClassName" : "java.lang.String"
        } ],
        "ReturnValue" : {
          "ID" : "7e67c40a-e2b7-4251-85f9-bac1adeed3cc",
          "ParameterType" : 0,
          "Assembly" : "mscorlib.dll",
          "ClassName" : "Void",
          "JavaClassName" : "void",
          "Mode" : 1
        }
      } ],
      "ColumnGenerateID" : {
        "ColumnParameters" : [ ],
        "ElementID" : "6cd20320-3b0d-4611-b9c9-d2e0f4077f0d",
        "GenerateType" : "Guid"
      },
      "ContainConstraints" : [ {
        "ID" : "65e4b4e8-0c80-40f1-8cd5-7293ac9653ac",
        "Code" : "MomBaseName",
        "Name" : "基地名称",
        "ConstraintMessage" : "基地名称已存在，请仔细核对!",
        "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYXTSJGCJM.DGMOMGLHQYXTSJGCJM.Back.GCJMHQYJDGL.GCJMHQYJDGL.MomBaseName",
        "ElementList" : [ {
          "ID" : "7110e077-f5f5-49a1-ad0e-b4f1d37c4ab3",
          "LabelID" : "MomBaseName",
          "ChildAssociations" : [ ],
          "ColumnID" : "ce8ebec7-139e-4ec5-b0df-b7ebe4f82b81",
          "Code" : "MomBaseName",
          "Name" : "基地名称",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        } ]
      } ],
      "BelongModelID" : "a8276b13-f1bc-4a36-a414-0ed58429717a"
    },
    "Variables" : {
      "ID" : "83b9fb7d-0877-421c-9e6a-c34c1a578a2b",
      "Code" : "GCJMHQYJDGLVariable",
      "Name" : "基地管理变量",
      "I18nResourceInfoPrefix" : ""
    },
    "BizMgrActions" : [ {
      "ID" : "f632aa5d-a118-49b1-a66e-37ae49194058",
      "Code" : "IsDelete",
      "Name" : "逻辑删除",
      "ComponentId" : "5655dee8-4b86-49cf-bb19-4bf3a90daa64",
      "ComponentName" : "GCJMHQYJDGLIsDeleteMgrActionController",
      "Parameters" : [ {
        "ID" : "ae935e35-9f79-4190-be09-8588d031602e",
        "ParamCode" : "id",
        "ParamName" : "删除数据id",
        "ParameterType" : 0,
        "CollectionParameterType" : 2,
        "Assembly" : "mscorlib.dll",
        "ClassName" : "System.String",
        "JavaClassName" : "java.lang.String"
      }, {
        "ID" : "0e5fad29-78f7-4ff4-a14d-83eb04e71208",
        "ParamCode" : "flag",
        "ParamName" : "删除数据标识",
        "ParameterType" : 0,
        "Assembly" : "mscorlib.dll",
        "ClassName" : "System.String",
        "JavaClassName" : "java.lang.String"
      }, {
        "ID" : "26689ae1-11a6-4c6e-bbd5-fece7dd3d456",
        "ParamCode" : "momBaseName",
        "ParamName" : "基地名称",
        "ParameterType" : 0,
        "CollectionParameterType" : 2,
        "Assembly" : "mscorlib.dll",
        "ClassName" : "System.String",
        "JavaClassName" : "java.lang.String"
      } ],
      "ReturnValue" : {
        "ID" : "dcb91a25-9d2c-4036-8ab0-40ced91aeb3d",
        "ParameterType" : 0,
        "Assembly" : "mscorlib.dll",
        "ClassName" : "Void",
        "JavaClassName" : "void",
        "Mode" : 1
      }
    } ],
    "ComponentAssemblyName" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYXTSJGCJM.DGMOMGLHQYXTSJGCJM.Back"
  },
  "ExtendRule" : null,
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYXTSJGCJM/bo-dgmomglhqyxtsjgcjm-back/metadata/be",
  "ExtendProperty" : "{\"enableEntryBills\":false}",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}