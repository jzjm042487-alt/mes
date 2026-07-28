{
  "Header" : {
    "Code" : "DGMOMGLSYMYDJCB",
    "Type" : "GSPBusinessEntity",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back",
    "CertId" : null,
    "Name" : "硬度检测表",
    "FileName" : "DGMOMGLSYMYDJCB.be",
    "BizobjectID" : "b8480bfb-4ebb-acd3-87e3-547a1fcb44de",
    "Language" : null,
    "Extendable" : false,
    "NameLanguage" : null,
    "ID" : "f59f7e69-d0e9-4bb5-a065-53bdc0f7cefe",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "6d6050a2-c00c-429e-94ba-890bfcc75633",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back",
      "Code" : "DGMOMGLSYMRCLLCB",
      "Name" : "热处理炉次表",
      "Type" : "GSPBusinessEntity",
      "BizobjectID" : "b8480bfb-4ebb-acd3-87e3-547a1fcb44de"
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
      "ID" : "419af4aa-67e0-4154-85df-06f3d960f335",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back",
      "Code" : "DGMOMGLHQYJCYQPZ",
      "Name" : "检测仪器配置",
      "Type" : "GSPBusinessEntity",
      "BizobjectID" : "b8480bfb-4ebb-acd3-87e3-547a1fcb44de"
    }
  }, {
    "DependentMetadata" : {
      "ID" : "424140dd-ab37-41a0-9500-62c7c4d23594",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back",
      "Code" : "DGMOMGLSYMYDJCB.be",
      "Name" : "DGMOMGLSYMYDJCB.be",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "b8480bfb-4ebb-acd3-87e3-547a1fcb44de"
    }
  } ],
  "Content" : {
    "ID" : "f59f7e69-d0e9-4bb5-a065-53bdc0f7cefe",
    "Code" : "DGMOMGLSYMYDJCB",
    "Name" : "硬度检测表",
    "GeneratingAssembly" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back",
    "JavaGeneratingAssembly" : "com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.back",
    "IsUseNamespaceConfig" : true,
    "VersionControlInfo" : {
      "VersionControlElementId" : "52db7014-7dae-46c4-ae16-00494fe3ee37"
    },
    "IsSimplifyGen" : true,
    "MainObject" : {
      "ID" : "8235df3c-8166-406d-a685-22cd3b93d6e2",
      "Code" : "DGMOMGLSYMYDJCB",
      "Name" : "硬度检测表",
      "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMYDJCB.DGMOMGLSYMYDJCB",
      "ContainElements" : [ {
        "ID" : "8fc205bb-de80-4a8b-b734-fdc50cfaa1a4",
        "LabelID" : "ID",
        "ChildAssociations" : [ ],
        "ColumnID" : "c82af451-3410-4284-8e19-fc53677f271e",
        "Code" : "ID",
        "Name" : "主键",
        "MDataType" : "String",
        "Length" : 36,
        "IsRequire" : true,
        "EnableRtrim" : true
      }, {
        "ID" : "52db7014-7dae-46c4-ae16-00494fe3ee37",
        "LabelID" : "Version",
        "ChildAssociations" : [ ],
        "ColumnID" : "92ee5102-eb6a-49ef-8e64-363530330ca3",
        "Code" : "Version",
        "Name" : "版本",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "dff93cfd-e2ed-4517-8e23-48787916f4fa",
        "LabelID" : "MomRcllcId",
        "ChildAssociations" : [ {
          "ID" : "3ec78695-8eac-45ac-826e-ec3d3083f844",
          "RefElementCollection" : [ {
            "ID" : "4f6b0800-ebe9-42fc-94ff-3acfa7ae04d2",
            "LabelID" : "MomRcllcId_ID",
            "ChildAssociations" : [ ],
            "ColumnID" : "0cfe9d52-174e-485d-8c72-9769d661e4aa",
            "Code" : "ID",
            "Name" : "主键",
            "MDataType" : "String",
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "2bc6fef4-05f8-45b6-9e4e-f8f4ecc2aa58",
            "EnableRtrim" : true
          }, {
            "ID" : "5e70f43a-af29-44a6-a36c-c3c539b8a305",
            "LabelID" : "MomRcllcId_MomFurnaceBatch",
            "ChildAssociations" : [ ],
            "ColumnID" : "427bb179-3329-4106-9dbe-c21d528cfcd7",
            "Code" : "MomFurnaceBatch",
            "Name" : "炉批次",
            "MDataType" : "String",
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "fe673b6c-4bb7-40fc-93e3-b095827338b1",
            "EnableRtrim" : true,
            "BillCodeConfig" : {
              "CanBillCode" : true,
              "CodeGenerateOccasion" : "SavingTime",
              "BillCodeName" : "热处理炉次编号",
              "BillCodeID" : "6849ef5d-ac61-40c1-8ef3-00a262b6daf7"
            }
          }, {
            "ID" : "02cd181a-b661-4de4-a345-92aaa3c2bd0b",
            "LabelID" : "MomRcllcId_MomHeatTreatmentMethod",
            "ChildAssociations" : [ ],
            "ColumnID" : "699c67b3-cdcd-4fc4-911d-a18cb358441b",
            "Code" : "MomHeatTreatmentMethod",
            "Name" : "热处理方式",
            "ObjectType" : "Enum",
            "MDataType" : "String",
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "f1bb9150-5689-43e0-9bac-15d536624807",
            "EnableRtrim" : true,
            "EnumIndexType" : 1,
            "ContainEnumValues" : [ {
              "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMYDJCB.DGMOMGLSYMYDJCB.MomRcllcId.MomRcllcId_MomHeatTreatmentMethod.0",
              "Index" : 0,
              "IsDefaultEnum" : true,
              "StringIndex" : "0",
              "Value" : "0",
              "Name" : "正火"
            }, {
              "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMYDJCB.DGMOMGLSYMYDJCB.MomRcllcId.MomRcllcId_MomHeatTreatmentMethod.1",
              "Index" : 1,
              "IsDefaultEnum" : false,
              "StringIndex" : "1",
              "Value" : "1",
              "Name" : "回火"
            }, {
              "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMYDJCB.DGMOMGLSYMYDJCB.MomRcllcId.MomRcllcId_MomHeatTreatmentMethod.2",
              "Index" : 2,
              "IsDefaultEnum" : false,
              "StringIndex" : "2",
              "Value" : "2",
              "Name" : "退火"
            }, {
              "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMYDJCB.DGMOMGLSYMYDJCB.MomRcllcId.MomRcllcId_MomHeatTreatmentMethod.3",
              "Index" : 3,
              "IsDefaultEnum" : false,
              "StringIndex" : "3",
              "Value" : "3",
              "Name" : "淬火"
            } ]
          }, {
            "ID" : "47399d40-d6b7-4474-b3e3-67b678dc37df",
            "LabelID" : "MomRcllcId_MomHeatTreatmentTime",
            "ChildAssociations" : [ ],
            "ColumnID" : "3365045e-ccc0-4d0b-aa99-7e532ddf3dd9",
            "Code" : "MomHeatTreatmentTime",
            "Name" : "热处理时间",
            "MDataType" : "DateTime",
            "IsRefElement" : true,
            "RefElementID" : "bda28f20-777f-46d7-81b1-f3ff63b97b87",
            "EnableRtrim" : true
          }, {
            "ID" : "8bd958a6-54bf-49b5-8d0c-8708386cb53b",
            "LabelID" : "MomRcllcId_MomEmployeeId",
            "ChildAssociations" : [ ],
            "ColumnID" : "98b6cb18-88c4-4e61-9024-18525ab4109a",
            "Code" : "MomEmployeeId",
            "Name" : "热处理执行人",
            "ObjectType" : "Association",
            "MDataType" : "String",
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "8793c264-9139-4367-adf9-718c26502e29",
            "EnableRtrim" : true
          }, {
            "ID" : "c59be1de-7d22-475d-ac41-c1c043f2af36",
            "LabelID" : "MomRcllcId_MomStandardCardId",
            "ChildAssociations" : [ ],
            "ColumnID" : "9218fb83-8823-46a4-a73e-aab35b386b2f",
            "Code" : "MomStandardCardId",
            "Name" : "热处理典卡表Id",
            "MDataType" : "String",
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "edc750aa-2f58-4bb2-9627-b2c379417fe6",
            "EnableRtrim" : true
          } ],
          "RefModelID" : "6d6050a2-c00c-429e-94ba-890bfcc75633",
          "RefModelName" : "热处理炉次表",
          "RefModelCode" : "DGMOMGLSYMRCLLCB",
          "RefObjectID" : "313f3950-e019-4836-b3c3-e68f89bf5736",
          "RefObjectCode" : "DGMOMGLSYMRCLLCB",
          "RefObjectName" : "热处理炉次表",
          "KeyCollection" : [ {
            "RefDataModelName" : "",
            "SourceElement" : "2bc6fef4-05f8-45b6-9e4e-f8f4ecc2aa58",
            "SourceElementDisplay" : "主键",
            "TargetElement" : "dff93cfd-e2ed-4517-8e23-48787916f4fa",
            "TargetElementDisplay" : "热处理炉次Id"
          } ],
          "ForeignKeyConstraintType" : 0,
          "DeleteRuleType" : 1,
          "AssoModelInfo" : {
            "MainObjCode" : "DGMOMGLSYMRCLLCB",
            "ModelConfigId" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMRCLLCB"
          }
        } ],
        "ColumnID" : "b50a8720-3858-4e6a-b9be-3ecae93bf485",
        "Code" : "MomRcllcId",
        "Name" : "热处理炉次Id",
        "ObjectType" : "Association",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "d57b9164-d9be-4a73-ab81-9b1e8c4da422",
        "LabelID" : "MomDispathcerWorker",
        "ChildAssociations" : [ {
          "ID" : "05fed1f0-62df-4d6e-9e1d-82822c602093",
          "RefElementCollection" : [ {
            "ID" : "e8a3d353-2aba-4227-b116-cebe6cb3438d",
            "LabelID" : "MomDispathcerWorker_ID",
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
            "ID" : "5fd24eb8-40f4-4943-9c4a-d504e9ef970c",
            "LabelID" : "MomDispathcerWorker_Name",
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
            "ID" : "66e7edb6-717c-4abd-8e1b-0847e147ec4e",
            "LabelID" : "MomDispathcerWorker_Code",
            "ChildAssociations" : [ ],
            "ColumnID" : "3c737876-3ae5-4018-960e-b9337a0afb94",
            "Code" : "Code",
            "Name" : "编号",
            "MDataType" : "String",
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "9d25e0d7-0fb7-435f-a2de-438d371b97e4",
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
            "TargetElement" : "d57b9164-d9be-4a73-ab81-9b1e8c4da422",
            "TargetElementDisplay" : ""
          } ],
          "ForeignKeyConstraintType" : 0,
          "DeleteRuleType" : 1,
          "AssoModelInfo" : {
            "MainObjCode" : "GspUser",
            "ModelConfigId" : "GspUser"
          }
        } ],
        "ColumnID" : "e5dfedb8-30c2-44bd-9588-0bce4959677e",
        "Code" : "MomDispathcerWorker",
        "Name" : "硬度检测派工人",
        "ObjectType" : "Association",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "d1d151c6-efd6-4441-bbd7-86b0c5cbc5a1",
        "LabelID" : "MomDispathcerTime",
        "ChildAssociations" : [ ],
        "ColumnID" : "b682ac0a-4888-4681-b809-4cec7838aa5e",
        "Code" : "MomDispathcerTime",
        "Name" : "硬度检测派工时间",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "ba397b6e-3ca3-4fde-b96f-c406befd8fba",
        "LabelID" : "MomReportWorker",
        "ChildAssociations" : [ {
          "ID" : "9c79ea28-0f8e-45a5-9ddb-1210c8a4e5d1",
          "RefElementCollection" : [ {
            "ID" : "0da0470c-5998-427c-8159-7a937f0a9310",
            "LabelID" : "MomReportWorker_ID",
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
            "ID" : "f4f0b6f3-83fe-4a61-9070-ce301d192467",
            "LabelID" : "MomReportWorker_Code",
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
            "ID" : "fad20e79-e455-4558-b34b-559dd9e1c1ca",
            "LabelID" : "MomReportWorker_Name",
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
            "TargetElement" : "ba397b6e-3ca3-4fde-b96f-c406befd8fba",
            "TargetElementDisplay" : "硬度检测报工人"
          } ],
          "ForeignKeyConstraintType" : 0,
          "DeleteRuleType" : 1,
          "AssoModelInfo" : {
            "MainObjCode" : "GspUser",
            "ModelConfigId" : "GspUser"
          }
        } ],
        "ColumnID" : "93230324-3ce8-4731-a4ae-43883496ac7e",
        "Code" : "MomReportWorker",
        "Name" : "硬度检测报工人",
        "ObjectType" : "Association",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "a21c5d57-e65e-443e-a535-de680ee8ecb5",
        "LabelID" : "MomReportTime",
        "ChildAssociations" : [ ],
        "ColumnID" : "7d7027b7-2250-43a4-afa8-0af9fdeee6e9",
        "Code" : "MomReportTime",
        "Name" : "硬度检测报工时间",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "ecc3202d-63a7-449c-815a-ea512a0b793a",
        "LabelID" : "MomCreateEdit",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "a4f79e8c-7829-46a6-a21c-8f3afa1774c7",
          "LabelID" : "MomCreateEdit_CreatedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "f1f11c64-0b6c-4d24-a4cd-c650068c2e8f",
          "Code" : "MomCreateEdit_CreatedBy",
          "Name" : "创建人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "41418658-556a-473e-8935-29a9d9c2b582",
          "LabelID" : "MomCreateEdit_CreatedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "96bac022-f518-4529-b978-12c09938c682",
          "Code" : "MomCreateEdit_CreatedOn",
          "Name" : "创建时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "dc7e1785-80b3-488c-9fd1-96d03b2ccc75",
          "LabelID" : "MomCreateEdit_LastChangedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "d7cd3aab-be42-4f02-9dfa-14a7bfc58e92",
          "Code" : "MomCreateEdit_LastChangedBy",
          "Name" : "最后修改人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "a0bb80f0-753a-4957-84a4-c7e112230422",
          "LabelID" : "MomCreateEdit_LastChangedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "687d2bdb-9f39-4647-9e5e-a638670487c9",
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
          "dc7e1785-80b3-488c-9fd1-96d03b2ccc75" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
        }, {
          "a0bb80f0-753a-4957-84a4-c7e112230422" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
        }, {
          "41418658-556a-473e-8935-29a9d9c2b582" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
        }, {
          "a4f79e8c-7829-46a6-a21c-8f3afa1774c7" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
        } ]
      }, {
        "ID" : "d108620e-fbf3-4b3e-a952-9b4e89d3308e",
        "LabelID" : "MomDataState",
        "ChildAssociations" : [ ],
        "ColumnID" : "f378345a-5842-4a61-9041-571f29640b58",
        "Code" : "MomDataState",
        "Name" : "数据状态(0:有效，1:无效)",
        "MDataType" : "Boolean",
        "Length" : 1,
        "EnableRtrim" : true
      }, {
        "ID" : "4c84dfac-9ebd-48c3-a7ba-361de6dbc459",
        "LabelID" : "MomPartInfo",
        "ChildAssociations" : [ ],
        "ColumnID" : "a63bc3f5-a64f-48ff-aecc-0733603c47ff",
        "Code" : "MomPartInfo",
        "Name" : "部件信息",
        "MDataType" : "String",
        "Length" : 2000,
        "EnableRtrim" : true
      }, {
        "ID" : "226ee595-2f0e-49e1-ac46-3a372b119d0f",
        "LabelID" : "MomExecutionStatus",
        "ChildAssociations" : [ ],
        "ColumnID" : "bb49e2d6-c8a4-448c-977a-d3a6afc6b1f8",
        "Code" : "MomExecutionStatus",
        "Name" : "执行状态",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMYDJCB.DGMOMGLSYMYDJCB.MomExecutionStatus.0",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "0",
          "Value" : "0",
          "Name" : "待执行"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMYDJCB.DGMOMGLSYMYDJCB.MomExecutionStatus.1",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "1",
          "Value" : "1",
          "Name" : "执行中"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMYDJCB.DGMOMGLSYMYDJCB.MomExecutionStatus.2",
          "Index" : 2,
          "IsDefaultEnum" : false,
          "StringIndex" : "2",
          "Value" : "2",
          "Name" : "已完成"
        } ]
      }, {
        "ID" : "0d85f0e3-4db0-40a2-bc1d-18fd7b77fa53",
        "LabelID" : "MomWorkShopId",
        "ChildAssociations" : [ ],
        "ColumnID" : "cb9f0c34-3a58-461e-b2a3-e7580ef43700",
        "Code" : "MomWorkShopId",
        "Name" : "车间ID",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "148f408f-1f3a-4c00-ae4a-6d2fde9ea79d",
        "LabelID" : "MomJYBZID",
        "ChildAssociations" : [ ],
        "ColumnID" : "4317f9f2-4887-4d1f-b2e5-1de123c72700",
        "Code" : "MomJYBZID",
        "Name" : "检验标准ID",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "5abf5589-3649-4405-8597-50556c5b38a5",
        "LabelID" : "MomJYBZName",
        "ChildAssociations" : [ ],
        "ColumnID" : "0b52dcb3-3686-49df-a9a2-a635aca8efd3",
        "Code" : "MomJYBZName",
        "Name" : "检验标准名称",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "49e94103-0ff4-4619-abf0-3ffe0d7a6124",
        "LabelID" : "MomMarker",
        "ChildAssociations" : [ ],
        "ColumnID" : "4ac69eaf-9131-4bb7-8e2b-4d293ce16269",
        "Code" : "MomMarker",
        "Name" : "排料图",
        "MDataType" : "Text",
        "EnableRtrim" : true
      } ],
      "ContainChildObjects" : [ {
        "ID" : "ed46d30b-29be-482b-bc1e-5b3b8b361559",
        "Code" : "DGMOMGLSYMYDJCBMX",
        "Name" : "硬度检测明细表",
        "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMYDJCB.DGMOMGLSYMYDJCBMX",
        "ContainElements" : [ {
          "ID" : "ac4e6264-ed8b-49a5-9428-21fa99fa561b",
          "LabelID" : "ID",
          "ChildAssociations" : [ ],
          "ColumnID" : "4822d786-ad61-4cab-ab6c-0a97d933dd5b",
          "Code" : "ID",
          "Name" : "主键",
          "MDataType" : "String",
          "Length" : 36,
          "IsRequire" : true,
          "EnableRtrim" : true
        }, {
          "ID" : "390ea632-822e-4d4b-985d-eec59fbf825f",
          "LabelID" : "ParentID",
          "ChildAssociations" : [ ],
          "ColumnID" : "b2dd21f5-a4c2-437b-8f4a-c7b497b367d3",
          "Code" : "ParentID",
          "Name" : "上级对象主键",
          "MDataType" : "String",
          "Length" : 36,
          "IsRequire" : true,
          "EnableRtrim" : true
        }, {
          "ID" : "c200d657-4dae-4aec-9afc-6d6aa7e5f804",
          "LabelID" : "MomXbkId",
          "ChildAssociations" : [ ],
          "ColumnID" : "435da9a6-a2ef-4b86-b9bb-55de617e8ce2",
          "Code" : "MomXbkId",
          "Name" : "线边库Id",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "b574e4f7-6ab7-4977-965e-4a7452201931",
          "LabelID" : "MomDataState",
          "ChildAssociations" : [ ],
          "ColumnID" : "29ae4624-2312-4665-97a8-10ab5cfb2f9d",
          "Code" : "MomDataState",
          "Name" : "数据状态(0:有效，1:无效)",
          "MDataType" : "Boolean",
          "Length" : 1,
          "EnableRtrim" : true
        }, {
          "ID" : "4cea3e2f-09bf-4ed1-b799-771754296aec",
          "LabelID" : "MomCreateEdit",
          "ChildAssociations" : [ ],
          "ChildElements" : [ {
            "ID" : "1b1d7993-fdea-4faf-896d-598f3e1c973e",
            "LabelID" : "MomCreateEdit_CreatedBy",
            "I18nResourceInfoPrefix" : "",
            "ChildAssociations" : [ ],
            "ColumnID" : "005a8ad3-628c-454f-b7ec-36d5514e8b5a",
            "Code" : "MomCreateEdit_CreatedBy",
            "Name" : "创建人",
            "MDataType" : "String",
            "Length" : 256,
            "EnableRtrim" : true
          }, {
            "ID" : "cc02b819-0d65-44e8-8998-77a62213af47",
            "LabelID" : "MomCreateEdit_CreatedOn",
            "I18nResourceInfoPrefix" : "",
            "ChildAssociations" : [ ],
            "ColumnID" : "f68aba7e-807a-4d91-ab82-cbb248a36611",
            "Code" : "MomCreateEdit_CreatedOn",
            "Name" : "创建时间",
            "MDataType" : "DateTime",
            "EnableRtrim" : true
          }, {
            "ID" : "43513d18-9745-4a79-a2f3-3787ecc3a2de",
            "LabelID" : "MomCreateEdit_LastChangedBy",
            "I18nResourceInfoPrefix" : "",
            "ChildAssociations" : [ ],
            "ColumnID" : "c06b5fc4-e9d6-41ad-8ff5-0854d7a4589f",
            "Code" : "MomCreateEdit_LastChangedBy",
            "Name" : "最后修改人",
            "MDataType" : "String",
            "Length" : 256,
            "EnableRtrim" : true
          }, {
            "ID" : "a5be809e-2af7-474a-b224-c248db971aad",
            "LabelID" : "MomCreateEdit_LastChangedOn",
            "I18nResourceInfoPrefix" : "",
            "ChildAssociations" : [ ],
            "ColumnID" : "f27f409c-3ab9-44aa-aa70-301097039262",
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
            "43513d18-9745-4a79-a2f3-3787ecc3a2de" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
          }, {
            "cc02b819-0d65-44e8-8998-77a62213af47" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
          }, {
            "a5be809e-2af7-474a-b224-c248db971aad" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
          }, {
            "1b1d7993-fdea-4faf-896d-598f3e1c973e" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
          } ]
        } ],
        "RefObjectName" : "6b53551e-0a5c-49c4-a80b-5739686e6808",
        "ObjectType" : 1,
        "LogicDeleteControlInfo" : {
          "EnableLogicDelete" : true,
          "LogicDeleteControlElementId" : "b574e4f7-6ab7-4977-965e-4a7452201931"
        },
        "ColumnGenerateID" : {
          "ColumnParameters" : [ ],
          "ElementID" : "ac4e6264-ed8b-49a5-9428-21fa99fa561b",
          "GenerateType" : "Guid"
        },
        "BelongModelID" : "f59f7e69-d0e9-4bb5-a065-53bdc0f7cefe",
        "Keys" : [ {
          "RefDataModelName" : "",
          "SourceElement" : "390ea632-822e-4d4b-985d-eec59fbf825f",
          "SourceElementDisplay" : "上级对象主键",
          "TargetElement" : "8fc205bb-de80-4a8b-b734-fdc50cfaa1a4",
          "TargetElementDisplay" : "主键"
        } ],
        "ParentObjectID" : "8235df3c-8166-406d-a685-22cd3b93d6e2"
      }, {
        "ID" : "6bfbdfd0-8c0b-420e-9523-1447e1a2d1b2",
        "Code" : "DGMOMGLSYMYDJCJGB",
        "Name" : "硬度检查结果表",
        "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMYDJCB.DGMOMGLSYMYDJCJGB",
        "ContainElements" : [ {
          "ID" : "0b990f3a-a1f0-474d-bbdb-d4d1234df9a7",
          "LabelID" : "ID",
          "ChildAssociations" : [ ],
          "ColumnID" : "0b1d116d-96ee-4468-8c44-3dd9f2086ec2",
          "Code" : "ID",
          "Name" : "主键",
          "MDataType" : "String",
          "Length" : 36,
          "IsRequire" : true,
          "EnableRtrim" : true
        }, {
          "ID" : "98905210-3300-4e69-a07c-fbb0debc3790",
          "LabelID" : "ParentID",
          "ChildAssociations" : [ ],
          "ColumnID" : "8013c150-1876-4251-ad66-a7ea9c179d94",
          "Code" : "ParentID",
          "Name" : "上级对象主键",
          "MDataType" : "String",
          "Length" : 36,
          "IsRequire" : true,
          "EnableRtrim" : true
        }, {
          "ID" : "cf58c396-2a67-4d13-930e-29666723e3a3",
          "LabelID" : "MomYDJCMXId",
          "ChildAssociations" : [ ],
          "ColumnID" : "dd3772bd-e737-4794-8e82-f21cb6e8ae60",
          "Code" : "MomYDJCMXId",
          "Name" : "硬度检测明细Id",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "cbb796d9-9b63-4888-a26b-ecc54da303cd",
          "LabelID" : "MomDataState",
          "ChildAssociations" : [ ],
          "ColumnID" : "3b00b740-163e-4b81-b230-4930a2da0194",
          "Code" : "MomDataState",
          "Name" : "数据状态(0:有效，1:无效)",
          "MDataType" : "Boolean",
          "Length" : 1,
          "EnableRtrim" : true
        }, {
          "ID" : "e4fd17f5-a97b-406a-855f-2b01a24389fd",
          "LabelID" : "MomCreateEdit",
          "ChildAssociations" : [ ],
          "ChildElements" : [ {
            "ID" : "fd3e5342-a148-42a7-9290-14c8d6a51688",
            "LabelID" : "MomCreateEdit_CreatedBy",
            "I18nResourceInfoPrefix" : "",
            "ChildAssociations" : [ ],
            "ColumnID" : "141420ad-6b3c-4278-96db-2796c967ebc7",
            "Code" : "MomCreateEdit_CreatedBy",
            "Name" : "创建人",
            "MDataType" : "String",
            "Length" : 256,
            "EnableRtrim" : true
          }, {
            "ID" : "9527223f-4d21-42d5-bc5e-0835a027c2a1",
            "LabelID" : "MomCreateEdit_CreatedOn",
            "I18nResourceInfoPrefix" : "",
            "ChildAssociations" : [ ],
            "ColumnID" : "84712356-6a7f-48cc-94cd-416ea5178cfe",
            "Code" : "MomCreateEdit_CreatedOn",
            "Name" : "创建时间",
            "MDataType" : "DateTime",
            "EnableRtrim" : true
          }, {
            "ID" : "23066522-620e-44f6-9486-0109e2fa7274",
            "LabelID" : "MomCreateEdit_LastChangedBy",
            "I18nResourceInfoPrefix" : "",
            "ChildAssociations" : [ ],
            "ColumnID" : "d0d24fbb-4956-4ac5-831c-f0635803ae62",
            "Code" : "MomCreateEdit_LastChangedBy",
            "Name" : "最后修改人",
            "MDataType" : "String",
            "Length" : 256,
            "EnableRtrim" : true
          }, {
            "ID" : "799cd55c-0c2c-4c7d-b405-c12b9610f172",
            "LabelID" : "MomCreateEdit_LastChangedOn",
            "I18nResourceInfoPrefix" : "",
            "ChildAssociations" : [ ],
            "ColumnID" : "7669b971-d6d6-427d-8f0e-d044ba807b9e",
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
            "23066522-620e-44f6-9486-0109e2fa7274" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
          }, {
            "fd3e5342-a148-42a7-9290-14c8d6a51688" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
          }, {
            "9527223f-4d21-42d5-bc5e-0835a027c2a1" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
          }, {
            "799cd55c-0c2c-4c7d-b405-c12b9610f172" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
          } ]
        }, {
          "ID" : "604eafa5-d68f-443c-962f-53976ed6f51a",
          "LabelID" : "MomYqId",
          "ChildAssociations" : [ {
            "ID" : "091cfd62-3a36-46cf-93e6-975c47fbe39d",
            "RefElementCollection" : [ {
              "ID" : "01a511e3-db35-422d-8c89-bdc07205bd1c",
              "LabelID" : "MomYqId_ID",
              "ChildAssociations" : [ ],
              "ColumnID" : "66f31753-b25e-4bbd-903d-803590daccb6",
              "Code" : "ID",
              "Name" : "主键",
              "MDataType" : "String",
              "Length" : 36,
              "IsRefElement" : true,
              "RefElementID" : "c52f3048-841d-40c7-ab05-b815dd197e72",
              "EnableRtrim" : true
            }, {
              "ID" : "f8c81775-4fce-4535-ad2d-9a4c49919174",
              "LabelID" : "MomYqId_workshop",
              "ChildAssociations" : [ ],
              "ColumnID" : "29e109f2-3a93-473d-a082-28c665749f0a",
              "Code" : "workshop",
              "Name" : "车间",
              "ObjectType" : "Association",
              "MDataType" : "String",
              "Length" : 36,
              "IsRefElement" : true,
              "RefElementID" : "881a9e4a-2013-4e46-a6c9-ef0bf1a46531",
              "EnableRtrim" : true
            }, {
              "ID" : "71db2183-9d6b-408c-8e8d-1ca337bab023",
              "LabelID" : "MomYqId_DetectionType",
              "ChildAssociations" : [ ],
              "ColumnID" : "171ad63c-ad9d-4adb-84e5-8b2c9c516d67",
              "Code" : "DetectionType",
              "Name" : "检测类型",
              "ObjectType" : "Enum",
              "MDataType" : "String",
              "Length" : 36,
              "IsRefElement" : true,
              "RefElementID" : "8dc8102c-71a4-4452-9838-e4a55bc60df0",
              "EnableRtrim" : true,
              "EnumIndexType" : 1,
              "ContainEnumValues" : [ {
                "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMYDJCB.DGMOMGLSYMYDJCJGB.MomYqId.MomYqId_DetectionType.0",
                "Index" : 0,
                "IsDefaultEnum" : true,
                "StringIndex" : "0",
                "Value" : "0",
                "Name" : "硬度"
              }, {
                "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMYDJCB.DGMOMGLSYMYDJCJGB.MomYqId.MomYqId_DetectionType.1",
                "Index" : 1,
                "IsDefaultEnum" : false,
                "StringIndex" : "1",
                "Value" : "1",
                "Name" : "壁厚"
              } ]
            }, {
              "ID" : "509e9485-473d-4cd4-9441-d7c76e504d4e",
              "LabelID" : "MomYqId_LastDetectionTime",
              "ChildAssociations" : [ ],
              "ColumnID" : "22805955-fd32-4c77-9b9b-b41ebad5bbda",
              "Code" : "LastDetectionTime",
              "Name" : "上次检定时间",
              "MDataType" : "DateTime",
              "IsRefElement" : true,
              "RefElementID" : "c787a5ab-e84a-4529-8e50-bc8487ce1999",
              "EnableRtrim" : true
            }, {
              "ID" : "24622885-7561-4460-8083-c4a256535a98",
              "LabelID" : "MomYqId_ValidityPeriod",
              "ChildAssociations" : [ ],
              "ColumnID" : "033880c6-7c47-4aae-8d33-a67533ea51b6",
              "Code" : "ValidityPeriod",
              "Name" : "有效期",
              "MDataType" : "DateTime",
              "IsRefElement" : true,
              "RefElementID" : "b97813c6-b2e6-42cd-99ca-0ea971905ded",
              "EnableRtrim" : true
            }, {
              "ID" : "1e39c7ce-2412-435e-a0e7-56d91fb3c2f5",
              "LabelID" : "MomYqId_workshop_MomFactoryName",
              "ChildAssociations" : [ ],
              "ColumnID" : "0addebcb-fa9e-41c7-b902-0f6ca067fa88",
              "Code" : "MomFactoryName(workshop)",
              "Name" : "工厂名称",
              "MDataType" : "String",
              "Length" : 36,
              "IsMultiLanguage" : true,
              "IsRefElement" : true,
              "RefElementID" : "1cd51b08-07e7-4e6c-b110-bf646ef37a08",
              "EnableRtrim" : true
            } ],
            "RefModelID" : "419af4aa-67e0-4154-85df-06f3d960f335",
            "RefModelName" : "检测仪器配置",
            "RefModelCode" : "DGMOMGLHQYJCYQPZ",
            "RefObjectID" : "75da13b7-f0d6-4c87-82d5-51a46e736e32",
            "RefObjectCode" : "DGMOMGLHQYJCYQPZ",
            "RefObjectName" : "检测仪器配置",
            "KeyCollection" : [ {
              "RefDataModelName" : "",
              "SourceElement" : "c52f3048-841d-40c7-ab05-b815dd197e72",
              "SourceElementDisplay" : "主键",
              "TargetElement" : "604eafa5-d68f-443c-962f-53976ed6f51a",
              "TargetElementDisplay" : "仪器检测表Id"
            } ],
            "ForeignKeyConstraintType" : 0,
            "DeleteRuleType" : 1,
            "AssoModelInfo" : {
              "MainObjCode" : "DGMOMGLHQYJCYQPZ",
              "ModelConfigId" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLHQYJCYQPZ"
            }
          } ],
          "ColumnID" : "3c13c862-e6c4-4e59-adfd-632e32db0f1f",
          "Code" : "MomYqId",
          "Name" : "仪器检测表Id",
          "ObjectType" : "Association",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "527e952e-5f07-45d9-bdd2-87101e88cbc9",
          "LabelID" : "MomMaterialQuality",
          "ChildAssociations" : [ ],
          "ColumnID" : "48f2cd77-17ea-4367-b90a-d72c0a4d6daf",
          "Code" : "MomMaterialQuality",
          "Name" : "材质",
          "MDataType" : "String",
          "Length" : 255,
          "EnableRtrim" : true
        }, {
          "ID" : "44488ef7-2a5d-455d-9eae-37cafe625e29",
          "LabelID" : "MomSpecifications",
          "ChildAssociations" : [ ],
          "ColumnID" : "0f45af8f-279d-4fbc-b346-06bcab261e44",
          "Code" : "MomSpecifications",
          "Name" : "规格",
          "MDataType" : "String",
          "Length" : 255,
          "EnableRtrim" : true
        }, {
          "ID" : "70d97773-bcb3-433c-bc10-e805c33c86d5",
          "LabelID" : "MomBaseMaterial1",
          "ChildAssociations" : [ ],
          "ColumnID" : "7db47063-c859-4fb4-982d-56654b819b4d",
          "Code" : "MomBaseMaterial1",
          "Name" : "母材1",
          "MDataType" : "String",
          "Length" : 255,
          "EnableRtrim" : true
        }, {
          "ID" : "28ea415a-7555-4868-87fd-8fb9be590a5e",
          "LabelID" : "MomBaseMaterial2",
          "ChildAssociations" : [ ],
          "ColumnID" : "214390c7-8b70-431a-b275-1ff503947818",
          "Code" : "MomBaseMaterial2",
          "Name" : "母材2",
          "MDataType" : "String",
          "Length" : 255,
          "EnableRtrim" : true
        }, {
          "ID" : "b84e28c3-323c-40c4-87d2-4d4ff708a11f",
          "LabelID" : "MomWeldingMaterials1",
          "ChildAssociations" : [ ],
          "ColumnID" : "7949fc68-80ab-496e-91bb-7f09c0819b59",
          "Code" : "MomWeldingMaterials1",
          "Name" : "焊材1",
          "MDataType" : "String",
          "Length" : 255,
          "EnableRtrim" : true
        }, {
          "ID" : "4b9e3669-e212-473b-b125-12198c52215e",
          "LabelID" : "MomWeldingMaterials2",
          "ChildAssociations" : [ ],
          "ColumnID" : "538dfecb-9688-40c6-ba40-82e56f8b27ee",
          "Code" : "MomWeldingMaterials2",
          "Name" : "焊材2",
          "MDataType" : "String",
          "Length" : 255,
          "EnableRtrim" : true
        }, {
          "ID" : "cc2b98ce-01a4-47db-8875-7866dd4f3aca",
          "LabelID" : "MomTestingConclusion",
          "ChildAssociations" : [ ],
          "ColumnID" : "09df63a4-48ea-4da6-96a4-1f169bbee633",
          "Code" : "MomTestingConclusion",
          "Name" : "检测结论",
          "ObjectType" : "Enum",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true,
          "EnumIndexType" : 1,
          "ContainEnumValues" : [ {
            "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMYDJCB.DGMOMGLSYMYDJCJGB.MomTestingConclusion.0",
            "Index" : 0,
            "IsDefaultEnum" : true,
            "StringIndex" : "0",
            "Value" : "0",
            "Name" : "合格"
          }, {
            "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMYDJCB.DGMOMGLSYMYDJCJGB.MomTestingConclusion.1",
            "Index" : 1,
            "IsDefaultEnum" : false,
            "StringIndex" : "1",
            "Value" : "1",
            "Name" : "不合格"
          } ]
        }, {
          "ID" : "2b8a3eae-15d8-4bfc-adb9-efe299c04f5c",
          "LabelID" : "MomCheckPeople",
          "ChildAssociations" : [ {
            "ID" : "7f98f1e6-9aee-4bf2-96e4-ce5e8a6a41bd",
            "RefElementCollection" : [ {
              "ID" : "e10f1a2e-ee26-4f89-9bf5-4a8d39e1af97",
              "LabelID" : "MomCheckPeople_ID",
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
              "ID" : "ed56c7eb-e051-468e-ab14-29c62d5db9e3",
              "LabelID" : "MomCheckPeople_Code",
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
              "ID" : "8226fd8d-c699-435c-ac5e-b42efd636bf3",
              "LabelID" : "MomCheckPeople_Name",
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
              "TargetElement" : "2b8a3eae-15d8-4bfc-adb9-efe299c04f5c",
              "TargetElementDisplay" : "检测人"
            } ],
            "ForeignKeyConstraintType" : 0,
            "DeleteRuleType" : 1,
            "AssoModelInfo" : {
              "MainObjCode" : "GspUser",
              "ModelConfigId" : "GspUser"
            }
          } ],
          "ColumnID" : "ff8e0670-4c9d-4d9f-953c-0d00a21f747e",
          "Code" : "MomCheckPeople",
          "Name" : "检测人",
          "ObjectType" : "Association",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "85dd120c-b466-45e3-8b98-c627a2805ee6",
          "LabelID" : "MomCheckTime",
          "ChildAssociations" : [ ],
          "ColumnID" : "22f7ca7a-6164-47d5-b47b-88a889f2a84b",
          "Code" : "MomCheckTime",
          "Name" : "检测时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "a555d2cb-a419-49e2-8ad9-58e41e6e28b9",
          "LabelID" : "MomBatchNo",
          "ChildAssociations" : [ ],
          "ColumnID" : "03028d57-8c92-421b-baa8-a58550037dd7",
          "Code" : "MomBatchNo",
          "Name" : "管屏图号（线边库批次号）",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "6cb8feaf-86ee-484e-82dc-ccdbc99404d9",
          "LabelID" : "MomCheckPosition",
          "ChildAssociations" : [ ],
          "ColumnID" : "f234ab21-23a1-4261-b4e3-d34b8dc25e3c",
          "Code" : "MomCheckPosition",
          "Name" : "检查位置",
          "ObjectType" : "Enum",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true,
          "EnumIndexType" : 1,
          "ContainEnumValues" : [ {
            "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMYDJCB.DGMOMGLSYMYDJCJGB.MomCheckPosition.0",
            "Index" : 0,
            "IsDefaultEnum" : true,
            "StringIndex" : "0",
            "Value" : "0",
            "Name" : "中间层管屏"
          }, {
            "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMYDJCB.DGMOMGLSYMYDJCJGB.MomCheckPosition.1",
            "Index" : 1,
            "IsDefaultEnum" : false,
            "StringIndex" : "1",
            "Value" : "1",
            "Name" : "最底层外侧"
          }, {
            "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMYDJCB.DGMOMGLSYMYDJCJGB.MomCheckPosition.2",
            "Index" : 2,
            "IsDefaultEnum" : false,
            "StringIndex" : "2",
            "Value" : "2",
            "Name" : "最底层管屏"
          } ]
        }, {
          "ID" : "42d39aa5-9e49-463b-b4cf-b1fc18159ac1",
          "LabelID" : "MomHardnessBot",
          "ChildAssociations" : [ ],
          "ColumnID" : "f6f041d2-5e6f-4931-a093-82ade409a3a1",
          "Code" : "MomHardnessBot",
          "Name" : "下限值",
          "MDataType" : "Decimal",
          "Length" : 18,
          "Precision" : 2,
          "EnableRtrim" : true
        }, {
          "ID" : "0ad6e94c-e034-4fc8-8fd3-b32d5e77e266",
          "LabelID" : "MomHardnessTop",
          "ChildAssociations" : [ ],
          "ColumnID" : "c4594d7a-a58b-4b57-9ad0-16fb8d047a59",
          "Code" : "MomHardnessTop",
          "Name" : "上限值",
          "MDataType" : "Decimal",
          "Length" : 18,
          "Precision" : 2,
          "EnableRtrim" : true
        }, {
          "ID" : "500a4edb-cdad-4553-b5c8-e65a4b189566",
          "LabelID" : "MomHardnessBc",
          "ChildAssociations" : [ ],
          "ColumnID" : "bdb713f3-80d8-4aed-98b1-4df7151afed1",
          "Code" : "MomHardnessBc",
          "Name" : "补偿值",
          "MDataType" : "Decimal",
          "Length" : 18,
          "Precision" : 2,
          "EnableRtrim" : true
        }, {
          "ID" : "751fcf2e-ef26-4751-b4f6-a96ee4c9085b",
          "LabelID" : "MomWeldSeam1",
          "ChildAssociations" : [ ],
          "ColumnID" : "3ebec771-8090-404d-b72c-1cfe646f894c",
          "Code" : "MomWeldSeam1",
          "Name" : "焊缝1",
          "MDataType" : "String",
          "Length" : 100,
          "EnableRtrim" : true
        }, {
          "ID" : "4c81a868-350f-4001-a731-46f0f9492b83",
          "LabelID" : "MomWeldSeam2",
          "ChildAssociations" : [ ],
          "ColumnID" : "fa8c6a2b-3b31-4501-a929-3fe104f90554",
          "Code" : "MomWeldSeam2",
          "Name" : "焊缝2",
          "MDataType" : "String",
          "Length" : 100,
          "EnableRtrim" : true
        }, {
          "ID" : "a5c3eab0-66c5-468f-96e4-a447bff12cf5",
          "LabelID" : "MomYdDzCz1",
          "ChildAssociations" : [ ],
          "ColumnID" : "816c6c6f-c4e7-4300-b4f2-f264c34c8ea7",
          "Code" : "MomYdDzCz1",
          "Name" : "硬度对照材质下拉1",
          "MDataType" : "String",
          "Length" : 50,
          "EnableRtrim" : true
        }, {
          "ID" : "8d20bb3a-fc9b-40e7-9de6-795bfad491fd",
          "LabelID" : "MomYdDzCz2",
          "ChildAssociations" : [ ],
          "ColumnID" : "7d95a23a-fde1-41eb-a0b6-b374fe40294b",
          "Code" : "MomYdDzCz2",
          "Name" : "硬度对照材质下拉2",
          "MDataType" : "String",
          "Length" : 50,
          "EnableRtrim" : true
        }, {
          "ID" : "db753216-f662-44ed-bb05-457d0ca0b5e3",
          "LabelID" : "TestDate",
          "ChildAssociations" : [ ],
          "ColumnID" : "f6a7eae6-6486-4a75-a265-ce3bd7d0b418",
          "Code" : "TestDate",
          "Name" : "硬度检测日期",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        } ],
        "RefObjectName" : "2c00adfe-4aec-41dd-88f0-e0594ce15abc",
        "ObjectType" : 1,
        "LogicDeleteControlInfo" : {
          "EnableLogicDelete" : true,
          "LogicDeleteControlElementId" : "cbb796d9-9b63-4888-a26b-ecc54da303cd"
        },
        "ColumnGenerateID" : {
          "ColumnParameters" : [ ],
          "ElementID" : "0b990f3a-a1f0-474d-bbdb-d4d1234df9a7",
          "GenerateType" : "Guid"
        },
        "BelongModelID" : "f59f7e69-d0e9-4bb5-a065-53bdc0f7cefe",
        "Keys" : [ {
          "RefDataModelName" : "",
          "SourceElement" : "98905210-3300-4e69-a07c-fbb0debc3790",
          "SourceElementDisplay" : "上级对象主键",
          "TargetElement" : "8fc205bb-de80-4a8b-b734-fdc50cfaa1a4",
          "TargetElementDisplay" : "主键"
        } ],
        "ParentObjectID" : "8235df3c-8166-406d-a685-22cd3b93d6e2"
      } ],
      "RefObjectName" : "70925b41-928a-4183-bc46-77d67c384472",
      "LogicDeleteControlInfo" : {
        "EnableLogicDelete" : true,
        "LogicDeleteControlElementId" : "d108620e-fbf3-4b3e-a952-9b4e89d3308e"
      },
      "ColumnGenerateID" : {
        "ColumnParameters" : [ ],
        "ElementID" : "8fc205bb-de80-4a8b-b734-fdc50cfaa1a4",
        "GenerateType" : "Guid"
      },
      "BelongModelID" : "f59f7e69-d0e9-4bb5-a065-53bdc0f7cefe"
    },
    "Variables" : {
      "ID" : "e9d16638-8aa9-485a-b0d9-7bf9fb911de7",
      "Code" : "DGMOMGLSYMYDJCBVariable",
      "Name" : "硬度检测表变量",
      "I18nResourceInfoPrefix" : ""
    },
    "ComponentAssemblyName" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back"
  },
  "ExtendRule" : null,
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYWGZX/bo-dgmomglhqywgzx-back/metadata/be",
  "ExtendProperty" : "{\"enableEntryBills\":false}",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}