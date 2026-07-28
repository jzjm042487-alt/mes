{
  "Header" : {
    "Code" : "DGMOMGLSYMDGXPGYSB",
    "Type" : "GSPBusinessEntity",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back",
    "CertId" : null,
    "Name" : "大工序派工约束表",
    "FileName" : "DGMOMGLSYMDGXPGYSB.be",
    "BizobjectID" : "b8480bfb-4ebb-acd3-87e3-547a1fcb44de",
    "Language" : null,
    "Extendable" : false,
    "NameLanguage" : {
      "zh-CHS" : "大工序派工约束表",
      "en" : "",
      "zh-CHT" : ""
    },
    "ID" : "a523bfc9-137f-464c-a3c1-8dab53b908b4",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "ff5fe0dc-1841-4964-8816-0853c483ace7",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back",
      "Code" : "DGMOMGLSYMDGXPGYSB.be",
      "Name" : "DGMOMGLSYMDGXPGYSB.be",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "b8480bfb-4ebb-acd3-87e3-547a1fcb44de"
    }
  } ],
  "Content" : {
    "ID" : "a523bfc9-137f-464c-a3c1-8dab53b908b4",
    "Code" : "DGMOMGLSYMDGXPGYSB",
    "Name" : "大工序派工约束表",
    "GeneratingAssembly" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back",
    "JavaGeneratingAssembly" : "com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.back",
    "IsUseNamespaceConfig" : true,
    "VersionControlInfo" : {
      "VersionControlElementId" : "5189382b-1e8c-42ff-be85-ffdc4833bdce"
    },
    "IsSimplifyGen" : true,
    "MainObject" : {
      "ID" : "74c49263-b6c5-4cd7-a392-275500cf0237",
      "Code" : "DGMOMGLSYMDGXPGYSB",
      "Name" : "大工序派工约束表",
      "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMDGXPGYSB.DGMOMGLSYMDGXPGYSB",
      "ContainElements" : [ {
        "ID" : "8dd4e2a0-7283-4789-910e-5b1c1f97a8fb",
        "LabelID" : "ID",
        "ChildAssociations" : [ ],
        "ColumnID" : "0917003d-b8da-4ce8-904b-56f6bdc05775",
        "Code" : "ID",
        "Name" : "主键",
        "MDataType" : "String",
        "Length" : 36,
        "IsRequire" : true,
        "EnableRtrim" : true
      }, {
        "ID" : "5189382b-1e8c-42ff-be85-ffdc4833bdce",
        "LabelID" : "Version",
        "ChildAssociations" : [ ],
        "ColumnID" : "12d091ee-a9a9-4e05-a1d1-89d14d205576",
        "Code" : "Version",
        "Name" : "版本",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "9f68de81-3060-43c2-bf8f-aaddbd7a65c1",
        "LabelID" : "CONSTRAINT_KEY",
        "ChildAssociations" : [ ],
        "ColumnID" : "b106fb6f-819c-4af4-ad15-321559feeaef",
        "Code" : "CONSTRAINT_KEY",
        "Name" : "约束key",
        "MDataType" : "String",
        "Length" : 200,
        "EnableRtrim" : true
      }, {
        "ID" : "b86425c0-0228-4067-898c-cc88be652230",
        "LabelID" : "BIZ_TYPE",
        "ChildAssociations" : [ ],
        "ColumnID" : "04e85676-9462-4bfc-9346-328ec3c3b8a0",
        "Code" : "BIZ_TYPE",
        "Name" : "业务类型",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "0cbde9d0-786e-43dc-a66f-b02fb7fdaceb",
        "LabelID" : "BIZ_ID",
        "ChildAssociations" : [ ],
        "ColumnID" : "3abb532a-c603-4dc9-8147-38d64b3c8ece",
        "Code" : "BIZ_ID",
        "Name" : "业务表ID",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "a9178d2f-794a-4186-a92c-ac894a866220",
        "LabelID" : "CREATED_ON",
        "ChildAssociations" : [ ],
        "ColumnID" : "ebd6179c-1f2e-4845-9e5b-9d7c4fcee194",
        "Code" : "CREATED_ON",
        "Name" : "审计用",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      } ],
      "RefObjectName" : "33cce67e-487a-4530-9c48-63b92879b51b",
      "ColumnGenerateID" : {
        "ColumnParameters" : [ ],
        "ElementID" : "8dd4e2a0-7283-4789-910e-5b1c1f97a8fb",
        "GenerateType" : "Guid"
      },
      "BelongModelID" : "a523bfc9-137f-464c-a3c1-8dab53b908b4"
    },
    "Variables" : {
      "ID" : "58fd336d-30fa-4476-8c62-a3ef9a7684a4",
      "Code" : "DGMOMGLSYMDGXPGYSBVariable",
      "Name" : "大工序派工约束表变量",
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