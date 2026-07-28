{
  "Header" : {
    "Code" : "AboutUsers",
    "Type" : "GSPBusinessEntity",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSYMBZGL.DGMOMGLHQYSYMBZGL.Back",
    "CertId" : null,
    "Name" : "关联用户",
    "FileName" : "AboutUsers.be",
    "BizobjectID" : "48ad40ac-bad5-bfdc-b9aa-a8bc0864dc39",
    "Language" : null,
    "Extendable" : false,
    "NameLanguage" : null,
    "ID" : "c39eb39c-dc79-42d2-b3cc-517d228897f4",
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
      "ID" : "6336e970-e17c-4503-8d2b-731a099bed26",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSYMBZGL.DGMOMGLHQYSYMBZGL.Back",
      "Code" : "AboutUsers.be",
      "Name" : "AboutUsers.be",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "48ad40ac-bad5-bfdc-b9aa-a8bc0864dc39"
    }
  } ],
  "Content" : {
    "ID" : "c39eb39c-dc79-42d2-b3cc-517d228897f4",
    "Code" : "AboutUsers",
    "Name" : "关联用户",
    "GeneratingAssembly" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSYMBZGL.DGMOMGLHQYSYMBZGL.Back",
    "JavaGeneratingAssembly" : "com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysymbzgl.dgmomglhqysymbzgl.back",
    "IsUseNamespaceConfig" : true,
    "IsSimplifyGen" : true,
    "MainObject" : {
      "ID" : "1df055e9-d324-4fb3-b766-1e2c4a6a7764",
      "Code" : "AboutUsers",
      "Name" : "关联用户",
      "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSYMBZGL.DGMOMGLHQYSYMBZGL.Back.AboutUsers.AboutUsers",
      "ContainElements" : [ {
        "ID" : "a32fd0a3-9047-4d28-8234-411fb5d1aecb",
        "LabelID" : "ID",
        "ChildAssociations" : [ ],
        "ColumnID" : "6e21ddb7-282e-4c19-8b89-75d690eb370a",
        "Code" : "ID",
        "Name" : "ID",
        "MDataType" : "String",
        "Length" : 36,
        "IsRequire" : true,
        "EnableRtrim" : true
      }, {
        "ID" : "c3f70580-b035-40d7-ac13-7da4b7d1ba28",
        "LabelID" : "ParentID",
        "ChildAssociations" : [ ],
        "ColumnID" : "477d55d0-1dbd-49d3-9853-c1b6f7d799e3",
        "Code" : "ParentID",
        "Name" : "上级对象主键",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "45c4013b-ace0-4523-95d5-4b2e4d51df6a",
        "LabelID" : "MomUserCode",
        "ChildAssociations" : [ ],
        "ColumnID" : "eaf0494b-0cd6-4b3c-9e67-7666c01192a0",
        "Code" : "MomUserCode",
        "Name" : "用户编码",
        "MDataType" : "String",
        "Length" : 100,
        "EnableRtrim" : true
      }, {
        "ID" : "29330ac7-fdd1-498d-b0f3-95cd5e6bcb2c",
        "LabelID" : "MomUserName",
        "ChildAssociations" : [ ],
        "ColumnID" : "639941e7-7345-42e8-be66-046b628c34ae",
        "Code" : "MomUserName",
        "Name" : "用户名称",
        "MDataType" : "String",
        "Length" : 100,
        "EnableRtrim" : true
      }, {
        "ID" : "32aeaa62-8e66-4ef2-a5ea-5c3429f0097a",
        "LabelID" : "MomPostName",
        "ChildAssociations" : [ ],
        "ColumnID" : "71ea04f5-7790-497d-85b3-cdcd24bf3310",
        "Code" : "MomPostName",
        "Name" : "岗位名称",
        "MDataType" : "String",
        "Length" : 500,
        "EnableRtrim" : true
      }, {
        "ID" : "d1676470-1925-4cf5-8ee6-18431dd4d645",
        "LabelID" : "MomBy1",
        "ChildAssociations" : [ ],
        "ColumnID" : "3b8c866e-d3f7-4ffe-a18b-9ad56dfce2f7",
        "Code" : "MomBy1",
        "Name" : "备用字段1",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "39e557c6-9918-45ad-9d65-938e1e663bb6",
        "LabelID" : "MomBy2",
        "ChildAssociations" : [ ],
        "ColumnID" : "05787475-7947-4268-911a-623d67d57c34",
        "Code" : "MomBy2",
        "Name" : "备用字段2",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "c28176ad-e0b9-41ae-9e00-f65c9f0d4006",
        "LabelID" : "MomBy3",
        "ChildAssociations" : [ ],
        "ColumnID" : "cb732bff-f2ca-4669-9713-4ab1686dae89",
        "Code" : "MomBy3",
        "Name" : "备用字段3",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "03f92331-c18b-4a13-b15e-23f5d1fd4ec8",
        "LabelID" : "MomBy4",
        "ChildAssociations" : [ ],
        "ColumnID" : "3f0fc226-d8a8-4f8e-824f-951d81c9eea6",
        "Code" : "MomBy4",
        "Name" : "备用字段4",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "58a8ebd0-552a-41da-bbb9-65ab03679c75",
        "LabelID" : "MomBy5",
        "ChildAssociations" : [ ],
        "ColumnID" : "40855a4a-18dc-4bf7-b0f0-7084830a8d90",
        "Code" : "MomBy5",
        "Name" : "备用字段5",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "ea4f1b09-0e2f-4911-9c4c-a481d5738340",
        "LabelID" : "MomBy6",
        "ChildAssociations" : [ ],
        "ColumnID" : "981eba06-423a-450c-9e7f-2250aaa341f3",
        "Code" : "MomBy6",
        "Name" : "备用字段6",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "705f3dd6-b565-456a-8796-ba31fe3b2c4d",
        "LabelID" : "MomBy7",
        "ChildAssociations" : [ ],
        "ColumnID" : "b5a8b830-f66b-4af5-bff1-e2b1d85e7cfa",
        "Code" : "MomBy7",
        "Name" : "备用字段7",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "d7927b4c-12b5-4992-b1a7-0f46cb538a5c",
        "LabelID" : "MomBy8",
        "ChildAssociations" : [ ],
        "ColumnID" : "8e42b7eb-38c1-4d74-a464-16f49e6b7e97",
        "Code" : "MomBy8",
        "Name" : "备用字段8",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "26c18cf5-5f82-4949-87dc-9296df6313f8",
        "LabelID" : "MomBy9",
        "ChildAssociations" : [ ],
        "ColumnID" : "4b769e0b-ce15-41a4-8725-a36d49de1ac3",
        "Code" : "MomBy9",
        "Name" : "备用字段9",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "2138cca7-345a-42cf-992d-161498869340",
        "LabelID" : "MomBy10",
        "ChildAssociations" : [ ],
        "ColumnID" : "ec1cf503-e9fe-41a4-96a2-c946ccc772ad",
        "Code" : "MomBy10",
        "Name" : "备用字段10",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "38d53d72-cd5b-44e0-ad87-ed0420681d8d",
        "LabelID" : "MomCreateEdit_CreatedBy",
        "ChildAssociations" : [ ],
        "ColumnID" : "e48e8666-c6a2-4a0d-a222-1b5a14bd1b86",
        "Code" : "MomCreateEdit_CreatedBy",
        "Name" : "创建人",
        "MDataType" : "String",
        "Length" : 256,
        "EnableRtrim" : true
      }, {
        "ID" : "049c9a5e-7283-4f2b-891f-484c5a2b912b",
        "LabelID" : "MomCreateEdit_CreatedOn",
        "ChildAssociations" : [ ],
        "ColumnID" : "270ec362-4707-42af-b3b1-a485bbf1bf6a",
        "Code" : "MomCreateEdit_CreatedOn",
        "Name" : "创建时间",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "0da63b0a-a9fc-4b86-8139-d74cc7141540",
        "LabelID" : "MomCreateEdit_LastChangedBy",
        "ChildAssociations" : [ ],
        "ColumnID" : "17bc8311-fed5-4b4c-98a4-9277f0ad737c",
        "Code" : "MomCreateEdit_LastChangedBy",
        "Name" : "最后修改人",
        "MDataType" : "String",
        "Length" : 256,
        "EnableRtrim" : true
      }, {
        "ID" : "5a5a737a-c8e8-46b3-8e23-48cff4e06129",
        "LabelID" : "MomCreateEdit_LastChangedOn",
        "ChildAssociations" : [ ],
        "ColumnID" : "8494bed4-3c9b-4c07-8008-a9cd9f1040eb",
        "Code" : "MomCreateEdit_LastChangedOn",
        "Name" : "最后修改时间",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "009ab386-94d7-43c7-baed-1b999c2c88c6",
        "LabelID" : "MomlsAbandon",
        "ChildAssociations" : [ ],
        "ColumnID" : "aea5b5c8-5e55-4e50-b4bc-d5759a23d872",
        "Code" : "MomlsAbandon",
        "Name" : "是否弃用(0:否，1: 是)",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "b0014e40-ac1b-46d4-ab5b-8ed0b23be133",
        "LabelID" : "MomDataState",
        "ChildAssociations" : [ ],
        "ColumnID" : "83471bd9-fc46-46ea-aa63-29911fa0114a",
        "Code" : "MomDataState",
        "Name" : "数据状态(0:有效，1:无效)",
        "MDataType" : "Boolean",
        "Length" : 1,
        "EnableRtrim" : true
      }, {
        "ID" : "a391167f-301a-4bd6-848a-51912848759a",
        "LabelID" : "MomEmployeeID",
        "ChildAssociations" : [ {
          "ID" : "85a68c28-3dcc-4cba-b66c-a42b09328f9a",
          "RefElementCollection" : [ {
            "ID" : "949ed19b-4421-420f-a400-b3956b8c7c72",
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
            "ID" : "4eea1d2d-b99d-4f89-8013-10fb8c1c64b5",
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
          }, {
            "ID" : "a7a06317-2299-4a75-a495-408557f26a5d",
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
            "TargetElement" : "a391167f-301a-4bd6-848a-51912848759a",
            "TargetElementDisplay" : "用户表id"
          } ],
          "ForeignKeyConstraintType" : 0,
          "DeleteRuleType" : 1,
          "AssoModelInfo" : {
            "MainObjCode" : "GspUser",
            "ModelConfigId" : "GspUser"
          }
        } ],
        "ColumnID" : "2fc9e66b-e800-414c-a2d8-f53e30c95ce2",
        "Code" : "MomEmployeeID",
        "Name" : "用户表id",
        "ObjectType" : "Association",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "16d41c1f-84b4-44fa-a11f-498fb79025f1",
        "LabelID" : "MomIsTeamLeader",
        "ChildAssociations" : [ ],
        "ColumnID" : "f3bc00cb-aeda-4815-8c7b-bbbe7e6e2628",
        "Code" : "MomIsTeamLeader",
        "Name" : "是否班组长",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSYMBZGL.DGMOMGLHQYSYMBZGL.Back.AboutUsers.AboutUsers.MomIsTeamLeader.0",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "0",
          "Value" : "0",
          "Name" : "否"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSYMBZGL.DGMOMGLHQYSYMBZGL.Back.AboutUsers.AboutUsers.MomIsTeamLeader.1",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "1",
          "Value" : "1",
          "Name" : "是"
        } ]
      }, {
        "ID" : "7efcbdea-8279-48d5-b164-a171966b3938",
        "LabelID" : "MomIsForman",
        "ChildAssociations" : [ ],
        "ColumnID" : "f9d65cbb-eb15-4ffc-9fad-5bd6efe1679c",
        "Code" : "MomIsForman",
        "Name" : "是否作业长",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSYMBZGL.DGMOMGLHQYSYMBZGL.Back.AboutUsers.AboutUsers.MomIsForman.0",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "0",
          "Value" : "0",
          "Name" : "否"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSYMBZGL.DGMOMGLHQYSYMBZGL.Back.AboutUsers.AboutUsers.MomIsForman.1",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "1",
          "Value" : "1",
          "Name" : "是"
        } ]
      } ],
      "RefObjectName" : "d03b49ca-27c2-4331-b5e1-4aa75f629890",
      "LogicDeleteControlInfo" : {
        "EnableLogicDelete" : true,
        "LogicDeleteControlElementId" : "b0014e40-ac1b-46d4-ab5b-8ed0b23be133"
      },
      "ColumnGenerateID" : {
        "ColumnParameters" : [ ],
        "ElementID" : "a32fd0a3-9047-4d28-8234-411fb5d1aecb",
        "GenerateType" : ""
      },
      "BelongModelID" : "c39eb39c-dc79-42d2-b3cc-517d228897f4"
    },
    "Variables" : {
      "ID" : "1ff2b7df-a744-4367-a39c-8d9d165180e0",
      "Code" : "AboutUsersVariable",
      "Name" : "关联用户变量",
      "I18nResourceInfoPrefix" : ""
    },
    "ComponentAssemblyName" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSYMBZGL.DGMOMGLHQYSYMBZGL.Back"
  },
  "ExtendRule" : null,
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYSYMBZGL/bo-dgmomglhqysymbzgl-back/metadata/be",
  "ExtendProperty" : "",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}