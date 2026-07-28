{
  "Header" : {
    "Code" : "DGMOMGLSYMBHJCB",
    "Type" : "GSPBusinessEntity",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back",
    "CertId" : null,
    "Name" : "壁厚检测表",
    "FileName" : "DGMOMGLSYMBHJCB.be",
    "BizobjectID" : "b8480bfb-4ebb-acd3-87e3-547a1fcb44de",
    "Language" : null,
    "Extendable" : false,
    "NameLanguage" : null,
    "ID" : "bca8e31d-a8fc-4a40-a0f1-34a8d778d5bd",
    "IsTranslating" : false
  },
  "Refs" : [ {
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
      "ID" : "cfcbe895-d637-423c-8b41-45eeed67570e",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back",
      "Code" : "DGMOMGLSYMBHJCB.be",
      "Name" : "DGMOMGLSYMBHJCB.be",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "b8480bfb-4ebb-acd3-87e3-547a1fcb44de"
    }
  } ],
  "Content" : {
    "ID" : "bca8e31d-a8fc-4a40-a0f1-34a8d778d5bd",
    "Code" : "DGMOMGLSYMBHJCB",
    "Name" : "壁厚检测表",
    "GeneratingAssembly" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back",
    "JavaGeneratingAssembly" : "com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.back",
    "IsUseNamespaceConfig" : true,
    "VersionControlInfo" : {
      "VersionControlElementId" : "8a616bbc-8e11-41f7-bfb7-6230b5d1635c"
    },
    "IsSimplifyGen" : true,
    "MainObject" : {
      "ID" : "e2f43dfd-7a97-4e64-b47b-dd4041c019f5",
      "Code" : "DGMOMGLSYMBHJCB",
      "Name" : "壁厚检测表",
      "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMBHJCB.DGMOMGLSYMBHJCB",
      "ContainElements" : [ {
        "ID" : "d72d1cd3-48a6-4a43-95de-d93724b2bcd0",
        "LabelID" : "ID",
        "ChildAssociations" : [ ],
        "ColumnID" : "6988922f-3782-45fa-8e61-2def3b0c1545",
        "Code" : "ID",
        "Name" : "主键",
        "MDataType" : "String",
        "Length" : 36,
        "IsRequire" : true,
        "EnableRtrim" : true
      }, {
        "ID" : "8a616bbc-8e11-41f7-bfb7-6230b5d1635c",
        "LabelID" : "Version",
        "ChildAssociations" : [ ],
        "ColumnID" : "c7de1b47-c42c-4322-880b-64e817f8340c",
        "Code" : "Version",
        "Name" : "版本",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "18738e19-8ed5-476e-bf74-a555d76e05a4",
        "LabelID" : "MomReportWorker",
        "ChildAssociations" : [ {
          "ID" : "115be59e-0be3-4b2e-9536-fedae3929d2f",
          "RefElementCollection" : [ {
            "ID" : "4cadc2b5-261f-4dec-8a7b-2eb4e79f33f3",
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
            "ID" : "bc387100-55d0-41c2-9b5f-be95a6f5149f",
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
            "ID" : "ec354f6f-5874-41ce-ac24-dc8b2fb58d3f",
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
            "TargetElement" : "18738e19-8ed5-476e-bf74-a555d76e05a4",
            "TargetElementDisplay" : "硬度检测报工人"
          } ],
          "ForeignKeyConstraintType" : 0,
          "DeleteRuleType" : 1,
          "AssoModelInfo" : {
            "MainObjCode" : "GspUser",
            "ModelConfigId" : "GspUser"
          }
        } ],
        "ColumnID" : "77c34f78-9a69-400b-8ec1-d70984d40c89",
        "Code" : "MomReportWorker",
        "Name" : "壁厚检测报工人",
        "ObjectType" : "Association",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "02bb210b-5592-4873-81f1-27056d61f4e7",
        "LabelID" : "MomReportTime",
        "ChildAssociations" : [ ],
        "ColumnID" : "c4798869-88e9-48f9-b2be-8357f919579e",
        "Code" : "MomReportTime",
        "Name" : "壁厚检测/硬度检测报工时间",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "3496816a-50d2-4ef0-9fe8-d3de1d9cfea0",
        "LabelID" : "MomCreateEdit",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "0e68bca8-718c-44b5-851d-2f29e2d6f5ac",
          "LabelID" : "MomCreateEdit_CreatedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "e0dfe155-5086-4794-8707-e5d3d983b9f7",
          "Code" : "MomCreateEdit_CreatedBy",
          "Name" : "创建人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "24d759de-395f-4e0b-bc75-c0716b490380",
          "LabelID" : "MomCreateEdit_CreatedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "089ee536-6285-4334-9f4a-b5b5ff857826",
          "Code" : "MomCreateEdit_CreatedOn",
          "Name" : "创建时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "a4349838-e246-4edf-94ab-37dca56c8389",
          "LabelID" : "MomCreateEdit_LastChangedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "3a340684-f0fa-47bb-b1e8-4de1f376d1e5",
          "Code" : "MomCreateEdit_LastChangedBy",
          "Name" : "最后修改人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "83be08b1-bde1-4e8b-997b-a8e64281e89a",
          "LabelID" : "MomCreateEdit_LastChangedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "4a76ab34-4f8d-4607-8c96-c6b862a2cc59",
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
          "0e68bca8-718c-44b5-851d-2f29e2d6f5ac" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
        }, {
          "a4349838-e246-4edf-94ab-37dca56c8389" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
        }, {
          "24d759de-395f-4e0b-bc75-c0716b490380" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
        }, {
          "83be08b1-bde1-4e8b-997b-a8e64281e89a" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
        } ]
      }, {
        "ID" : "a62588db-5d18-4fec-ba2c-dfa3c2659035",
        "LabelID" : "MomDataState",
        "ChildAssociations" : [ ],
        "ColumnID" : "258a4122-1f3c-4048-810b-8dd27b874f02",
        "Code" : "MomDataState",
        "Name" : "数据状态(0:有效，1:无效)",
        "MDataType" : "Boolean",
        "Length" : 1,
        "EnableRtrim" : true
      }, {
        "ID" : "a7796ad2-7b11-4935-8a47-2288927aa3db",
        "LabelID" : "MomExecutionStatus",
        "ChildAssociations" : [ ],
        "ColumnID" : "c3f6a92b-2a48-4835-b40d-2f9d1ebd3447",
        "Code" : "MomExecutionStatus",
        "Name" : "执行状态",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMBHJCB.DGMOMGLSYMBHJCB.MomExecutionStatus.0",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "0",
          "Value" : "0",
          "Name" : "待执行"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMBHJCB.DGMOMGLSYMBHJCB.MomExecutionStatus.1",
          "Index" : 2,
          "IsDefaultEnum" : false,
          "StringIndex" : "1",
          "Value" : "1",
          "Name" : "已执行"
        } ]
      }, {
        "ID" : "978fdc8a-fb1e-4ff7-82ac-b5125b1b3355",
        "LabelID" : "MomXBKId",
        "ChildAssociations" : [ ],
        "ColumnID" : "3bc3010b-7644-4e40-8ae7-c207486be51d",
        "Code" : "MomXBKId",
        "Name" : "线边库ID",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "be63026a-dd62-4ed7-bf50-54544ed92729",
        "LabelID" : "MomYQId",
        "ChildAssociations" : [ ],
        "ColumnID" : "9c0767a2-6f81-4e2e-8a98-4c76bbac4668",
        "Code" : "MomYQId",
        "Name" : "仪器ID",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "d3707308-70c9-437a-a80a-5506779a2c91",
        "LabelID" : "MomInspectionStandards",
        "ChildAssociations" : [ ],
        "ColumnID" : "6b1b0b41-f5fb-4489-80c2-a432771dccdc",
        "Code" : "MomInspectionStandards",
        "Name" : "检验标准",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "deacf207-971f-4e9c-97f6-6dfbb0d8a5de",
        "LabelID" : "MomJobnumber",
        "ChildAssociations" : [ ],
        "ColumnID" : "09f1cb54-f45d-49a8-94fe-9da8e6092b99",
        "Code" : "MomJobnumber",
        "Name" : "工号",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "8f7a8e4c-f9de-44be-b29d-0e8eea0a97f4",
        "LabelID" : "MomPartNumber",
        "ChildAssociations" : [ ],
        "ColumnID" : "75f5ba65-9913-4d30-88be-fbbd65a50cac",
        "Code" : "MomPartNumber",
        "Name" : "部件号",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "4aa6d2a4-d4b3-48d2-ae17-a702727a6de3",
        "LabelID" : "MomWorkShopId",
        "ChildAssociations" : [ ],
        "ColumnID" : "a141b1c7-a482-490c-8887-dfd15c345ebf",
        "Code" : "MomWorkShopId",
        "Name" : "车间ID",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "48f93f9b-904d-43e1-ac03-f1f56f571b50",
        "LabelID" : "MomComponentNumber",
        "ChildAssociations" : [ ],
        "ColumnID" : "9547747d-1f3f-47a6-864b-e097fce0ece4",
        "Code" : "MomComponentNumber",
        "Name" : "零件图号",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "8679dd23-5ca5-4db0-ace4-77629b1fa0b8",
        "LabelID" : "MomBatchNo",
        "ChildAssociations" : [ ],
        "ColumnID" : "4b393336-a5f1-4f7f-b09e-7c1bfbfb533a",
        "Code" : "MomBatchNo",
        "Name" : "流程号",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "d1be0b04-a374-4316-95f1-1276a6fd5d1f",
        "LabelID" : "MomType",
        "ChildAssociations" : [ ],
        "ColumnID" : "ccd2c54b-7fa9-4a0a-b616-2eb833313789",
        "Code" : "MomType",
        "Name" : "检测类型",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMBHJCB.DGMOMGLSYMBHJCB.MomType.0",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "0",
          "Value" : "0",
          "Name" : "壁厚"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMBHJCB.DGMOMGLSYMBHJCB.MomType.1",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "1",
          "Value" : "1",
          "Name" : "硬度"
        } ]
      }, {
        "ID" : "118b2968-3ae8-45ad-a981-da38670454e5",
        "LabelID" : "MomCheckForm",
        "ChildAssociations" : [ ],
        "ColumnID" : "69832f18-ae0b-4f68-ac4f-8cf2b568db5e",
        "Code" : "MomCheckForm",
        "Name" : "硬度检测形式",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "e6b72abe-367c-4f67-b7d6-474774396e8c",
        "LabelID" : "MomMarker",
        "ChildAssociations" : [ ],
        "ColumnID" : "c3894376-577f-4769-9589-51d9b013cd26",
        "Code" : "MomMarker",
        "Name" : "排料图",
        "MDataType" : "Text",
        "EnableRtrim" : true
      } ],
      "ContainChildObjects" : [ {
        "ID" : "66624e7f-50ab-4d26-ab1d-6a39801353eb",
        "Code" : "DGMOMGLSYMBHJCBMX",
        "Name" : "壁厚检测明细表",
        "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMBHJCB.DGMOMGLSYMBHJCBMX",
        "ContainElements" : [ {
          "ID" : "d5ed6d65-c053-44bf-ae1c-b612f835f19f",
          "LabelID" : "ID",
          "ChildAssociations" : [ ],
          "ColumnID" : "4f41bc74-7938-4b03-8433-b853a9092c87",
          "Code" : "ID",
          "Name" : "主键",
          "MDataType" : "String",
          "Length" : 36,
          "IsRequire" : true,
          "EnableRtrim" : true
        }, {
          "ID" : "6449e46c-2ed9-47ef-aec7-d1ec334cc423",
          "LabelID" : "ParentID",
          "ChildAssociations" : [ ],
          "ColumnID" : "773d3924-1e03-42d7-931f-99cec4e68f4b",
          "Code" : "ParentID",
          "Name" : "上级对象主键",
          "MDataType" : "String",
          "Length" : 36,
          "IsRequire" : true,
          "EnableRtrim" : true
        }, {
          "ID" : "51aede80-6861-4bec-a226-f7408b3ad89e",
          "LabelID" : "MomDetectingLocation",
          "ChildAssociations" : [ ],
          "ColumnID" : "9023ba01-eee2-4622-8c09-f067af640497",
          "Code" : "MomDetectingLocation",
          "Name" : "检测部位",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "e559ec5a-1f02-48d0-8f50-3517b5830d1e",
          "LabelID" : "MomCreateEdit",
          "ChildAssociations" : [ ],
          "ChildElements" : [ {
            "ID" : "220986d3-638c-4aa7-bbe2-a7f19193fdbe",
            "LabelID" : "MomCreateEdit_CreatedBy",
            "I18nResourceInfoPrefix" : "",
            "ChildAssociations" : [ ],
            "ColumnID" : "e0fb57cb-ed1e-4702-a6ce-e13ab9aab4c1",
            "Code" : "MomCreateEdit_CreatedBy",
            "Name" : "创建人",
            "MDataType" : "String",
            "Length" : 256,
            "EnableRtrim" : true
          }, {
            "ID" : "03458622-a24d-40d1-8bad-0896a6a089aa",
            "LabelID" : "MomCreateEdit_CreatedOn",
            "I18nResourceInfoPrefix" : "",
            "ChildAssociations" : [ ],
            "ColumnID" : "a2c841e4-f154-4e76-8cdc-23d8d0645574",
            "Code" : "MomCreateEdit_CreatedOn",
            "Name" : "创建时间",
            "MDataType" : "DateTime",
            "EnableRtrim" : true
          }, {
            "ID" : "4cdf22c7-6af1-4aa4-baa4-574d47ea6b71",
            "LabelID" : "MomCreateEdit_LastChangedBy",
            "I18nResourceInfoPrefix" : "",
            "ChildAssociations" : [ ],
            "ColumnID" : "cc013027-4026-4ee5-a10f-d030982fa591",
            "Code" : "MomCreateEdit_LastChangedBy",
            "Name" : "最后修改人",
            "MDataType" : "String",
            "Length" : 256,
            "EnableRtrim" : true
          }, {
            "ID" : "d82261f4-421e-4782-96c7-cd49551a55e5",
            "LabelID" : "MomCreateEdit_LastChangedOn",
            "I18nResourceInfoPrefix" : "",
            "ChildAssociations" : [ ],
            "ColumnID" : "e06884c1-714e-4205-bcdd-42972a06c6b8",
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
            "03458622-a24d-40d1-8bad-0896a6a089aa" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
          }, {
            "4cdf22c7-6af1-4aa4-baa4-574d47ea6b71" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
          }, {
            "d82261f4-421e-4782-96c7-cd49551a55e5" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
          }, {
            "220986d3-638c-4aa7-bbe2-a7f19193fdbe" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
          } ]
        }, {
          "ID" : "74a74e8f-9c69-470f-b18c-d900c1895063",
          "LabelID" : "MomDataState",
          "ChildAssociations" : [ ],
          "ColumnID" : "6a04328c-82b3-4e29-998b-80595a9449d1",
          "Code" : "MomDataState",
          "Name" : "数据状态(0:有效，1:无效)",
          "MDataType" : "Boolean",
          "Length" : 1,
          "EnableRtrim" : true
        } ],
        "RefObjectName" : "7b160c2b-2721-4c23-bfe3-82977383ad04",
        "ObjectType" : 1,
        "LogicDeleteControlInfo" : {
          "EnableLogicDelete" : true,
          "LogicDeleteControlElementId" : "74a74e8f-9c69-470f-b18c-d900c1895063"
        },
        "ColumnGenerateID" : {
          "ColumnParameters" : [ ],
          "ElementID" : "d5ed6d65-c053-44bf-ae1c-b612f835f19f",
          "GenerateType" : "Guid"
        },
        "BelongModelID" : "bca8e31d-a8fc-4a40-a0f1-34a8d778d5bd",
        "Keys" : [ {
          "RefDataModelName" : "",
          "SourceElement" : "6449e46c-2ed9-47ef-aec7-d1ec334cc423",
          "SourceElementDisplay" : "上级对象主键",
          "TargetElement" : "d72d1cd3-48a6-4a43-95de-d93724b2bcd0",
          "TargetElementDisplay" : "主键"
        } ],
        "ParentObjectID" : "e2f43dfd-7a97-4e64-b47b-dd4041c019f5"
      }, {
        "ID" : "3a85e40a-3ba4-4236-8c41-b136fc355248",
        "Code" : "DGMOMGLSYMBHJCBJGB",
        "Name" : "壁厚检测结果表",
        "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMBHJCB.DGMOMGLSYMBHJCBJGB",
        "ContainElements" : [ {
          "ID" : "f217c527-036e-4501-ac0b-6594b7dd848b",
          "LabelID" : "ID",
          "ChildAssociations" : [ ],
          "ColumnID" : "d7486cb4-12e1-4d7f-8efa-24b7ba9cd762",
          "Code" : "ID",
          "Name" : "主键",
          "MDataType" : "String",
          "Length" : 36,
          "IsRequire" : true,
          "EnableRtrim" : true
        }, {
          "ID" : "8838a9c3-543f-463a-8776-aa23229d472f",
          "LabelID" : "ParentID",
          "ChildAssociations" : [ ],
          "ColumnID" : "130db7e9-263f-40e5-8dc5-452b11a79faf",
          "Code" : "ParentID",
          "Name" : "上级对象主键",
          "MDataType" : "String",
          "Length" : 36,
          "IsRequire" : true,
          "EnableRtrim" : true
        }, {
          "ID" : "60c50da7-900f-4cc2-b260-f43465d3f512",
          "LabelID" : "MomCreateEdit",
          "ChildAssociations" : [ ],
          "ChildElements" : [ {
            "ID" : "d6b1a36e-4cd1-406e-a72c-cdd72a172c28",
            "LabelID" : "MomCreateEdit_CreatedBy",
            "I18nResourceInfoPrefix" : "",
            "ChildAssociations" : [ ],
            "ColumnID" : "d246c489-10c7-4141-9797-564a48393faa",
            "Code" : "MomCreateEdit_CreatedBy",
            "Name" : "创建人",
            "MDataType" : "String",
            "Length" : 256,
            "EnableRtrim" : true
          }, {
            "ID" : "d033406d-5f46-45e4-98f4-7904a1f776f4",
            "LabelID" : "MomCreateEdit_CreatedOn",
            "I18nResourceInfoPrefix" : "",
            "ChildAssociations" : [ ],
            "ColumnID" : "3b41b3aa-c5c6-48d7-a7c5-f90757920fe4",
            "Code" : "MomCreateEdit_CreatedOn",
            "Name" : "创建时间",
            "MDataType" : "DateTime",
            "EnableRtrim" : true
          }, {
            "ID" : "207490ec-5f86-475d-8108-40775efca3a4",
            "LabelID" : "MomCreateEdit_LastChangedBy",
            "I18nResourceInfoPrefix" : "",
            "ChildAssociations" : [ ],
            "ColumnID" : "e413bb55-498a-4dcf-9d8f-5d3be3dead1f",
            "Code" : "MomCreateEdit_LastChangedBy",
            "Name" : "最后修改人",
            "MDataType" : "String",
            "Length" : 256,
            "EnableRtrim" : true
          }, {
            "ID" : "13cd6899-bf1d-40bf-80fa-c8ba7a1060ce",
            "LabelID" : "MomCreateEdit_LastChangedOn",
            "I18nResourceInfoPrefix" : "",
            "ChildAssociations" : [ ],
            "ColumnID" : "671819e0-91d1-41d8-85f5-a932461b4d55",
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
            "d033406d-5f46-45e4-98f4-7904a1f776f4" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
          }, {
            "207490ec-5f86-475d-8108-40775efca3a4" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
          }, {
            "13cd6899-bf1d-40bf-80fa-c8ba7a1060ce" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
          }, {
            "d6b1a36e-4cd1-406e-a72c-cdd72a172c28" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
          } ]
        }, {
          "ID" : "7ef137fd-a3f1-4f9b-a771-c588489e7cfe",
          "LabelID" : "MomDataState",
          "ChildAssociations" : [ ],
          "ColumnID" : "9b7e1463-e8a7-441e-9764-a036d7390d99",
          "Code" : "MomDataState",
          "Name" : "数据状态(0:有效，1:无效)",
          "MDataType" : "Boolean",
          "Length" : 1,
          "EnableRtrim" : true
        }, {
          "ID" : "0057874d-1d19-4889-880f-06b3945ddd27",
          "LabelID" : "MomBHJCMXId",
          "ChildAssociations" : [ ],
          "ColumnID" : "bcf914f8-14f7-4384-940a-e374587b97d0",
          "Code" : "MomBHJCMXId",
          "Name" : "壁厚检查明细ID",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "4b7c61f1-33d3-4422-bc40-04d668bdda93",
          "LabelID" : "MomData1",
          "ChildAssociations" : [ ],
          "ColumnID" : "d139af15-d61f-4e3e-ba8f-a7a97f73504d",
          "Code" : "MomData1",
          "Name" : "数据1",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "33215e75-57d1-4474-81b0-5ddb9d27f975",
          "LabelID" : "MomData2",
          "ChildAssociations" : [ ],
          "ColumnID" : "6cee02f6-c1e4-4c59-ac68-d75631f1f269",
          "Code" : "MomData2",
          "Name" : "数据2",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "c1849cc8-1f57-4f27-be66-8518a804282e",
          "LabelID" : "MomData3",
          "ChildAssociations" : [ ],
          "ColumnID" : "35393283-7583-4853-a17f-eaad88c3bdb4",
          "Code" : "MomData3",
          "Name" : "数据3",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "6c6a8699-4e06-4eba-bfa0-8aa65e8f5f51",
          "LabelID" : "MomData4",
          "ChildAssociations" : [ ],
          "ColumnID" : "de8d37a8-9cfb-4998-b406-dbaeac31c084",
          "Code" : "MomData4",
          "Name" : "数据4",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "cedadee5-a6f6-44be-93f7-6ccb9c151562",
          "LabelID" : "MomEndCap",
          "ChildAssociations" : [ ],
          "ColumnID" : "184de85c-5d75-4d07-822b-effd94a33567",
          "Code" : "MomEndCap",
          "Name" : "端盖（左，右）（大端，小端）（肩1，肩2，腹）（外弧，中面性）",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "bbe0bfaa-03d4-46f3-9d0c-9b9e7e26a409",
          "LabelID" : "MomIsQualified",
          "ChildAssociations" : [ ],
          "ColumnID" : "08cd35aa-7d05-4888-94dd-17097cace4ee",
          "Code" : "MomIsQualified",
          "Name" : "是否合格",
          "ObjectType" : "Enum",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true,
          "EnumIndexType" : 1,
          "ContainEnumValues" : [ {
            "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMBHJCB.DGMOMGLSYMBHJCBJGB.MomIsQualified.0",
            "Index" : 0,
            "IsDefaultEnum" : true,
            "StringIndex" : "0",
            "Value" : "0",
            "Name" : "不合格"
          }, {
            "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMBHJCB.DGMOMGLSYMBHJCBJGB.MomIsQualified.1",
            "Index" : 1,
            "IsDefaultEnum" : false,
            "StringIndex" : "1",
            "Value" : "1",
            "Name" : "合格"
          } ]
        }, {
          "ID" : "5a9d1e52-62fe-4a28-86ef-aadccece3fee",
          "LabelID" : "MomDetectionTime",
          "ChildAssociations" : [ ],
          "ColumnID" : "4bfa5853-ce3b-41b5-a6d2-78fc66412c31",
          "Code" : "MomDetectionTime",
          "Name" : "检测时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "34cec4d3-1f3b-4a64-a4a6-69d4268c7738",
          "LabelID" : "MomDetectionUser",
          "ChildAssociations" : [ {
            "ID" : "a8e4615d-d9fd-4f11-aac3-91f4cc558bd7",
            "RefElementCollection" : [ {
              "ID" : "89b28344-fc04-40d3-abd8-c9004ac926cb",
              "LabelID" : "MomDetectionUser_ID",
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
              "ID" : "47e21caf-7a8e-4668-8ab5-246931e8cc72",
              "LabelID" : "MomDetectionUser_Name",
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
              "ID" : "e14d1ad8-dc3c-4811-aa2c-767e44ce8133",
              "LabelID" : "MomDetectionUser_Code",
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
              "TargetElement" : "34cec4d3-1f3b-4a64-a4a6-69d4268c7738",
              "TargetElementDisplay" : "检测人员"
            } ],
            "ForeignKeyConstraintType" : 0,
            "DeleteRuleType" : 1,
            "AssoModelInfo" : {
              "MainObjCode" : "GspUser",
              "ModelConfigId" : "GspUser"
            }
          } ],
          "ColumnID" : "3b52da02-5a4f-4fb7-af78-d73fdf036be0",
          "Code" : "MomDetectionUser",
          "Name" : "检测人员ID",
          "ObjectType" : "Association",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "0977824c-25e5-4961-87b5-c771ea7e2c62",
          "LabelID" : "DetectionUser",
          "ChildAssociations" : [ ],
          "ColumnID" : "93db6efc-0c23-461d-9f49-d2df758b373d",
          "Code" : "DetectionUser",
          "Name" : "检测人（明文）",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "f559a922-ece1-4c58-8801-05e74ca432d5",
          "LabelID" : "MomComponentId",
          "ChildAssociations" : [ ],
          "ColumnID" : "d0b92916-e0c5-4915-b6ce-b93e53629d5c",
          "Code" : "MomComponentId",
          "Name" : "零件清单ID",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "efff880b-d75e-47ed-8fce-41ec6bdd89fe",
          "LabelID" : "MomMaterialQuality",
          "ChildAssociations" : [ ],
          "ColumnID" : "0ecbbc53-758b-40e1-ab7c-ddf5959c15f6",
          "Code" : "MomMaterialQuality",
          "Name" : "材质",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "94c1d7a6-a084-4b0a-925a-b4e4dc9d3043",
          "LabelID" : "MomSpecifications",
          "ChildAssociations" : [ ],
          "ColumnID" : "5d241975-b7f5-44a7-8069-c0bb2ddb994e",
          "Code" : "MomSpecifications",
          "Name" : "规格",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "0612df6c-8826-4a0b-b944-72eb2300ed95",
          "LabelID" : "MomYQId",
          "ChildAssociations" : [ ],
          "ColumnID" : "a4f76006-05f4-411d-bfb5-1713f62e26ae",
          "Code" : "MomYQId",
          "Name" : "仪器ID",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "4d989a0b-f28b-429d-b7e0-b5a4869ebb22",
          "LabelID" : "MomPublicFields",
          "ChildAssociations" : [ ],
          "ColumnID" : "0b98c174-80a8-4416-9bbb-8db872fe1932",
          "Code" : "MomPublicFields",
          "Name" : "公用字段",
          "MDataType" : "String",
          "Length" : 100,
          "EnableRtrim" : true
        }, {
          "ID" : "404ab510-e39c-43bd-9378-e1881f64624d",
          "LabelID" : "MomIsEnd",
          "ChildAssociations" : [ ],
          "ColumnID" : "5f6389f8-d14f-467d-a5b4-ba20809449dc",
          "Code" : "MomIsEnd",
          "Name" : "是否端部",
          "ObjectType" : "Enum",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true,
          "EnumIndexType" : 1,
          "ContainEnumValues" : [ {
            "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMBHJCB.DGMOMGLSYMBHJCBJGB.MomIsEnd.0",
            "Index" : 0,
            "IsDefaultEnum" : true,
            "StringIndex" : "0",
            "Value" : "0",
            "Name" : "左端焊缝"
          }, {
            "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMBHJCB.DGMOMGLSYMBHJCBJGB.MomIsEnd.1",
            "Index" : 1,
            "IsDefaultEnum" : false,
            "StringIndex" : "1",
            "Value" : "1",
            "Name" : "右端焊缝"
          }, {
            "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMBHJCB.DGMOMGLSYMBHJCBJGB.MomIsEnd.2",
            "Index" : 2,
            "IsDefaultEnum" : false,
            "StringIndex" : "2",
            "Value" : "2",
            "Name" : "中间焊缝"
          }, {
            "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMBHJCB.DGMOMGLSYMBHJCBJGB.MomIsEnd.3",
            "Index" : 3,
            "IsDefaultEnum" : false,
            "StringIndex" : "3",
            "Value" : "3",
            "Name" : "热校区域"
          }, {
            "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMBHJCB.DGMOMGLSYMBHJCBJGB.MomIsEnd.4",
            "Index" : 4,
            "IsDefaultEnum" : false,
            "StringIndex" : "4",
            "Value" : "4",
            "Name" : "热影响区"
          } ]
        }, {
          "ID" : "0c93438a-23c2-41a2-a985-99bfdfdc8a94",
          "LabelID" : "MomBcz",
          "ChildAssociations" : [ ],
          "ColumnID" : "9c2d3c6a-4aba-41c3-a00b-4287b5c5fdfe",
          "Code" : "MomBcz",
          "Name" : "补偿值",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        } ],
        "RefObjectName" : "c56d0930-c8b4-48d2-8802-e3d2a3e4e3d0",
        "ObjectType" : 1,
        "LogicDeleteControlInfo" : {
          "EnableLogicDelete" : true,
          "LogicDeleteControlElementId" : "7ef137fd-a3f1-4f9b-a771-c588489e7cfe"
        },
        "ColumnGenerateID" : {
          "ColumnParameters" : [ ],
          "ElementID" : "f217c527-036e-4501-ac0b-6594b7dd848b",
          "GenerateType" : "Guid"
        },
        "BelongModelID" : "bca8e31d-a8fc-4a40-a0f1-34a8d778d5bd",
        "Keys" : [ {
          "RefDataModelName" : "",
          "SourceElement" : "8838a9c3-543f-463a-8776-aa23229d472f",
          "SourceElementDisplay" : "上级对象主键",
          "TargetElement" : "d72d1cd3-48a6-4a43-95de-d93724b2bcd0",
          "TargetElementDisplay" : "主键"
        } ],
        "ParentObjectID" : "e2f43dfd-7a97-4e64-b47b-dd4041c019f5"
      } ],
      "RefObjectName" : "1e093753-82b9-4faa-b1fa-cafc3a40147d",
      "LogicDeleteControlInfo" : {
        "EnableLogicDelete" : true,
        "LogicDeleteControlElementId" : "a62588db-5d18-4fec-ba2c-dfa3c2659035"
      },
      "ColumnGenerateID" : {
        "ColumnParameters" : [ ],
        "ElementID" : "d72d1cd3-48a6-4a43-95de-d93724b2bcd0",
        "GenerateType" : "Guid"
      },
      "BelongModelID" : "bca8e31d-a8fc-4a40-a0f1-34a8d778d5bd"
    },
    "Variables" : {
      "ID" : "15857066-587d-45e9-af6f-ff49b8c49959",
      "Code" : "DGMOMGLSYMBHJCBVariable",
      "Name" : "壁厚检测表变量",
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