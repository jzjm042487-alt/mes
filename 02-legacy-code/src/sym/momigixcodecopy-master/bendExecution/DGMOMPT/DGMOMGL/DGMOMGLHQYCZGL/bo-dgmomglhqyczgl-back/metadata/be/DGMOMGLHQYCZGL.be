{
  "Header" : {
    "Code" : "DGMOMGLHQYCZGL",
    "Type" : "GSPBusinessEntity",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYCZGL.DGMOMGLHQYCZGL.Back",
    "CertId" : null,
    "Name" : "材质管理",
    "FileName" : "DGMOMGLHQYCZGL.be",
    "BizobjectID" : "7537d44a-c3b7-86bb-8dbe-7d812c3a728b",
    "Language" : null,
    "Extendable" : false,
    "ID" : "fffe22d5-f1ce-43d5-be98-e8fb5d4164d5",
    "IsTranslating" : false
  },
  "Refs" : [ {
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
      "ID" : "8296dfc3-0149-48d9-86ae-457f18dc1df7",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYCZGL.DGMOMGLHQYCZGL.Back",
      "Code" : "DGMOMGLHQYCZGL.be",
      "Name" : "DGMOMGLHQYCZGL.be",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "7537d44a-c3b7-86bb-8dbe-7d812c3a728b"
    }
  } ],
  "Content" : {
    "ID" : "fffe22d5-f1ce-43d5-be98-e8fb5d4164d5",
    "Code" : "DGMOMGLHQYCZGL",
    "Name" : "材质管理",
    "GeneratingAssembly" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYCZGL.DGMOMGLHQYCZGL.Back",
    "IsUseNamespaceConfig" : true,
    "VersionControlInfo" : {
      "VersionControlElementId" : "cf6b09c9-1375-4060-8d99-a3ee5dcb3aaa"
    },
    "IsSimplifyGen" : true,
    "MainObject" : {
      "ID" : "b1b003da-a48f-4b75-9508-0f5a8e426b9c",
      "Code" : "DGMOMGLHQYCZGL",
      "Name" : "材质管理",
      "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYCZGL.DGMOMGLHQYCZGL.Back.DGMOMGLHQYCZGL.DGMOMGLHQYCZGL",
      "ContainElements" : [ {
        "ID" : "b75987d7-2730-45b8-8208-9dd3dff91298",
        "LabelID" : "ID",
        "ChildAssociations" : [ ],
        "ColumnID" : "ce9bf35e-2bcd-450d-b337-1aa3455ca029",
        "Code" : "ID",
        "Name" : "主键",
        "MDataType" : "String",
        "Length" : 36,
        "IsRequire" : true,
        "EnableRtrim" : true
      }, {
        "ID" : "cf6b09c9-1375-4060-8d99-a3ee5dcb3aaa",
        "LabelID" : "Version",
        "ChildAssociations" : [ ],
        "ColumnID" : "706f8b0f-3d6e-49bd-9267-4081e2ad4a1e",
        "Code" : "Version",
        "Name" : "版本",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "9ca454a9-78fc-4327-a2c5-006186a00031",
        "LabelID" : "MomMaterialPage",
        "ChildAssociations" : [ ],
        "ColumnID" : "6bff2f5b-bd8c-43d0-a559-3bb7b903d044",
        "Code" : "MomMaterialPage",
        "Name" : "材料分类",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "674e90fc-7c19-4a56-ae7d-326e65904089",
        "LabelID" : "MomMaterialType",
        "ChildAssociations" : [ ],
        "ColumnID" : "25790e6b-27c2-49ca-89ce-a9d35db3b7e7",
        "Code" : "MomMaterialType",
        "Name" : "材料类型",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYCZGL.DGMOMGLHQYCZGL.Back.DGMOMGLHQYCZGL.DGMOMGLHQYCZGL.MomMaterialType.0",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "0",
          "Value" : "0",
          "Name" : "合金钢"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYCZGL.DGMOMGLHQYCZGL.Back.DGMOMGLHQYCZGL.DGMOMGLHQYCZGL.MomMaterialType.1",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "1",
          "Value" : "1",
          "Name" : "非合金钢"
        } ]
      }, {
        "ID" : "f4069653-b16a-4bbf-a1a5-84e11c011be9",
        "LabelID" : "MomMaterialQuality",
        "ChildAssociations" : [ ],
        "ColumnID" : "4c030e77-1429-499c-b329-2f80e020a307",
        "Code" : "MomMaterialQuality",
        "Name" : "材质",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "b9fc8ad1-253e-4e40-853e-0ceb6c3b1345",
        "LabelID" : "MomWorkshop",
        "ChildAssociations" : [ {
          "ID" : "96bf998a-63b6-46c9-b699-100fe258d61e",
          "RefElementCollection" : [ {
            "ID" : "71e31903-d8c8-4ef3-a77b-39a7ec91f2d3",
            "LabelID" : "MomWorkshop_ID",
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
            "ID" : "f0390b3a-f82a-477c-af07-ed18463d0211",
            "LabelID" : "MomWorkshop_MomFactoryName",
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
            "TargetElement" : "b9fc8ad1-253e-4e40-853e-0ceb6c3b1345",
            "TargetElementDisplay" : "所属车间"
          } ],
          "AssoModelInfo" : {
            "MainObjCode" : "GCJMSYMGCGL",
            "ModelConfigId" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYXTSJGCJM.DGMOMGLHQYXTSJGCJM.Back.GCJMSYMGCGL"
          }
        } ],
        "ColumnID" : "6f2cc085-9bc7-4f42-8aaa-0f83b3cd8a5e",
        "Code" : "MomWorkshop",
        "Name" : "所属车间",
        "ObjectType" : "Association",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "2492e636-c302-485b-928d-33a9fb82de18",
        "LabelID" : "MomMark",
        "ChildAssociations" : [ ],
        "ColumnID" : "7ef5e6d4-51d8-4f1e-b2eb-227e276c7bba",
        "Code" : "MomMark",
        "Name" : "牌号",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "3440649e-61e8-43fa-9d5b-45af8b0d2635",
        "LabelID" : "MomRemark",
        "ChildAssociations" : [ ],
        "ColumnID" : "fd6a94bb-670f-4339-9f06-f63ac593802c",
        "Code" : "MomRemark",
        "Name" : "备注",
        "MDataType" : "String",
        "Length" : 5200,
        "EnableRtrim" : true
      }, {
        "ID" : "de5f59d6-ac05-4448-afcd-7c11f89e89c6",
        "LabelID" : "MomBy1",
        "ChildAssociations" : [ ],
        "ColumnID" : "3cfceba0-03ae-433b-a083-d18dd5828b0e",
        "Code" : "MomBy1",
        "Name" : "备用字段1",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "613824d7-0b69-4527-afdd-2ef5fe2e9964",
        "LabelID" : "MomBy2",
        "ChildAssociations" : [ ],
        "ColumnID" : "2644562f-61dd-4da7-8278-2c08a974acc0",
        "Code" : "MomBy2",
        "Name" : "备用字段2",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "f46ef202-0230-42d6-b141-a52d688b9b47",
        "LabelID" : "MomBy3",
        "ChildAssociations" : [ ],
        "ColumnID" : "ba6aa07b-669c-411b-a821-454cb9a30758",
        "Code" : "MomBy3",
        "Name" : "备用字段3",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "0ac43aae-885d-4fd7-b996-09a2210ded1d",
        "LabelID" : "MomBy4",
        "ChildAssociations" : [ ],
        "ColumnID" : "e76d6cd3-5df6-4c17-a8b6-851456c8a69c",
        "Code" : "MomBy4",
        "Name" : "备用字段4",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "d7ce956b-5682-4eb6-b794-4c5408328ef7",
        "LabelID" : "MomBy5",
        "ChildAssociations" : [ ],
        "ColumnID" : "425ef406-4508-42b1-91ed-4f18ec21ea54",
        "Code" : "MomBy5",
        "Name" : "备用字段5",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "1da97a30-8715-409b-99e7-b0c53b097346",
        "LabelID" : "MomBy6",
        "ChildAssociations" : [ ],
        "ColumnID" : "2d0c5957-8a3b-4182-86a4-87a6df756081",
        "Code" : "MomBy6",
        "Name" : "备用字段6",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "ebef048e-2a7b-4faf-85a3-c80f948fe61f",
        "LabelID" : "MomBy7",
        "ChildAssociations" : [ ],
        "ColumnID" : "bb36a6e3-7333-4a0c-b818-4a253b361fbe",
        "Code" : "MomBy7",
        "Name" : "备用字段7",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "47ecc204-42f9-4e72-9747-33f0fd4233cf",
        "LabelID" : "MomBy8",
        "ChildAssociations" : [ ],
        "ColumnID" : "7a25be7b-47a4-4364-a3e7-4faab3d276a1",
        "Code" : "MomBy8",
        "Name" : "备用字段8",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "da330e12-6443-4e63-9d43-d784d77cac11",
        "LabelID" : "MomBy9",
        "ChildAssociations" : [ ],
        "ColumnID" : "42497474-0fc6-469d-a999-79af1e426273",
        "Code" : "MomBy9",
        "Name" : "备用字段9",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "d3af7325-61e2-4084-8a9e-f032571d1056",
        "LabelID" : "MomBy10",
        "ChildAssociations" : [ ],
        "ColumnID" : "a3d90c7f-52a5-4c87-8ce6-82502c730a19",
        "Code" : "MomBy10",
        "Name" : "备用字段10",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "a7b0de8f-07dc-4ab9-951d-e79ff63dbd85",
        "LabelID" : "MomCreateEdit",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "981d63e5-4025-4767-b0ba-dd25258cf740",
          "LabelID" : "MomCreateEdit_CreatedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "ebe354c0-4781-492f-b692-243145797685",
          "Code" : "MomCreateEdit_CreatedBy",
          "Name" : "创建人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "554bda7c-69e3-494d-947b-8cb4c7316084",
          "LabelID" : "MomCreateEdit_CreatedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "53e87d4e-be86-4bad-ab2a-2cca86755921",
          "Code" : "MomCreateEdit_CreatedOn",
          "Name" : "创建时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "d8b455b7-0501-4a20-8fe6-5516b945a9f0",
          "LabelID" : "MomCreateEdit_LastChangedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "9d1bd7e4-86db-48bc-8e30-3ac1fd715666",
          "Code" : "MomCreateEdit_LastChangedBy",
          "Name" : "最后修改人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "a58e0dff-c075-4f6f-9858-906e30a163bc",
          "LabelID" : "MomCreateEdit_LastChangedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "cde1fca8-8dc8-43e1-90ad-574fad19ffbb",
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
          "554bda7c-69e3-494d-947b-8cb4c7316084" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
        }, {
          "981d63e5-4025-4767-b0ba-dd25258cf740" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
        }, {
          "a58e0dff-c075-4f6f-9858-906e30a163bc" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
        }, {
          "d8b455b7-0501-4a20-8fe6-5516b945a9f0" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
        } ]
      }, {
        "ID" : "5ba1d72f-a996-4b4e-89e7-c001f405e298",
        "LabelID" : "MomlsAbandon",
        "ChildAssociations" : [ ],
        "ColumnID" : "6a6253a7-3868-4f57-8058-a3adaad457c3",
        "Code" : "MomlsAbandon",
        "Name" : "是否弃用(0:否，1: 是)",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "4199492c-e5c4-4c04-843a-da339cb6af69",
        "LabelID" : "MomDataState",
        "ChildAssociations" : [ ],
        "ColumnID" : "99410147-969b-49f4-8c5d-a1840ad25ade",
        "Code" : "MomDataState",
        "Name" : "数据状态(0:有效，1:无效)",
        "MDataType" : "Boolean",
        "Length" : 1,
        "EnableRtrim" : true
      }, {
        "ID" : "1e8224c3-6487-4617-90c6-67c4a702cc32",
        "LabelID" : "MomSpecifiCations",
        "ChildAssociations" : [ ],
        "ColumnID" : "d904f61f-dfd7-4d93-93f9-1d3bc4fc2790",
        "Code" : "MomSpecifiCations",
        "Name" : "规格",
        "MDataType" : "String",
        "Length" : 3000,
        "EnableRtrim" : true
      }, {
        "ID" : "d7bdc32a-0675-4457-b008-a06e4e07e4c3",
        "LabelID" : "MomGroove",
        "ChildAssociations" : [ ],
        "ColumnID" : "b85a3bb3-5fe9-4073-a14e-4195b643139f",
        "Code" : "MomGroove",
        "Name" : "坡口",
        "MDataType" : "String",
        "Length" : 3000,
        "EnableRtrim" : true
      }, {
        "ID" : "c35db9f6-7e08-4546-bc58-8c179704e180",
        "LabelID" : "MomIsYDCheck",
        "ChildAssociations" : [ ],
        "ColumnID" : "12000781-91a7-477a-9f52-2fe25e585ec1",
        "Code" : "MomIsYDCheck",
        "Name" : "是否硬度检测",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYCZGL.DGMOMGLHQYCZGL.Back.DGMOMGLHQYCZGL.DGMOMGLHQYCZGL.MomIsYDCheck.0",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "0",
          "Value" : "0",
          "Name" : "否"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYCZGL.DGMOMGLHQYCZGL.Back.DGMOMGLHQYCZGL.DGMOMGLHQYCZGL.MomIsYDCheck.1",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "1",
          "Value" : "1",
          "Name" : "是"
        } ]
      }, {
        "ID" : "20ac2024-aee7-4d34-bc76-4ffed2df5100",
        "LabelID" : "MomHardnessTop",
        "ChildAssociations" : [ ],
        "ColumnID" : "217caef1-b5d0-49dc-a942-0e64d474fd7a",
        "Code" : "MomHardnessTop",
        "Name" : "硬度值上限",
        "MDataType" : "Decimal",
        "Length" : 18,
        "Precision" : 2,
        "EnableRtrim" : true
      }, {
        "ID" : "1f2c57e0-a1e7-42c4-b5aa-f52c07f40041",
        "LabelID" : "MomHardnessBot",
        "ChildAssociations" : [ ],
        "ColumnID" : "f8da64c1-3fe2-4260-bbcb-a968c7b68fd8",
        "Code" : "MomHardnessBot",
        "Name" : "硬度值下限",
        "MDataType" : "Decimal",
        "Length" : 18,
        "Precision" : 2,
        "EnableRtrim" : true
      }, {
        "ID" : "aac9ab7b-8c75-4282-b27b-85a96c77e1f4",
        "LabelID" : "MomHardnessBc",
        "ChildAssociations" : [ ],
        "ColumnID" : "b54e2e95-e884-494c-b8ce-9ab4b1a11bd1",
        "Code" : "MomHardnessBc",
        "Name" : "硬度补偿值",
        "MDataType" : "Decimal",
        "Length" : 18,
        "Precision" : 2,
        "EnableRtrim" : true
      }, {
        "ID" : "e2c66264-d45e-4ba3-bab7-1de993aece3e",
        "LabelID" : "MomYTHMaterial",
        "ChildAssociations" : [ ],
        "ColumnID" : "9eb5c1bc-711a-450a-ad04-0625edb1684c",
        "Code" : "MomYTHMaterial",
        "Name" : "一体化材质",
        "MDataType" : "String",
        "Length" : 3600,
        "EnableRtrim" : true
      }, {
        "ID" : "3069d2c6-627c-4eb5-88cd-f474920788e4",
        "LabelID" : "MomIsPostHeating",
        "ChildAssociations" : [ ],
        "ColumnID" : "bb52b096-d156-44f7-abe7-ceba8046f1fd",
        "Code" : "MomIsPostHeating",
        "Name" : "是否后热（101技术员）",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYCZGL.DGMOMGLHQYCZGL.Back.DGMOMGLHQYCZGL.DGMOMGLHQYCZGL.MomIsPostHeating.0",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "0",
          "Value" : "0",
          "Name" : "是"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYCZGL.DGMOMGLHQYCZGL.Back.DGMOMGLHQYCZGL.DGMOMGLHQYCZGL.MomIsPostHeating.1",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "1",
          "Value" : "1",
          "Name" : "否"
        } ]
      } ],
      "RefObjectName" : "0bf8f6c6-d2ff-4281-9faf-5774a4a49234",
      "LogicDeleteControlInfo" : {
        "EnableLogicDelete" : true,
        "LogicDeleteControlElementId" : "4199492c-e5c4-4c04-843a-da339cb6af69"
      },
      "ColumnGenerateID" : {
        "ColumnParameters" : [ ],
        "ElementID" : "b75987d7-2730-45b8-8208-9dd3dff91298",
        "GenerateType" : "Guid"
      },
      "ContainConstraints" : [ {
        "ID" : "80860910-2472-4eba-be0f-779e4fe66536",
        "Code" : "ciazhi",
        "Name" : "材质约束",
        "I18nResourceInfoPrefix" : "",
        "ElementList" : [ {
          "ID" : "f4069653-b16a-4bbf-a1a5-84e11c011be9",
          "LabelID" : "MomMaterialQuality",
          "ChildAssociations" : [ ],
          "ColumnID" : "4c030e77-1429-499c-b329-2f80e020a307",
          "Code" : "MomMaterialQuality",
          "Name" : "材质",
          "MDataType" : "String",
          "Length" : 255,
          "EnableRtrim" : true
        }, {
          "ID" : "b9fc8ad1-253e-4e40-853e-0ceb6c3b1345",
          "LabelID" : "MomWorkshop",
          "ChildAssociations" : [ {
            "ID" : "96bf998a-63b6-46c9-b699-100fe258d61e",
            "RefElementCollection" : [ {
              "ID" : "71e31903-d8c8-4ef3-a77b-39a7ec91f2d3",
              "LabelID" : "MomWorkshop_ID",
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
              "ID" : "f0390b3a-f82a-477c-af07-ed18463d0211",
              "LabelID" : "MomWorkshop_MomFactoryName",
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
              "TargetElement" : "b9fc8ad1-253e-4e40-853e-0ceb6c3b1345",
              "TargetElementDisplay" : "所属车间"
            } ],
            "AssoModelInfo" : {
              "MainObjCode" : "GCJMSYMGCGL",
              "ModelConfigId" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYXTSJGCJM.DGMOMGLHQYXTSJGCJM.Back.GCJMSYMGCGL"
            }
          } ],
          "ColumnID" : "6f2cc085-9bc7-4f42-8aaa-0f83b3cd8a5e",
          "Code" : "MomWorkshop",
          "Name" : "所属车间",
          "ObjectType" : "Association",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "4199492c-e5c4-4c04-843a-da339cb6af69",
          "LabelID" : "MomDataState",
          "ChildAssociations" : [ ],
          "ColumnID" : "99410147-969b-49f4-8c5d-a1840ad25ade",
          "Code" : "MomDataState",
          "Name" : "数据状态(0:有效，1:无效)",
          "MDataType" : "Boolean",
          "Length" : 1,
          "EnableRtrim" : true
        } ]
      } ],
      "BelongModelID" : "fffe22d5-f1ce-43d5-be98-e8fb5d4164d5"
    },
    "Variables" : {
      "ID" : "1b6009d9-e334-4729-9b52-48c08e26c939",
      "Code" : "DGMOMGLHQYCZGLVariable",
      "Name" : "材质管理变量",
      "I18nResourceInfoPrefix" : ""
    },
    "ComponentAssemblyName" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYCZGL.DGMOMGLHQYCZGL.Back"
  },
  "ExtendRule" : null,
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYCZGL/bo-dgmomglhqyczgl-back/metadata/be",
  "ExtendProperty" : "{\"enableEntryBills\":false}",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}