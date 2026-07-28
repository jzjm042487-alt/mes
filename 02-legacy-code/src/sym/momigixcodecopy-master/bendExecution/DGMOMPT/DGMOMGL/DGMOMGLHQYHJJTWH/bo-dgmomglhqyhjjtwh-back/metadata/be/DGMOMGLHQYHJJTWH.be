{
  "Header" : {
    "Code" : "DGMOMGLHQYHJJTWH",
    "Type" : "GSPBusinessEntity",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJJTWH.DGMOMGLHQYHJJTWH.Back",
    "CertId" : null,
    "Name" : "焊接简图维护",
    "FileName" : "DGMOMGLHQYHJJTWH.be",
    "BizobjectID" : "fd347d3a-a2c3-70ec-bfee-ee052dfa8132",
    "Language" : null,
    "Extendable" : false,
    "ID" : "f3a06f74-b1c4-4759-b00b-383091720b2b",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "ce853b6d-2d71-4df9-8eb6-b1c29ce65d8c",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJJTWH.DGMOMGLHQYHJJTWH.Back",
      "Code" : "DGMOMGLHQYHJJTWH.be",
      "Name" : "DGMOMGLHQYHJJTWH.be",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "fd347d3a-a2c3-70ec-bfee-ee052dfa8132"
    }
  } ],
  "Content" : {
    "ID" : "f3a06f74-b1c4-4759-b00b-383091720b2b",
    "Code" : "DGMOMGLHQYHJJTWH",
    "Name" : "焊接简图维护",
    "GeneratingAssembly" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJJTWH.DGMOMGLHQYHJJTWH.Back",
    "IsUseNamespaceConfig" : true,
    "VersionControlInfo" : {
      "VersionControlElementId" : "82027020-7b00-4007-96d2-a3fca27ac8cb"
    },
    "IsSimplifyGen" : true,
    "MainObject" : {
      "ID" : "47219f1a-5b8a-4903-8fa3-d93dbab1bd58",
      "Code" : "DGMOMGLHQYHJJTWH",
      "Name" : "焊接简图维护",
      "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJJTWH.DGMOMGLHQYHJJTWH.Back.DGMOMGLHQYHJJTWH.DGMOMGLHQYHJJTWH",
      "ContainElements" : [ {
        "ID" : "5ed79522-fc08-4023-9607-d265044b3608",
        "LabelID" : "ID",
        "ChildAssociations" : [ ],
        "ColumnID" : "eb86a105-89c6-4e7b-94aa-13d18b8dfe39",
        "Code" : "ID",
        "Name" : "主键",
        "MDataType" : "String",
        "Length" : 36,
        "IsRequire" : true,
        "EnableRtrim" : true
      }, {
        "ID" : "82027020-7b00-4007-96d2-a3fca27ac8cb",
        "LabelID" : "Version",
        "ChildAssociations" : [ ],
        "ColumnID" : "cc04753a-64f3-4721-8e71-73c6e88813c3",
        "Code" : "Version",
        "Name" : "版本",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "2684b727-1b55-4152-a1d7-0f9a574259f1",
        "LabelID" : "MomDiagram",
        "ChildAssociations" : [ ],
        "ColumnID" : "3811e709-12ab-4895-ad31-80a9ec2e0cc2",
        "Code" : "MomDiagram",
        "Name" : "简图编号",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "bffa1ed1-b922-4622-8408-412e09025ab1",
        "LabelID" : "MomPipelength",
        "ChildAssociations" : [ ],
        "ColumnID" : "dd2e8ed7-b3d5-4aec-981c-7746878de216",
        "Code" : "MomPipelength",
        "Name" : "管子长度",
        "MDataType" : "Decimal",
        "Length" : 18,
        "Precision" : 2,
        "EnableRtrim" : true
      }, {
        "ID" : "658b78d1-e690-4fb8-a58d-18ccf1bac121",
        "LabelID" : "MomGasCutting",
        "ChildAssociations" : [ ],
        "ColumnID" : "d42df9e4-a080-413d-bf5b-173682417e3e",
        "Code" : "MomGasCutting",
        "Name" : "气割形式",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "0a35aff2-ea4e-47a7-b515-67e0bd910c02",
        "LabelID" : "MomWeldPos1",
        "ChildAssociations" : [ ],
        "ColumnID" : "1198eb31-699d-451e-aea2-44419c275236",
        "Code" : "MomWeldPos1",
        "Name" : "焊接位置1",
        "MDataType" : "Decimal",
        "Length" : 18,
        "Precision" : 2,
        "EnableRtrim" : true
      }, {
        "ID" : "b8871328-f82a-40ff-9403-82036549aef1",
        "LabelID" : "MomPitch",
        "ChildAssociations" : [ ],
        "ColumnID" : "7edfac3b-36fd-4b04-a4e8-942288f90c28",
        "Code" : "MomPitch",
        "Name" : "节距",
        "MDataType" : "Decimal",
        "Length" : 18,
        "Precision" : 2,
        "EnableRtrim" : true
      }, {
        "ID" : "24fffe22-3937-4634-99e9-476e931c5e88",
        "LabelID" : "MomSlope",
        "ChildAssociations" : [ ],
        "ColumnID" : "e403ab72-9e79-4fab-877c-406d0bf115a4",
        "Code" : "MomSlope",
        "Name" : "斜率",
        "MDataType" : "Decimal",
        "Length" : 18,
        "Precision" : 2,
        "EnableRtrim" : true
      }, {
        "ID" : "b9b747fc-77fd-4f38-b95d-663a9421c2a9",
        "LabelID" : "MomCreateEdit",
        "ChildAssociations" : [ ],
        "ColumnID" : "1d173daf-2a79-4815-af36-929af2ba96b0",
        "Code" : "MomCreateEdit",
        "Name" : "数据新增和更新的人和时间",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "bdcc09ee-1c1a-42d2-999e-572ee9f911d5",
        "LabelID" : "MomlsAbandon",
        "ChildAssociations" : [ ],
        "ColumnID" : "b1c8721f-8b19-4231-8527-3966cec5db3f",
        "Code" : "MomlsAbandon",
        "Name" : "是否弃用(0:否，1: 是)",
        "MDataType" : "Boolean",
        "Length" : 1,
        "EnableRtrim" : true
      }, {
        "ID" : "ffe3e6e1-b81b-4c80-9865-59bdd1fc4f91",
        "LabelID" : "MomDataState",
        "ChildAssociations" : [ ],
        "ColumnID" : "263574b6-4329-4473-b8f1-cc4109efd1ba",
        "Code" : "MomDataState",
        "Name" : "数据状态(0:有效，1:无效)",
        "MDataType" : "Boolean",
        "Length" : 1,
        "EnableRtrim" : true
      }, {
        "ID" : "c730b9fe-c595-4564-aec0-4144cf113995",
        "LabelID" : "MomWeldPos2",
        "ChildAssociations" : [ ],
        "ColumnID" : "5e373443-d833-4ab6-839f-af7b3379e884",
        "Code" : "MomWeldPos2",
        "Name" : "焊接位置2",
        "MDataType" : "Decimal",
        "Length" : 18,
        "Precision" : 2,
        "EnableRtrim" : true
      }, {
        "ID" : "ae3bbe31-f2dd-48f7-9693-9af8094b9e85",
        "LabelID" : "MomFlatSteelOrientation",
        "ChildAssociations" : [ ],
        "ColumnID" : "ffc98f8e-b037-4cc1-a4f5-c431c09eb2a8",
        "Code" : "MomFlatSteelOrientation",
        "Name" : "扁钢方位",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJJTWH.DGMOMGLHQYHJJTWH.Back.DGMOMGLHQYHJJTWH.DGMOMGLHQYHJJTWH.MomFlatSteelOrientation.SX",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "Name" : "上下",
          "StringIndex" : "0",
          "Value" : "SX"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJJTWH.DGMOMGLHQYHJJTWH.Back.DGMOMGLHQYHJJTWH.DGMOMGLHQYHJJTWH.MomFlatSteelOrientation.ZY",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "Name" : "左右",
          "StringIndex" : "1",
          "Value" : "ZY"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJJTWH.DGMOMGLHQYHJJTWH.Back.DGMOMGLHQYHJJTWH.DGMOMGLHQYHJJTWH.MomFlatSteelOrientation.XS",
          "Index" : 2,
          "IsDefaultEnum" : false,
          "Name" : "下上",
          "StringIndex" : "3",
          "Value" : "XS"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJJTWH.DGMOMGLHQYHJJTWH.Back.DGMOMGLHQYHJJTWH.DGMOMGLHQYHJJTWH.MomFlatSteelOrientation.YZ",
          "Index" : 3,
          "IsDefaultEnum" : false,
          "Name" : "右左",
          "StringIndex" : "4",
          "Value" : "YZ"
        } ]
      }, {
        "ID" : "eb294ac1-a25b-40be-b53d-35c18c1a1b28",
        "LabelID" : "MomFlatSteelPost1",
        "ChildAssociations" : [ ],
        "ColumnID" : "f4cb7d5b-9dd8-47bf-b5ee-d139689233e1",
        "Code" : "MomFlatSteelPost1",
        "Name" : "扁钢位置一",
        "MDataType" : "Decimal",
        "Length" : 18,
        "Precision" : 2,
        "EnableRtrim" : true
      }, {
        "ID" : "d90ce43a-385e-4537-8a30-24be275edb1b",
        "LabelID" : "MomFlatSteelPost2",
        "ChildAssociations" : [ ],
        "ColumnID" : "ebbeab0c-327d-4483-8883-aab8cfff7607",
        "Code" : "MomFlatSteelPost2",
        "Name" : "扁钢位置二",
        "MDataType" : "Decimal",
        "Length" : 18,
        "Precision" : 2,
        "EnableRtrim" : true
      }, {
        "ID" : "ec3e8fcf-1a4c-4547-a50f-6435f048ff5f",
        "LabelID" : "MomISendVal",
        "ChildAssociations" : [ ],
        "ColumnID" : "2295c9c6-5f46-4571-8b7e-d847784582ee",
        "Code" : "MomISendVal",
        "Name" : "是否传值",
        "MDataType" : "Boolean",
        "Length" : 1,
        "EnableRtrim" : true
      }, {
        "ID" : "f6e0adb3-d030-47ef-87b3-b9a04cbeb891",
        "LabelID" : "MomDrawType",
        "ChildAssociations" : [ ],
        "ColumnID" : "8bec5623-0d09-4a46-83e5-599e94cb49d7",
        "Code" : "MomDrawType",
        "Name" : "简图类型",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJJTWH.DGMOMGLHQYHJJTWH.Back.DGMOMGLHQYHJJTWH.DGMOMGLHQYHJJTWH.MomDrawType.0",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "Name" : "矩形简图",
          "StringIndex" : "0",
          "Value" : "0"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJJTWH.DGMOMGLHQYHJJTWH.Back.DGMOMGLHQYHJJTWH.DGMOMGLHQYHJJTWH.MomDrawType.1",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "Name" : "斜率简图",
          "StringIndex" : "1",
          "Value" : "1"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJJTWH.DGMOMGLHQYHJJTWH.Back.DGMOMGLHQYHJJTWH.DGMOMGLHQYHJJTWH.MomDrawType.2",
          "Index" : 2,
          "IsDefaultEnum" : false,
          "Name" : "简图3",
          "StringIndex" : "2",
          "Value" : "2"
        } ]
      }, {
        "ID" : "54b8775c-ecc8-4434-8546-a751d0a5d0a0",
        "LabelID" : "MomSelDraw",
        "ChildAssociations" : [ ],
        "ColumnID" : "6efa9680-b3d5-4a9b-8b30-d79119f0c920",
        "Code" : "MomSelDraw",
        "Name" : "选择简图",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "de1aca22-d901-407d-bc50-71e209cf111e",
        "LabelID" : "MomDrawNoView",
        "ChildAssociations" : [ ],
        "ColumnID" : "3e482929-5e72-4fe9-9753-ebdd16a19b24",
        "Code" : "MomDrawNoView",
        "Name" : "简图id",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      } ],
      "RefObjectName" : "d845a2a0-b706-40e2-9031-a2ae8f66da49",
      "LogicDeleteControlInfo" : {
        "EnableLogicDelete" : true,
        "LogicDeleteControlElementId" : "ffe3e6e1-b81b-4c80-9865-59bdd1fc4f91"
      },
      "ColumnGenerateID" : {
        "ColumnParameters" : [ ],
        "ElementID" : "5ed79522-fc08-4023-9607-d265044b3608",
        "GenerateType" : "Guid"
      },
      "ContainConstraints" : [ {
        "ID" : "300d3a06-801f-4daf-b99d-a3aab4a1a496",
        "Code" : "jtbhwh",
        "Name" : "简图编号",
        "ConstraintMessage" : "简图编号不能重复!",
        "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJJTWH.DGMOMGLHQYHJJTWH.Back.DGMOMGLHQYHJJTWH.DGMOMGLHQYHJJTWH.jtbhwh",
        "ElementList" : [ {
          "ID" : "2684b727-1b55-4152-a1d7-0f9a574259f1",
          "LabelID" : "MomDiagram",
          "ChildAssociations" : [ ],
          "ColumnID" : "3811e709-12ab-4895-ad31-80a9ec2e0cc2",
          "Code" : "MomDiagram",
          "Name" : "简图编号",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        } ]
      } ],
      "BelongModelID" : "f3a06f74-b1c4-4759-b00b-383091720b2b"
    },
    "Variables" : {
      "ID" : "22efa0f4-f68f-4792-92af-a4a3396d09c5",
      "Code" : "DGMOMGLHQYHJJTWHVariable",
      "Name" : "焊接简图维护变量",
      "I18nResourceInfoPrefix" : ""
    },
    "ComponentAssemblyName" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJJTWH.DGMOMGLHQYHJJTWH.Back"
  },
  "ExtendRule" : null,
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYHJJTWH/bo-dgmomglhqyhjjtwh-back/metadata/be",
  "ExtendProperty" : "{\"enableEntryBills\":false}",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}