{
  "Header" : {
    "Code" : "DgMomFgmWeldMain",
    "Type" : "GSPBusinessEntity",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMHFHCXXHCXH.DGMOMGLFGMHFHCXXHCXH.Back",
    "CertId" : null,
    "Name" : "焊缝主表BE",
    "FileName" : "DgMomFgmWeldMain.be",
    "BizobjectID" : "a05c3e98-5052-fad8-bb5c-4327c86b79f4",
    "Language" : null,
    "Extendable" : false,
    "ID" : "09241d36-fe8f-4af2-9414-bdd955ae60bf",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "b5ce8542-7084-4bf1-ab00-eda1412efc5f",
      "CertId" : null,
      "NameSpace" : "Inspur.Gsp.Common.CommonCmp",
      "Code" : "UpdateAttachment",
      "Name" : "更新附件信息",
      "Type" : "BEMgrComponent",
      "BizobjectID" : "CommonCmp"
    }
  }, {
    "DependentMetadata" : {
      "ID" : "aa213406-922e-473b-997b-017a82321b4d",
      "CertId" : null,
      "NameSpace" : "Inspur.Gsp.Common.CommonCmp",
      "Code" : "BatchUploadAttachment",
      "Name" : "批量新增附件信息",
      "Type" : "BEMgrComponent",
      "BizobjectID" : "CommonCmp"
    }
  }, {
    "DependentMetadata" : {
      "ID" : "a02fadec-fdac-4ef7-bdf1-c9b840b85188",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMHFHCXXHCXH.DGMOMGLFGMHFHCXXHCXH.Back",
      "Code" : "DgMomFgmPartWeld",
      "Name" : "部件焊缝BE",
      "Type" : "GSPBusinessEntity",
      "BizobjectID" : "a05c3e98-5052-fad8-bb5c-4327c86b79f4"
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
      "ID" : "ee86e96e-6d51-48c7-9e92-9b7dfe3b43b6",
      "CertId" : null,
      "NameSpace" : "Inspur.Gsp.Common.CommonUdt",
      "Code" : "AttachmentInfo",
      "Name" : "附件信息",
      "Type" : "UnifiedDataType",
      "BizobjectID" : "CommonUdt"
    }
  }, {
    "DependentMetadata" : {
      "ID" : "f670666b-e5cf-41a2-b971-7bf43e966332",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMHFHCXXHCXH.DGMOMGLFGMHFHCXXHCXH.Back",
      "Code" : "DgMomFgmWeldMain.be",
      "Name" : "DgMomFgmWeldMain.be",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "a05c3e98-5052-fad8-bb5c-4327c86b79f4"
    }
  } ],
  "Content" : {
    "ID" : "09241d36-fe8f-4af2-9414-bdd955ae60bf",
    "Code" : "DgMomFgmWeldMain",
    "Name" : "焊缝主表BE",
    "GeneratingAssembly" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMHFHCXXHCXH.DGMOMGLFGMHFHCXXHCXH.Back",
    "IsUseNamespaceConfig" : true,
    "VersionControlInfo" : {
      "VersionControlElementId" : "494ffbf5-7cfe-4d37-840c-5dc2c6fa096e"
    },
    "IsSimplifyGen" : true,
    "MainObject" : {
      "ID" : "3ae3b472-0044-495a-8c44-32f9503015c3",
      "Code" : "DgMomFgmWeldMain",
      "Name" : "焊缝主表BE",
      "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMHFHCXXHCXH.DGMOMGLFGMHFHCXXHCXH.Back.DgMomFgmWeldMain.DgMomFgmWeldMain",
      "ContainElements" : [ {
        "ID" : "0000a9bb-a56e-4c1b-85ef-d09b966bb8d4",
        "LabelID" : "ID",
        "ChildAssociations" : [ ],
        "ColumnID" : "db13a835-c8bd-4afd-a936-71b1a5cbcdad",
        "Code" : "ID",
        "Name" : "主键",
        "MDataType" : "String",
        "Length" : 36,
        "IsRequire" : true,
        "EnableRtrim" : true
      }, {
        "ID" : "494ffbf5-7cfe-4d37-840c-5dc2c6fa096e",
        "LabelID" : "Version",
        "ChildAssociations" : [ ],
        "ColumnID" : "d797110f-be54-4f42-ba62-35cc9a06f035",
        "Code" : "Version",
        "Name" : "版本",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "a3a31f48-472c-44e2-bac0-8615b45c8b71",
        "LabelID" : "MomWeldName",
        "ChildAssociations" : [ ],
        "ColumnID" : "b815f008-aedd-480c-8b99-a3ba12703dd3",
        "Code" : "MomWeldName",
        "Name" : "WI名称（部件图号+焊缝类型名称WI）",
        "MDataType" : "String",
        "Length" : 360,
        "EnableRtrim" : true
      }, {
        "ID" : "edec6220-22c7-4ee1-85a1-a588ac86726b",
        "LabelID" : "MomDescription",
        "ChildAssociations" : [ ],
        "ColumnID" : "6030c745-e236-4996-afdc-8a796af02282",
        "Code" : "MomDescription",
        "Name" : "描述",
        "MDataType" : "String",
        "Length" : 360,
        "EnableRtrim" : true
      }, {
        "ID" : "b42a6b96-01c3-4023-ac6f-4469f9fa498a",
        "LabelID" : "MomRemark",
        "ChildAssociations" : [ ],
        "ColumnID" : "76fe45de-2cd3-40c2-add9-328b5395b884",
        "Code" : "MomRemark",
        "Name" : "备注",
        "MDataType" : "String",
        "Length" : 360,
        "EnableRtrim" : true
      }, {
        "ID" : "ac8584ce-99e5-4743-85ed-e2308b32191f",
        "LabelID" : "MomBy1",
        "ChildAssociations" : [ {
          "ID" : "ad317189-e692-45a9-8d59-926945b104a2",
          "RefElementCollection" : [ {
            "ID" : "8acfb6b4-5d47-4936-af4a-e150c6ca6a76",
            "LabelID" : "MomBy1_ID",
            "ChildAssociations" : [ ],
            "ColumnID" : "97bab21f-1f5b-4f88-bfc6-a101e1788f9d",
            "Code" : "ID",
            "Name" : "主键",
            "MDataType" : "String",
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "be197242-4116-4cb9-a867-bf820d43a05b",
            "EnableRtrim" : true
          }, {
            "ID" : "46186452-ebdc-4e59-900e-7dd89e2f7cab",
            "LabelID" : "MomBy1_MomParentDrawing1",
            "ChildAssociations" : [ ],
            "ColumnID" : "48edc368-5ae3-47d3-a0d9-ca10419ecaf8",
            "Code" : "MomParentDrawing1",
            "Name" : "母材1图号",
            "MDataType" : "String",
            "Length" : 360,
            "IsRefElement" : true,
            "RefElementID" : "8a2e8b81-92ec-4fb7-b57f-4a20a0b7202d",
            "EnableRtrim" : true
          }, {
            "ID" : "d1db92b7-347d-4c1b-9f04-8651edb630fa",
            "LabelID" : "MomBy1_MomParentDrawing2",
            "ChildAssociations" : [ ],
            "ColumnID" : "c98002a0-158d-4cc4-b25a-2be30a059d7b",
            "Code" : "MomParentDrawing2",
            "Name" : "母材2图号",
            "MDataType" : "String",
            "Length" : 360,
            "IsRefElement" : true,
            "RefElementID" : "100b805b-8aaa-469a-a3eb-27633d44bb2c",
            "EnableRtrim" : true
          }, {
            "ID" : "f93a1c81-b447-4e01-92e5-f69a36fdd0b4",
            "LabelID" : "MomBy1_MomHfbm",
            "ChildAssociations" : [ ],
            "ColumnID" : "9c582961-4b83-4636-8212-4388f41fe81c",
            "Code" : "MomHfbm",
            "Name" : "焊缝编码范围",
            "MDataType" : "String",
            "Length" : 360,
            "IsRefElement" : true,
            "RefElementID" : "6a474a97-1275-461d-9193-8f3aee4cbb70",
            "EnableRtrim" : true
          }, {
            "ID" : "8b9f6eb0-bea8-44bb-823e-c35e202b8fea",
            "LabelID" : "MomBy1_MomWeldTypeName",
            "ChildAssociations" : [ ],
            "ColumnID" : "1cde684e-3b2b-4b7f-a23b-3c7de3cccfc1",
            "Code" : "MomWeldTypeName",
            "Name" : "焊缝类型名称",
            "MDataType" : "String",
            "Length" : 360,
            "IsRefElement" : true,
            "RefElementID" : "ecbc8ecf-0685-48c3-a77c-ef49cd2983fe",
            "EnableRtrim" : true
          }, {
            "ID" : "414233f5-8e3c-49aa-8290-48a753cab2f8",
            "LabelID" : "MomBy1_MomParentMaterial1",
            "ChildAssociations" : [ ],
            "ColumnID" : "a6d72695-7922-4835-9201-ddf179267dfa",
            "Code" : "MomParentMaterial1",
            "Name" : "母材1材质",
            "MDataType" : "String",
            "Length" : 360,
            "IsRefElement" : true,
            "RefElementID" : "b4076399-ddf4-43bc-b604-daeae6a16d89",
            "EnableRtrim" : true
          }, {
            "ID" : "8eec5983-36da-40dd-bfcc-5e1e09038590",
            "LabelID" : "MomBy1_MomParentOutDiameter1",
            "ChildAssociations" : [ ],
            "ColumnID" : "5f7f9d6a-7925-4628-b23b-fa3ab2014493",
            "Code" : "MomParentOutDiameter1",
            "Name" : "母材1外径",
            "MDataType" : "String",
            "Length" : 360,
            "IsRefElement" : true,
            "RefElementID" : "b55f243b-e142-4cd8-afeb-fb3ef9908730",
            "EnableRtrim" : true
          }, {
            "ID" : "16d2ad34-7679-4d6e-83f4-871052cf6b7e",
            "LabelID" : "MomBy1_MomParentWallThickness1",
            "ChildAssociations" : [ ],
            "ColumnID" : "17609769-8f97-48e9-b80c-9870cbbd1f9f",
            "Code" : "MomParentWallThickness1",
            "Name" : "母材1壁厚",
            "MDataType" : "String",
            "Length" : 360,
            "IsRefElement" : true,
            "RefElementID" : "5780386a-2288-4c09-9fc4-9a0ea036d65f",
            "EnableRtrim" : true
          }, {
            "ID" : "d2b4e036-e6b5-4610-a34c-c84c4f13eef2",
            "LabelID" : "MomBy1_MomParentGrooveType1",
            "ChildAssociations" : [ ],
            "ColumnID" : "5a98b52e-1ac4-4b7f-a954-9f7818adacdc",
            "Code" : "MomParentGrooveType1",
            "Name" : "母材1坡口形式",
            "MDataType" : "String",
            "Length" : 360,
            "IsRefElement" : true,
            "RefElementID" : "c7b17b03-de9c-4516-8eec-71c5becc6cbd",
            "EnableRtrim" : true
          }, {
            "ID" : "d4304289-1d6c-425d-8ca5-4b9d63a7c87f",
            "LabelID" : "MomBy1_MomParentGrooveAngle1",
            "ChildAssociations" : [ ],
            "ColumnID" : "c5f68d55-b453-47c6-acb9-183c5ab8debb",
            "Code" : "MomParentGrooveAngle1",
            "Name" : "母材1坡口角度",
            "MDataType" : "String",
            "Length" : 360,
            "IsRefElement" : true,
            "RefElementID" : "ee5a5553-d932-4c37-80be-e0ce7e53e765",
            "EnableRtrim" : true
          }, {
            "ID" : "8b04745b-94b8-46e5-86ff-583f657bd307",
            "LabelID" : "MomBy1_MomParentMaterial2",
            "ChildAssociations" : [ ],
            "ColumnID" : "b92e9311-bfa5-42a0-b9df-b62b4f073fba",
            "Code" : "MomParentMaterial2",
            "Name" : "母材2材质",
            "MDataType" : "String",
            "Length" : 360,
            "IsRefElement" : true,
            "RefElementID" : "3037b37f-16a4-4e21-ba16-7a4c8b900638",
            "EnableRtrim" : true
          }, {
            "ID" : "bffd2759-960f-4765-9953-d661bb5b491f",
            "LabelID" : "MomBy1_MomParentOutDiameter2",
            "ChildAssociations" : [ ],
            "ColumnID" : "3a96933f-dc18-488c-b6ab-3db3f20283d6",
            "Code" : "MomParentOutDiameter2",
            "Name" : "母材2外径",
            "MDataType" : "String",
            "Length" : 360,
            "IsRefElement" : true,
            "RefElementID" : "5f847c46-a81f-48a6-8b3b-6880fd6e4dc9",
            "EnableRtrim" : true
          }, {
            "ID" : "47a14228-3317-469a-993d-ecbbb1fad8ff",
            "LabelID" : "MomBy1_MomParentWallThickness2",
            "ChildAssociations" : [ ],
            "ColumnID" : "e99462e6-131d-4f8c-bad4-c4b0be2af48e",
            "Code" : "MomParentWallThickness2",
            "Name" : "母材2壁厚",
            "MDataType" : "String",
            "Length" : 360,
            "IsRefElement" : true,
            "RefElementID" : "9c6ba0f1-40dc-4224-9900-b23ef288d249",
            "EnableRtrim" : true
          }, {
            "ID" : "e9c3b473-d283-4dc5-847e-46a95773697f",
            "LabelID" : "MomBy1_MomParentGrooveType2",
            "ChildAssociations" : [ ],
            "ColumnID" : "bf40ad32-aac6-48ee-b355-6c2f29c1c302",
            "Code" : "MomParentGrooveType2",
            "Name" : "母材2坡口形式",
            "MDataType" : "String",
            "Length" : 360,
            "IsRefElement" : true,
            "RefElementID" : "4602209c-64b8-43c8-833c-2d7f4a927c2b",
            "EnableRtrim" : true
          }, {
            "ID" : "bd155065-1b64-4832-9c18-00bf40ea827d",
            "LabelID" : "MomBy1_MomParentGrooveAngle2",
            "ChildAssociations" : [ ],
            "ColumnID" : "c554748f-4eda-4b11-aae5-cd03995e538b",
            "Code" : "MomParentGrooveAngle2",
            "Name" : "母材2坡口角度",
            "MDataType" : "String",
            "Length" : 360,
            "IsRefElement" : true,
            "RefElementID" : "1c784575-8f2d-4d88-b120-b13383dd33f1",
            "EnableRtrim" : true
          }, {
            "ID" : "2292c69e-cf90-4188-b27d-e67f2f5b3e52",
            "LabelID" : "MomBy1_MomBy1",
            "ChildAssociations" : [ ],
            "ColumnID" : "e646a86c-9435-4382-82d3-5f4c8de8bdfe",
            "Code" : "MomBy1",
            "Name" : "备用字段1（部件图号）",
            "MDataType" : "String",
            "Length" : 255,
            "IsRefElement" : true,
            "RefElementID" : "aeee72b4-ef74-4d93-8e87-365d0fcd2c34",
            "EnableRtrim" : true
          }, {
            "ID" : "02921e27-4eed-46aa-a817-9b674fde0707",
            "LabelID" : "MomBy1_MomTopBomLevel_MomVersionNumber",
            "ChildAssociations" : [ ],
            "ColumnID" : "be3f23a3-9760-4a45-bd5e-b139c87fd172",
            "Code" : "MomVersionNumber(MomTopBomLevel)",
            "Name" : "Bom版本",
            "MDataType" : "String",
            "Length" : 360,
            "IsRefElement" : true,
            "RefElementID" : "47418273-d907-4720-83e8-fdc8acf20085",
            "EnableRtrim" : true
          }, {
            "ID" : "ec10e35d-f1f9-4698-90ed-a0a09a4174d2",
            "LabelID" : "MomBy1_MomTopBomLevel_MomLevelCode",
            "ChildAssociations" : [ ],
            "ColumnID" : "92724db6-2eec-4482-b0fc-097427a44e70",
            "Code" : "MomLevelCode(MomTopBomLevel)",
            "Name" : "层级码",
            "MDataType" : "String",
            "Length" : 1000,
            "IsRefElement" : true,
            "RefElementID" : "ca28504c-ab73-4d42-b406-663384fb1f76",
            "EnableRtrim" : true
          }, {
            "ID" : "e506f16a-42f6-4d43-b32a-27de833ac1d5",
            "LabelID" : "MomBy1_MomBy9",
            "ChildAssociations" : [ ],
            "ColumnID" : "2dae836d-ea86-4dd8-aa52-efc7e7bf10ed",
            "Code" : "MomBy9",
            "Name" : "备用字段9(母材1序号)",
            "MDataType" : "String",
            "Length" : 255,
            "IsRefElement" : true,
            "RefElementID" : "143827f4-cb3a-47b9-8578-cfc8088d7af2",
            "EnableRtrim" : true
          }, {
            "ID" : "2dacd569-63f6-4380-88af-8b98209bf1b4",
            "LabelID" : "MomBy1_MomBy10",
            "ChildAssociations" : [ ],
            "ColumnID" : "e6a12a1f-c6d1-406e-8290-c08ac9c4d5d4",
            "Code" : "MomBy10",
            "Name" : "备用字段10(母材2序号)",
            "MDataType" : "String",
            "Length" : 255,
            "IsRefElement" : true,
            "RefElementID" : "85c5a003-ad73-4afd-9e61-a6a51a88f9bd",
            "EnableRtrim" : true
          } ],
          "RefModelID" : "a02fadec-fdac-4ef7-bdf1-c9b840b85188",
          "RefModelName" : "部件焊缝BE",
          "RefModelCode" : "DgMomFgmPartWeld",
          "RefObjectID" : "4702965d-f19e-47a0-86c1-7013bd6ee6ff",
          "RefObjectCode" : "DgMomFgmPartWeld",
          "RefObjectName" : "部件焊缝BE",
          "KeyCollection" : [ {
            "RefDataModelName" : "",
            "SourceElement" : "be197242-4116-4cb9-a867-bf820d43a05b",
            "SourceElementDisplay" : "主键",
            "TargetElement" : "ac8584ce-99e5-4743-85ed-e2308b32191f",
            "TargetElementDisplay" : "备用字段1(部件焊缝ID)"
          } ],
          "AssoModelInfo" : {
            "MainObjCode" : "DgMomFgmPartWeld",
            "ModelConfigId" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMHFHCXXHCXH.DGMOMGLFGMHFHCXXHCXH.Back.DgMomFgmPartWeld"
          }
        } ],
        "ColumnID" : "cbe122b3-1298-4430-8fbe-3e0b7543ef69",
        "Code" : "MomBy1",
        "Name" : "备用字段1(部件焊缝ID)",
        "ObjectType" : "Association",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "e005de5f-e80f-4498-a338-2a5a6d8f6efc",
        "LabelID" : "MomBy2",
        "ChildAssociations" : [ ],
        "ColumnID" : "a4af3601-29ef-482b-bfb9-aeac3d1bc3a4",
        "Code" : "MomBy2",
        "Name" : "备用字段2 （是否转明细状态）",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "738ba90c-6f7d-4085-9237-0f5a7f854218",
        "LabelID" : "MomBy3",
        "ChildAssociations" : [ ],
        "ColumnID" : "4a678f49-baa2-42b2-b87a-638ed4ad477b",
        "Code" : "MomBy3",
        "Name" : "备用字段3",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "30764bbd-3f91-47c5-adcb-fe0a4df7e4cf",
        "LabelID" : "MomBy4",
        "ChildAssociations" : [ ],
        "ColumnID" : "4d6e2439-20ad-43e4-ae58-00a7c5a8887b",
        "Code" : "MomBy4",
        "Name" : "备用字段4",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "29af434e-0c6f-4b95-861d-070553eade55",
        "LabelID" : "MomBy5",
        "ChildAssociations" : [ ],
        "ColumnID" : "3edec390-0970-4464-abb0-5d7e7a04bbf0",
        "Code" : "MomBy5",
        "Name" : "备用字段5",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "2b57325e-24d2-44d6-8d14-5c55cb82ffae",
        "LabelID" : "MomBy6",
        "ChildAssociations" : [ ],
        "ColumnID" : "c1a04663-e342-4ca8-8baa-54f08333b602",
        "Code" : "MomBy6",
        "Name" : "备用字段6",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "5f398293-1ef7-4aba-a0f6-6c606367b0e0",
        "LabelID" : "MomBy7",
        "ChildAssociations" : [ ],
        "ColumnID" : "a132b5b6-d22b-428c-b5d2-53776af3edf0",
        "Code" : "MomBy7",
        "Name" : "备用字段7",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "ddcffd50-9d66-47cb-94d3-9ca62cc048e1",
        "LabelID" : "MomBy8",
        "ChildAssociations" : [ ],
        "ColumnID" : "d248c865-4fce-40ed-903a-ba074b25fa98",
        "Code" : "MomBy8",
        "Name" : "备用字段8",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "129b3321-d3a7-4a84-bc1a-10c8c190f102",
        "LabelID" : "MomBy9",
        "ChildAssociations" : [ ],
        "ColumnID" : "6899aaf8-3a8c-43f2-870b-9b02e125ac5c",
        "Code" : "MomBy9",
        "Name" : "备用字段9",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "e6dae595-0318-4d6e-9ada-4f0044f16bc5",
        "LabelID" : "MomBy10",
        "ChildAssociations" : [ ],
        "ColumnID" : "a53eed68-4eb2-4ce5-a20d-6aa2ce5c40f6",
        "Code" : "MomBy10",
        "Name" : "备用字段10",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "5ab89ee0-9419-4be7-8993-b4600c5f28a5",
        "LabelID" : "MomCreateEdit",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "d87c190e-c0b4-46ee-8a06-b85bb6d7349a",
          "LabelID" : "MomCreateEdit_CreatedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "c58b5e2b-971c-498c-a0da-356d392f5052",
          "Code" : "MomCreateEdit_CreatedBy",
          "Name" : "创建人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "7d0b493d-a13e-4a37-a0ea-80836435a0cd",
          "LabelID" : "MomCreateEdit_CreatedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "83b59c40-482a-4275-9168-5023cb7b358e",
          "Code" : "MomCreateEdit_CreatedOn",
          "Name" : "创建时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "f68febc8-0262-4678-bc19-98f01253d954",
          "LabelID" : "MomCreateEdit_LastChangedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "49db66e0-d835-4c52-8b63-52ff48794d25",
          "Code" : "MomCreateEdit_LastChangedBy",
          "Name" : "最后修改人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "da3b88e3-ac8e-49a0-8131-e09b94bc85f4",
          "LabelID" : "MomCreateEdit_LastChangedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "c6a2ac7d-8b7d-4229-91b7-e4c0ff7a177f",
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
          "da3b88e3-ac8e-49a0-8131-e09b94bc85f4" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
        }, {
          "d87c190e-c0b4-46ee-8a06-b85bb6d7349a" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
        }, {
          "f68febc8-0262-4678-bc19-98f01253d954" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
        }, {
          "7d0b493d-a13e-4a37-a0ea-80836435a0cd" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
        } ]
      }, {
        "ID" : "f1caa90b-a0e1-4c06-af6d-c451194d178f",
        "LabelID" : "MomDataState",
        "ChildAssociations" : [ ],
        "ColumnID" : "5719296b-4b65-4554-89f9-ce98a8c044c3",
        "Code" : "MomDataState",
        "Name" : "数据状态(0:有效，1:无效)",
        "MDataType" : "Boolean",
        "Length" : 1,
        "EnableRtrim" : true
      }, {
        "ID" : "47a9b329-b520-4acf-bec0-2871aa649f89",
        "LabelID" : "WorkshopId",
        "ChildAssociations" : [ ],
        "ColumnID" : "118ce286-0974-48c7-8ea2-f258f5e4db84",
        "Code" : "WorkshopId",
        "Name" : "数据所属车间",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      } ],
      "ContainChildObjects" : [ {
        "ID" : "d724a7b0-aedd-45bb-ba0f-0597a1fac278",
        "Code" : "DgMomFgmWeldFile",
        "Name" : "焊缝文件BE",
        "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMHFHCXXHCXH.DGMOMGLFGMHFHCXXHCXH.Back.DgMomFgmWeldMain.DgMomFgmWeldFile",
        "ContainElements" : [ {
          "ID" : "ac3cb2bb-667c-453b-9c75-6df23d0f3917",
          "LabelID" : "ID",
          "ChildAssociations" : [ ],
          "ColumnID" : "3076993f-64f6-4973-be34-67cacbe35a54",
          "Code" : "ID",
          "Name" : "主键",
          "MDataType" : "String",
          "Length" : 36,
          "IsRequire" : true,
          "EnableRtrim" : true
        }, {
          "ID" : "2844a748-3c7a-4f49-b232-f8f2401675dc",
          "LabelID" : "ParentID",
          "ChildAssociations" : [ ],
          "ColumnID" : "7b97381a-64d2-423b-9f65-36f2896d5459",
          "Code" : "ParentID",
          "Name" : "上级对象主键",
          "MDataType" : "String",
          "Length" : 36,
          "IsRequire" : true,
          "EnableRtrim" : true
        }, {
          "ID" : "a6dde31f-6111-469a-80cb-48d55383b3df",
          "LabelID" : "FileInfo",
          "ChildAssociations" : [ ],
          "ChildElements" : [ {
            "ID" : "90748528-b9f7-4dfb-a527-83a8778833a5",
            "LabelID" : "FileInfo_AttachmentInfo",
            "I18nResourceInfoPrefix" : "",
            "ChildAssociations" : [ ],
            "ColumnID" : "13c45444-d519-44e7-806c-4a5a6e77f44c",
            "Code" : "FileInfo_AttachmentInfo",
            "Name" : "附件信息",
            "MDataType" : "String",
            "EnableRtrim" : true
          } ],
          "ColumnID" : "13c45444-d519-44e7-806c-4a5a6e77f44c",
          "Code" : "FileInfo",
          "Name" : "附件信息",
          "MDataType" : "Text",
          "IsUdt" : true,
          "EnableRtrim" : true,
          "UdtID" : "ee86e96e-6d51-48c7-9e92-9b7dfe3b43b6",
          "UdtName" : "附件信息",
          "MappingRelation" : [ {
            "90748528-b9f7-4dfb-a527-83a8778833a5" : "ee86e96e-6d51-48c7-9e92-9b7dfe3b43b6"
          } ]
        }, {
          "ID" : "0eb9fd65-91de-495b-94fd-93ec5b09cff1",
          "LabelID" : "MomBy1",
          "ChildAssociations" : [ ],
          "ColumnID" : "a26f335c-dbcb-4d40-a3a3-86dc0655e073",
          "Code" : "MomBy1",
          "Name" : "备用字段1",
          "MDataType" : "String",
          "Length" : 255,
          "EnableRtrim" : true
        }, {
          "ID" : "446eda99-c38d-40af-b82a-6f8654b164da",
          "LabelID" : "MomBy2",
          "ChildAssociations" : [ ],
          "ColumnID" : "82c63b11-5fa3-44c1-93f6-79120f3f5d17",
          "Code" : "MomBy2",
          "Name" : "备用字段2",
          "MDataType" : "String",
          "Length" : 255,
          "EnableRtrim" : true
        }, {
          "ID" : "6f4fb9a2-55f6-44a3-b0cd-364924c05a1e",
          "LabelID" : "MomBy3",
          "ChildAssociations" : [ ],
          "ColumnID" : "567340e3-94bc-4696-8bb0-19f2436e14ef",
          "Code" : "MomBy3",
          "Name" : "备用字段3",
          "MDataType" : "String",
          "Length" : 255,
          "EnableRtrim" : true
        }, {
          "ID" : "260a2142-6884-4e45-9b60-1996d1a0d7c0",
          "LabelID" : "MomBy4",
          "ChildAssociations" : [ ],
          "ColumnID" : "1bdf68e7-bc44-4dfa-9699-4e99936d1005",
          "Code" : "MomBy4",
          "Name" : "备用字段4",
          "MDataType" : "String",
          "Length" : 255,
          "EnableRtrim" : true
        }, {
          "ID" : "30aef8bd-4644-4a3f-ac0d-20825ae2936c",
          "LabelID" : "MomBy5",
          "ChildAssociations" : [ ],
          "ColumnID" : "c4c39761-3693-450f-9064-485e2c2e7771",
          "Code" : "MomBy5",
          "Name" : "备用字段5",
          "MDataType" : "String",
          "Length" : 255,
          "EnableRtrim" : true
        }, {
          "ID" : "b6ead4c6-a4cb-4148-9a0a-3ff40da8dfd9",
          "LabelID" : "MomBy6",
          "ChildAssociations" : [ ],
          "ColumnID" : "e98228f0-6c5a-470e-beec-3e607cc05305",
          "Code" : "MomBy6",
          "Name" : "备用字段6",
          "MDataType" : "String",
          "Length" : 255,
          "EnableRtrim" : true
        }, {
          "ID" : "c4ba11dd-0e38-4dc9-ac4e-e33ddcbac686",
          "LabelID" : "MomBy7",
          "ChildAssociations" : [ ],
          "ColumnID" : "d8348901-b1be-4331-932c-cbace312c831",
          "Code" : "MomBy7",
          "Name" : "备用字段7",
          "MDataType" : "String",
          "Length" : 255,
          "EnableRtrim" : true
        }, {
          "ID" : "791054d1-d6b7-421b-aac9-499c707cf449",
          "LabelID" : "MomBy8",
          "ChildAssociations" : [ ],
          "ColumnID" : "70cf898f-5251-4929-a2f1-32fb427cf1da",
          "Code" : "MomBy8",
          "Name" : "备用字段8",
          "MDataType" : "String",
          "Length" : 255,
          "EnableRtrim" : true
        }, {
          "ID" : "0a5e621a-b5bb-4603-9ce9-d7219d00905c",
          "LabelID" : "MomBy9",
          "ChildAssociations" : [ ],
          "ColumnID" : "1cc7b980-15b6-444e-890c-dd35b35e6450",
          "Code" : "MomBy9",
          "Name" : "备用字段9",
          "MDataType" : "String",
          "Length" : 255,
          "EnableRtrim" : true
        }, {
          "ID" : "b7cc3fa6-26da-49a6-a57a-3fb0bb56aca4",
          "LabelID" : "MomBy10",
          "ChildAssociations" : [ ],
          "ColumnID" : "af2308cc-1ee6-4376-81b3-e936c39d647c",
          "Code" : "MomBy10",
          "Name" : "备用字段10",
          "MDataType" : "String",
          "Length" : 255,
          "EnableRtrim" : true
        }, {
          "ID" : "c3a90363-65e2-451b-bb2e-80e350949913",
          "LabelID" : "MomCreateEdit",
          "ChildAssociations" : [ ],
          "ColumnID" : "1094ceed-ae29-4fd9-8a38-9e6697981e98",
          "Code" : "MomCreateEdit",
          "Name" : "数据新增和更新的人和时间",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "7e50ecbe-237d-416e-9970-b472e96648f6",
          "LabelID" : "MomDataState",
          "ChildAssociations" : [ ],
          "ColumnID" : "e4585b81-b208-407b-84b4-7ce7c31e9e64",
          "Code" : "MomDataState",
          "Name" : "数据状态(0:有效，1:无效)",
          "MDataType" : "Boolean",
          "Length" : 1,
          "EnableRtrim" : true
        }, {
          "ID" : "fe09d094-0106-41a4-8063-65931413ec04",
          "LabelID" : "WorkshopId",
          "ChildAssociations" : [ ],
          "ColumnID" : "11179c70-3360-498c-b67e-19dedfbd5177",
          "Code" : "WorkshopId",
          "Name" : "数据所属车间",
          "MDataType" : "String",
          "Length" : 255,
          "EnableRtrim" : true
        } ],
        "RefObjectName" : "d0f8bce5-2fdd-4ab5-bf8f-758e4aebc278",
        "ObjectType" : 1,
        "LogicDeleteControlInfo" : {
          "EnableLogicDelete" : true,
          "LogicDeleteControlElementId" : "7e50ecbe-237d-416e-9970-b472e96648f6"
        },
        "ColumnGenerateID" : {
          "ColumnParameters" : [ ],
          "ElementID" : "ac3cb2bb-667c-453b-9c75-6df23d0f3917",
          "GenerateType" : "Guid"
        },
        "BelongModelID" : "09241d36-fe8f-4af2-9414-bdd955ae60bf",
        "Keys" : [ {
          "RefDataModelName" : "",
          "SourceElement" : "2844a748-3c7a-4f49-b232-f8f2401675dc",
          "SourceElementDisplay" : "上级对象主键",
          "TargetElement" : "0000a9bb-a56e-4c1b-85ef-d09b966bb8d4",
          "TargetElementDisplay" : "主键"
        } ],
        "ParentObjectID" : "3ae3b472-0044-495a-8c44-32f9503015c3"
      }, {
        "ID" : "d062fcc8-a604-449d-a272-5bd6cb320765",
        "Code" : "DgMomFgmWeldDetail",
        "Name" : "焊缝明细BE",
        "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMHFHCXXHCXH.DGMOMGLFGMHFHCXXHCXH.Back.DgMomFgmWeldMain.DgMomFgmWeldDetail",
        "ContainElements" : [ {
          "ID" : "439cf2b9-f402-44e6-958e-8072ec2ca5b5",
          "LabelID" : "ID",
          "ChildAssociations" : [ ],
          "ColumnID" : "2ea79cc0-962d-4762-acf6-fc960f8edf22",
          "Code" : "ID",
          "Name" : "主键",
          "MDataType" : "String",
          "Length" : 36,
          "IsRequire" : true,
          "EnableRtrim" : true
        }, {
          "ID" : "25cbe835-64b8-4837-8844-a33023878de5",
          "LabelID" : "ParentID",
          "ChildAssociations" : [ ],
          "ColumnID" : "4bb4e775-9586-41d8-92d5-c59cecc1f49f",
          "Code" : "ParentID",
          "Name" : "上级对象主键",
          "MDataType" : "String",
          "Length" : 36,
          "IsRequire" : true,
          "EnableRtrim" : true
        }, {
          "ID" : "61f1ed7a-e7b5-4c3d-bcb6-d6e27ae00c47",
          "LabelID" : "MomWeldMethodID",
          "ChildAssociations" : [ ],
          "ColumnID" : "c7b32b90-ba3c-463a-988e-d5784f3a4711",
          "Code" : "MomWeldMethodID",
          "Name" : "焊接方法ID",
          "MDataType" : "String",
          "Length" : 360,
          "EnableRtrim" : true
        }, {
          "ID" : "fba1e94f-78e6-4a21-8802-7d2acecb6d36",
          "LabelID" : "MomWeldMethodName",
          "ChildAssociations" : [ ],
          "ColumnID" : "1fbfae8a-2cf3-4cc6-8a07-3e9944ab56d0",
          "Code" : "MomWeldMethodName",
          "Name" : "焊接方法名称",
          "MDataType" : "String",
          "Length" : 360,
          "EnableRtrim" : true
        }, {
          "ID" : "0cff0408-3f49-4900-bd73-9e5a89f62454",
          "LabelID" : "MomWeldMaterial",
          "ChildAssociations" : [ ],
          "ColumnID" : "ec4f5e3a-e446-4878-aa97-300596c5f4ca",
          "Code" : "MomWeldMaterial",
          "Name" : "焊材ID",
          "MDataType" : "String",
          "Length" : 360,
          "EnableRtrim" : true
        }, {
          "ID" : "3e5ff2a2-5cd8-4fe3-8fb4-6270ee132ed3",
          "LabelID" : "MomWeldMaterialType",
          "ChildAssociations" : [ ],
          "ColumnID" : "323766f0-4ef1-4971-be71-99d0a6902d5d",
          "Code" : "MomWeldMaterialType",
          "Name" : "焊材类型 （焊材名称）",
          "MDataType" : "String",
          "Length" : 360,
          "EnableRtrim" : true
        }, {
          "ID" : "2112b8b3-bd67-40b8-ac1d-b0b02ac76fba",
          "LabelID" : "MomWeldMaterialPH",
          "ChildAssociations" : [ ],
          "ColumnID" : "f096b55a-a004-463e-9e11-ab23d244b36b",
          "Code" : "MomWeldMaterialPH",
          "Name" : "焊材牌号",
          "MDataType" : "String",
          "Length" : 360,
          "EnableRtrim" : true
        }, {
          "ID" : "8e6d51fe-7923-4fd2-8cd0-20591ebd2387",
          "LabelID" : "MomWeldMaterialGG",
          "ChildAssociations" : [ ],
          "ColumnID" : "560f8169-5613-4277-a6be-1cd6124887dd",
          "Code" : "MomWeldMaterialGG",
          "Name" : "焊材规格",
          "MDataType" : "String",
          "Length" : 360,
          "EnableRtrim" : true
        }, {
          "ID" : "51fc8370-ff20-48e7-882d-30a1edcbe86b",
          "LabelID" : "MomWeldMaterialYL",
          "ChildAssociations" : [ ],
          "ColumnID" : "fe187575-4c0e-44c3-9a1c-26fa30d45656",
          "Code" : "MomWeldMaterialYL",
          "Name" : "焊材用量（浮点型、4位小数）",
          "MDataType" : "Decimal",
          "Length" : 18,
          "Precision" : 2,
          "EnableRtrim" : true
        }, {
          "ID" : "46a5ea45-bbd6-45c9-a3da-72a880dff261",
          "LabelID" : "MomWeldingQualificationID",
          "ChildAssociations" : [ ],
          "ColumnID" : "38748c6a-5d8f-425f-a8a5-cc018507b377",
          "Code" : "MomWeldingQualificationID",
          "Name" : "基础焊接资质ID(暂时未空)",
          "MDataType" : "String",
          "Length" : 360,
          "EnableRtrim" : true
        }, {
          "ID" : "6cd68af4-9afc-4ab6-851d-ebafbccb6535",
          "LabelID" : "MomWeldingQualification",
          "ChildAssociations" : [ ],
          "ColumnID" : "eac7b8d2-46b5-4c87-a8e7-7737945045bd",
          "Code" : "MomWeldingQualification",
          "Name" : "基础焊接资质",
          "MDataType" : "String",
          "Length" : 360,
          "EnableRtrim" : true
        }, {
          "ID" : "a5d732bd-2678-44b7-9f76-69a82c717446",
          "LabelID" : "MomBy1",
          "ChildAssociations" : [ ],
          "ColumnID" : "cbfc59ed-2ff5-462a-affd-316142b0ae3a",
          "Code" : "MomBy1",
          "Name" : "备用字段1",
          "MDataType" : "String",
          "Length" : 255,
          "EnableRtrim" : true
        }, {
          "ID" : "3589f3f0-c03a-49ae-b73f-183d8c95579b",
          "LabelID" : "MomBy2",
          "ChildAssociations" : [ ],
          "ColumnID" : "a71addeb-6bff-43bc-9fbe-8f0a03a703b8",
          "Code" : "MomBy2",
          "Name" : "备用字段2",
          "MDataType" : "String",
          "Length" : 255,
          "EnableRtrim" : true
        }, {
          "ID" : "c9523766-1481-45e5-9caa-ba20ab3b932f",
          "LabelID" : "MomBy3",
          "ChildAssociations" : [ ],
          "ColumnID" : "706971e1-9acb-43af-866b-c427f410690b",
          "Code" : "MomBy3",
          "Name" : "备用字段3",
          "MDataType" : "String",
          "Length" : 255,
          "EnableRtrim" : true
        }, {
          "ID" : "894a99ad-b193-4223-88da-7967ca0f62ad",
          "LabelID" : "MomBy4",
          "ChildAssociations" : [ ],
          "ColumnID" : "f39edcfd-3cad-4d2b-b1eb-4f80651fdb09",
          "Code" : "MomBy4",
          "Name" : "备用字段4",
          "MDataType" : "String",
          "Length" : 255,
          "EnableRtrim" : true
        }, {
          "ID" : "6b929be5-8670-47bb-b9fc-f0ba63fe1b16",
          "LabelID" : "MomBy5",
          "ChildAssociations" : [ ],
          "ColumnID" : "8a81bb1f-c4ae-415c-a14a-a369c8c27afb",
          "Code" : "MomBy5",
          "Name" : "备用字段5",
          "MDataType" : "String",
          "Length" : 255,
          "EnableRtrim" : true
        }, {
          "ID" : "f3f2d18e-1c1e-46b9-bcc0-e897eda68a6d",
          "LabelID" : "MomBy6",
          "ChildAssociations" : [ ],
          "ColumnID" : "f495074c-0452-4753-8f16-87d0f297192e",
          "Code" : "MomBy6",
          "Name" : "备用字段6",
          "MDataType" : "String",
          "Length" : 255,
          "EnableRtrim" : true
        }, {
          "ID" : "ade2d6ac-034b-4bbd-8726-a25983c51f00",
          "LabelID" : "MomBy7",
          "ChildAssociations" : [ ],
          "ColumnID" : "b767138c-1f53-4119-8512-5f4c7b92abf4",
          "Code" : "MomBy7",
          "Name" : "备用字段7",
          "MDataType" : "String",
          "Length" : 255,
          "EnableRtrim" : true
        }, {
          "ID" : "0b3d4a83-9984-4bae-a41b-3c90c747f984",
          "LabelID" : "MomBy8",
          "ChildAssociations" : [ ],
          "ColumnID" : "660921c9-5ff6-4320-a948-01c8fa527330",
          "Code" : "MomBy8",
          "Name" : "备用字段8",
          "MDataType" : "String",
          "Length" : 255,
          "EnableRtrim" : true
        }, {
          "ID" : "228ae473-a314-46d8-a3d4-d84588e9aeba",
          "LabelID" : "MomBy9",
          "ChildAssociations" : [ ],
          "ColumnID" : "74a21973-525a-4284-84fb-dc94855e93a6",
          "Code" : "MomBy9",
          "Name" : "备用字段9",
          "MDataType" : "String",
          "Length" : 255,
          "EnableRtrim" : true
        }, {
          "ID" : "4c22a13e-1dcc-4d0a-aded-29c6150b3db4",
          "LabelID" : "MomBy10",
          "ChildAssociations" : [ ],
          "ColumnID" : "dc6eb4c0-f252-4a4c-8cb6-b45907b1d267",
          "Code" : "MomBy10",
          "Name" : "备用字段10",
          "MDataType" : "String",
          "Length" : 255,
          "EnableRtrim" : true
        }, {
          "ID" : "04f95986-cb5e-4583-b125-f5928768b1bc",
          "LabelID" : "MomCreateEdit",
          "ChildAssociations" : [ ],
          "ChildElements" : [ {
            "ID" : "be6f4f45-5b74-4836-81c2-f5183ece2d15",
            "LabelID" : "MomCreateEdit_CreatedBy",
            "I18nResourceInfoPrefix" : "",
            "ChildAssociations" : [ ],
            "ColumnID" : "a39b973f-f6a5-44f1-af65-7ff328ae6ebd",
            "Code" : "MomCreateEdit_CreatedBy",
            "Name" : "创建人",
            "MDataType" : "String",
            "Length" : 256,
            "EnableRtrim" : true
          }, {
            "ID" : "f9dbe58a-96fc-4186-a2b7-48f709acfdad",
            "LabelID" : "MomCreateEdit_CreatedOn",
            "I18nResourceInfoPrefix" : "",
            "ChildAssociations" : [ ],
            "ColumnID" : "4c54bc86-b68c-4904-8645-ca8f51b0fcae",
            "Code" : "MomCreateEdit_CreatedOn",
            "Name" : "创建时间",
            "MDataType" : "DateTime",
            "EnableRtrim" : true
          }, {
            "ID" : "8816517d-143e-4c52-aea6-1effd2164c26",
            "LabelID" : "MomCreateEdit_LastChangedBy",
            "I18nResourceInfoPrefix" : "",
            "ChildAssociations" : [ ],
            "ColumnID" : "fe2512c0-16dc-4fca-a404-8ae8e3cdac2b",
            "Code" : "MomCreateEdit_LastChangedBy",
            "Name" : "最后修改人",
            "MDataType" : "String",
            "Length" : 256,
            "EnableRtrim" : true
          }, {
            "ID" : "0f08c0a2-54d5-4ce8-a2cb-30a99f60d6b1",
            "LabelID" : "MomCreateEdit_LastChangedOn",
            "I18nResourceInfoPrefix" : "",
            "ChildAssociations" : [ ],
            "ColumnID" : "b6a244d0-7272-4997-b536-1118e56423f2",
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
            "f9dbe58a-96fc-4186-a2b7-48f709acfdad" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
          }, {
            "8816517d-143e-4c52-aea6-1effd2164c26" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
          }, {
            "0f08c0a2-54d5-4ce8-a2cb-30a99f60d6b1" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
          }, {
            "be6f4f45-5b74-4836-81c2-f5183ece2d15" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
          } ]
        }, {
          "ID" : "d0f994ef-366d-4c8e-8dac-2a99f16ed9b0",
          "LabelID" : "MomDataState",
          "ChildAssociations" : [ ],
          "ColumnID" : "1fef2616-89fa-401d-bdf8-e120ccfc14b7",
          "Code" : "MomDataState",
          "Name" : "数据状态(0:有效，1:无效)",
          "MDataType" : "Boolean",
          "Length" : 1,
          "EnableRtrim" : true
        }, {
          "ID" : "df22b40d-5fc1-4053-ae7d-32db58dafef1",
          "LabelID" : "WorkshopId",
          "ChildAssociations" : [ ],
          "ColumnID" : "05305ad2-a8f7-4e60-b53c-9dff3700c374",
          "Code" : "WorkshopId",
          "Name" : "数据所属车间",
          "MDataType" : "String",
          "Length" : 255,
          "EnableRtrim" : true
        } ],
        "RefObjectName" : "da114c98-d6a8-4610-b599-bcc5d7816c29",
        "ObjectType" : 1,
        "LogicDeleteControlInfo" : {
          "EnableLogicDelete" : true,
          "LogicDeleteControlElementId" : "d0f994ef-366d-4c8e-8dac-2a99f16ed9b0"
        },
        "ColumnGenerateID" : {
          "ColumnParameters" : [ ],
          "ElementID" : "439cf2b9-f402-44e6-958e-8072ec2ca5b5",
          "GenerateType" : "Guid"
        },
        "BelongModelID" : "09241d36-fe8f-4af2-9414-bdd955ae60bf",
        "Keys" : [ {
          "RefDataModelName" : "",
          "SourceElement" : "25cbe835-64b8-4837-8844-a33023878de5",
          "SourceElementDisplay" : "上级对象主键",
          "TargetElement" : "0000a9bb-a56e-4c1b-85ef-d09b966bb8d4",
          "TargetElementDisplay" : "主键"
        } ],
        "ParentObjectID" : "3ae3b472-0044-495a-8c44-32f9503015c3"
      } ],
      "RefObjectName" : "f9d35df4-6500-4e63-9a9e-4050a92b2a8d",
      "ColumnGenerateID" : {
        "ColumnParameters" : [ ],
        "ElementID" : "0000a9bb-a56e-4c1b-85ef-d09b966bb8d4",
        "GenerateType" : "Guid"
      },
      "BelongModelID" : "09241d36-fe8f-4af2-9414-bdd955ae60bf"
    },
    "Variables" : {
      "ID" : "2186d1dd-e9c1-4e2b-9f07-828a7387fe8c",
      "Code" : "DgMomFgmWeldMainVariable",
      "Name" : "焊缝主表BE变量",
      "I18nResourceInfoPrefix" : ""
    },
    "BizMgrActions" : [ {
      "ID" : "06158de1-947c-45fd-bc6b-bf67092c603a",
      "Code" : "UpdateAttachment",
      "Name" : "更新附件信息",
      "ComponentId" : "b5ce8542-7084-4bf1-ab00-eda1412efc5f",
      "ComponentName" : "UpdateAttachment",
      "ComponentPkgName" : "Inspur.Gsp.Common.CommonCmp",
      "IsGenerateComponent" : false,
      "Parameters" : [ {
        "ID" : "a7ff2e59-dba8-4e6a-a5e6-cead4a98f856",
        "ParamCode" : "updateAttachInfo",
        "ParamName" : "更新附件信息",
        "ParameterType" : 7,
        "Assembly" : "Inspur.Gsp.Common.CommonCmp",
        "ClassName" : "Inspur.Gsp.Common.CommonCmp.Attachment.AttachInfo",
        "JavaClassName" : "com.inspur.edp.common.component.attachment.AttachInfo"
      } ],
      "ReturnValue" : {
        "ID" : "c17137b6-07d5-425c-b192-f4898316b059",
        "ParameterType" : 7,
        "Assembly" : "Inspur.Gsp.Cef.Entity",
        "ClassName" : "Inspur.Gsp.Cef.Entity.IEntityData",
        "JavaClassName" : "com.inspur.edp.cef.entity.entity.IEntityData",
        "Mode" : 1
      }
    }, {
      "ID" : "e4960d27-bd59-45de-8ede-4d0f23e5850d",
      "Code" : "BatchUploadAttachment",
      "Name" : "批量新增附件信息",
      "ComponentId" : "aa213406-922e-473b-997b-017a82321b4d",
      "ComponentName" : "BatchUploadAttachment",
      "ComponentPkgName" : "Inspur.Gsp.Common.CommonCmp",
      "IsGenerateComponent" : false,
      "Parameters" : [ {
        "ID" : "3a97e1ad-6f14-4a09-99fa-e6d37c82b486",
        "ParamCode" : "batchUploadInfo",
        "ParamName" : "批量上传参数信息",
        "ParameterType" : 7,
        "Assembly" : "Inspur.Gsp.Common.CommonCmp",
        "ClassName" : "Inspur.Gsp.Common.CommonCmp.Attachment.AttachInfo",
        "JavaClassName" : "com.inspur.edp.common.component.attachment.AttachInfo"
      } ],
      "ReturnValue" : {
        "ID" : "ad37d589-0416-4b58-8dc0-09aa6cbe3979",
        "ParameterType" : 7,
        "CollectionParameterType" : 1,
        "Assembly" : "Inspur.Gsp.Cef.Entity",
        "ClassName" : "Inspur.Gsp.Cef.Entity.IEntityData",
        "JavaClassName" : "com.inspur.edp.cef.entity.entity.IEntityData",
        "Mode" : 1
      }
    } ],
    "ComponentAssemblyName" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMHFHCXXHCXH.DGMOMGLFGMHFHCXXHCXH.Back"
  },
  "ExtendRule" : null,
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLFGMHFHCXXHCXH/bo-dgmomglfgmhfhcxxhcxh-back/metadata/be",
  "ExtendProperty" : "{\"enableEntryBills\":false}",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}