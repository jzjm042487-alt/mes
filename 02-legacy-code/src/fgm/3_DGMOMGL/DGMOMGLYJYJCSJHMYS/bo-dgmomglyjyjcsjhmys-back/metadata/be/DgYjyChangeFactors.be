{
  "Header" : {
    "Code" : "DgYjyChangeFactors",
    "Type" : "GSPBusinessEntity",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLYJYJCSJHMYS.DGMOMGLYJYJCSJHMYS.Back",
    "CertId" : null,
    "Name" : "换模因素",
    "FileName" : "DgYjyChangeFactors.be",
    "BizobjectID" : "3c5605d9-c884-3584-860d-95df3de675eb",
    "Language" : null,
    "Extendable" : false,
    "ID" : "1168b613-5f92-42b2-b234-38a5c4859949",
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
      "ID" : "44ba1714-b5c2-4218-8f5c-c875f4ac0768",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYXTSJGCJM.DGMOMGLHQYXTSJGCJM.Back",
      "Code" : "GCJMHQYGZZXGL",
      "Name" : "工作中心管理",
      "Type" : "GSPBusinessEntity",
      "BizobjectID" : "2e2ccf34-0f08-1439-96bc-32e2296a3710"
    }
  }, {
    "DependentMetadata" : {
      "ID" : "a19a80e6-f67c-4c6d-88fb-38a1fb5fc6ab",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLYJYZZJGCXGL.DGMOMGLYJYZZJGCXGL.Back",
      "Code" : "DgYjylineManagement",
      "Name" : "产线管理",
      "Type" : "GSPBusinessEntity",
      "BizobjectID" : "a4bc2869-0e6f-8bef-83c4-1456da4580bf"
    }
  }, {
    "DependentMetadata" : {
      "ID" : "a8cc465b-7ff6-4011-bd9e-887a50ac5cbe",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLYJYJCSJHMYS.DGMOMGLYJYJCSJHMYS.Back",
      "Code" : "DgYjyChangeFactors.be",
      "Name" : "DgYjyChangeFactors.be",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "3c5605d9-c884-3584-860d-95df3de675eb"
    }
  } ],
  "Content" : {
    "ID" : "1168b613-5f92-42b2-b234-38a5c4859949",
    "Code" : "DgYjyChangeFactors",
    "Name" : "换模因素",
    "GeneratingAssembly" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLYJYJCSJHMYS.DGMOMGLYJYJCSJHMYS.Back",
    "IsUseNamespaceConfig" : true,
    "VersionControlInfo" : {
      "VersionControlElementId" : "6561ff66-7d12-4ac2-883e-a5c7b0c2b7d7"
    },
    "IsSimplifyGen" : true,
    "MainObject" : {
      "ID" : "e9fb39aa-6629-4357-ae0b-9136e713ab6e",
      "Code" : "DgYjyChangeFactors",
      "Name" : "换模因素",
      "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLYJYJCSJHMYS.DGMOMGLYJYJCSJHMYS.Back.DgYjyChangeFactors.DgYjyChangeFactors",
      "ContainElements" : [ {
        "ID" : "fcc801b6-f847-4197-a16a-50a90c4db7e1",
        "LabelID" : "ID",
        "ChildAssociations" : [ ],
        "ColumnID" : "96b1da72-459b-4f80-a647-ad232bde5353",
        "Code" : "ID",
        "Name" : "主键",
        "MDataType" : "String",
        "Length" : 36,
        "IsRequire" : true,
        "EnableRtrim" : true
      }, {
        "ID" : "6561ff66-7d12-4ac2-883e-a5c7b0c2b7d7",
        "LabelID" : "Version",
        "ChildAssociations" : [ ],
        "ColumnID" : "c047f40b-e35f-40f3-a3fb-1e7a8df707b7",
        "Code" : "Version",
        "Name" : "版本",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "c5fa66e3-e705-482f-bbfd-ed4f0d6a377b",
        "LabelID" : "MomBy1",
        "ChildAssociations" : [ ],
        "ColumnID" : "8dc8aec7-89cc-4ffb-a541-a92ecf8cbe03",
        "Code" : "MomBy1",
        "Name" : "备用字段1",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "c7ad3c91-9860-463e-93d8-b227ad6b4f80",
        "LabelID" : "MomBy2",
        "ChildAssociations" : [ ],
        "ColumnID" : "121fbc08-b296-402e-89ca-534763664197",
        "Code" : "MomBy2",
        "Name" : "备用字段2",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "279ed340-f137-4b89-9308-d69cdf16b614",
        "LabelID" : "MomBy3",
        "ChildAssociations" : [ ],
        "ColumnID" : "927daae0-2a5d-4f4a-b4ab-4526136310f7",
        "Code" : "MomBy3",
        "Name" : "备用字段3",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "66dab960-4f9f-4994-82e0-499feff7195b",
        "LabelID" : "MomBy4",
        "ChildAssociations" : [ ],
        "ColumnID" : "777a8afa-34b8-4475-9cfd-a105cc48c968",
        "Code" : "MomBy4",
        "Name" : "备用字段4",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "4637becc-5f40-48c8-856c-7d4ff071712c",
        "LabelID" : "MomBy5",
        "ChildAssociations" : [ ],
        "ColumnID" : "98356687-eb82-4218-9dc9-0b7652ff4e48",
        "Code" : "MomBy5",
        "Name" : "备用字段5",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "0063b90e-db54-4e9b-9214-ea7cd7c5ab62",
        "LabelID" : "MomBy6",
        "ChildAssociations" : [ ],
        "ColumnID" : "e29ebc04-b337-4452-8bcd-9dac080175ac",
        "Code" : "MomBy6",
        "Name" : "备用字段6",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "57bb8121-872d-4788-a96a-9687665928b0",
        "LabelID" : "MomBy7",
        "ChildAssociations" : [ ],
        "ColumnID" : "03a9e509-161e-40ce-b6b3-33946ee94c0e",
        "Code" : "MomBy7",
        "Name" : "备用字段7",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "e30ee749-93f2-4696-988e-40364e1f5a3b",
        "LabelID" : "MomBy8",
        "ChildAssociations" : [ ],
        "ColumnID" : "8c304d86-e936-4266-b827-4a6949366ea6",
        "Code" : "MomBy8",
        "Name" : "备用字段8",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "a3f5abaa-21bd-4103-8409-36a6ed4b39ab",
        "LabelID" : "MomBy9",
        "ChildAssociations" : [ ],
        "ColumnID" : "d334945f-2733-432c-82c1-0d7a43c84e29",
        "Code" : "MomBy9",
        "Name" : "备用字段9",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "1ed2b832-94d4-41ff-8cee-3544a773d5c7",
        "LabelID" : "MomBy10",
        "ChildAssociations" : [ ],
        "ColumnID" : "c7426c19-2a1b-47b2-ba59-300d41ae346a",
        "Code" : "MomBy10",
        "Name" : "备用字段10",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "56d0b92e-1234-4fc9-87fc-b1d883e95ccf",
        "LabelID" : "MomCreateEdit",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "b7472784-8e05-4118-b7cf-dc999b59d052",
          "LabelID" : "MomCreateEdit_CreatedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "0999b7c8-15c2-45e6-b9cc-2423ec2d7839",
          "Code" : "MomCreateEdit_CreatedBy",
          "Name" : "创建人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "32b0254b-61e8-4639-ab70-b7d36a1b55e1",
          "LabelID" : "MomCreateEdit_CreatedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "9720562d-5c73-445d-8d7a-79aa60ba3afc",
          "Code" : "MomCreateEdit_CreatedOn",
          "Name" : "创建时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "4932c504-3abf-41e6-97e3-6f82d17d4592",
          "LabelID" : "MomCreateEdit_LastChangedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "3693f70f-7043-48b4-81dc-001ead9941d9",
          "Code" : "MomCreateEdit_LastChangedBy",
          "Name" : "最后修改人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "c7ca6b6f-0dd4-41a6-9645-68734885a5a3",
          "LabelID" : "MomCreateEdit_LastChangedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "0b6d0e1a-722e-4bd6-959e-61284fa1d816",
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
          "4932c504-3abf-41e6-97e3-6f82d17d4592" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
        }, {
          "c7ca6b6f-0dd4-41a6-9645-68734885a5a3" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
        }, {
          "b7472784-8e05-4118-b7cf-dc999b59d052" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
        }, {
          "32b0254b-61e8-4639-ab70-b7d36a1b55e1" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
        } ]
      }, {
        "ID" : "e6b11132-1521-440c-9c48-099092fdf4af",
        "LabelID" : "MomDataState",
        "ChildAssociations" : [ ],
        "ColumnID" : "ece768e8-699a-4447-8edf-85025925790b",
        "Code" : "MomDataState",
        "Name" : "数据状态(0:有效，1:无效)",
        "MDataType" : "Boolean",
        "Length" : 1,
        "EnableRtrim" : true
      }, {
        "ID" : "8e407484-eb18-44d9-9cbe-476f2e871b03",
        "LabelID" : "MomFactoryName",
        "ChildAssociations" : [ {
          "ID" : "224fe727-ab19-4106-b7ed-0e4f3ff22d14",
          "RefElementCollection" : [ {
            "ID" : "ed5ca8a5-bbac-417d-b150-6319db7ed3a1",
            "LabelID" : "MomFactoryName_MomFactoryName",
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
            "TargetElement" : "8e407484-eb18-44d9-9cbe-476f2e871b03",
            "TargetElementDisplay" : "所属工厂"
          } ],
          "DeleteRuleType" : 1,
          "AssoModelInfo" : {
            "MainObjCode" : "GCJMSYMGCGL",
            "ModelConfigId" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYXTSJGCJM.DGMOMGLHQYXTSJGCJM.Back.GCJMSYMGCGL"
          }
        } ],
        "ColumnID" : "3f0daddc-5aaa-424d-a277-f2f0982ed611",
        "Code" : "MomFactoryName",
        "Name" : "所属工厂",
        "ObjectType" : "Association",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "4957cec1-f72e-456b-846f-138e972228de",
        "LabelID" : "MomWorkCenterName",
        "ChildAssociations" : [ {
          "ID" : "2a59c843-bfe7-4ca7-b7c9-b0ce77138175",
          "RefElementCollection" : [ {
            "ID" : "ecad6511-ec07-4ce0-82c6-de267d038a59",
            "LabelID" : "MomWorkCenterName_MomWorkCenterName",
            "ChildAssociations" : [ ],
            "ColumnID" : "9011f8bb-bfc5-4999-844f-8c51f426f646",
            "Code" : "MomWorkCenterName",
            "Name" : "工作中心名称",
            "MDataType" : "String",
            "Length" : 255,
            "IsRefElement" : true,
            "RefElementID" : "351d7852-b736-427c-9e7c-c541f44c6a88",
            "EnableRtrim" : true
          } ],
          "RefModelID" : "44ba1714-b5c2-4218-8f5c-c875f4ac0768",
          "RefModelName" : "工作中心管理",
          "RefModelCode" : "GCJMHQYGZZXGL",
          "RefModelPkgName" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYXTSJGCJM.DGMOMGLHQYXTSJGCJM.Back",
          "RefObjectID" : "b2f0d614-3a4d-48cb-be90-930d7df96edb",
          "RefObjectCode" : "GCJMHQYGZZXGL",
          "RefObjectName" : "工作中心管理",
          "KeyCollection" : [ {
            "RefDataModelName" : "",
            "SourceElement" : "507e90cf-584e-48b2-a355-3f460da40883",
            "SourceElementDisplay" : "主键",
            "TargetElement" : "4957cec1-f72e-456b-846f-138e972228de",
            "TargetElementDisplay" : "所属工作中心"
          } ],
          "DeleteRuleType" : 1,
          "AssoModelInfo" : {
            "MainObjCode" : "GCJMHQYGZZXGL",
            "ModelConfigId" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYXTSJGCJM.DGMOMGLHQYXTSJGCJM.Back.GCJMHQYGZZXGL"
          }
        } ],
        "ColumnID" : "cf724e6e-557d-41df-9539-e02c202fa7af",
        "Code" : "MomWorkCenterName",
        "Name" : "所属工作中心",
        "ObjectType" : "Association",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "45bfdf4f-aa1e-4f20-b235-67e52cba3aae",
        "LabelID" : "MomChangeFactors",
        "ChildAssociations" : [ ],
        "ColumnID" : "1105acad-1008-4c37-84d7-166c0efed3fb",
        "Code" : "MomChangeFactors",
        "Name" : "换模因素",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLYJYJCSJHMYS.DGMOMGLYJYJCSJHMYS.Back.DgYjyChangeFactors.DgYjyChangeFactors.MomChangeFactors.0",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "0",
          "Value" : "0",
          "Name" : "管子外径变化"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLYJYJCSJHMYS.DGMOMGLYJYJCSJHMYS.Back.DgYjyChangeFactors.DgYjyChangeFactors.MomChangeFactors.1",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "1",
          "Value" : "1",
          "Name" : "管子壁厚变换 "
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLYJYJCSJHMYS.DGMOMGLYJYJCSJHMYS.Back.DgYjyChangeFactors.DgYjyChangeFactors.MomChangeFactors.2",
          "Index" : 2,
          "IsDefaultEnum" : false,
          "StringIndex" : "2",
          "Value" : "2",
          "Name" : "弯管半径变化"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLYJYJCSJHMYS.DGMOMGLYJYJCSJHMYS.Back.DgYjyChangeFactors.DgYjyChangeFactors.MomChangeFactors.3",
          "Index" : 3,
          "IsDefaultEnum" : false,
          "StringIndex" : "3",
          "Value" : "3",
          "Name" : "管子规格变化"
        } ]
      }, {
        "ID" : "6d715d07-0f2d-4b52-bd22-d14c848f1265",
        "LabelID" : "MomChangeTimes",
        "ChildAssociations" : [ ],
        "ColumnID" : "a35dcd04-699c-4e9b-b163-13a09437673b",
        "Code" : "MomChangeTimes",
        "Name" : "换模时间",
        "MDataType" : "Decimal",
        "Length" : 18,
        "Precision" : 2,
        "IsRequire" : true,
        "EnableRtrim" : true
      }, {
        "ID" : "571c4e46-1fa3-4c85-99ec-4fd9f017df46",
        "LabelID" : "MomLineManagemen",
        "ChildAssociations" : [ {
          "ID" : "385ebe7b-42da-49a4-ae9a-79c9e874338d",
          "RefElementCollection" : [ {
            "ID" : "dab4ee4a-1c0d-4001-816c-c0627ad0f33a",
            "LabelID" : "MomLineManagemen_MomLineName",
            "ChildAssociations" : [ ],
            "ColumnID" : "ab412256-4ace-4bc2-8165-06d6e4e03903",
            "Code" : "MomLineName",
            "Name" : "产线名称",
            "MDataType" : "String",
            "Length" : 255,
            "IsRefElement" : true,
            "RefElementID" : "83841b11-4bac-49cb-8c3f-5e248d225d37",
            "EnableRtrim" : true
          } ],
          "RefModelID" : "a19a80e6-f67c-4c6d-88fb-38a1fb5fc6ab",
          "RefModelName" : "产线管理",
          "RefModelCode" : "DgYjylineManagement",
          "RefModelPkgName" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLYJYZZJGCXGL.DGMOMGLYJYZZJGCXGL.Back",
          "RefObjectID" : "ce71954f-1c58-4aeb-9e9e-48aac31ef128",
          "RefObjectCode" : "DgYjylineManagement",
          "RefObjectName" : "产线管理",
          "KeyCollection" : [ {
            "RefDataModelName" : "",
            "SourceElement" : "fd283362-a5da-4747-b866-f0dae331f714",
            "SourceElementDisplay" : "主键",
            "TargetElement" : "571c4e46-1fa3-4c85-99ec-4fd9f017df46",
            "TargetElementDisplay" : "产线管理"
          } ],
          "AssoModelInfo" : {
            "MainObjCode" : "DgYjylineManagement",
            "ModelConfigId" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLYJYZZJGCXGL.DGMOMGLYJYZZJGCXGL.Back.DgYjylineManagement"
          }
        } ],
        "ColumnID" : "381548d3-5dd3-429b-a865-c9aca912863e",
        "Code" : "MomLineManagemen",
        "Name" : "产线管理",
        "ObjectType" : "Association",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "3eb939cb-79cc-4155-87a8-bb205edf3c43",
        "LabelID" : "MomChangeTime",
        "ChildAssociations" : [ ],
        "ColumnID" : "09e6aa04-009b-488e-bf21-f5a5ce776b30",
        "Code" : "MomChangeTime",
        "Name" : "MOMCHANGETIME",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      } ],
      "RefObjectName" : "1e5c513e-a778-46c1-b998-d3ae847cb4cf",
      "LogicDeleteControlInfo" : {
        "EnableLogicDelete" : true,
        "LogicDeleteControlElementId" : "e6b11132-1521-440c-9c48-099092fdf4af"
      },
      "ColumnGenerateID" : {
        "ColumnParameters" : [ ],
        "ElementID" : "fcc801b6-f847-4197-a16a-50a90c4db7e1",
        "GenerateType" : "Guid"
      },
      "ContainConstraints" : [ {
        "ID" : "5344013b-57ab-4b48-a058-ccaa41c6da95",
        "Code" : "HMYS",
        "Name" : "工作中心下的换模因素",
        "ConstraintMessage" : "工作中心换模因素不能重复",
        "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLYJYJCSJHMYS.DGMOMGLYJYJCSJHMYS.Back.DgYjyChangeFactors.DgYjyChangeFactors.HMYS",
        "ElementList" : [ {
          "ID" : "4957cec1-f72e-456b-846f-138e972228de",
          "LabelID" : "MomWorkCenterName",
          "ChildAssociations" : [ {
            "ID" : "2a59c843-bfe7-4ca7-b7c9-b0ce77138175",
            "RefElementCollection" : [ {
              "ID" : "ecad6511-ec07-4ce0-82c6-de267d038a59",
              "LabelID" : "MomWorkCenterName_MomWorkCenterName",
              "ChildAssociations" : [ ],
              "ColumnID" : "9011f8bb-bfc5-4999-844f-8c51f426f646",
              "Code" : "MomWorkCenterName",
              "Name" : "工作中心名称",
              "MDataType" : "String",
              "Length" : 255,
              "IsRefElement" : true,
              "RefElementID" : "351d7852-b736-427c-9e7c-c541f44c6a88",
              "EnableRtrim" : true
            } ],
            "RefModelID" : "44ba1714-b5c2-4218-8f5c-c875f4ac0768",
            "RefModelName" : "工作中心管理",
            "RefModelCode" : "GCJMHQYGZZXGL",
            "RefModelPkgName" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYXTSJGCJM.DGMOMGLHQYXTSJGCJM.Back",
            "RefObjectID" : "b2f0d614-3a4d-48cb-be90-930d7df96edb",
            "RefObjectCode" : "GCJMHQYGZZXGL",
            "RefObjectName" : "工作中心管理",
            "KeyCollection" : [ {
              "RefDataModelName" : "",
              "SourceElement" : "507e90cf-584e-48b2-a355-3f460da40883",
              "SourceElementDisplay" : "主键",
              "TargetElement" : "4957cec1-f72e-456b-846f-138e972228de",
              "TargetElementDisplay" : "所属工作中心"
            } ],
            "DeleteRuleType" : 1,
            "AssoModelInfo" : {
              "MainObjCode" : "GCJMHQYGZZXGL",
              "ModelConfigId" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYXTSJGCJM.DGMOMGLHQYXTSJGCJM.Back.GCJMHQYGZZXGL"
            }
          } ],
          "ColumnID" : "cf724e6e-557d-41df-9539-e02c202fa7af",
          "Code" : "MomWorkCenterName",
          "Name" : "所属工作中心",
          "ObjectType" : "Association",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "45bfdf4f-aa1e-4f20-b235-67e52cba3aae",
          "LabelID" : "MomChangeFactors",
          "ChildAssociations" : [ ],
          "ColumnID" : "1105acad-1008-4c37-84d7-166c0efed3fb",
          "Code" : "MomChangeFactors",
          "Name" : "换模因素",
          "ObjectType" : "Enum",
          "MDataType" : "String",
          "Length" : 255,
          "EnableRtrim" : true,
          "EnumIndexType" : 1,
          "ContainEnumValues" : [ {
            "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLYJYJCSJHMYS.DGMOMGLYJYJCSJHMYS.Back.DgYjyChangeFactors.DgYjyChangeFactors.MomChangeFactors.0",
            "Index" : 0,
            "IsDefaultEnum" : true,
            "StringIndex" : "0",
            "Value" : "0",
            "Name" : "管子外径变化"
          }, {
            "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLYJYJCSJHMYS.DGMOMGLYJYJCSJHMYS.Back.DgYjyChangeFactors.DgYjyChangeFactors.MomChangeFactors.1",
            "Index" : 1,
            "IsDefaultEnum" : false,
            "StringIndex" : "1",
            "Value" : "1",
            "Name" : "管子壁厚变换 "
          }, {
            "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLYJYJCSJHMYS.DGMOMGLYJYJCSJHMYS.Back.DgYjyChangeFactors.DgYjyChangeFactors.MomChangeFactors.2",
            "Index" : 2,
            "IsDefaultEnum" : false,
            "StringIndex" : "2",
            "Value" : "2",
            "Name" : "弯管半径变化"
          }, {
            "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLYJYJCSJHMYS.DGMOMGLYJYJCSJHMYS.Back.DgYjyChangeFactors.DgYjyChangeFactors.MomChangeFactors.3",
            "Index" : 3,
            "IsDefaultEnum" : false,
            "StringIndex" : "3",
            "Value" : "3",
            "Name" : "管子规格变化"
          } ]
        } ]
      } ],
      "BelongModelID" : "1168b613-5f92-42b2-b234-38a5c4859949"
    },
    "Variables" : {
      "ID" : "46c472f2-9345-4175-9706-5a9cb2e5984c",
      "Code" : "DgYjyChangeFactorsVariable",
      "Name" : "换模因素变量",
      "I18nResourceInfoPrefix" : ""
    },
    "ComponentAssemblyName" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLYJYJCSJHMYS.DGMOMGLYJYJCSJHMYS.Back"
  },
  "ExtendRule" : null,
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLYJYJCSJHMYS/bo-dgmomglyjyjcsjhmys-back/metadata/be",
  "ExtendProperty" : "{\"enableEntryBills\":false}",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}