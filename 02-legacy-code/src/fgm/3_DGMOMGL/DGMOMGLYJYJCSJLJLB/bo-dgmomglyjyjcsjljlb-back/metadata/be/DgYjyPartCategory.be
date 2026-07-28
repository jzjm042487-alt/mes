{
  "Header" : {
    "Code" : "DgYjyPartCategory",
    "Type" : "GSPBusinessEntity",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLYJYJCSJLJLB.DGMOMGLYJYJCSJLJLB.Back",
    "CertId" : null,
    "Name" : "零件类别",
    "FileName" : "DgYjyPartCategory.be",
    "BizobjectID" : "7f77c005-c151-d00b-18aa-a23e3a1b2ed7",
    "Language" : null,
    "Extendable" : false,
    "ID" : "f12e9fe0-fc7f-4f3e-a5b4-d0089cffed57",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "b1b87b49-e0db-46cd-9d98-c2e61cdf7e08",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLYJYJCSJLJLB.DGMOMGLYJYJCSJLJLB.Back",
      "Code" : "DgYjyPartCategoryCustomdelBillMgrActionController",
      "Name" : "DgYjyPartCategoryCustomdelBillMgrActionController",
      "Type" : "BEMgrComponent",
      "BizobjectID" : "7f77c005-c151-d00b-18aa-a23e3a1b2ed7"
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
      "ID" : "1db7e42b-c6c4-4ea8-8c1d-120f11009e6e",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYXTSJGCJM.DGMOMGLHQYXTSJGCJM.Back",
      "Code" : "GCJMSYMGCGL",
      "Name" : "工厂管理",
      "Type" : "GSPBusinessEntity",
      "BizobjectID" : "2e2ccf34-0f08-1439-96bc-32e2296a3710"
    }
  }, {
    "DependentMetadata" : {
      "ID" : "60897b04-9cbd-4680-9485-5af8af13b6e9",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLYJYJCSJLJLB.DGMOMGLYJYJCSJLJLB.Back",
      "Code" : "DgYjyPartCategory.be",
      "Name" : "DgYjyPartCategory.be",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "7f77c005-c151-d00b-18aa-a23e3a1b2ed7"
    }
  } ],
  "Content" : {
    "ID" : "f12e9fe0-fc7f-4f3e-a5b4-d0089cffed57",
    "Code" : "DgYjyPartCategory",
    "Name" : "零件类别",
    "GeneratingAssembly" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLYJYJCSJLJLB.DGMOMGLYJYJCSJLJLB.Back",
    "IsUseNamespaceConfig" : true,
    "VersionControlInfo" : {
      "VersionControlElementId" : "6c67bcc2-e6b6-4a35-8ffe-dbf61f76917b"
    },
    "IsSimplifyGen" : true,
    "MainObject" : {
      "ID" : "a84842cf-a2ca-4979-92d2-2e30934b021e",
      "Code" : "DgYjyComponentType",
      "Name" : "零件类别",
      "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLYJYJCSJLJLB.DGMOMGLYJYJCSJLJLB.Back.DgYjyPartCategory.DgYjyComponentType",
      "ContainElements" : [ {
        "ID" : "117e074a-fef4-4ad4-bc41-6231f86b69ed",
        "LabelID" : "ID",
        "ChildAssociations" : [ ],
        "ColumnID" : "30cf5783-0b57-4f32-b17d-05824a2829de",
        "Code" : "ID",
        "Name" : "主键",
        "MDataType" : "String",
        "Length" : 36,
        "IsRequire" : true,
        "EnableRtrim" : true
      }, {
        "ID" : "6c67bcc2-e6b6-4a35-8ffe-dbf61f76917b",
        "LabelID" : "Version",
        "ChildAssociations" : [ ],
        "ColumnID" : "7e7dbbc9-c79b-448a-946e-782685b42700",
        "Code" : "Version",
        "Name" : "版本",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "7296766a-96bb-4456-870a-68bae1f89ae2",
        "LabelID" : "MomBy1",
        "ChildAssociations" : [ ],
        "ColumnID" : "13b5d473-0297-4dc2-bd19-f2ab7d7cc9e5",
        "Code" : "MomBy1",
        "Name" : "备用字段1",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "1cb898d1-f455-47f1-a214-3e53ab898ebd",
        "LabelID" : "MomBy2",
        "ChildAssociations" : [ ],
        "ColumnID" : "7c6ec9ab-7d10-45e3-ba64-0da519dcfe24",
        "Code" : "MomBy2",
        "Name" : "备用字段2",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "c292a925-493b-4dbd-80ad-e38f655e3dd0",
        "LabelID" : "MomBy3",
        "ChildAssociations" : [ ],
        "ColumnID" : "4f72e499-3058-4ee4-b813-ffe6d96f6cfe",
        "Code" : "MomBy3",
        "Name" : "备用字段3",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "0bd49d86-3d46-45ac-ad38-e2704a3be89d",
        "LabelID" : "MomBy4",
        "ChildAssociations" : [ ],
        "ColumnID" : "1cec5c4e-19a5-4518-a558-729fb3f8941f",
        "Code" : "MomBy4",
        "Name" : "备用字段4",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "d856e3e1-b55f-4127-89da-a127c9ac032e",
        "LabelID" : "MomBy5",
        "ChildAssociations" : [ ],
        "ColumnID" : "718f3679-e639-4bbc-892a-918ce4c1776e",
        "Code" : "MomBy5",
        "Name" : "备用字段5",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "e7c611af-2e72-4a57-81a5-3b6a637ce96b",
        "LabelID" : "MomBy6",
        "ChildAssociations" : [ ],
        "ColumnID" : "64bd4b5b-d9e0-41c6-9e9b-38d6bec4707d",
        "Code" : "MomBy6",
        "Name" : "备用字段6",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "81c93709-4926-4044-96b1-22a09b345718",
        "LabelID" : "MomBy7",
        "ChildAssociations" : [ ],
        "ColumnID" : "17317127-dbfd-4d0f-9636-288a00dc3977",
        "Code" : "MomBy7",
        "Name" : "备用字段7",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "2700b6cb-5ed0-42c6-9acc-dee8d657a561",
        "LabelID" : "MomBy8",
        "ChildAssociations" : [ ],
        "ColumnID" : "af7afbeb-4833-4b48-930b-8b6a4c67c752",
        "Code" : "MomBy8",
        "Name" : "备用字段8",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "356f03e5-92c7-4f4b-81bc-40c6b45e2e5c",
        "LabelID" : "MomBy9",
        "ChildAssociations" : [ ],
        "ColumnID" : "8c890ddc-2d60-4124-8d42-be777487efdf",
        "Code" : "MomBy9",
        "Name" : "备用字段9",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "64a342ce-58ec-47aa-bdf7-cfa0994540c8",
        "LabelID" : "MomBy10",
        "ChildAssociations" : [ ],
        "ColumnID" : "ca47c552-305f-49cd-a2b2-faa92004c4ec",
        "Code" : "MomBy10",
        "Name" : "备用字段10",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "9c1c771d-37a0-4b0f-b438-4e1ec4b03fb2",
        "LabelID" : "MomCreateEdit",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "c13bcdff-7ce2-49ab-b68a-76bac47f8190",
          "LabelID" : "MomCreateEdit_CreatedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "2e5bd68b-7299-47d9-8c0f-31cfdb68032a",
          "Code" : "MomCreateEdit_CreatedBy",
          "Name" : "创建人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "b5c2c6f6-5ca6-4acd-9343-c067cf7f4f49",
          "LabelID" : "MomCreateEdit_CreatedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "dd15402f-4b61-48b0-90e3-de6759ae6d39",
          "Code" : "MomCreateEdit_CreatedOn",
          "Name" : "创建时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "fd16261a-26f0-4a60-8b16-c0f0d9f1d5e6",
          "LabelID" : "MomCreateEdit_LastChangedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "c07080af-263a-4daf-8a2c-992a6ff8c292",
          "Code" : "MomCreateEdit_LastChangedBy",
          "Name" : "最后修改人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "374b852f-e366-482f-b676-0cfa4555f76d",
          "LabelID" : "MomCreateEdit_LastChangedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "f3763dd2-cb9b-4438-a3f9-21b7c7edde2d",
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
          "c13bcdff-7ce2-49ab-b68a-76bac47f8190" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
        }, {
          "374b852f-e366-482f-b676-0cfa4555f76d" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
        }, {
          "b5c2c6f6-5ca6-4acd-9343-c067cf7f4f49" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
        }, {
          "fd16261a-26f0-4a60-8b16-c0f0d9f1d5e6" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
        } ]
      }, {
        "ID" : "250e0925-b350-4685-88b1-8805384a4a38",
        "LabelID" : "MomDataState",
        "ChildAssociations" : [ ],
        "ColumnID" : "4377e7d2-5f68-495f-9452-1db537d562e9",
        "Code" : "MomDataState",
        "Name" : "数据状态(0:有效，1:无效)",
        "MDataType" : "Boolean",
        "Length" : 1,
        "EnableRtrim" : true
      }, {
        "ID" : "b5024a38-ee63-4af6-85e1-73d01ab7fe32",
        "LabelID" : "MomRemarks",
        "ChildAssociations" : [ ],
        "ColumnID" : "dd790148-4aea-4850-8755-ee71faebe10a",
        "Code" : "MomRemarks",
        "Name" : "备注",
        "MDataType" : "Text",
        "EnableRtrim" : true
      }, {
        "ID" : "6097fcff-c902-4753-ab93-94fbee7db994",
        "LabelID" : "MomComponentTypeName",
        "ChildAssociations" : [ ],
        "ColumnID" : "488d6ca5-7df1-4a79-b1fd-7d45a4d3c931",
        "Code" : "MomComponentTypeName",
        "Name" : "零件类型名称",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "BillCodeConfig" : {
          "CanBillCode" : true,
          "CodeGenerateOccasion" : "SavingTime"
        }
      }, {
        "ID" : "bb697c50-e4c3-4aaf-9496-dd3c70b10b6e",
        "LabelID" : "MomFactory",
        "ChildAssociations" : [ {
          "ID" : "bd54843e-e02f-4803-8f6c-2e4170aa4312",
          "RefElementCollection" : [ {
            "ID" : "2fde7ed3-8d0e-4669-a1a5-2736c5198d99",
            "LabelID" : "MomFactory_ID",
            "ChildAssociations" : [ ],
            "ColumnID" : "d8df55d8-5d2a-447e-92bb-c9a5a52cd738",
            "Code" : "ID",
            "Name" : "主键",
            "MDataType" : "String",
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "55d5d440-a95e-4878-88e9-8f43e5f85280",
            "EnableRtrim" : true
          }, {
            "ID" : "b88ddeda-204e-40ed-a02b-b82e7ec58829",
            "LabelID" : "MomFactory_MomFactoryName",
            "ChildAssociations" : [ ],
            "ColumnID" : "0addebcb-fa9e-41c7-b902-0f6ca067fa88",
            "Code" : "MomFactoryName",
            "Name" : "工厂名称",
            "MDataType" : "String",
            "Length" : 36,
            "IsMultiLanguage" : true,
            "IsRefElement" : true,
            "RefElementID" : "535bc732-8cbd-499c-8e1c-1d2cb443c02b",
            "EnableRtrim" : true
          } ],
          "RefModelID" : "1db7e42b-c6c4-4ea8-8c1d-120f11009e6e",
          "RefModelName" : "工厂管理",
          "RefModelCode" : "GCJMSYMGCGL",
          "RefModelPkgName" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYXTSJGCJM.DGMOMGLHQYXTSJGCJM.Back",
          "RefObjectID" : "add5bdfa-28a1-48a9-b1f5-71ca2b98d325",
          "RefObjectCode" : "GCJMSYMGCGL",
          "RefObjectName" : "工厂管理",
          "KeyCollection" : [ {
            "RefDataModelName" : "",
            "SourceElement" : "55d5d440-a95e-4878-88e9-8f43e5f85280",
            "SourceElementDisplay" : "主键",
            "TargetElement" : "bb697c50-e4c3-4aaf-9496-dd3c70b10b6e",
            "TargetElementDisplay" : ""
          } ],
          "AssoModelInfo" : {
            "MainObjCode" : "GCJMSYMGCGL",
            "ModelConfigId" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYXTSJGCJM.DGMOMGLHQYXTSJGCJM.Back.GCJMSYMGCGL"
          }
        } ],
        "ColumnID" : "8d641588-c118-4852-b45e-0e8fb654be00",
        "Code" : "MomFactory",
        "Name" : "工厂",
        "ObjectType" : "Association",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      } ],
      "RefObjectName" : "a5b613ee-81ea-4b67-a7e5-e418005ae8d3",
      "LogicDeleteControlInfo" : {
        "EnableLogicDelete" : true,
        "LogicDeleteControlElementId" : "250e0925-b350-4685-88b1-8805384a4a38"
      },
      "ColumnGenerateID" : {
        "ColumnParameters" : [ ],
        "ElementID" : "117e074a-fef4-4ad4-bc41-6231f86b69ed",
        "GenerateType" : "Guid"
      },
      "ContainConstraints" : [ {
        "ID" : "a8f41c31-56d6-4a65-b9b6-cad213ff0b0c",
        "Code" : "LJLXone",
        "Name" : "零件类型唯一",
        "I18nResourceInfoPrefix" : "",
        "ElementList" : [ {
          "ID" : "6097fcff-c902-4753-ab93-94fbee7db994",
          "LabelID" : "MomComponentTypeName",
          "ChildAssociations" : [ ],
          "ColumnID" : "488d6ca5-7df1-4a79-b1fd-7d45a4d3c931",
          "Code" : "MomComponentTypeName",
          "Name" : "零件类型名称",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true,
          "BillCodeConfig" : {
            "CanBillCode" : true,
            "CodeGenerateOccasion" : "SavingTime"
          }
        } ]
      } ],
      "BelongModelID" : "f12e9fe0-fc7f-4f3e-a5b4-d0089cffed57"
    },
    "Variables" : {
      "ID" : "22d1cf66-0687-461b-84ca-fc4636dbb28c",
      "Code" : "DgYjyPartCategoryVariable",
      "Name" : "零件类别变量",
      "I18nResourceInfoPrefix" : ""
    },
    "BizMgrActions" : [ {
      "ID" : "b5f57657-9f13-4800-bea4-19ff1af44838",
      "Code" : "CustomdelBill",
      "Name" : "自定义删除数据",
      "ComponentId" : "b1b87b49-e0db-46cd-9d98-c2e61cdf7e08",
      "ComponentName" : "DgYjyPartCategoryAuditBillMgrActionController",
      "Parameters" : [ {
        "ID" : "6f14b7fd-a6cd-49f3-9fed-ebba652cf38c",
        "ParamCode" : "ids",
        "ParamName" : "ids数据集合",
        "ParameterType" : 0,
        "CollectionParameterType" : 2,
        "Assembly" : "mscorlib.dll",
        "ClassName" : "System.String",
        "JavaClassName" : "java.lang.String"
      }, {
        "ID" : "5c4761d7-5b4b-4bf3-9ff2-f15fada84966",
        "ParamCode" : "flag",
        "ParamName" : "flag",
        "ParameterType" : 0,
        "Assembly" : "mscorlib.dll",
        "ClassName" : "System.String",
        "JavaClassName" : "java.lang.String"
      } ],
      "ReturnValue" : {
        "ID" : "80e2792c-503a-4a8c-8eaa-c26c55ff838d",
        "ParameterType" : 0,
        "Assembly" : "mscorlib.dll",
        "ClassName" : "Void",
        "JavaClassName" : "",
        "Mode" : 1
      }
    } ],
    "ComponentAssemblyName" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLYJYJCSJLJLB.DGMOMGLYJYJCSJLJLB.Back"
  },
  "ExtendRule" : null,
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLYJYJCSJLJLB/bo-dgmomglyjyjcsjljlb-back/metadata/be",
  "ExtendProperty" : "{\"enableEntryBills\":false}",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}