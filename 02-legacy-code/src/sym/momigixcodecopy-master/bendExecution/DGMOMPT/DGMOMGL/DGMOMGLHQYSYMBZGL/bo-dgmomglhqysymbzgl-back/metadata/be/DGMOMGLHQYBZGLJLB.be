{
  "Header" : {
    "Code" : "DGMOMGLHQYBZGLJLB",
    "Type" : "GSPBusinessEntity",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSYMBZGL.DGMOMGLHQYSYMBZGL.Back",
    "CertId" : null,
    "Name" : "班组关联记录表",
    "FileName" : "DGMOMGLHQYBZGLJLB.be",
    "BizobjectID" : "48ad40ac-bad5-bfdc-b9aa-a8bc0864dc39",
    "Language" : null,
    "Extendable" : false,
    "NameLanguage" : {
      "zh-CHS" : "班组关联记录表",
      "en" : "",
      "zh-CHT" : ""
    },
    "ID" : "d5885d7f-045a-4faf-a08e-022677892a08",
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
      "ID" : "d288c313-04e3-4c14-ad49-13784c1d011e",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSYMBZGL.DGMOMGLHQYSYMBZGL.Back",
      "Code" : "DGMOMGLHQYBZGL",
      "Name" : "班组管理",
      "Type" : "GSPBusinessEntity",
      "BizobjectID" : "48ad40ac-bad5-bfdc-b9aa-a8bc0864dc39"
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
      "ID" : "7285a395-62ff-4787-8da4-1b052b49f92d",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSYMBZGL.DGMOMGLHQYSYMBZGL.Back",
      "Code" : "DGMOMGLHQYBZGLJLB.be",
      "Name" : "DGMOMGLHQYBZGLJLB.be",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "48ad40ac-bad5-bfdc-b9aa-a8bc0864dc39"
    }
  } ],
  "Content" : {
    "ID" : "d5885d7f-045a-4faf-a08e-022677892a08",
    "Code" : "DGMOMGLHQYBZGLJLB",
    "Name" : "班组关联记录表",
    "GeneratingAssembly" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSYMBZGL.DGMOMGLHQYSYMBZGL.Back",
    "JavaGeneratingAssembly" : "com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysymbzgl.dgmomglhqysymbzgl.back",
    "IsUseNamespaceConfig" : true,
    "VersionControlInfo" : {
      "VersionControlElementId" : "ec440a53-9c57-47df-9c85-75446ea6eb77"
    },
    "IsSimplifyGen" : true,
    "MainObject" : {
      "ID" : "93142e38-c8d2-4160-8dac-728013babea3",
      "Code" : "DGMOMGLHQYBZGLJLB",
      "Name" : "班组关联记录表",
      "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSYMBZGL.DGMOMGLHQYSYMBZGL.Back.DGMOMGLHQYBZGLJLB.DGMOMGLHQYBZGLJLB",
      "ContainElements" : [ {
        "ID" : "e9f00ff6-77a1-4448-806a-2a4308bf616a",
        "LabelID" : "ID",
        "ChildAssociations" : [ ],
        "ColumnID" : "de4a5977-8901-4141-8ad8-9400662bcc59",
        "Code" : "ID",
        "Name" : "主键",
        "MDataType" : "String",
        "Length" : 36,
        "IsRequire" : true,
        "EnableRtrim" : true
      }, {
        "ID" : "ec440a53-9c57-47df-9c85-75446ea6eb77",
        "LabelID" : "Version",
        "ChildAssociations" : [ ],
        "ColumnID" : "e7730fc3-cad6-478c-bf38-5a4cde878185",
        "Code" : "Version",
        "Name" : "版本",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "ea7bf988-f3d1-42e5-9753-59dea2d70640",
        "LabelID" : "MomCreateEdit",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "e2a7e92f-7e46-46c6-b968-cb8501428475",
          "LabelID" : "MomCreateEdit_CreatedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "43eb9d0a-b240-4702-8f46-1b2c0a6e7b0a",
          "Code" : "MomCreateEdit_CreatedBy",
          "Name" : "创建人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "a848ce38-d6f7-4807-9415-0f9595f4f5bd",
          "LabelID" : "MomCreateEdit_CreatedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "6444b90c-9d11-4269-ba5e-47571ca8c5cd",
          "Code" : "MomCreateEdit_CreatedOn",
          "Name" : "创建时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "22e9992d-c851-437a-84bb-1c2016fca6bf",
          "LabelID" : "MomCreateEdit_LastChangedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "ff0f7b87-0290-4c74-a892-c3e77604e1d0",
          "Code" : "MomCreateEdit_LastChangedBy",
          "Name" : "最后修改人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "63d5f51c-e032-47e8-99a4-e2337d575544",
          "LabelID" : "MomCreateEdit_LastChangedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "024bcc52-023d-4ed2-8596-55abc5d8d359",
          "Code" : "MomCreateEdit_LastChangedOn",
          "Name" : "最后修改时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "6485e809-1f3d-4e63-8e72-a79c3fb52e0b",
          "LabelID" : "MomCreateEdit_CreatedById",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "f88db5ec-c2ed-4aec-81b3-95e411d13164",
          "Code" : "MomCreateEdit_CreatedById",
          "Name" : "创建人ID",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "c227f0d2-d7e4-4fa1-8324-99d0911c12ee",
          "LabelID" : "MomCreateEdit_LastChangedById",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "5cc779d2-d5b3-4a0a-9339-d65c699950b8",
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
          "a848ce38-d6f7-4807-9415-0f9595f4f5bd" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
        }, {
          "63d5f51c-e032-47e8-99a4-e2337d575544" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
        }, {
          "c227f0d2-d7e4-4fa1-8324-99d0911c12ee" : "5001a33f-bc80-478d-a669-a4728588686c"
        }, {
          "22e9992d-c851-437a-84bb-1c2016fca6bf" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
        }, {
          "e2a7e92f-7e46-46c6-b968-cb8501428475" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
        }, {
          "6485e809-1f3d-4e63-8e72-a79c3fb52e0b" : "cd3da972-a671-4a90-82ba-273972ffa1ab"
        } ]
      }, {
        "ID" : "f3af86e4-82ae-4b5d-88e5-7ce23f68edf0",
        "LabelID" : "MomDataState",
        "ChildAssociations" : [ ],
        "ColumnID" : "11fd1d8b-61f4-4492-a3f2-07df642cea9b",
        "Code" : "MomDataState",
        "Name" : "数据状态(0:有效，1:无效)",
        "MDataType" : "Boolean",
        "Length" : 1,
        "EnableRtrim" : true
      }, {
        "ID" : "cd075ebb-7d90-434b-bf84-d985b52ad3a5",
        "LabelID" : "MomTeamID",
        "ChildAssociations" : [ {
          "ID" : "1154f602-73da-47b5-892d-600000ea9126",
          "RefElementCollection" : [ {
            "ID" : "a7128d76-1017-4d7a-bceb-3743b13aba73",
            "LabelID" : "MomTeamID_ID",
            "ChildAssociations" : [ ],
            "ColumnID" : "45e6bbf3-99ca-4a3f-b6ee-51746ecc884a",
            "Code" : "ID",
            "Name" : "主键",
            "MDataType" : "String",
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "30b46f1a-4d28-4426-9353-2da7674e0dae",
            "EnableRtrim" : true
          }, {
            "ID" : "303be993-8201-429e-b377-60264778a3f4",
            "LabelID" : "MomTeamID_MomTeamCode",
            "ChildAssociations" : [ ],
            "ColumnID" : "8602f5d9-d197-45b8-b0d8-3ca926301064",
            "Code" : "MomTeamCode",
            "Name" : "班组编码",
            "MDataType" : "String",
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "b1540c1e-15a2-4380-a19c-d0f578e42f93",
            "EnableRtrim" : true
          }, {
            "ID" : "8062e4fe-984a-49c4-8949-ef50b94c1754",
            "LabelID" : "MomTeamID_MomTeamName",
            "ChildAssociations" : [ ],
            "ColumnID" : "012f52ed-8296-437e-952d-f5442ce28c06",
            "Code" : "MomTeamName",
            "Name" : "班组名称",
            "MDataType" : "String",
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "38fa15d5-aaa9-47cd-8efd-8909e1a6c74b",
            "EnableRtrim" : true
          } ],
          "RefModelID" : "d288c313-04e3-4c14-ad49-13784c1d011e",
          "RefModelName" : "班组管理",
          "RefModelCode" : "DGMOMGLHQYBZGL",
          "RefObjectID" : "1871135c-ee5e-41a3-be00-a0d228076189",
          "RefObjectCode" : "DGMOMGLHQYBZGL",
          "RefObjectName" : "班组管理",
          "KeyCollection" : [ {
            "RefDataModelName" : "",
            "SourceElement" : "30b46f1a-4d28-4426-9353-2da7674e0dae",
            "SourceElementDisplay" : "主键",
            "TargetElement" : "cd075ebb-7d90-434b-bf84-d985b52ad3a5",
            "TargetElementDisplay" : "班组id"
          } ],
          "ForeignKeyConstraintType" : 0,
          "DeleteRuleType" : 1,
          "AssoModelInfo" : {
            "MainObjCode" : "DGMOMGLHQYBZGL",
            "ModelConfigId" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSYMBZGL.DGMOMGLHQYSYMBZGL.Back.DGMOMGLHQYBZGL"
          }
        } ],
        "ColumnID" : "3bf4280b-c4b3-4a73-8309-01fe00aed337",
        "Code" : "MomTeamID",
        "Name" : "班组id",
        "ObjectType" : "Association",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "b9997d2c-a9db-4be1-9951-a3cc722e2e8b",
        "LabelID" : "MomType",
        "ChildAssociations" : [ ],
        "ColumnID" : "980defee-4eec-4dbf-a34c-04068c04df88",
        "Code" : "MomType",
        "Name" : "操作类型",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSYMBZGL.DGMOMGLHQYSYMBZGL.Back.DGMOMGLHQYBZGLJLB.DGMOMGLHQYBZGLJLB.MomType.0",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "0",
          "Value" : "0",
          "Name" : "关联"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSYMBZGL.DGMOMGLHQYSYMBZGL.Back.DGMOMGLHQYBZGLJLB.DGMOMGLHQYBZGLJLB.MomType.1",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "1",
          "Value" : "1",
          "Name" : "取消关联"
        } ]
      }, {
        "ID" : "6c9aa007-95bf-40ad-b27a-f6497ae8f15d",
        "LabelID" : "MomEmployeeID",
        "ChildAssociations" : [ {
          "ID" : "fa0b3239-14bd-47b3-bc0b-e7d48f992cd3",
          "RefElementCollection" : [ {
            "ID" : "0b439ee7-9d05-4703-9c48-bcca0893c95b",
            "LabelID" : "MomEmployeeID_ID",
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
            "ID" : "1af8a2ce-0ee7-483d-8388-120fda0c1181",
            "LabelID" : "MomEmployeeID_Code",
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
            "ID" : "1d86fa91-d8e8-463f-a1bb-589eb8ffd68f",
            "LabelID" : "MomEmployeeID_Name",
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
            "TargetElement" : "6c9aa007-95bf-40ad-b27a-f6497ae8f15d",
            "TargetElementDisplay" : "人员id"
          } ],
          "ForeignKeyConstraintType" : 0,
          "DeleteRuleType" : 1,
          "AssoModelInfo" : {
            "MainObjCode" : "GspUser",
            "ModelConfigId" : "GspUser"
          }
        } ],
        "ColumnID" : "09e5054c-3f47-49bf-8a11-dafe0c12f802",
        "Code" : "MomEmployeeID",
        "Name" : "人员id",
        "ObjectType" : "Association",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      } ],
      "RefObjectName" : "c7eccc81-4b0c-4890-8fcd-08afc844be7d",
      "LogicDeleteControlInfo" : {
        "EnableLogicDelete" : true,
        "LogicDeleteControlElementId" : "f3af86e4-82ae-4b5d-88e5-7ce23f68edf0"
      },
      "ColumnGenerateID" : {
        "ColumnParameters" : [ ],
        "ElementID" : "e9f00ff6-77a1-4448-806a-2a4308bf616a",
        "GenerateType" : "Guid"
      },
      "BelongModelID" : "d5885d7f-045a-4faf-a08e-022677892a08"
    },
    "Variables" : {
      "ID" : "dcc7819c-b9e8-45d8-9d24-96732b74f318",
      "Code" : "DGMOMGLHQYBZGLJLBVariable",
      "Name" : "班组关联记录表变量",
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