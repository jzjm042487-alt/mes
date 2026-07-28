{
  "Header" : {
    "Code" : "DGMOMGLHQYXZBZGL",
    "Type" : "GSPBusinessEntity",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSYMBZGL.DGMOMGLHQYSYMBZGL.Back",
    "CertId" : null,
    "Name" : "班组小组管理",
    "FileName" : "DGMOMGLHQYXZBZGL.be",
    "BizobjectID" : "48ad40ac-bad5-bfdc-b9aa-a8bc0864dc39",
    "Language" : null,
    "Extendable" : false,
    "ID" : "0d510cb5-9418-4e81-affc-3724d576e7f5",
    "IsTranslating" : false
  },
  "Refs" : [ {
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
      "ID" : "35bc23d0-9067-4e64-a14e-9dd6b434e884",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSYMBZGL.DGMOMGLHQYSYMBZGL.Back",
      "Code" : "DGMOMGLHQYXZBZGL.be",
      "Name" : "DGMOMGLHQYXZBZGL.be",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "48ad40ac-bad5-bfdc-b9aa-a8bc0864dc39"
    }
  } ],
  "Content" : {
    "ID" : "0d510cb5-9418-4e81-affc-3724d576e7f5",
    "Code" : "DGMOMGLHQYXZBZGL",
    "Name" : "班组小组管理",
    "GeneratingAssembly" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSYMBZGL.DGMOMGLHQYSYMBZGL.Back",
    "IsUseNamespaceConfig" : true,
    "VersionControlInfo" : {
      "VersionControlElementId" : "300e3439-cfda-4354-a975-59f8d903feb9"
    },
    "IsSimplifyGen" : true,
    "MainObject" : {
      "ID" : "78d60464-c2f9-43bf-84e8-cff1094e5532",
      "Code" : "DGMOMGLHQYXZBZGL",
      "Name" : "班组小组管理",
      "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSYMBZGL.DGMOMGLHQYSYMBZGL.Back.DGMOMGLHQYXZBZGL.DGMOMGLHQYXZBZGL",
      "ContainElements" : [ {
        "ID" : "8f059724-d289-43c6-ae1c-6ea091bb1452",
        "LabelID" : "ID",
        "ChildAssociations" : [ ],
        "ColumnID" : "a7a4c0da-092c-4e00-9adb-90824523d210",
        "Code" : "ID",
        "Name" : "主键",
        "MDataType" : "String",
        "Length" : 36,
        "IsRequire" : true,
        "EnableRtrim" : true
      }, {
        "ID" : "300e3439-cfda-4354-a975-59f8d903feb9",
        "LabelID" : "Version",
        "ChildAssociations" : [ ],
        "ColumnID" : "54ae4afd-d704-4880-ba3e-527a19e03674",
        "Code" : "Version",
        "Name" : "版本",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "b28b353b-2bd3-40f2-8de2-23f5b68f228c",
        "LabelID" : "MomGroupName",
        "ChildAssociations" : [ ],
        "ColumnID" : "73c99ca0-d690-40d4-9d50-7a0523980545",
        "Code" : "MomGroupName",
        "Name" : "小组名称",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "0590f602-10a1-4c3e-a0c2-b2ab11b1f117",
        "LabelID" : "MomTeamGroupId",
        "ChildAssociations" : [ {
          "ID" : "a6dc6d33-4d87-474b-8c1e-3975f8a9b662",
          "RefElementCollection" : [ {
            "ID" : "7dacbfc0-1a7f-4e83-bf21-170c1072a806",
            "LabelID" : "MomTeamGroupId_ID",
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
            "ID" : "fdbe6a89-c40e-43dd-ae0f-a96a59f0e847",
            "LabelID" : "MomTeamGroupId_MomTeamName",
            "ChildAssociations" : [ ],
            "ColumnID" : "012f52ed-8296-437e-952d-f5442ce28c06",
            "Code" : "MomTeamName",
            "Name" : "班组名称",
            "MDataType" : "String",
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "38fa15d5-aaa9-47cd-8efd-8909e1a6c74b",
            "EnableRtrim" : true
          }, {
            "ID" : "84ec559c-2be7-47a6-84ec-d1d2cc4d77a4",
            "LabelID" : "MomTeamGroupId_MomTeamCode",
            "ChildAssociations" : [ ],
            "ColumnID" : "8602f5d9-d197-45b8-b0d8-3ca926301064",
            "Code" : "MomTeamCode",
            "Name" : "班组编码",
            "MDataType" : "String",
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "b1540c1e-15a2-4380-a19c-d0f578e42f93",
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
            "TargetElement" : "0590f602-10a1-4c3e-a0c2-b2ab11b1f117",
            "TargetElementDisplay" : "班组管理Id"
          } ],
          "ForeignKeyConstraintType" : 0,
          "DeleteRuleType" : 1,
          "AssoModelInfo" : {
            "MainObjCode" : "DGMOMGLHQYBZGL",
            "ModelConfigId" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSYMBZGL.DGMOMGLHQYSYMBZGL.Back.DGMOMGLHQYBZGL"
          }
        } ],
        "ColumnID" : "e28fccd0-9239-4081-ac1e-f41547283b5f",
        "Code" : "MomTeamGroupId",
        "Name" : "班组管理Id",
        "ObjectType" : "Association",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "b5635085-a471-478d-8f2e-c005816aa4ab",
        "LabelID" : "MomDataState",
        "ChildAssociations" : [ ],
        "ColumnID" : "d0f32121-4976-4721-935e-4ffa674840da",
        "Code" : "MomDataState",
        "Name" : "数据状态(0:有效，1:无效)",
        "MDataType" : "Boolean",
        "Length" : 1,
        "EnableRtrim" : true
      }, {
        "ID" : "d86ecbd1-1769-4e6a-9a7d-b42cdcbdb398",
        "LabelID" : "MomCreateEdit",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "1c7ea013-dc30-43c8-8f20-630242637e7c",
          "LabelID" : "MomCreateEdit_CreatedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "3ecbef53-22eb-4524-8a39-6464ee42e36a",
          "Code" : "MomCreateEdit_CreatedBy",
          "Name" : "创建人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "58aee9c5-99be-429b-ade9-4be0892951ce",
          "LabelID" : "MomCreateEdit_CreatedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "1d225fd2-e4e2-4671-be1f-25270c91b289",
          "Code" : "MomCreateEdit_CreatedOn",
          "Name" : "创建时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "9ca2868f-9d73-4ffe-8ddd-e11ab9e2c309",
          "LabelID" : "MomCreateEdit_LastChangedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "b0f30c4e-f856-4025-8923-1ffa379eb92a",
          "Code" : "MomCreateEdit_LastChangedBy",
          "Name" : "最后修改人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "1d943d48-fe03-4b85-afe0-e92013237dd1",
          "LabelID" : "MomCreateEdit_LastChangedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "80d0ec00-4ce1-4407-b2e7-52440fefc738",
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
          "9ca2868f-9d73-4ffe-8ddd-e11ab9e2c309" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
        }, {
          "58aee9c5-99be-429b-ade9-4be0892951ce" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
        }, {
          "1c7ea013-dc30-43c8-8f20-630242637e7c" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
        }, {
          "1d943d48-fe03-4b85-afe0-e92013237dd1" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
        } ]
      }, {
        "ID" : "8bf6a8a2-1cb0-46e4-afff-495e9b8e0589",
        "LabelID" : "MomIsDefaultTeam",
        "ChildAssociations" : [ ],
        "ColumnID" : "3f569581-4e0c-4299-a79c-4e66e609cba1",
        "Code" : "MomIsDefaultTeam",
        "Name" : "是否为默认小组",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSYMBZGL.DGMOMGLHQYSYMBZGL.Back.DGMOMGLHQYXZBZGL.DGMOMGLHQYXZBZGL.MomIsDefaultTeam.0",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "0",
          "Value" : "0",
          "Name" : "否"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSYMBZGL.DGMOMGLHQYSYMBZGL.Back.DGMOMGLHQYXZBZGL.DGMOMGLHQYXZBZGL.MomIsDefaultTeam.1",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "1",
          "Value" : "1",
          "Name" : "是"
        } ]
      } ],
      "ContainChildObjects" : [ {
        "ID" : "1159f5bc-daa4-41c8-82a7-b135d40ef5f2",
        "Code" : "DGMOMGLHQYXZBZGLRY",
        "Name" : "班组小组管理人员",
        "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSYMBZGL.DGMOMGLHQYSYMBZGL.Back.DGMOMGLHQYXZBZGL.DGMOMGLHQYXZBZGLRY",
        "ContainElements" : [ {
          "ID" : "d846f3f1-fd94-4e99-b303-a36046256f97",
          "LabelID" : "ID",
          "ChildAssociations" : [ ],
          "ColumnID" : "044e9b63-8ea8-4a09-b51b-c0a1b0eb9b0e",
          "Code" : "ID",
          "Name" : "主键",
          "MDataType" : "String",
          "Length" : 36,
          "IsRequire" : true,
          "EnableRtrim" : true
        }, {
          "ID" : "fb039325-121f-4806-ae10-b679343a383f",
          "LabelID" : "ParentID",
          "ChildAssociations" : [ ],
          "ColumnID" : "a718f8c2-4111-47f9-8659-7076575669da",
          "Code" : "ParentID",
          "Name" : "上级对象主键",
          "MDataType" : "String",
          "Length" : 36,
          "IsRequire" : true,
          "EnableRtrim" : true
        }, {
          "ID" : "d2ab82f7-b054-4621-b5b7-7de45a7fc8d2",
          "LabelID" : "MomEmployeeId",
          "ChildAssociations" : [ {
            "ID" : "e8d866c3-a837-4577-8c8b-f90c4ac74aff",
            "RefElementCollection" : [ {
              "ID" : "191315a1-79fc-4456-8213-6f7ce1bd2a39",
              "LabelID" : "MomEmployeeId_ID",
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
              "ID" : "1b1ae5d8-8497-4dd2-a759-6fe8cc4727a7",
              "LabelID" : "MomEmployeeId_Name",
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
              "TargetElement" : "d2ab82f7-b054-4621-b5b7-7de45a7fc8d2",
              "TargetElementDisplay" : "小组人员Id"
            } ],
            "ForeignKeyConstraintType" : 0,
            "DeleteRuleType" : 1,
            "AssoModelInfo" : {
              "MainObjCode" : "GspUser",
              "ModelConfigId" : "GspUser"
            }
          } ],
          "ColumnID" : "92bac76e-1dff-48ac-8bed-5400933b64f8",
          "Code" : "MomEmployeeId",
          "Name" : "小组人员Id",
          "ObjectType" : "Association",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "deb62f6b-9dc1-4512-8d29-f44f3b463b4b",
          "LabelID" : "MomPosition",
          "ChildAssociations" : [ ],
          "ColumnID" : "6dd0e938-139e-46d8-bba8-908d2fe52f51",
          "Code" : "MomPosition",
          "Name" : "用户岗位",
          "MDataType" : "String",
          "Length" : 1000,
          "EnableRtrim" : true
        }, {
          "ID" : "96a025e6-4b76-48a5-a342-f66ea6e72ed6",
          "LabelID" : "MomDataState",
          "ChildAssociations" : [ ],
          "ColumnID" : "22f6ee7f-0374-4752-80c0-a8ff235e8245",
          "Code" : "MomDataState",
          "Name" : "数据状态(0:有效，1:无效)",
          "MDataType" : "Boolean",
          "Length" : 1,
          "EnableRtrim" : true
        }, {
          "ID" : "f9927aa1-7c3f-4188-8aee-dc0e1fe9a624",
          "LabelID" : "MomCreateEdit",
          "ChildAssociations" : [ ],
          "ChildElements" : [ {
            "ID" : "55e74e45-a94b-45ac-a9bb-ac209c947fcf",
            "LabelID" : "MomCreateEdit_CreatedBy",
            "I18nResourceInfoPrefix" : "",
            "ChildAssociations" : [ ],
            "ColumnID" : "4ae2604f-d9ee-488f-bc67-8c0c426bad2c",
            "Code" : "MomCreateEdit_CreatedBy",
            "Name" : "创建人",
            "MDataType" : "String",
            "Length" : 256,
            "EnableRtrim" : true
          }, {
            "ID" : "19bd244c-f3fe-4568-94c3-a6e3d7288eb4",
            "LabelID" : "MomCreateEdit_CreatedOn",
            "I18nResourceInfoPrefix" : "",
            "ChildAssociations" : [ ],
            "ColumnID" : "8cf58a79-456b-425e-a0be-d02e891696e3",
            "Code" : "MomCreateEdit_CreatedOn",
            "Name" : "创建时间",
            "MDataType" : "DateTime",
            "EnableRtrim" : true
          }, {
            "ID" : "e202eeb6-7b28-4ed5-bb58-97149107af12",
            "LabelID" : "MomCreateEdit_LastChangedBy",
            "I18nResourceInfoPrefix" : "",
            "ChildAssociations" : [ ],
            "ColumnID" : "2078a467-8d30-4a16-be0d-89e60f469a4e",
            "Code" : "MomCreateEdit_LastChangedBy",
            "Name" : "最后修改人",
            "MDataType" : "String",
            "Length" : 256,
            "EnableRtrim" : true
          }, {
            "ID" : "8b151d68-1c61-4c79-a53d-58247c6134fd",
            "LabelID" : "MomCreateEdit_LastChangedOn",
            "I18nResourceInfoPrefix" : "",
            "ChildAssociations" : [ ],
            "ColumnID" : "4fa39e4a-3a4b-4828-8e33-8fd464f361cc",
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
            "19bd244c-f3fe-4568-94c3-a6e3d7288eb4" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
          }, {
            "e202eeb6-7b28-4ed5-bb58-97149107af12" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
          }, {
            "55e74e45-a94b-45ac-a9bb-ac209c947fcf" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
          }, {
            "8b151d68-1c61-4c79-a53d-58247c6134fd" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
          } ]
        } ],
        "RefObjectName" : "c9757646-3283-4e23-b37f-c8febb3c1772",
        "ObjectType" : 1,
        "LogicDeleteControlInfo" : {
          "EnableLogicDelete" : true,
          "LogicDeleteControlElementId" : "96a025e6-4b76-48a5-a342-f66ea6e72ed6"
        },
        "ColumnGenerateID" : {
          "ColumnParameters" : [ ],
          "ElementID" : "d846f3f1-fd94-4e99-b303-a36046256f97",
          "GenerateType" : "Guid"
        },
        "BelongModelID" : "0d510cb5-9418-4e81-affc-3724d576e7f5",
        "Keys" : [ {
          "RefDataModelName" : "",
          "SourceElement" : "fb039325-121f-4806-ae10-b679343a383f",
          "SourceElementDisplay" : "上级对象主键",
          "TargetElement" : "8f059724-d289-43c6-ae1c-6ea091bb1452",
          "TargetElementDisplay" : "主键"
        } ],
        "ParentObjectID" : "78d60464-c2f9-43bf-84e8-cff1094e5532"
      } ],
      "RefObjectName" : "312325a2-7b58-4ad1-bf49-f64e15737ba0",
      "LogicDeleteControlInfo" : {
        "EnableLogicDelete" : true,
        "LogicDeleteControlElementId" : "b5635085-a471-478d-8f2e-c005816aa4ab"
      },
      "ColumnGenerateID" : {
        "ColumnParameters" : [ ],
        "ElementID" : "8f059724-d289-43c6-ae1c-6ea091bb1452",
        "GenerateType" : "Guid"
      },
      "ContainConstraints" : [ {
        "ID" : "b73748f2-2333-474a-aa8f-82c021b36099",
        "Code" : "check",
        "Name" : "校验重复",
        "ConstraintMessage" : "相同的班组下小组名称不能重复！",
        "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSYMBZGL.DGMOMGLHQYSYMBZGL.Back.DGMOMGLHQYXZBZGL.DGMOMGLHQYXZBZGL.check",
        "ElementList" : [ {
          "ID" : "b28b353b-2bd3-40f2-8de2-23f5b68f228c",
          "LabelID" : "MomGroupName",
          "ChildAssociations" : [ ],
          "ColumnID" : "73c99ca0-d690-40d4-9d50-7a0523980545",
          "Code" : "MomGroupName",
          "Name" : "小组名称",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "0590f602-10a1-4c3e-a0c2-b2ab11b1f117",
          "LabelID" : "MomTeamGroupId",
          "ChildAssociations" : [ {
            "ID" : "a6dc6d33-4d87-474b-8c1e-3975f8a9b662",
            "RefElementCollection" : [ {
              "ID" : "7dacbfc0-1a7f-4e83-bf21-170c1072a806",
              "LabelID" : "MomTeamGroupId_ID",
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
              "ID" : "fdbe6a89-c40e-43dd-ae0f-a96a59f0e847",
              "LabelID" : "MomTeamGroupId_MomTeamName",
              "ChildAssociations" : [ ],
              "ColumnID" : "012f52ed-8296-437e-952d-f5442ce28c06",
              "Code" : "MomTeamName",
              "Name" : "班组名称",
              "MDataType" : "String",
              "Length" : 36,
              "IsRefElement" : true,
              "RefElementID" : "38fa15d5-aaa9-47cd-8efd-8909e1a6c74b",
              "EnableRtrim" : true
            }, {
              "ID" : "84ec559c-2be7-47a6-84ec-d1d2cc4d77a4",
              "LabelID" : "MomTeamGroupId_MomTeamCode",
              "ChildAssociations" : [ ],
              "ColumnID" : "8602f5d9-d197-45b8-b0d8-3ca926301064",
              "Code" : "MomTeamCode",
              "Name" : "班组编码",
              "MDataType" : "String",
              "Length" : 36,
              "IsRefElement" : true,
              "RefElementID" : "b1540c1e-15a2-4380-a19c-d0f578e42f93",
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
              "TargetElement" : "0590f602-10a1-4c3e-a0c2-b2ab11b1f117",
              "TargetElementDisplay" : "班组管理Id"
            } ],
            "ForeignKeyConstraintType" : 0,
            "DeleteRuleType" : 1,
            "AssoModelInfo" : {
              "MainObjCode" : "DGMOMGLHQYBZGL",
              "ModelConfigId" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSYMBZGL.DGMOMGLHQYSYMBZGL.Back.DGMOMGLHQYBZGL"
            }
          } ],
          "ColumnID" : "e28fccd0-9239-4081-ac1e-f41547283b5f",
          "Code" : "MomTeamGroupId",
          "Name" : "班组管理Id",
          "ObjectType" : "Association",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        } ]
      } ],
      "BelongModelID" : "0d510cb5-9418-4e81-affc-3724d576e7f5"
    },
    "Variables" : {
      "ID" : "8f6e748c-6790-4346-95a0-bc9b0df56234",
      "Code" : "DGMOMGLHQYXZBZGLVariable",
      "Name" : "班组小组管理变量",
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