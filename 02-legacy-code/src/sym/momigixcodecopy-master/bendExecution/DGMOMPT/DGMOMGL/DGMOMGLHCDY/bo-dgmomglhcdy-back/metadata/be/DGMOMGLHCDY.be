{
  "Header" : {
    "Code" : "DGMOMGLHCDY",
    "Type" : "GSPBusinessEntity",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHCDY.DGMOMGLHCDY.Back",
    "CertId" : null,
    "Name" : "焊材代用",
    "FileName" : "DGMOMGLHCDY.be",
    "BizobjectID" : "3b6f7229-0815-361c-89b6-e511620f967e",
    "Language" : null,
    "Extendable" : false,
    "NameLanguage" : null,
    "ID" : "f995d238-303a-4445-9634-b451f2230410",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "746dabd6-d7bc-4068-ae03-85124b5d74ba",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLLJJCKGLHCRJK.DGMOMGLLJJCKGLHCRJK.Back",
      "Code" : "DGMOMGLLJJCKGLJCSJWH",
      "Name" : "基础数据维护",
      "Type" : "GSPBusinessEntity",
      "BizobjectID" : "2ff5ae52-f3cb-20da-81eb-5f98aa9232b1"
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
      "ID" : "fbadc318-e3e5-4143-b4dd-5bc92bbc6f1b",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLCLFSCGL.DGMOMGLCLFSCGL.Back",
      "Code" : "DGMOMGLCLFSCGL",
      "Name" : "生产管理",
      "Type" : "GSPBusinessEntity",
      "BizobjectID" : "d80c77df-4fce-3c97-bce9-0e0dd06dddf9"
    }
  }, {
    "DependentMetadata" : {
      "ID" : "5cf2bfdb-884c-4d38-a651-00a6f89e480f",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHCDY.DGMOMGLHCDY.Back",
      "Code" : "DGMOMGLHCDY.be",
      "Name" : "DGMOMGLHCDY.be",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "3b6f7229-0815-361c-89b6-e511620f967e"
    }
  } ],
  "Content" : {
    "ID" : "f995d238-303a-4445-9634-b451f2230410",
    "Code" : "DGMOMGLHCDY",
    "Name" : "焊材代用",
    "GeneratingAssembly" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHCDY.DGMOMGLHCDY.Back",
    "JavaGeneratingAssembly" : "com.inspur.gs.dgmompt.dgmomgl.dgmomglhcdy.dgmomglhcdy.back",
    "IsUseNamespaceConfig" : true,
    "VersionControlInfo" : {
      "VersionControlElementId" : "b1ae8321-5f19-4e4a-8579-feaf66c31b6d"
    },
    "IsSimplifyGen" : true,
    "MainObject" : {
      "ID" : "e95e091f-d76d-408c-a774-05a5a410b3d8",
      "Code" : "DGMOMGLHCDY",
      "Name" : "焊材代用",
      "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHCDY.DGMOMGLHCDY.Back.DGMOMGLHCDY.DGMOMGLHCDY",
      "ContainElements" : [ {
        "ID" : "2cfe2083-a419-4957-9bb0-d13a555c39a3",
        "LabelID" : "ID",
        "ChildAssociations" : [ ],
        "ColumnID" : "079a091c-eff6-42e4-8992-c7839c80c740",
        "Code" : "ID",
        "Name" : "主键",
        "MDataType" : "String",
        "Length" : 36,
        "IsRequire" : true,
        "EnableRtrim" : true
      }, {
        "ID" : "b1ae8321-5f19-4e4a-8579-feaf66c31b6d",
        "LabelID" : "Version",
        "ChildAssociations" : [ ],
        "ColumnID" : "750cf389-a659-4616-b94d-acbca0c57dc1",
        "Code" : "Version",
        "Name" : "版本",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "6d262286-eb9e-443d-a3e6-b36f6d13501e",
        "LabelID" : "MomMateriallD",
        "ChildAssociations" : [ {
          "ID" : "cafff762-f4a4-46bd-9542-144dc78b3515",
          "RefElementCollection" : [ {
            "ID" : "fcbbd09d-94f1-4ead-9955-359ec39b9671",
            "LabelID" : "MomMateriallD_ID",
            "ChildAssociations" : [ ],
            "ColumnID" : "e1271c31-ecd1-40b4-b6ab-1c7bb49680bb",
            "Code" : "ID",
            "Name" : "主键",
            "MDataType" : "String",
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "64cff19b-4a60-4d4c-b20f-7565011880c7",
            "EnableRtrim" : true
          }, {
            "ID" : "40ec1bf7-b499-491c-ab0f-2889935a5014",
            "LabelID" : "MomMateriallD_MomMaterialCode",
            "ChildAssociations" : [ ],
            "ColumnID" : "b45e2ddf-ce46-4735-8f4e-ad68aaeca24e",
            "Code" : "MomMaterialCode",
            "Name" : "物料编码",
            "MDataType" : "String",
            "Length" : 99,
            "IsRefElement" : true,
            "RefElementID" : "9363d0ee-5108-4194-82c7-3ef76212475e",
            "EnableRtrim" : true
          }, {
            "ID" : "7682aed0-0ed2-456f-be00-f7a3bfb615b2",
            "LabelID" : "MomMateriallD_MomMaterialName",
            "ChildAssociations" : [ ],
            "ColumnID" : "07205bd0-f991-4f6c-a8a8-f9150a7851c7",
            "Code" : "MomMaterialName",
            "Name" : "物料名称",
            "MDataType" : "String",
            "Length" : 99,
            "IsRefElement" : true,
            "RefElementID" : "58a47b48-0e59-4f18-8c16-cca56447b85b",
            "EnableRtrim" : true
          }, {
            "ID" : "73e68775-e7af-4499-b20f-501e81ebbc65",
            "LabelID" : "MomMateriallD_MomMark",
            "ChildAssociations" : [ ],
            "ColumnID" : "99b24b3c-59bb-4eb7-9768-8cf1c0af2e48",
            "Code" : "MomMark",
            "Name" : "牌号",
            "MDataType" : "String",
            "Length" : 99,
            "IsRefElement" : true,
            "RefElementID" : "681f6566-9729-4522-b44e-1f592896c9be",
            "EnableRtrim" : true
          }, {
            "ID" : "f9725cf2-c2dc-47e2-ac39-95892abffef2",
            "LabelID" : "MomMateriallD_MomSpecifications",
            "ChildAssociations" : [ ],
            "ColumnID" : "322ee288-5858-4f66-8f35-d2228552c438",
            "Code" : "MomSpecifications",
            "Name" : "规格",
            "MDataType" : "String",
            "Length" : 99,
            "IsRefElement" : true,
            "RefElementID" : "be295015-ba25-4ec7-a387-97a61d5cbd7c",
            "EnableRtrim" : true
          } ],
          "RefModelID" : "746dabd6-d7bc-4068-ae03-85124b5d74ba",
          "RefModelName" : "基础数据维护",
          "RefModelCode" : "DGMOMGLLJJCKGLJCSJWH",
          "RefModelPkgName" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLLJJCKGLHCRJK.DGMOMGLLJJCKGLHCRJK.Back",
          "RefObjectID" : "4c62089f-eac7-47c8-9854-4c4a3216f372",
          "RefObjectCode" : "DGMOMGLLJJCKGLJCSJWH",
          "RefObjectName" : "基础数据维护",
          "KeyCollection" : [ {
            "RefDataModelName" : "",
            "SourceElement" : "64cff19b-4a60-4d4c-b20f-7565011880c7",
            "SourceElementDisplay" : "主键",
            "TargetElement" : "6d262286-eb9e-443d-a3e6-b36f6d13501e",
            "TargetElementDisplay" : "物料id（基础数据维护）"
          } ],
          "ForeignKeyConstraintType" : 0,
          "DeleteRuleType" : 1,
          "AssoModelInfo" : {
            "MainObjCode" : "DGMOMGLLJJCKGLJCSJWH",
            "ModelConfigId" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLLJJCKGLHCRJK.DGMOMGLLJJCKGLHCRJK.Back.DGMOMGLLJJCKGLJCSJWH"
          }
        } ],
        "ColumnID" : "67535a66-2675-4cb1-9d99-1afda9c98f6b",
        "Code" : "MomMateriallD",
        "Name" : "物料id（基础数据维护）",
        "ObjectType" : "Association",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "07f3e2f4-023c-4acb-a922-69d9ce988df1",
        "LabelID" : "MomSubstituteType",
        "ChildAssociations" : [ ],
        "ColumnID" : "46a83623-df5f-4974-9502-7e3ade384e83",
        "Code" : "MomSubstituteType",
        "Name" : "代用类型",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHCDY.DGMOMGLHCDY.Back.DGMOMGLHCDY.DGMOMGLHCDY.MomSubstituteType.0",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "0",
          "Value" : "0",
          "Name" : "指定代用"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHCDY.DGMOMGLHCDY.Back.DGMOMGLHCDY.DGMOMGLHCDY.MomSubstituteType.1",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "1",
          "Value" : "1",
          "Name" : "普通代用"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHCDY.DGMOMGLHCDY.Back.DGMOMGLHCDY.DGMOMGLHCDY.MomSubstituteType.2",
          "Index" : 2,
          "IsDefaultEnum" : false,
          "StringIndex" : "2",
          "Value" : "2",
          "Name" : "组合代用"
        } ]
      }, {
        "ID" : "2312a19e-a0bc-4f0b-a516-e90543644adc",
        "LabelID" : "MomTime",
        "ChildAssociations" : [ ],
        "ColumnID" : "cd9fb038-ea23-4879-9dc2-130d122e8f28",
        "Code" : "MomTime",
        "Name" : "新增时间",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "2d40e157-87b3-49c2-81f4-cfa30347f4d0",
        "LabelID" : "MomNotes",
        "ChildAssociations" : [ ],
        "ColumnID" : "1e5a8887-af86-4033-afbd-661abb7f1ef1",
        "Code" : "MomNotes",
        "Name" : "备注",
        "MDataType" : "Text",
        "EnableRtrim" : true
      }, {
        "ID" : "f4fc64cd-9f3d-412d-803a-5bcde36421c5",
        "LabelID" : "MomCreateEdit",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "9c1b1a44-752b-4568-a303-0377dc8473f6",
          "LabelID" : "MomCreateEdit_CreatedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "a32f6752-ab64-49c6-a819-37a34b37c24d",
          "Code" : "MomCreateEdit_CreatedBy",
          "Name" : "创建人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "b873ecea-1b69-4628-853f-e8b524ac3531",
          "LabelID" : "MomCreateEdit_CreatedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "9c43aa09-04ef-46c0-ba2d-a6a8525b849f",
          "Code" : "MomCreateEdit_CreatedOn",
          "Name" : "创建时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "4104d812-e562-4aac-a649-dbc36eda78c5",
          "LabelID" : "MomCreateEdit_LastChangedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "e73c04f4-ebdc-4065-a147-2a95561dfcd1",
          "Code" : "MomCreateEdit_LastChangedBy",
          "Name" : "最后修改人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "69d9cfa2-a79d-4ad4-ab8d-2ad4822a3cd1",
          "LabelID" : "MomCreateEdit_LastChangedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "765e6fcd-572e-42da-95f6-e7b7cf96ebe7",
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
          "69d9cfa2-a79d-4ad4-ab8d-2ad4822a3cd1" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
        }, {
          "9c1b1a44-752b-4568-a303-0377dc8473f6" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
        }, {
          "4104d812-e562-4aac-a649-dbc36eda78c5" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
        }, {
          "b873ecea-1b69-4628-853f-e8b524ac3531" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
        } ]
      }, {
        "ID" : "98d06117-c039-4f2a-9e77-028c00ce9eaa",
        "LabelID" : "MomDataState",
        "ChildAssociations" : [ ],
        "ColumnID" : "44d1bacb-53a1-4ca9-b7a8-a5c4e4368789",
        "Code" : "MomDataState",
        "Name" : "数据状态(0:有效，1:无效)",
        "MDataType" : "Boolean",
        "Length" : 1,
        "EnableRtrim" : true
      }, {
        "ID" : "481e39df-9094-4e58-9ba4-b2a2f0844bb8",
        "LabelID" : "MomPartPlanld",
        "ChildAssociations" : [ {
          "ID" : "9ba3fa77-feea-4d80-b4c3-531c53ae1d99",
          "RefElementCollection" : [ {
            "ID" : "af63456c-5b93-436c-9886-732ab07ba8f4",
            "LabelID" : "MomPartPlanld_ID",
            "ChildAssociations" : [ ],
            "ColumnID" : "2456ec26-6131-45e3-bb5e-fff271479ac9",
            "Code" : "ID",
            "Name" : "主键",
            "MDataType" : "String",
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "b0842760-d104-45e7-9931-0e0031b32b09",
            "EnableRtrim" : true
          }, {
            "ID" : "7ecf2901-199e-4f7e-a4e6-6d4410acfb53",
            "LabelID" : "MomPartPlanld_momJobNumber",
            "ChildAssociations" : [ ],
            "ColumnID" : "b0bb0021-66ed-4fbf-8edb-a39f170a75d3",
            "Code" : "momJobNumber",
            "Name" : "工号",
            "MDataType" : "String",
            "Length" : 255,
            "IsRefElement" : true,
            "RefElementID" : "de4950b8-b73c-45b7-9b48-23655f1dad0a",
            "EnableRtrim" : true
          }, {
            "ID" : "73b5b132-f9ab-457d-a1d3-81e93485b626",
            "LabelID" : "MomPartPlanld_momPartsDrawingNumber",
            "ChildAssociations" : [ ],
            "ColumnID" : "fe278261-d008-47a8-be09-dd8faf24f57a",
            "Code" : "momPartsDrawingNumber",
            "Name" : "部件图号",
            "MDataType" : "String",
            "Length" : 255,
            "IsRefElement" : true,
            "RefElementID" : "92c5aa73-77fa-479c-b377-7ccafe29fcb8",
            "EnableRtrim" : true
          }, {
            "ID" : "481fe5c9-3c16-4c53-b8db-ac090b009948",
            "LabelID" : "MomPartPlanld_momPartsDrawingName",
            "ChildAssociations" : [ ],
            "ColumnID" : "f043bc9d-9f76-424e-a6d5-fe11eca2c3da",
            "Code" : "momPartsDrawingName",
            "Name" : "部件名称",
            "MDataType" : "String",
            "Length" : 255,
            "IsRefElement" : true,
            "RefElementID" : "4a8b88ec-1d5b-4741-a2f0-cadb98a04aef",
            "EnableRtrim" : true
          } ],
          "RefModelID" : "fbadc318-e3e5-4143-b4dd-5bc92bbc6f1b",
          "RefModelName" : "生产管理",
          "RefModelCode" : "DGMOMGLCLFSCGL",
          "RefModelPkgName" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLCLFSCGL.DGMOMGLCLFSCGL.Back",
          "RefObjectID" : "0e09edba-e2c4-4b13-9ba7-f4ccbb82e043",
          "RefObjectCode" : "DGMOMGLCLFSCGL",
          "RefObjectName" : "生产管理",
          "KeyCollection" : [ {
            "RefDataModelName" : "",
            "SourceElement" : "b0842760-d104-45e7-9931-0e0031b32b09",
            "SourceElementDisplay" : "主键",
            "TargetElement" : "481e39df-9094-4e58-9ba4-b2a2f0844bb8",
            "TargetElementDisplay" : "MomPartPlanld"
          } ],
          "ForeignKeyConstraintType" : 0,
          "DeleteRuleType" : 1,
          "AssoModelInfo" : {
            "MainObjCode" : "DGMOMGLCLFSCGL",
            "ModelConfigId" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLCLFSCGL.DGMOMGLCLFSCGL.Back.DGMOMGLCLFSCGL"
          }
        } ],
        "ColumnID" : "0fad181e-8f67-425c-88bc-8d0059a2244b",
        "Code" : "MomPartPlanld",
        "Name" : "部件id（生产管理）",
        "ObjectType" : "Association",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "4ff12057-0887-4b4a-ac56-d7721ba9900e",
        "LabelID" : "MomUseCode",
        "ChildAssociations" : [ ],
        "ColumnID" : "eef6c988-7834-49ff-91ae-8cd0eea43cb5",
        "Code" : "MomUseCode",
        "Name" : "代用编码",
        "MDataType" : "String",
        "Length" : 360,
        "EnableRtrim" : true,
        "BillCodeConfig" : {
          "CanBillCode" : true,
          "CodeGenerateOccasion" : "SavingTime",
          "BillCodeName" : "焊材代用",
          "BillCodeID" : "9f24a800-045c-4321-a617-ff2faea978da"
        }
      }, {
        "ID" : "45c4f8ca-8aff-48fa-a62c-148a1dd901bb",
        "LabelID" : "MomConcat",
        "ChildAssociations" : [ ],
        "ColumnID" : "868abe0e-b218-4138-9518-c0eb6770b14a",
        "Code" : "MomConcat",
        "Name" : "合并(牌号和规格)",
        "MDataType" : "String",
        "Length" : 2000,
        "EnableRtrim" : true
      } ],
      "ContainChildObjects" : [ {
        "ID" : "8e94f783-d899-4a1c-b08a-2617cc8e84f7",
        "Code" : "DGMOMGLHCDYMX",
        "Name" : "焊材代用明细",
        "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHCDY.DGMOMGLHCDY.Back.DGMOMGLHCDY.DGMOMGLHCDYMX",
        "ContainElements" : [ {
          "ID" : "6892cffc-bf0a-4bc5-ba5f-d7c32bf7edcd",
          "LabelID" : "ID",
          "ChildAssociations" : [ ],
          "ColumnID" : "c8123f9f-d79f-4e0f-aa22-831e7a029441",
          "Code" : "ID",
          "Name" : "主键",
          "MDataType" : "String",
          "Length" : 36,
          "IsRequire" : true,
          "EnableRtrim" : true
        }, {
          "ID" : "d5029cc0-83dc-4fb7-8309-3e9c6619e7b4",
          "LabelID" : "ParentID",
          "ChildAssociations" : [ ],
          "ColumnID" : "91671c10-9231-42e9-9aa3-1408af521d0f",
          "Code" : "ParentID",
          "Name" : "上级对象主键",
          "MDataType" : "String",
          "Length" : 36,
          "IsRequire" : true,
          "EnableRtrim" : true
        }, {
          "ID" : "5cdb3e20-7256-4301-ab59-81604a5a916a",
          "LabelID" : "MomSubstituteMateriallD",
          "ChildAssociations" : [ {
            "ID" : "a0f4d40c-8582-426e-867a-4f17835073c6",
            "RefElementCollection" : [ {
              "ID" : "95ec5b75-862e-4dd7-a7ce-91c6853e6acd",
              "LabelID" : "MomSubstituteMateriallD_ID",
              "ChildAssociations" : [ ],
              "ColumnID" : "e1271c31-ecd1-40b4-b6ab-1c7bb49680bb",
              "Code" : "ID",
              "Name" : "主键",
              "MDataType" : "String",
              "Length" : 36,
              "IsRefElement" : true,
              "RefElementID" : "64cff19b-4a60-4d4c-b20f-7565011880c7",
              "EnableRtrim" : true
            }, {
              "ID" : "75d9315e-ffc0-482f-b13e-efeaabc09dcb",
              "LabelID" : "MomSubstituteMateriallD_MomMaterialCode",
              "ChildAssociations" : [ ],
              "ColumnID" : "b45e2ddf-ce46-4735-8f4e-ad68aaeca24e",
              "Code" : "MomMaterialCode",
              "Name" : "物料编码",
              "MDataType" : "String",
              "Length" : 99,
              "IsRefElement" : true,
              "RefElementID" : "9363d0ee-5108-4194-82c7-3ef76212475e",
              "EnableRtrim" : true
            }, {
              "ID" : "16e8452f-6d34-42af-8e20-2fabe768ee0b",
              "LabelID" : "MomSubstituteMateriallD_MomMaterialName",
              "ChildAssociations" : [ ],
              "ColumnID" : "07205bd0-f991-4f6c-a8a8-f9150a7851c7",
              "Code" : "MomMaterialName",
              "Name" : "物料名称",
              "MDataType" : "String",
              "Length" : 99,
              "IsRefElement" : true,
              "RefElementID" : "58a47b48-0e59-4f18-8c16-cca56447b85b",
              "EnableRtrim" : true
            }, {
              "ID" : "18bd0fb9-f5fb-4ee7-aecf-4d7cea90601f",
              "LabelID" : "MomSubstituteMateriallD_MomMark",
              "ChildAssociations" : [ ],
              "ColumnID" : "99b24b3c-59bb-4eb7-9768-8cf1c0af2e48",
              "Code" : "MomMark",
              "Name" : "牌号",
              "MDataType" : "String",
              "Length" : 99,
              "IsRefElement" : true,
              "RefElementID" : "681f6566-9729-4522-b44e-1f592896c9be",
              "EnableRtrim" : true
            }, {
              "ID" : "d6e8a9b0-5bdc-4d9e-a978-0f47ba575b7d",
              "LabelID" : "MomSubstituteMateriallD_MomSpecifications",
              "ChildAssociations" : [ ],
              "ColumnID" : "322ee288-5858-4f66-8f35-d2228552c438",
              "Code" : "MomSpecifications",
              "Name" : "规格",
              "MDataType" : "String",
              "Length" : 99,
              "IsRefElement" : true,
              "RefElementID" : "be295015-ba25-4ec7-a387-97a61d5cbd7c",
              "EnableRtrim" : true
            } ],
            "RefModelID" : "746dabd6-d7bc-4068-ae03-85124b5d74ba",
            "RefModelName" : "基础数据维护",
            "RefModelCode" : "DGMOMGLLJJCKGLJCSJWH",
            "RefModelPkgName" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLLJJCKGLHCRJK.DGMOMGLLJJCKGLHCRJK.Back",
            "RefObjectID" : "4c62089f-eac7-47c8-9854-4c4a3216f372",
            "RefObjectCode" : "DGMOMGLLJJCKGLJCSJWH",
            "RefObjectName" : "基础数据维护",
            "KeyCollection" : [ {
              "RefDataModelName" : "",
              "SourceElement" : "64cff19b-4a60-4d4c-b20f-7565011880c7",
              "SourceElementDisplay" : "主键",
              "TargetElement" : "5cdb3e20-7256-4301-ab59-81604a5a916a",
              "TargetElementDisplay" : ""
            } ],
            "ForeignKeyConstraintType" : 0,
            "DeleteRuleType" : 1,
            "AssoModelInfo" : {
              "MainObjCode" : "DGMOMGLLJJCKGLJCSJWH",
              "ModelConfigId" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLLJJCKGLHCRJK.DGMOMGLLJJCKGLHCRJK.Back.DGMOMGLLJJCKGLJCSJWH"
            }
          } ],
          "ColumnID" : "1da1369e-c813-4abc-8b36-9a8a20397621",
          "Code" : "MomSubstituteMateriallD",
          "Name" : "代用物料id（基础数据维护）",
          "ObjectType" : "Association",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "0008214c-0f22-460b-9e53-9d2fa0c12a55",
          "LabelID" : "MomTime",
          "ChildAssociations" : [ ],
          "ColumnID" : "39355610-27d0-4c01-b66e-06ce3a5eefd1",
          "Code" : "MomTime",
          "Name" : "新增时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "5dc4c0ea-6fa3-4e59-8db5-a69da9ecfc77",
          "LabelID" : "MomNotes",
          "ChildAssociations" : [ ],
          "ColumnID" : "391f401d-943f-48dd-8e71-9bddf6ed36da",
          "Code" : "MomNotes",
          "Name" : "备注",
          "MDataType" : "Text",
          "EnableRtrim" : true
        }, {
          "ID" : "21199765-36f2-46b2-b947-7e69e2376387",
          "LabelID" : "MomDataState",
          "ChildAssociations" : [ ],
          "ColumnID" : "f2cd3c72-edfa-472a-a49f-99c249f26142",
          "Code" : "MomDataState",
          "Name" : "数据状态(0:有效，1:无效)",
          "MDataType" : "Boolean",
          "Length" : 1,
          "EnableRtrim" : true
        } ],
        "RefObjectName" : "85dc1b47-8add-4cbd-9c20-8db515442733",
        "ObjectType" : 1,
        "ColumnGenerateID" : {
          "ColumnParameters" : [ ],
          "ElementID" : "6892cffc-bf0a-4bc5-ba5f-d7c32bf7edcd",
          "GenerateType" : "Guid"
        },
        "ContainConstraints" : [ {
          "ID" : "0eede242-5135-4164-a5ba-4b7638ae44cb",
          "Code" : "verificationMateriallD",
          "Name" : "物料信息校验",
          "ConstraintMessage" : "不能存在相同的物料信息！",
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHCDY.DGMOMGLHCDY.Back.DGMOMGLHCDY.DGMOMGLHCDYMX.verificationMateriallD",
          "ElementList" : [ {
            "ID" : "d5029cc0-83dc-4fb7-8309-3e9c6619e7b4",
            "LabelID" : "ParentID",
            "ChildAssociations" : [ ],
            "ColumnID" : "91671c10-9231-42e9-9aa3-1408af521d0f",
            "Code" : "ParentID",
            "Name" : "上级对象主键",
            "MDataType" : "String",
            "Length" : 36,
            "IsRequire" : true,
            "EnableRtrim" : true
          }, {
            "ID" : "5cdb3e20-7256-4301-ab59-81604a5a916a",
            "LabelID" : "MomSubstituteMateriallD",
            "ChildAssociations" : [ {
              "ID" : "a0f4d40c-8582-426e-867a-4f17835073c6",
              "RefElementCollection" : [ {
                "ID" : "95ec5b75-862e-4dd7-a7ce-91c6853e6acd",
                "LabelID" : "MomSubstituteMateriallD_ID",
                "ChildAssociations" : [ ],
                "ColumnID" : "e1271c31-ecd1-40b4-b6ab-1c7bb49680bb",
                "Code" : "ID",
                "Name" : "主键",
                "MDataType" : "String",
                "Length" : 36,
                "IsRefElement" : true,
                "RefElementID" : "64cff19b-4a60-4d4c-b20f-7565011880c7",
                "EnableRtrim" : true
              }, {
                "ID" : "75d9315e-ffc0-482f-b13e-efeaabc09dcb",
                "LabelID" : "MomSubstituteMateriallD_MomMaterialCode",
                "ChildAssociations" : [ ],
                "ColumnID" : "b45e2ddf-ce46-4735-8f4e-ad68aaeca24e",
                "Code" : "MomMaterialCode",
                "Name" : "物料编码",
                "MDataType" : "String",
                "Length" : 99,
                "IsRefElement" : true,
                "RefElementID" : "9363d0ee-5108-4194-82c7-3ef76212475e",
                "EnableRtrim" : true
              }, {
                "ID" : "16e8452f-6d34-42af-8e20-2fabe768ee0b",
                "LabelID" : "MomSubstituteMateriallD_MomMaterialName",
                "ChildAssociations" : [ ],
                "ColumnID" : "07205bd0-f991-4f6c-a8a8-f9150a7851c7",
                "Code" : "MomMaterialName",
                "Name" : "物料名称",
                "MDataType" : "String",
                "Length" : 99,
                "IsRefElement" : true,
                "RefElementID" : "58a47b48-0e59-4f18-8c16-cca56447b85b",
                "EnableRtrim" : true
              }, {
                "ID" : "18bd0fb9-f5fb-4ee7-aecf-4d7cea90601f",
                "LabelID" : "MomSubstituteMateriallD_MomMark",
                "ChildAssociations" : [ ],
                "ColumnID" : "99b24b3c-59bb-4eb7-9768-8cf1c0af2e48",
                "Code" : "MomMark",
                "Name" : "牌号",
                "MDataType" : "String",
                "Length" : 99,
                "IsRefElement" : true,
                "RefElementID" : "681f6566-9729-4522-b44e-1f592896c9be",
                "EnableRtrim" : true
              }, {
                "ID" : "d6e8a9b0-5bdc-4d9e-a978-0f47ba575b7d",
                "LabelID" : "MomSubstituteMateriallD_MomSpecifications",
                "ChildAssociations" : [ ],
                "ColumnID" : "322ee288-5858-4f66-8f35-d2228552c438",
                "Code" : "MomSpecifications",
                "Name" : "规格",
                "MDataType" : "String",
                "Length" : 99,
                "IsRefElement" : true,
                "RefElementID" : "be295015-ba25-4ec7-a387-97a61d5cbd7c",
                "EnableRtrim" : true
              } ],
              "RefModelID" : "746dabd6-d7bc-4068-ae03-85124b5d74ba",
              "RefModelName" : "基础数据维护",
              "RefModelCode" : "DGMOMGLLJJCKGLJCSJWH",
              "RefModelPkgName" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLLJJCKGLHCRJK.DGMOMGLLJJCKGLHCRJK.Back",
              "RefObjectID" : "4c62089f-eac7-47c8-9854-4c4a3216f372",
              "RefObjectCode" : "DGMOMGLLJJCKGLJCSJWH",
              "RefObjectName" : "基础数据维护",
              "KeyCollection" : [ {
                "RefDataModelName" : "",
                "SourceElement" : "64cff19b-4a60-4d4c-b20f-7565011880c7",
                "SourceElementDisplay" : "主键",
                "TargetElement" : "5cdb3e20-7256-4301-ab59-81604a5a916a",
                "TargetElementDisplay" : ""
              } ],
              "ForeignKeyConstraintType" : 0,
              "DeleteRuleType" : 1,
              "AssoModelInfo" : {
                "MainObjCode" : "DGMOMGLLJJCKGLJCSJWH",
                "ModelConfigId" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLLJJCKGLHCRJK.DGMOMGLLJJCKGLHCRJK.Back.DGMOMGLLJJCKGLJCSJWH"
              }
            } ],
            "ColumnID" : "1da1369e-c813-4abc-8b36-9a8a20397621",
            "Code" : "MomSubstituteMateriallD",
            "Name" : "代用物料id（基础数据维护）",
            "ObjectType" : "Association",
            "MDataType" : "String",
            "Length" : 36,
            "EnableRtrim" : true
          }, {
            "ID" : "21199765-36f2-46b2-b947-7e69e2376387",
            "LabelID" : "MomDataState",
            "ChildAssociations" : [ ],
            "ColumnID" : "f2cd3c72-edfa-472a-a49f-99c249f26142",
            "Code" : "MomDataState",
            "Name" : "数据状态(0:有效，1:无效)",
            "MDataType" : "Boolean",
            "Length" : 1,
            "EnableRtrim" : true
          } ]
        } ],
        "BelongModelID" : "f995d238-303a-4445-9634-b451f2230410",
        "Keys" : [ {
          "RefDataModelName" : "",
          "SourceElement" : "d5029cc0-83dc-4fb7-8309-3e9c6619e7b4",
          "SourceElementDisplay" : "上级对象主键",
          "TargetElement" : "2cfe2083-a419-4957-9bb0-d13a555c39a3",
          "TargetElementDisplay" : "主键"
        } ],
        "ParentObjectID" : "e95e091f-d76d-408c-a774-05a5a410b3d8"
      } ],
      "RefObjectName" : "26c683e6-61d6-4316-b82f-a3a08a0272d5",
      "LogicDeleteControlInfo" : {
        "EnableLogicDelete" : true,
        "LogicDeleteControlElementId" : "98d06117-c039-4f2a-9e77-028c00ce9eaa"
      },
      "ColumnGenerateID" : {
        "ColumnParameters" : [ ],
        "ElementID" : "2cfe2083-a419-4957-9bb0-d13a555c39a3",
        "GenerateType" : "Guid"
      },
      "BelongModelID" : "f995d238-303a-4445-9634-b451f2230410"
    },
    "Variables" : {
      "ID" : "6972723c-191a-4218-9f4e-70eeea800eb9",
      "Code" : "DGMOMGLHCDYVariable",
      "Name" : "焊材代用变量",
      "I18nResourceInfoPrefix" : ""
    },
    "ComponentAssemblyName" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHCDY.DGMOMGLHCDY.Back"
  },
  "ExtendRule" : null,
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLHCDY/bo-dgmomglhcdy-back/metadata/be",
  "ExtendProperty" : "{\"enableEntryBills\":false}",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}