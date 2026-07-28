{
  "Header" : {
    "Code" : "DGMOMGLHQYQXZLWH",
    "Type" : "GSPBusinessEntity",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYXTSJGCJM.DGMOMGLHQYXTSJGCJM.Back",
    "CertId" : null,
    "Name" : "缺陷种类维护",
    "FileName" : "DGMOMGLHQYQXZLWH.be",
    "BizobjectID" : "2e2ccf34-0f08-1439-96bc-32e2296a3710",
    "Language" : null,
    "Extendable" : false,
    "ID" : "08dd20c7-09fc-4c11-9521-866b7b78f2f3",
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
      "ID" : "1d2d4d4a-0da3-4a97-9649-86b5b97af989",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYXTSJGCJM.DGMOMGLHQYXTSJGCJM.Back",
      "Code" : "DGMOMGLHQYQXZLWH.be",
      "Name" : "DGMOMGLHQYQXZLWH.be",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "2e2ccf34-0f08-1439-96bc-32e2296a3710"
    }
  } ],
  "Content" : {
    "ID" : "08dd20c7-09fc-4c11-9521-866b7b78f2f3",
    "Code" : "DGMOMGLHQYQXZLWH",
    "Name" : "缺陷种类维护",
    "GeneratingAssembly" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYXTSJGCJM.DGMOMGLHQYXTSJGCJM.Back",
    "IsUseNamespaceConfig" : true,
    "VersionControlInfo" : {
      "VersionControlElementId" : "6dd1e658-2821-4e77-ab9d-2f72cb4a1371"
    },
    "IsSimplifyGen" : true,
    "MainObject" : {
      "ID" : "57233c3a-de88-4d8f-984d-d686f76e5554",
      "Code" : "DGMOMGLHQYQXZLWH",
      "Name" : "缺陷种类维护",
      "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYXTSJGCJM.DGMOMGLHQYXTSJGCJM.Back.DGMOMGLHQYQXZLWH.DGMOMGLHQYQXZLWH",
      "ContainElements" : [ {
        "ID" : "a90a0da6-e8be-4875-bc77-1b2645f21ecc",
        "LabelID" : "ID",
        "ChildAssociations" : [ ],
        "ColumnID" : "605afdf9-b668-44da-938e-4ff9f97c5bc8",
        "Code" : "ID",
        "Name" : "主键",
        "MDataType" : "String",
        "Length" : 36,
        "IsRequire" : true,
        "EnableRtrim" : true
      }, {
        "ID" : "6dd1e658-2821-4e77-ab9d-2f72cb4a1371",
        "LabelID" : "Version",
        "ChildAssociations" : [ ],
        "ColumnID" : "e5ea567c-0150-4a93-b2f9-7dfa7abbbcde",
        "Code" : "Version",
        "Name" : "版本",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "ea37de1f-1859-41ba-9059-f52c183b9311",
        "LabelID" : "DefectCode",
        "ChildAssociations" : [ ],
        "ColumnID" : "359fecad-4a86-4383-ada2-afbe7c135274",
        "Code" : "DefectCode",
        "Name" : "缺陷代号",
        "MDataType" : "String",
        "Length" : 360,
        "EnableRtrim" : true
      }, {
        "ID" : "688f6bce-2d32-4a48-a443-3fe926d7e12d",
        "LabelID" : "DefectType",
        "ChildAssociations" : [ ],
        "ColumnID" : "6f787a44-5fa6-4f5b-91c1-898da2cc2a87",
        "Code" : "DefectType",
        "Name" : "缺陷种类",
        "MDataType" : "String",
        "Length" : 360,
        "EnableRtrim" : true
      }, {
        "ID" : "5876e9dd-a3fd-42e6-8258-828dd09ab212",
        "LabelID" : "MomCreate",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "e1d35a2c-ffe7-4a3d-b706-78eb44ac85b7",
          "LabelID" : "MomCreate_CreatedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "baaf78e9-5042-4a4c-8240-19496838ca51",
          "Code" : "MomCreate_CreatedBy",
          "Name" : "创建人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "3aa39d0c-148d-440d-a0cd-d48030ebb811",
          "LabelID" : "MomCreate_CreatedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "88271175-f92b-411d-b78e-045fe8d1ba0b",
          "Code" : "MomCreate_CreatedOn",
          "Name" : "创建时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "28fa51f6-1701-4d02-904b-378e0e1d2722",
          "LabelID" : "MomCreate_LastChangedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "0a67bbab-eaa4-40d7-9f40-1e97328e2cab",
          "Code" : "MomCreate_LastChangedBy",
          "Name" : "最后修改人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "73fc4c3d-650c-478b-99d6-e8816248bcc1",
          "LabelID" : "MomCreate_LastChangedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "15e40130-aa62-496c-a92b-8bb8b473da07",
          "Code" : "MomCreate_LastChangedOn",
          "Name" : "最后修改时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        } ],
        "Code" : "MomCreate",
        "Name" : "创建人&更新人&更新数据",
        "MDataType" : "String",
        "Length" : 36,
        "IsUdt" : true,
        "EnableRtrim" : true,
        "UdtID" : "21a5a440-523f-4558-a432-7d71b5e19dfe",
        "UdtName" : "更新信息",
        "MappingRelation" : [ {
          "73fc4c3d-650c-478b-99d6-e8816248bcc1" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
        }, {
          "3aa39d0c-148d-440d-a0cd-d48030ebb811" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
        }, {
          "28fa51f6-1701-4d02-904b-378e0e1d2722" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
        }, {
          "e1d35a2c-ffe7-4a3d-b706-78eb44ac85b7" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
        } ]
      }, {
        "ID" : "f33337c8-2082-4166-af1e-8793a3f2de2d",
        "LabelID" : "MomDataStatus",
        "ChildAssociations" : [ ],
        "ColumnID" : "458a9614-9955-4875-b6fb-0d94f9109613",
        "Code" : "MomDataStatus",
        "Name" : "逻辑删除状态",
        "MDataType" : "Boolean",
        "Length" : 1,
        "EnableRtrim" : true
      } ],
      "RefObjectName" : "5bfddf10-55a5-49a0-a335-27846641f34d",
      "LogicDeleteControlInfo" : {
        "EnableLogicDelete" : true,
        "LogicDeleteControlElementId" : "f33337c8-2082-4166-af1e-8793a3f2de2d"
      },
      "ColumnGenerateID" : {
        "ColumnParameters" : [ ],
        "ElementID" : "a90a0da6-e8be-4875-bc77-1b2645f21ecc",
        "GenerateType" : "Guid"
      },
      "ContainConstraints" : [ {
        "ID" : "d870df03-c228-41e6-9140-ecd992c6dc31",
        "Code" : "Typesofdefectsonly",
        "Name" : "缺陷种类唯一性",
        "ConstraintMessage" : "缺陷种类不能重复!",
        "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYXTSJGCJM.DGMOMGLHQYXTSJGCJM.Back.DGMOMGLHQYQXZLWH.DGMOMGLHQYQXZLWH.Typesofdefectsonly",
        "ElementList" : [ {
          "ID" : "ea37de1f-1859-41ba-9059-f52c183b9311",
          "LabelID" : "DefectCode",
          "ChildAssociations" : [ ],
          "ColumnID" : "359fecad-4a86-4383-ada2-afbe7c135274",
          "Code" : "DefectCode",
          "Name" : "缺陷代号",
          "MDataType" : "String",
          "Length" : 360,
          "EnableRtrim" : true
        }, {
          "ID" : "688f6bce-2d32-4a48-a443-3fe926d7e12d",
          "LabelID" : "DefectType",
          "ChildAssociations" : [ ],
          "ColumnID" : "6f787a44-5fa6-4f5b-91c1-898da2cc2a87",
          "Code" : "DefectType",
          "Name" : "缺陷种类",
          "MDataType" : "String",
          "Length" : 360,
          "EnableRtrim" : true
        } ]
      } ],
      "BelongModelID" : "08dd20c7-09fc-4c11-9521-866b7b78f2f3"
    },
    "Variables" : {
      "ID" : "4849fba5-ef86-4cb0-a2d5-ef04fad5c8d4",
      "Code" : "DGMOMGLHQYQXZLWHVariable",
      "Name" : "缺陷种类维护变量",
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