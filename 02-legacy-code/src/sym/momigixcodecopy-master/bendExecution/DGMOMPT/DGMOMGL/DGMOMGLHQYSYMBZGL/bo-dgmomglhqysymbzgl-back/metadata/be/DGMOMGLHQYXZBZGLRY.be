{
  "Header" : {
    "Code" : "DGMOMGLHQYXZBZGLRY",
    "Type" : "GSPBusinessEntity",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSYMBZGL.DGMOMGLHQYSYMBZGL.Back",
    "CertId" : null,
    "Name" : "班组小组管理人员",
    "FileName" : "DGMOMGLHQYXZBZGLRY.be",
    "BizobjectID" : "48ad40ac-bad5-bfdc-b9aa-a8bc0864dc39",
    "Language" : null,
    "Extendable" : false,
    "ID" : "b13d293a-d9b9-40f5-bc8c-97bed8ca3e20",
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
      "ID" : "2002dd00-353c-4b1c-809f-8e2b469b3bdf",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSYMBZGL.DGMOMGLHQYSYMBZGL.Back",
      "Code" : "DGMOMGLHQYXZBZGLRY.be",
      "Name" : "DGMOMGLHQYXZBZGLRY.be",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "48ad40ac-bad5-bfdc-b9aa-a8bc0864dc39"
    }
  } ],
  "Content" : {
    "ID" : "b13d293a-d9b9-40f5-bc8c-97bed8ca3e20",
    "Code" : "DGMOMGLHQYXZBZGLRY",
    "Name" : "班组小组管理人员",
    "GeneratingAssembly" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSYMBZGL.DGMOMGLHQYSYMBZGL.Back",
    "IsUseNamespaceConfig" : true,
    "IsSimplifyGen" : true,
    "MainObject" : {
      "ID" : "606ea2d3-bdfe-486e-919f-b9032d7245f5",
      "Code" : "DGMOMGLHQYXZBZGLRY",
      "Name" : "班组小组管理人员",
      "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSYMBZGL.DGMOMGLHQYSYMBZGL.Back.DGMOMGLHQYXZBZGLRY.DGMOMGLHQYXZBZGLRY",
      "ContainElements" : [ {
        "ID" : "9890839f-1be1-4ce2-af5c-71fe18da9828",
        "LabelID" : "ID",
        "ChildAssociations" : [ ],
        "ColumnID" : "044e9b63-8ea8-4a09-b51b-c0a1b0eb9b0e",
        "Code" : "ID",
        "Name" : "ID",
        "MDataType" : "String",
        "Length" : 36,
        "IsRequire" : true,
        "EnableRtrim" : true
      }, {
        "ID" : "92bb03f5-9a61-4ae8-b46e-5fbfc419cf3a",
        "LabelID" : "ParentID",
        "ChildAssociations" : [ ],
        "ColumnID" : "a718f8c2-4111-47f9-8659-7076575669da",
        "Code" : "ParentID",
        "Name" : "上级对象主键",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "42b2dfd5-0366-47d0-b3ea-9a3aaf59b15f",
        "LabelID" : "MomEmployeeId",
        "ChildAssociations" : [ {
          "ID" : "b68aedde-999d-4e5f-9fbf-a0a3691a4c54",
          "RefElementCollection" : [ {
            "ID" : "e6820238-bbd8-4217-b4de-7edaa07d750f",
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
            "ID" : "91939db6-0dd6-4613-8b49-f2bf8454aca4",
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
          }, {
            "ID" : "ca8d35b8-3f45-450e-b4b8-36c1e0667445",
            "LabelID" : "MomEmployeeId_Code",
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
            "TargetElement" : "42b2dfd5-0366-47d0-b3ea-9a3aaf59b15f",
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
        "ID" : "5d0d6f3a-3d0f-40a7-8c9b-0fa9bc26dea5",
        "LabelID" : "MomPosition",
        "ChildAssociations" : [ ],
        "ColumnID" : "6dd0e938-139e-46d8-bba8-908d2fe52f51",
        "Code" : "MomPosition",
        "Name" : "用户岗位",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "7c6609b3-427a-4fb6-a761-fe78d82b4826",
        "LabelID" : "MomDataState",
        "ChildAssociations" : [ ],
        "ColumnID" : "22f6ee7f-0374-4752-80c0-a8ff235e8245",
        "Code" : "MomDataState",
        "Name" : "数据状态(0:有效，1:无效)",
        "MDataType" : "Boolean",
        "Length" : 1,
        "EnableRtrim" : true
      }, {
        "ID" : "5ebd561a-5790-4cf0-bebb-efa4f58e8b39",
        "LabelID" : "MomCreateEdit_CreatedBy",
        "ChildAssociations" : [ ],
        "ColumnID" : "4ae2604f-d9ee-488f-bc67-8c0c426bad2c",
        "Code" : "MomCreateEdit_CreatedBy",
        "Name" : "创建人",
        "MDataType" : "String",
        "Length" : 256,
        "EnableRtrim" : true
      }, {
        "ID" : "2a1da45e-2d90-413d-90f8-f9ee10ad81cd",
        "LabelID" : "MomCreateEdit_CreatedOn",
        "ChildAssociations" : [ ],
        "ColumnID" : "8cf58a79-456b-425e-a0be-d02e891696e3",
        "Code" : "MomCreateEdit_CreatedOn",
        "Name" : "创建时间",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "f402e2af-0b7b-4e3a-ba7d-d2d681e6f28e",
        "LabelID" : "MomCreateEdit_LastChangedBy",
        "ChildAssociations" : [ ],
        "ColumnID" : "2078a467-8d30-4a16-be0d-89e60f469a4e",
        "Code" : "MomCreateEdit_LastChangedBy",
        "Name" : "最后修改人",
        "MDataType" : "String",
        "Length" : 256,
        "EnableRtrim" : true
      }, {
        "ID" : "046bc921-a169-445f-982d-7023a85290b0",
        "LabelID" : "MomCreateEdit_LastChangedOn",
        "ChildAssociations" : [ ],
        "ColumnID" : "4fa39e4a-3a4b-4828-8e33-8fd464f361cc",
        "Code" : "MomCreateEdit_LastChangedOn",
        "Name" : "最后修改时间",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      } ],
      "RefObjectName" : "c9757646-3283-4e23-b37f-c8febb3c1772",
      "LogicDeleteControlInfo" : {
        "EnableLogicDelete" : true,
        "LogicDeleteControlElementId" : "7c6609b3-427a-4fb6-a761-fe78d82b4826"
      },
      "ColumnGenerateID" : {
        "ColumnParameters" : [ ],
        "ElementID" : "9890839f-1be1-4ce2-af5c-71fe18da9828",
        "GenerateType" : ""
      },
      "BelongModelID" : "b13d293a-d9b9-40f5-bc8c-97bed8ca3e20"
    },
    "Variables" : {
      "ID" : "6ff01c9b-6897-49d1-96b3-da51b3f5f3af",
      "Code" : "DGMOMGLHQYXZBZGLRYVariable",
      "Name" : "班组小组管理人员变量",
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