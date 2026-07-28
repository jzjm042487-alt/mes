{
  "Header" : {
    "Code" : "DGMOMGLBJPCGLCZ",
    "Type" : "GSPBusinessEntity",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLBJPCGLCZ.DGMOMGLBJPCGLCZ.Back",
    "CertId" : null,
    "Name" : "部件APS排产",
    "FileName" : "DGMOMGLBJPCGLCZ.be",
    "BizobjectID" : "8e43bf12-83f5-f1c9-b534-c9407e2847bc",
    "Language" : null,
    "Extendable" : false,
    "ID" : "b91b2dba-2d78-4fdc-aa07-6eb8ae2857c9",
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
      "ID" : "6a15a90e-aeb2-4304-8ca3-d2aa48421986",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLBJPCGLCZ.DGMOMGLBJPCGLCZ.Back",
      "Code" : "DGMOMGLBJPCGLCZ.be",
      "Name" : "DGMOMGLBJPCGLCZ.be",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "8e43bf12-83f5-f1c9-b534-c9407e2847bc"
    }
  } ],
  "Content" : {
    "ID" : "b91b2dba-2d78-4fdc-aa07-6eb8ae2857c9",
    "Code" : "DGMOMGLBJPCGLCZ",
    "Name" : "部件APS排产",
    "GeneratingAssembly" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLBJPCGLCZ.DGMOMGLBJPCGLCZ.Back",
    "IsUseNamespaceConfig" : true,
    "VersionControlInfo" : {
      "VersionControlElementId" : "e211e207-13b5-4e21-acc7-ae9aba956dc7"
    },
    "IsSimplifyGen" : true,
    "MainObject" : {
      "ID" : "ffe7ad28-733e-4332-a14c-6ec067cd803d",
      "Code" : "DGMOMGLBJPCGLCZ",
      "Name" : "部件APS排产",
      "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLBJPCGLCZ.DGMOMGLBJPCGLCZ.Back.DGMOMGLBJPCGLCZ.DGMOMGLBJPCGLCZ",
      "ContainElements" : [ {
        "ID" : "628fea30-1eef-4c6f-9994-2517543b84f1",
        "LabelID" : "ID",
        "ChildAssociations" : [ ],
        "ColumnID" : "93003d02-da4e-4b1e-84cf-9acf2606423d",
        "Code" : "ID",
        "Name" : "主键",
        "MDataType" : "String",
        "Length" : 36,
        "IsRequire" : true,
        "EnableRtrim" : true
      }, {
        "ID" : "e211e207-13b5-4e21-acc7-ae9aba956dc7",
        "LabelID" : "Version",
        "ChildAssociations" : [ ],
        "ColumnID" : "c84ef367-016e-400f-a7f0-5e302983c9e1",
        "Code" : "Version",
        "Name" : "版本",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "375225ab-e834-46d5-aecc-88145569efcb",
        "LabelID" : "MomProSchedulPer",
        "ChildAssociations" : [ ],
        "ColumnID" : "1bbbf906-44a4-4222-a5b9-42c1055f7064",
        "Code" : "MomProSchedulPer",
        "Name" : "排产人",
        "MDataType" : "String",
        "Length" : 360,
        "EnableRtrim" : true
      }, {
        "ID" : "07c0ada2-19d2-49df-ac66-5eb2ae660f46",
        "LabelID" : "MomProSchedulTime",
        "ChildAssociations" : [ ],
        "ColumnID" : "c4f30cae-cdb7-4cfa-bdb4-6836fc7aa75f",
        "Code" : "MomProSchedulTime",
        "Name" : "排产时间",
        "MDataType" : "Date",
        "EnableRtrim" : true
      }, {
        "ID" : "5ac28043-2304-4f98-91e1-ec38d898f8c4",
        "LabelID" : "MomProSchedulReturn",
        "ChildAssociations" : [ ],
        "ColumnID" : "f2ce689f-ae7a-491a-a38f-b420cb28caa7",
        "Code" : "MomProSchedulReturn",
        "Name" : "排产结构返回时间",
        "MDataType" : "Date",
        "EnableRtrim" : true
      }, {
        "ID" : "5ad3d649-82f2-43c1-9818-9c541596af5a",
        "LabelID" : "MomProSchedulStatue",
        "ChildAssociations" : [ ],
        "ColumnID" : "02d2c800-4314-4549-b934-bac2ec28ecf5",
        "Code" : "MomProSchedulStatue",
        "Name" : "排产状态",
        "MDataType" : "String",
        "Length" : 360,
        "EnableRtrim" : true
      }, {
        "ID" : "f0282901-9dfb-48cb-b6eb-a39dd469c95c",
        "LabelID" : "MomBy1",
        "ChildAssociations" : [ ],
        "ColumnID" : "9866e71a-ee9f-46e3-9663-667f4e011ba9",
        "Code" : "MomBy1",
        "Name" : "备用字段1（记录排料部件的ID）",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "27392b90-7f83-4621-9b07-16efe41f82bd",
        "LabelID" : "MomBy2",
        "ChildAssociations" : [ ],
        "ColumnID" : "d7007998-a6d7-4048-b47e-b6661b9b8381",
        "Code" : "MomBy2",
        "Name" : "备用字段2",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "98df90b7-8ba7-4abd-95b3-dd93d3a6c602",
        "LabelID" : "MomBy3",
        "ChildAssociations" : [ ],
        "ColumnID" : "cb3fb78a-359f-4f0d-9c0b-0c692225c613",
        "Code" : "MomBy3",
        "Name" : "备用字段3",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "7c36bac1-4d86-45c7-9ec6-fd2f7ba5be47",
        "LabelID" : "MomBy4",
        "ChildAssociations" : [ ],
        "ColumnID" : "56ac9dd5-6c52-4f83-b75c-0600752d21b1",
        "Code" : "MomBy4",
        "Name" : "备用字段4",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "47b01a0c-aa3b-4366-bc9e-fcb17783a211",
        "LabelID" : "MomBy5",
        "ChildAssociations" : [ ],
        "ColumnID" : "c019c9a6-c3bd-4219-bd33-6bee08c6a853",
        "Code" : "MomBy5",
        "Name" : "备用字段5",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "b8cb64ce-28f9-47e5-b7bf-4630b16c7dc3",
        "LabelID" : "MomBy6",
        "ChildAssociations" : [ ],
        "ColumnID" : "4a8a8ed6-9173-4591-8bb2-4393f8c13210",
        "Code" : "MomBy6",
        "Name" : "备用字段6",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "3c514f57-a8ea-4912-8349-da8feade2f50",
        "LabelID" : "MomBy7",
        "ChildAssociations" : [ ],
        "ColumnID" : "15243931-498d-4b15-befa-45520bcb81f6",
        "Code" : "MomBy7",
        "Name" : "备用字段7",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "7f4b3c42-4fd1-45d9-b10d-e5698aa030b8",
        "LabelID" : "MomBy8",
        "ChildAssociations" : [ ],
        "ColumnID" : "2e4d92a8-aa22-41a8-bd67-90aee61ae3a0",
        "Code" : "MomBy8",
        "Name" : "备用字段8",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "c602c8b5-466d-4837-a3c7-e1161df8f18d",
        "LabelID" : "MomBy9",
        "ChildAssociations" : [ ],
        "ColumnID" : "26d3135f-dfd4-487c-bb2c-838767e12a8c",
        "Code" : "MomBy9",
        "Name" : "备用字段9",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "ad5d6376-103f-42ef-bcfa-672a2b1881fe",
        "LabelID" : "MomBy10",
        "ChildAssociations" : [ ],
        "ColumnID" : "030f870b-8305-4c2c-b3ea-4d38286a3496",
        "Code" : "MomBy10",
        "Name" : "备用字段10",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "4f33b531-3b53-4a81-b68e-1f9ba1f3a929",
        "LabelID" : "MomCreateEdit",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "2039ba95-60b8-4d09-a4da-bbd5e2fedf30",
          "LabelID" : "MomCreateEdit_CreatedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "48f006a3-274b-49d6-826c-a1d127ff29a9",
          "Code" : "MomCreateEdit_CreatedBy",
          "Name" : "创建人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "d1e1d7b9-577e-4a63-aa08-cadabdf1ae2f",
          "LabelID" : "MomCreateEdit_CreatedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "d90ce575-9036-4cbb-b7f9-cc41da8541e2",
          "Code" : "MomCreateEdit_CreatedOn",
          "Name" : "创建时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "b5db5f70-1613-4121-8bf8-e5b3c9dfbb2b",
          "LabelID" : "MomCreateEdit_LastChangedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "78602013-8277-4f8b-9159-a7d668cdbbef",
          "Code" : "MomCreateEdit_LastChangedBy",
          "Name" : "最后修改人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "58c57495-62d6-4dbf-bd5a-5138ed14b3ee",
          "LabelID" : "MomCreateEdit_LastChangedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "191dfea0-e13d-4196-90c3-44130e91d89b",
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
          "2039ba95-60b8-4d09-a4da-bbd5e2fedf30" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
        }, {
          "b5db5f70-1613-4121-8bf8-e5b3c9dfbb2b" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
        }, {
          "d1e1d7b9-577e-4a63-aa08-cadabdf1ae2f" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
        }, {
          "58c57495-62d6-4dbf-bd5a-5138ed14b3ee" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
        } ]
      }, {
        "ID" : "37413854-e232-4d74-8d30-85bedc78a300",
        "LabelID" : "MomlsAbandon",
        "ChildAssociations" : [ ],
        "ColumnID" : "ca72fec6-a51d-4c81-ab65-31975c2ea4c4",
        "Code" : "MomlsAbandon",
        "Name" : "是否弃用(0:否，1: 是)",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "a1a8f3ba-9db3-42d7-b33b-a2819558cf20",
        "LabelID" : "MomDataState",
        "ChildAssociations" : [ ],
        "ColumnID" : "0bb636f9-e4b1-4b99-8c8d-0eb11a67b9df",
        "Code" : "MomDataState",
        "Name" : "数据状态(0:有效，1:无效)",
        "MDataType" : "Boolean",
        "Length" : 1,
        "EnableRtrim" : true
      }, {
        "ID" : "1fa1425d-1bb3-4863-aa57-09944713feb5",
        "LabelID" : "Workshopld",
        "ChildAssociations" : [ ],
        "ColumnID" : "8186f515-64be-43ef-85e5-a5b06295cf79",
        "Code" : "Workshopld",
        "Name" : "数据所属车间",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "c212d932-691d-468d-bec6-90b03d8ce254",
        "LabelID" : "MomRequestParameter",
        "ChildAssociations" : [ ],
        "ColumnID" : "a0bab790-1294-4c6d-a0e5-ad744133604a",
        "Code" : "MomRequestParameter",
        "Name" : "排产请求参数",
        "MDataType" : "Binary",
        "EnableRtrim" : true
      }, {
        "ID" : "1521abfd-0635-47b7-a3aa-577731144979",
        "LabelID" : "MomReturnResult",
        "ChildAssociations" : [ ],
        "ColumnID" : "ec4ecf48-d565-47dc-b5e0-46f17eb4be56",
        "Code" : "MomReturnResult",
        "Name" : "排产返回结果",
        "MDataType" : "Binary",
        "EnableRtrim" : true
      } ],
      "RefObjectName" : "f26d4e9d-f6a4-4e39-8509-cfe684f1cb3d",
      "LogicDeleteControlInfo" : {
        "EnableLogicDelete" : true,
        "LogicDeleteControlElementId" : "a1a8f3ba-9db3-42d7-b33b-a2819558cf20"
      },
      "ColumnGenerateID" : {
        "ColumnParameters" : [ ],
        "ElementID" : "628fea30-1eef-4c6f-9994-2517543b84f1",
        "GenerateType" : "Guid"
      },
      "BelongModelID" : "b91b2dba-2d78-4fdc-aa07-6eb8ae2857c9"
    },
    "Variables" : {
      "ID" : "6050ee16-e6b4-4731-a276-3817abf16a5c",
      "Code" : "DGMOMGLBJPCGLCZVariable",
      "Name" : "部件APS排产变量",
      "I18nResourceInfoPrefix" : ""
    },
    "ComponentAssemblyName" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLBJPCGLCZ.DGMOMGLBJPCGLCZ.Back"
  },
  "ExtendRule" : null,
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLBJPCGLCZ/bo-dgmomglbjpcglcz-back/metadata/be",
  "ExtendProperty" : "{\"enableEntryBills\":false}",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}