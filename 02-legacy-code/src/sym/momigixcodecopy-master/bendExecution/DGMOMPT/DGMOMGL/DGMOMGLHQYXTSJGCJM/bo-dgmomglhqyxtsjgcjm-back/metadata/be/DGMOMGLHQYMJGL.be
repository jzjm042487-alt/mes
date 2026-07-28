{
  "Header" : {
    "Code" : "DGMOMGLHQYMJGL",
    "Type" : "GSPBusinessEntity",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYXTSJGCJM.DGMOMGLHQYXTSJGCJM.Back",
    "CertId" : null,
    "Name" : "101模具管理",
    "FileName" : "DGMOMGLHQYMJGL.be",
    "BizobjectID" : "2e2ccf34-0f08-1439-96bc-32e2296a3710",
    "Language" : null,
    "Extendable" : false,
    "ID" : "e21d9908-7749-4a0e-b377-c707f705ea3e",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "3522ea00-6791-46f3-8b84-149dc531fe0f",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYXTSJGCJM.DGMOMGLHQYXTSJGCJM.Back",
      "Code" : "DGMOMGLHQYMJGL.be",
      "Name" : "DGMOMGLHQYMJGL.be",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "2e2ccf34-0f08-1439-96bc-32e2296a3710"
    }
  } ],
  "Content" : {
    "ID" : "e21d9908-7749-4a0e-b377-c707f705ea3e",
    "Code" : "DGMOMGLHQYMJGL",
    "Name" : "101模具管理",
    "GeneratingAssembly" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYXTSJGCJM.DGMOMGLHQYXTSJGCJM.Back",
    "IsUseNamespaceConfig" : true,
    "VersionControlInfo" : {
      "VersionControlElementId" : "779618af-a5d4-44cb-b2e9-2bbc8e3e76cc"
    },
    "IsSimplifyGen" : true,
    "MainObject" : {
      "ID" : "88bdd143-f328-4dad-ad3f-2708beaa56c6",
      "Code" : "DGMOMGLHQYMJGL",
      "Name" : "101模具管理",
      "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYXTSJGCJM.DGMOMGLHQYXTSJGCJM.Back.DGMOMGLHQYMJGL.DGMOMGLHQYMJGL",
      "ContainElements" : [ {
        "ID" : "dbe5f565-b7e5-4acb-b8ea-c15f2567d583",
        "LabelID" : "ID",
        "ChildAssociations" : [ ],
        "ColumnID" : "71b53335-82e8-484d-9e2d-8becdf108e1d",
        "Code" : "ID",
        "Name" : "主键",
        "MDataType" : "String",
        "Length" : 36,
        "IsRequire" : true,
        "EnableRtrim" : true
      }, {
        "ID" : "779618af-a5d4-44cb-b2e9-2bbc8e3e76cc",
        "LabelID" : "Version",
        "ChildAssociations" : [ ],
        "ColumnID" : "90552892-7d09-48a2-8e51-25f6226237c5",
        "Code" : "Version",
        "Name" : "版本",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "0d5d7654-b31b-4c29-a231-06eb3780b733",
        "LabelID" : "MomTemplateName",
        "ChildAssociations" : [ ],
        "ColumnID" : "db6373be-4c17-47c2-a07b-698eef393523",
        "Code" : "MomTemplateName",
        "Name" : "名称",
        "MDataType" : "String",
        "Length" : 360,
        "EnableRtrim" : true
      }, {
        "ID" : "053ae61c-a0be-4e6d-9eb6-4ba5cca902c9",
        "LabelID" : "MomDrawingNumber",
        "ChildAssociations" : [ ],
        "ColumnID" : "24e9032b-739b-45af-aeed-d3786ba526c5",
        "Code" : "MomDrawingNumber",
        "Name" : "图号",
        "MDataType" : "String",
        "Length" : 360,
        "EnableRtrim" : true
      }, {
        "ID" : "fa93e00a-7221-47a4-9769-18e9719b512e",
        "LabelID" : "MomContent",
        "ChildAssociations" : [ ],
        "ColumnID" : "d4fdc8c3-6491-4c90-b6cf-16565962b5ca",
        "Code" : "MomContent",
        "Name" : "内容说明",
        "MDataType" : "String",
        "Length" : 3600,
        "EnableRtrim" : true
      }, {
        "ID" : "fb65938b-8abc-4728-aa12-c524f7ba2c18",
        "LabelID" : "MomDateInclusion",
        "ChildAssociations" : [ ],
        "ColumnID" : "ffab28ba-2726-4010-b6b6-ad6d5a77ceab",
        "Code" : "MomDateInclusion",
        "Name" : "收录日期",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "c4e723f6-bb4c-4723-b227-b9b0846c6090",
        "LabelID" : "MomCombinedEquipment",
        "ChildAssociations" : [ ],
        "ColumnID" : "514f9998-3399-4dca-b808-f667b32752b4",
        "Code" : "MomCombinedEquipment",
        "Name" : "联用设备",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYXTSJGCJM.DGMOMGLHQYXTSJGCJM.Back.DGMOMGLHQYMJGL.DGMOMGLHQYMJGL.MomCombinedEquipment.0",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "0",
          "Value" : "0",
          "Name" : "长管一线"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYXTSJGCJM.DGMOMGLHQYXTSJGCJM.Back.DGMOMGLHQYMJGL.DGMOMGLHQYMJGL.MomCombinedEquipment.1",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "1",
          "Value" : "1",
          "Name" : "长管二线"
        } ]
      }, {
        "ID" : "588f6939-cfab-4f3c-8ef5-3b0369b06e10",
        "LabelID" : "MomDataState",
        "ChildAssociations" : [ ],
        "ColumnID" : "d46e8e50-bfad-4464-bc73-74340d959011",
        "Code" : "MomDataState",
        "Name" : "数据状态(0:有效，1:无效)",
        "MDataType" : "Boolean",
        "Length" : 1,
        "EnableRtrim" : true
      } ],
      "RefObjectName" : "2f03e8de-ac52-4e3b-a63c-c6017e5a1847",
      "LogicDeleteControlInfo" : {
        "EnableLogicDelete" : true,
        "LogicDeleteControlElementId" : "588f6939-cfab-4f3c-8ef5-3b0369b06e10"
      },
      "ColumnGenerateID" : {
        "ColumnParameters" : [ ],
        "ElementID" : "dbe5f565-b7e5-4acb-b8ea-c15f2567d583",
        "GenerateType" : "Guid"
      },
      "ContainConstraints" : [ {
        "ID" : "360ea082-18c4-4493-9d19-bb53963169c9",
        "Code" : "DrawingNumber",
        "Name" : "图号",
        "ConstraintMessage" : "图号不能重复!",
        "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYXTSJGCJM.DGMOMGLHQYXTSJGCJM.Back.DGMOMGLHQYMJGL.DGMOMGLHQYMJGL.DrawingNumber",
        "ElementList" : [ {
          "ID" : "053ae61c-a0be-4e6d-9eb6-4ba5cca902c9",
          "LabelID" : "MomDrawingNumber",
          "ChildAssociations" : [ ],
          "ColumnID" : "24e9032b-739b-45af-aeed-d3786ba526c5",
          "Code" : "MomDrawingNumber",
          "Name" : "图号",
          "MDataType" : "String",
          "Length" : 360,
          "EnableRtrim" : true
        } ]
      } ],
      "BelongModelID" : "e21d9908-7749-4a0e-b377-c707f705ea3e"
    },
    "Variables" : {
      "ID" : "09dbe15a-57d5-46e0-9f20-c77b81bc45fa",
      "Code" : "DGMOMGLHQYMJGLVariable",
      "Name" : "101模具管理变量",
      "I18nResourceInfoPrefix" : ""
    },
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