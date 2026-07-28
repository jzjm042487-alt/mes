{
  "Header" : {
    "Code" : "DGMOMGLSYMZLZLHZ",
    "Type" : "GSPBusinessEntity",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back",
    "CertId" : null,
    "Name" : "质量资料汇总",
    "FileName" : "DGMOMGLSYMZLZLHZ.be",
    "BizobjectID" : "b8480bfb-4ebb-acd3-87e3-547a1fcb44de",
    "Language" : null,
    "Extendable" : false,
    "NameLanguage" : {
      "zh-CHS" : "质量资料汇总",
      "en" : "",
      "zh-CHT" : ""
    },
    "ID" : "3db549bb-44db-49e6-9f66-25e631b7750b",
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
      "ID" : "fbadc318-e3e5-4143-b4dd-5bc92bbc6f1b",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLCLFSCGL.DGMOMGLCLFSCGL.Back",
      "Code" : "DGMOMGLCLFSCGL",
      "Name" : "生产管理",
      "Type" : "GSPBusinessEntity",
      "BizobjectID" : "d80c77df-4fce-3c97-bce9-0e0dd06dddf9"
    }
  }, {
    "DependentMetadata" : {
      "ID" : "127b77bb-4587-40c7-94d5-5b70da4bb047",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back",
      "Code" : "DGMOMGLSYMZLZLHZ.be",
      "Name" : "DGMOMGLSYMZLZLHZ.be",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "b8480bfb-4ebb-acd3-87e3-547a1fcb44de"
    }
  } ],
  "Content" : {
    "ID" : "3db549bb-44db-49e6-9f66-25e631b7750b",
    "Code" : "DGMOMGLSYMZLZLHZ",
    "Name" : "质量资料汇总",
    "GeneratingAssembly" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back",
    "JavaGeneratingAssembly" : "com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.back",
    "IsUseNamespaceConfig" : true,
    "VersionControlInfo" : {
      "VersionControlElementId" : "5ff17fd8-a282-432c-a13f-ebb15521250b"
    },
    "IsSimplifyGen" : true,
    "MainObject" : {
      "ID" : "667a8ba6-c98f-4e26-958f-20b2a6d4586d",
      "Code" : "DGMOMGLSYMZLZLHZ",
      "Name" : "质量资料汇总",
      "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMZLZLHZ.DGMOMGLSYMZLZLHZ",
      "ContainElements" : [ {
        "ID" : "2134c3ff-7e32-4faa-93a4-7512cec13060",
        "LabelID" : "ID",
        "ChildAssociations" : [ ],
        "ColumnID" : "e54c6064-5702-4ed6-a9c7-7e49c5c7e2a0",
        "Code" : "ID",
        "Name" : "主键",
        "MDataType" : "String",
        "Length" : 36,
        "IsRequire" : true,
        "EnableRtrim" : true
      }, {
        "ID" : "5ff17fd8-a282-432c-a13f-ebb15521250b",
        "LabelID" : "Version",
        "ChildAssociations" : [ ],
        "ColumnID" : "09a276d8-92a8-4917-8365-2b6d7f2b7f07",
        "Code" : "Version",
        "Name" : "版本",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "2a3c4a65-2993-40c0-bffd-881469c5bd8b",
        "LabelID" : "BillStatus",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "923581a2-23f1-4e26-9585-a978b3d64806",
          "LabelID" : "BillStatus_BillStatus",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "fdcc192e-3eec-446f-a670-d55162ea6cd5",
          "Code" : "BillStatus_BillStatus",
          "Name" : "状态",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        } ],
        "ColumnID" : "fdcc192e-3eec-446f-a670-d55162ea6cd5",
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
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMZLZLHZ.DGMOMGLSYMZLZLHZ.BillStatus.Billing",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "",
          "Value" : "Billing",
          "Name" : "制单"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMZLZLHZ.DGMOMGLSYMZLZLHZ.BillStatus.SubmitApproval",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "",
          "Value" : "SubmitApproval",
          "Name" : "提交审批"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMZLZLHZ.DGMOMGLSYMZLZLHZ.BillStatus.Approved",
          "Index" : 2,
          "IsDefaultEnum" : false,
          "StringIndex" : "",
          "Value" : "Approved",
          "Name" : "审批通过"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMZLZLHZ.DGMOMGLSYMZLZLHZ.BillStatus.ApprovalNotPassed",
          "Index" : 3,
          "IsDefaultEnum" : false,
          "StringIndex" : "",
          "Value" : "ApprovalNotPassed",
          "Name" : "审批不通过"
        } ],
        "MappingRelation" : [ {
          "923581a2-23f1-4e26-9585-a978b3d64806" : "a0b19650-0101-468f-ae3f-40c76c0f06b0"
        } ]
      }, {
        "ID" : "0f9c3da9-6438-4fd9-a943-b5232e93a3e6",
        "LabelID" : "ProcessInstance",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "92536b32-12e5-4c3b-9dde-d542719c8c87",
          "LabelID" : "ProcessInstance_ProcessInstance",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "ee61e84d-c3f4-41dc-803c-7ce96afc6e8a",
          "Code" : "ProcessInstance_ProcessInstance",
          "Name" : "",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        } ],
        "ColumnID" : "ee61e84d-c3f4-41dc-803c-7ce96afc6e8a",
        "Code" : "ProcessInstance",
        "Name" : "流程实例",
        "MDataType" : "String",
        "Length" : 36,
        "IsUdt" : true,
        "EnableRtrim" : true,
        "UdtID" : "2e1beb7d-ad8f-4da3-a430-c8a7f2162135",
        "UdtName" : "流程实例",
        "MappingRelation" : [ {
          "92536b32-12e5-4c3b-9dde-d542719c8c87" : "2e1beb7d-ad8f-4da3-a430-c8a7f2162135"
        } ]
      }, {
        "ID" : "0e969d13-db9c-40b3-9e29-13866461e4f4",
        "LabelID" : "MomDataState",
        "ChildAssociations" : [ ],
        "ColumnID" : "34ea56b8-304b-4b3c-afdb-309ab9a2aa32",
        "Code" : "MomDataState",
        "Name" : "数据状态(0:有效，1:无效)",
        "MDataType" : "Boolean",
        "Length" : 1,
        "EnableRtrim" : true
      }, {
        "ID" : "69007fde-161e-4929-a988-596a89d4876c",
        "LabelID" : "MomCreateEdit",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "7cde428a-d2ea-45c2-887b-0d73315bd945",
          "LabelID" : "MomCreateEdit_CreatedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "c58a5f35-6d3f-4a15-9b94-c408fb61bd99",
          "Code" : "MomCreateEdit_CreatedBy",
          "Name" : "创建人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "eb75e783-098d-40fd-bcba-7a7e4ab00d92",
          "LabelID" : "MomCreateEdit_CreatedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "7bd8b5f3-5868-4701-bf4e-823278f64156",
          "Code" : "MomCreateEdit_CreatedOn",
          "Name" : "创建时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "61ada509-6653-487e-9e19-cc2fc9ef9ed3",
          "LabelID" : "MomCreateEdit_LastChangedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "4707ecde-52bc-44d5-8298-eae6b7411ee2",
          "Code" : "MomCreateEdit_LastChangedBy",
          "Name" : "最后修改人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "dd0444f3-fe42-4d49-94ef-fe1fcd29c5d2",
          "LabelID" : "MomCreateEdit_LastChangedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "1cb6485a-1a3d-419d-9d1d-86dde92ee39b",
          "Code" : "MomCreateEdit_LastChangedOn",
          "Name" : "最后修改时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "1019e817-c68f-4ed7-a93b-3703bc9bc67f",
          "LabelID" : "MomCreateEdit_CreatedById",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "b45ae5e4-49cb-4758-a5c2-fab421235232",
          "Code" : "MomCreateEdit_CreatedById",
          "Name" : "创建人ID",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "0163eb51-2e9c-4606-b3c7-5dd886cf63ba",
          "LabelID" : "MomCreateEdit_LastChangedById",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "8d48b9d7-ddb9-4116-96c0-3367f10fd262",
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
          "eb75e783-098d-40fd-bcba-7a7e4ab00d92" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
        }, {
          "61ada509-6653-487e-9e19-cc2fc9ef9ed3" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
        }, {
          "1019e817-c68f-4ed7-a93b-3703bc9bc67f" : "cd3da972-a671-4a90-82ba-273972ffa1ab"
        }, {
          "dd0444f3-fe42-4d49-94ef-fe1fcd29c5d2" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
        }, {
          "7cde428a-d2ea-45c2-887b-0d73315bd945" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
        }, {
          "0163eb51-2e9c-4606-b3c7-5dd886cf63ba" : "5001a33f-bc80-478d-a669-a4728588686c"
        } ]
      }, {
        "ID" : "a2f1c2d2-99f9-4498-b033-12073d12a700",
        "LabelID" : "ProductionOrderId",
        "ChildAssociations" : [ {
          "ID" : "8cd109a7-2c33-40a2-99b9-1fb9b63ae160",
          "RefElementCollection" : [ {
            "ID" : "23d2effe-5b6c-40ca-ba17-b7e2c2da5227",
            "LabelID" : "ProductionOrderId_momJobNumber",
            "ChildAssociations" : [ ],
            "ColumnID" : "b0bb0021-66ed-4fbf-8edb-a39f170a75d3",
            "Code" : "momJobNumber",
            "Name" : "工号",
            "MDataType" : "String",
            "Length" : 255,
            "IsRefElement" : true,
            "RefElementID" : "de4950b8-b73c-45b7-9b48-23655f1dad0a",
            "EnableRtrim" : true
          }, {
            "ID" : "f58d1340-a75f-467c-95ad-d167faef2632",
            "LabelID" : "ProductionOrderId_momProjectName",
            "ChildAssociations" : [ ],
            "ColumnID" : "712219fa-d69e-4ef5-8062-5479397a3b3c",
            "Code" : "momProjectName",
            "Name" : "项目名称",
            "MDataType" : "String",
            "Length" : 255,
            "IsRefElement" : true,
            "RefElementID" : "459f4d39-0afb-461d-a7e4-2a8d0fdd53bb",
            "EnableRtrim" : true
          }, {
            "ID" : "8312cbf1-b0fc-4872-8d36-729d858a06ee",
            "LabelID" : "ProductionOrderId_ID",
            "ChildAssociations" : [ ],
            "ColumnID" : "2456ec26-6131-45e3-bb5e-fff271479ac9",
            "Code" : "ID",
            "Name" : "主键",
            "MDataType" : "String",
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "b0842760-d104-45e7-9931-0e0031b32b09",
            "EnableRtrim" : true
          }, {
            "ID" : "c20c34ec-4797-44a3-8fcc-9bb393105acd",
            "LabelID" : "ProductionOrderId_momPartsDrawingNumber",
            "ChildAssociations" : [ ],
            "ColumnID" : "fe278261-d008-47a8-be09-dd8faf24f57a",
            "Code" : "momPartsDrawingNumber",
            "Name" : "部件图号",
            "MDataType" : "String",
            "Length" : 255,
            "IsRefElement" : true,
            "RefElementID" : "92c5aa73-77fa-479c-b377-7ccafe29fcb8",
            "EnableRtrim" : true
          }, {
            "ID" : "848757db-8146-4ff4-b604-7df1220e75d9",
            "LabelID" : "ProductionOrderId_momPartsDrawingName",
            "ChildAssociations" : [ ],
            "ColumnID" : "f043bc9d-9f76-424e-a6d5-fe11eca2c3da",
            "Code" : "momPartsDrawingName",
            "Name" : "部件名称",
            "MDataType" : "String",
            "Length" : 255,
            "IsRefElement" : true,
            "RefElementID" : "4a8b88ec-1d5b-4741-a2f0-cadb98a04aef",
            "EnableRtrim" : true
          } ],
          "RefModelID" : "fbadc318-e3e5-4143-b4dd-5bc92bbc6f1b",
          "RefModelName" : "生产管理",
          "RefModelCode" : "DGMOMGLCLFSCGL",
          "RefModelPkgName" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLCLFSCGL.DGMOMGLCLFSCGL.Back",
          "RefObjectID" : "0e09edba-e2c4-4b13-9ba7-f4ccbb82e043",
          "RefObjectCode" : "DGMOMGLCLFSCGL",
          "RefObjectName" : "生产管理",
          "KeyCollection" : [ {
            "RefDataModelName" : "",
            "SourceElement" : "b0842760-d104-45e7-9931-0e0031b32b09",
            "SourceElementDisplay" : "主键",
            "TargetElement" : "a2f1c2d2-99f9-4498-b033-12073d12a700",
            "TargetElementDisplay" : "生产订单id"
          } ],
          "ForeignKeyConstraintType" : 0,
          "DeleteRuleType" : 1,
          "AssoModelInfo" : {
            "MainObjCode" : "DGMOMGLCLFSCGL",
            "ModelConfigId" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLCLFSCGL.DGMOMGLCLFSCGL.Back.DGMOMGLCLFSCGL"
          }
        } ],
        "ColumnID" : "9020de42-4696-43ea-bf57-1543a94f3ba0",
        "Code" : "ProductionOrderId",
        "Name" : "生产订单id",
        "ObjectType" : "Association",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "35c0bfe5-7a2b-435c-860e-7aa1930cb592",
        "LabelID" : "FormName",
        "ChildAssociations" : [ ],
        "ColumnID" : "d637633e-cfbb-4e80-bfa7-b46a0eee0fec",
        "Code" : "FormName",
        "Name" : "表单名称",
        "MDataType" : "String",
        "Length" : 100,
        "EnableRtrim" : true
      } ],
      "ContainChildObjects" : [ {
        "ID" : "f80fd66d-5dff-4b52-8def-ca9e3eb8954e",
        "Code" : "DGMOMGLSYMZLZLHZMX",
        "Name" : "质量资料汇总明细",
        "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMZLZLHZ.DGMOMGLSYMZLZLHZMX",
        "ContainElements" : [ {
          "ID" : "9567a187-f1ac-4fbd-b340-d9202692a7a0",
          "LabelID" : "ID",
          "ChildAssociations" : [ ],
          "ColumnID" : "e9a5bebb-0bcc-408e-b7c9-28892b46a94b",
          "Code" : "ID",
          "Name" : "主键",
          "MDataType" : "String",
          "Length" : 36,
          "IsRequire" : true,
          "EnableRtrim" : true
        }, {
          "ID" : "3bde73a1-f983-45ad-9a7d-1fd47ae588c9",
          "LabelID" : "ParentID",
          "ChildAssociations" : [ ],
          "ColumnID" : "f70e9e9e-f0eb-4fb2-ad05-693f98b67fdd",
          "Code" : "ParentID",
          "Name" : "上级对象主键",
          "MDataType" : "String",
          "Length" : 36,
          "IsRequire" : true,
          "EnableRtrim" : true
        }, {
          "ID" : "35a73ac4-1b1f-4e45-aafa-be3b428c3974",
          "LabelID" : "MomDataState",
          "ChildAssociations" : [ ],
          "ColumnID" : "af363859-4893-4637-8095-aa8aad914cbe",
          "Code" : "MomDataState",
          "Name" : "数据状态(0:有效，1:无效)",
          "MDataType" : "Boolean",
          "Length" : 1,
          "EnableRtrim" : true
        }, {
          "ID" : "59f2787a-9d7f-4a39-8803-54c932fdc8e2",
          "LabelID" : "MomCreateEdit",
          "ChildAssociations" : [ ],
          "ChildElements" : [ {
            "ID" : "6d861720-fd84-4530-bb44-4f1cfcfc54a6",
            "LabelID" : "MomCreateEdit_CreatedBy",
            "I18nResourceInfoPrefix" : "",
            "ChildAssociations" : [ ],
            "ColumnID" : "5f85196e-cc34-4c95-ba58-c7de37cbd312",
            "Code" : "MomCreateEdit_CreatedBy",
            "Name" : "创建人",
            "MDataType" : "String",
            "Length" : 256,
            "EnableRtrim" : true
          }, {
            "ID" : "2957bef7-3a6c-4aa7-be5c-667f85311f43",
            "LabelID" : "MomCreateEdit_CreatedOn",
            "I18nResourceInfoPrefix" : "",
            "ChildAssociations" : [ ],
            "ColumnID" : "c6e9574e-5d44-4947-bf83-815f3e872725",
            "Code" : "MomCreateEdit_CreatedOn",
            "Name" : "创建时间",
            "MDataType" : "DateTime",
            "EnableRtrim" : true
          }, {
            "ID" : "4610e273-72c1-4864-8a7d-dfe1c79c4d40",
            "LabelID" : "MomCreateEdit_LastChangedBy",
            "I18nResourceInfoPrefix" : "",
            "ChildAssociations" : [ ],
            "ColumnID" : "0376dd2c-0946-4e57-beb6-b45b46b76eff",
            "Code" : "MomCreateEdit_LastChangedBy",
            "Name" : "最后修改人",
            "MDataType" : "String",
            "Length" : 256,
            "EnableRtrim" : true
          }, {
            "ID" : "f79eb52f-f482-415b-b759-42fe7c4f7e6f",
            "LabelID" : "MomCreateEdit_LastChangedOn",
            "I18nResourceInfoPrefix" : "",
            "ChildAssociations" : [ ],
            "ColumnID" : "d7da2a0a-42f9-4810-9f7b-c9f02cdac1d1",
            "Code" : "MomCreateEdit_LastChangedOn",
            "Name" : "最后修改时间",
            "MDataType" : "DateTime",
            "EnableRtrim" : true
          }, {
            "ID" : "7518a679-2ce8-472a-b47d-c20efe049682",
            "LabelID" : "MomCreateEdit_CreatedById",
            "I18nResourceInfoPrefix" : "",
            "ChildAssociations" : [ ],
            "ColumnID" : "7296b681-adda-49ca-ae00-fd681ce28f66",
            "Code" : "MomCreateEdit_CreatedById",
            "Name" : "创建人ID",
            "MDataType" : "String",
            "Length" : 36,
            "EnableRtrim" : true
          }, {
            "ID" : "7ab49553-a507-47e9-8edd-2664b1d031bc",
            "LabelID" : "MomCreateEdit_LastChangedById",
            "I18nResourceInfoPrefix" : "",
            "ChildAssociations" : [ ],
            "ColumnID" : "c61632f2-dc4d-42fe-a96e-1a44ac0cadbc",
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
            "f79eb52f-f482-415b-b759-42fe7c4f7e6f" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
          }, {
            "7518a679-2ce8-472a-b47d-c20efe049682" : "cd3da972-a671-4a90-82ba-273972ffa1ab"
          }, {
            "6d861720-fd84-4530-bb44-4f1cfcfc54a6" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
          }, {
            "2957bef7-3a6c-4aa7-be5c-667f85311f43" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
          }, {
            "4610e273-72c1-4864-8a7d-dfe1c79c4d40" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
          }, {
            "7ab49553-a507-47e9-8edd-2664b1d031bc" : "5001a33f-bc80-478d-a669-a4728588686c"
          } ]
        }, {
          "ID" : "9c939a3c-3dc2-43a0-a713-6a9ed4d69634",
          "LabelID" : "FileInfo",
          "ChildAssociations" : [ ],
          "ColumnID" : "6d35ca40-d3b2-4fb4-9751-d570657a2579",
          "Code" : "FileInfo",
          "Name" : "附件信息",
          "MDataType" : "String",
          "Length" : 500,
          "EnableRtrim" : true
        } ],
        "RefObjectName" : "f53f46eb-33bf-47d3-9251-02afc205ca26",
        "ObjectType" : 1,
        "LogicDeleteControlInfo" : {
          "EnableLogicDelete" : true,
          "LogicDeleteControlElementId" : "35a73ac4-1b1f-4e45-aafa-be3b428c3974"
        },
        "ColumnGenerateID" : {
          "ColumnParameters" : [ ],
          "ElementID" : "9567a187-f1ac-4fbd-b340-d9202692a7a0",
          "GenerateType" : "Guid"
        },
        "BelongModelID" : "3db549bb-44db-49e6-9f66-25e631b7750b",
        "Keys" : [ {
          "RefDataModelName" : "",
          "SourceElement" : "3bde73a1-f983-45ad-9a7d-1fd47ae588c9",
          "SourceElementDisplay" : "上级对象主键",
          "TargetElement" : "2134c3ff-7e32-4faa-93a4-7512cec13060",
          "TargetElementDisplay" : "主键"
        } ],
        "ParentObjectID" : "667a8ba6-c98f-4e26-958f-20b2a6d4586d"
      } ],
      "RefObjectName" : "59a7e416-1ff0-453a-b3b9-81a0bfff6a2f",
      "LogicDeleteControlInfo" : {
        "EnableLogicDelete" : true,
        "LogicDeleteControlElementId" : "0e969d13-db9c-40b3-9e29-13866461e4f4"
      },
      "ColumnGenerateID" : {
        "ColumnParameters" : [ ],
        "ElementID" : "2134c3ff-7e32-4faa-93a4-7512cec13060",
        "GenerateType" : "Guid"
      },
      "BelongModelID" : "3db549bb-44db-49e6-9f66-25e631b7750b"
    },
    "Variables" : {
      "ID" : "3b662c3d-82aa-4a3e-ab36-f66121d5dbfc",
      "Code" : "DGMOMGLSYMZLZLHZVariable",
      "Name" : "质量资料汇总变量",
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