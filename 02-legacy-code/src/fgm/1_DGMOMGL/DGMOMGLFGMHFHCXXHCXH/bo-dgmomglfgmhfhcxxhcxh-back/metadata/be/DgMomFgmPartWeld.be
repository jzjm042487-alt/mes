{
  "Header" : {
    "Code" : "DgMomFgmPartWeld",
    "Type" : "GSPBusinessEntity",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMHFHCXXHCXH.DGMOMGLFGMHFHCXXHCXH.Back",
    "CertId" : null,
    "Name" : "部件焊缝BE",
    "FileName" : "DgMomFgmPartWeld.be",
    "BizobjectID" : "a05c3e98-5052-fad8-bb5c-4327c86b79f4",
    "Language" : null,
    "Extendable" : false,
    "ID" : "a02fadec-fdac-4ef7-bdf1-c9b840b85188",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "7dc8c45e-c32a-4c4f-b172-884d936e2651",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMJCSJBOM.DGMOMGLFGMJCSJBOM.Back",
      "Code" : "DgFgmBom",
      "Name" : "BOM管理实体",
      "Type" : "GSPBusinessEntity",
      "BizobjectID" : "21c2ad7a-01f7-c2ee-a98b-8e75d3979239"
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
      "ID" : "50531e6b-9f1a-462d-970e-7584337aa5a9",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMHFHCXXHCXH.DGMOMGLFGMHFHCXXHCXH.Back",
      "Code" : "DgMomFgmPartWeld.be",
      "Name" : "DgMomFgmPartWeld.be",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "a05c3e98-5052-fad8-bb5c-4327c86b79f4"
    }
  } ],
  "Content" : {
    "ID" : "a02fadec-fdac-4ef7-bdf1-c9b840b85188",
    "Code" : "DgMomFgmPartWeld",
    "Name" : "部件焊缝BE",
    "GeneratingAssembly" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMHFHCXXHCXH.DGMOMGLFGMHFHCXXHCXH.Back",
    "IsUseNamespaceConfig" : true,
    "VersionControlInfo" : {
      "VersionControlElementId" : "bcb82e09-7afc-4990-867f-f715c4c48284"
    },
    "IsSimplifyGen" : true,
    "MainObject" : {
      "ID" : "4702965d-f19e-47a0-86c1-7013bd6ee6ff",
      "Code" : "DgMomFgmPartWeld",
      "Name" : "部件焊缝BE",
      "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMHFHCXXHCXH.DGMOMGLFGMHFHCXXHCXH.Back.DgMomFgmPartWeld.DgMomFgmPartWeld",
      "ContainElements" : [ {
        "ID" : "be197242-4116-4cb9-a867-bf820d43a05b",
        "LabelID" : "ID",
        "ChildAssociations" : [ ],
        "ColumnID" : "97bab21f-1f5b-4f88-bfc6-a101e1788f9d",
        "Code" : "ID",
        "Name" : "主键",
        "MDataType" : "String",
        "Length" : 36,
        "IsRequire" : true,
        "EnableRtrim" : true
      }, {
        "ID" : "bcb82e09-7afc-4990-867f-f715c4c48284",
        "LabelID" : "Version",
        "ChildAssociations" : [ ],
        "ColumnID" : "b8177638-ea2d-4946-a51c-25820c624566",
        "Code" : "Version",
        "Name" : "版本",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "795ef364-a6af-4d05-b083-0f030590c4f1",
        "LabelID" : "MomTopBomLevel",
        "ChildAssociations" : [ {
          "ID" : "47a72422-d24c-4aef-ae42-0037e74838f4",
          "RefElementCollection" : [ {
            "ID" : "47418273-d907-4720-83e8-fdc8acf20085",
            "LabelID" : "MomTopBomLevel_MomVersionNumber",
            "ChildAssociations" : [ ],
            "ColumnID" : "be3f23a3-9760-4a45-bd5e-b139c87fd172",
            "Code" : "MomVersionNumber",
            "Name" : "Bom版本",
            "MDataType" : "String",
            "Length" : 360,
            "IsRefElement" : true,
            "RefElementID" : "a776d0e8-82fe-45d5-b7fb-83a5a589f2c4",
            "EnableRtrim" : true
          }, {
            "ID" : "ca28504c-ab73-4d42-b406-663384fb1f76",
            "LabelID" : "MomTopBomLevel_MomLevelCode",
            "ChildAssociations" : [ ],
            "ColumnID" : "92724db6-2eec-4482-b0fc-097427a44e70",
            "Code" : "MomLevelCode",
            "Name" : "层级码",
            "MDataType" : "String",
            "Length" : 1000,
            "IsRefElement" : true,
            "RefElementID" : "f0a29647-e9e6-4525-a05f-433c7d9450f0",
            "EnableRtrim" : true
          } ],
          "RefModelID" : "7dc8c45e-c32a-4c4f-b172-884d936e2651",
          "RefModelName" : "BOM管理实体",
          "RefModelCode" : "DgFgmBom",
          "RefModelPkgName" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMJCSJBOM.DGMOMGLFGMJCSJBOM.Back",
          "RefObjectID" : "06b4f358-db0d-49f7-86cc-0e59fc2fee53",
          "RefObjectCode" : "DgFgmBom",
          "RefObjectName" : "BOM管理实体",
          "KeyCollection" : [ {
            "RefDataModelName" : "",
            "SourceElement" : "f0a29647-e9e6-4525-a05f-433c7d9450f0",
            "SourceElementDisplay" : "层级码",
            "TargetElement" : "795ef364-a6af-4d05-b083-0f030590c4f1",
            "TargetElementDisplay" : "顶层BOM层级码"
          } ],
          "AssoModelInfo" : {
            "MainObjCode" : "DgFgmBom",
            "ModelConfigId" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMJCSJBOM.DGMOMGLFGMJCSJBOM.Back.DgFgmBom"
          }
        } ],
        "ColumnID" : "0595d945-8e52-4d73-9ab9-49c8856b416d",
        "Code" : "MomTopBomLevel",
        "Name" : "顶层BOM层级码",
        "ObjectType" : "Association",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "8a2e8b81-92ec-4fb7-b57f-4a20a0b7202d",
        "LabelID" : "MomParentDrawing1",
        "ChildAssociations" : [ ],
        "ColumnID" : "48edc368-5ae3-47d3-a0d9-ca10419ecaf8",
        "Code" : "MomParentDrawing1",
        "Name" : "母材1图号",
        "MDataType" : "String",
        "Length" : 360,
        "EnableRtrim" : true
      }, {
        "ID" : "c3136619-22d4-4435-97d7-1161a1201847",
        "LabelID" : "MomParentBomId1",
        "ChildAssociations" : [ ],
        "ColumnID" : "ffe1f919-547c-44f3-a44f-47f68459bdc1",
        "Code" : "MomParentBomId1",
        "Name" : "母材1BOMID",
        "MDataType" : "String",
        "Length" : 360,
        "EnableRtrim" : true
      }, {
        "ID" : "100b805b-8aaa-469a-a3eb-27633d44bb2c",
        "LabelID" : "MomParentDrawing2",
        "ChildAssociations" : [ ],
        "ColumnID" : "c98002a0-158d-4cc4-b25a-2be30a059d7b",
        "Code" : "MomParentDrawing2",
        "Name" : "母材2图号",
        "MDataType" : "String",
        "Length" : 360,
        "EnableRtrim" : true
      }, {
        "ID" : "1f1315f2-98cb-4040-8b59-024a5e01bdd3",
        "LabelID" : "MomParentBomId2",
        "ChildAssociations" : [ ],
        "ColumnID" : "8e1f70f5-f157-47fa-8fd6-a0ebbe1c2031",
        "Code" : "MomParentBomId2",
        "Name" : "母材2BOMID",
        "MDataType" : "String",
        "Length" : 360,
        "EnableRtrim" : true
      }, {
        "ID" : "6a474a97-1275-461d-9193-8f3aee4cbb70",
        "LabelID" : "MomHfbm",
        "ChildAssociations" : [ ],
        "ColumnID" : "9c582961-4b83-4636-8212-4388f41fe81c",
        "Code" : "MomHfbm",
        "Name" : "焊缝编码范围",
        "MDataType" : "String",
        "Length" : 360,
        "EnableRtrim" : true
      }, {
        "ID" : "ce78e88f-dc92-45ef-95d2-e0eccbf8580e",
        "LabelID" : "MomWeldAndPartTypeID",
        "ChildAssociations" : [ ],
        "ColumnID" : "6a4ea8f4-5e46-4447-bcb6-aa368222f9ee",
        "Code" : "MomWeldAndPartTypeID",
        "Name" : "焊缝类型与部件类型关联表ID",
        "MDataType" : "String",
        "Length" : 360,
        "EnableRtrim" : true
      }, {
        "ID" : "ecbc8ecf-0685-48c3-a77c-ef49cd2983fe",
        "LabelID" : "MomWeldTypeName",
        "ChildAssociations" : [ ],
        "ColumnID" : "1cde684e-3b2b-4b7f-a23b-3c7de3cccfc1",
        "Code" : "MomWeldTypeName",
        "Name" : "焊缝类型名称",
        "MDataType" : "String",
        "Length" : 360,
        "EnableRtrim" : true
      }, {
        "ID" : "b4076399-ddf4-43bc-b604-daeae6a16d89",
        "LabelID" : "MomParentMaterial1",
        "ChildAssociations" : [ ],
        "ColumnID" : "a6d72695-7922-4835-9201-ddf179267dfa",
        "Code" : "MomParentMaterial1",
        "Name" : "母材1材质",
        "MDataType" : "String",
        "Length" : 360,
        "EnableRtrim" : true
      }, {
        "ID" : "b55f243b-e142-4cd8-afeb-fb3ef9908730",
        "LabelID" : "MomParentOutDiameter1",
        "ChildAssociations" : [ ],
        "ColumnID" : "5f7f9d6a-7925-4628-b23b-fa3ab2014493",
        "Code" : "MomParentOutDiameter1",
        "Name" : "母材1外径",
        "MDataType" : "String",
        "Length" : 360,
        "EnableRtrim" : true
      }, {
        "ID" : "5780386a-2288-4c09-9fc4-9a0ea036d65f",
        "LabelID" : "MomParentWallThickness1",
        "ChildAssociations" : [ ],
        "ColumnID" : "17609769-8f97-48e9-b80c-9870cbbd1f9f",
        "Code" : "MomParentWallThickness1",
        "Name" : "母材1壁厚",
        "MDataType" : "String",
        "Length" : 360,
        "EnableRtrim" : true
      }, {
        "ID" : "c7b17b03-de9c-4516-8eec-71c5becc6cbd",
        "LabelID" : "MomParentGrooveType1",
        "ChildAssociations" : [ ],
        "ColumnID" : "5a98b52e-1ac4-4b7f-a954-9f7818adacdc",
        "Code" : "MomParentGrooveType1",
        "Name" : "母材1坡口形式",
        "MDataType" : "String",
        "Length" : 360,
        "EnableRtrim" : true
      }, {
        "ID" : "ee5a5553-d932-4c37-80be-e0ce7e53e765",
        "LabelID" : "MomParentGrooveAngle1",
        "ChildAssociations" : [ ],
        "ColumnID" : "c5f68d55-b453-47c6-acb9-183c5ab8debb",
        "Code" : "MomParentGrooveAngle1",
        "Name" : "母材1坡口角度",
        "MDataType" : "String",
        "Length" : 360,
        "EnableRtrim" : true
      }, {
        "ID" : "3037b37f-16a4-4e21-ba16-7a4c8b900638",
        "LabelID" : "MomParentMaterial2",
        "ChildAssociations" : [ ],
        "ColumnID" : "b92e9311-bfa5-42a0-b9df-b62b4f073fba",
        "Code" : "MomParentMaterial2",
        "Name" : "母材2材质",
        "MDataType" : "String",
        "Length" : 360,
        "EnableRtrim" : true
      }, {
        "ID" : "5f847c46-a81f-48a6-8b3b-6880fd6e4dc9",
        "LabelID" : "MomParentOutDiameter2",
        "ChildAssociations" : [ ],
        "ColumnID" : "3a96933f-dc18-488c-b6ab-3db3f20283d6",
        "Code" : "MomParentOutDiameter2",
        "Name" : "母材2外径",
        "MDataType" : "String",
        "Length" : 360,
        "EnableRtrim" : true
      }, {
        "ID" : "9c6ba0f1-40dc-4224-9900-b23ef288d249",
        "LabelID" : "MomParentWallThickness2",
        "ChildAssociations" : [ ],
        "ColumnID" : "e99462e6-131d-4f8c-bad4-c4b0be2af48e",
        "Code" : "MomParentWallThickness2",
        "Name" : "母材2壁厚",
        "MDataType" : "String",
        "Length" : 360,
        "EnableRtrim" : true
      }, {
        "ID" : "4602209c-64b8-43c8-833c-2d7f4a927c2b",
        "LabelID" : "MomParentGrooveType2",
        "ChildAssociations" : [ ],
        "ColumnID" : "bf40ad32-aac6-48ee-b355-6c2f29c1c302",
        "Code" : "MomParentGrooveType2",
        "Name" : "母材2坡口形式",
        "MDataType" : "String",
        "Length" : 360,
        "EnableRtrim" : true
      }, {
        "ID" : "1c784575-8f2d-4d88-b120-b13383dd33f1",
        "LabelID" : "MomParentGrooveAngle2",
        "ChildAssociations" : [ ],
        "ColumnID" : "c554748f-4eda-4b11-aae5-cd03995e538b",
        "Code" : "MomParentGrooveAngle2",
        "Name" : "母材2坡口角度",
        "MDataType" : "String",
        "Length" : 360,
        "EnableRtrim" : true
      }, {
        "ID" : "038ff981-9930-4808-bf41-bbb3e79b6466",
        "LabelID" : "MomWiID",
        "ChildAssociations" : [ ],
        "ColumnID" : "5a120f19-cce9-4217-aa11-4c571920e08d",
        "Code" : "MomWiID",
        "Name" : "焊缝表ID",
        "MDataType" : "String",
        "Length" : 360,
        "EnableRtrim" : true
      }, {
        "ID" : "c774bc84-8303-4145-a3b2-551553e761a2",
        "LabelID" : "MomWPSID",
        "ChildAssociations" : [ ],
        "ColumnID" : "aada9afc-7da1-439d-a92f-9e30e52e0201",
        "Code" : "MomWPSID",
        "Name" : "WPSID",
        "MDataType" : "String",
        "Length" : 360,
        "EnableRtrim" : true
      }, {
        "ID" : "9b4d3e7c-5e2e-43f0-847e-3eea83f54f37",
        "LabelID" : "MomWPSCode",
        "ChildAssociations" : [ ],
        "ColumnID" : "03fb7fd8-6397-4a8a-a2f2-2b8fae07aaca",
        "Code" : "MomWPSCode",
        "Name" : "WPS编号",
        "MDataType" : "String",
        "Length" : 360,
        "EnableRtrim" : true
      }, {
        "ID" : "aeee72b4-ef74-4d93-8e87-365d0fcd2c34",
        "LabelID" : "MomBy1",
        "ChildAssociations" : [ ],
        "ColumnID" : "e646a86c-9435-4382-82d3-5f4c8de8bdfe",
        "Code" : "MomBy1",
        "Name" : "备用字段1（部件图号）",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "769af716-0a51-4aa0-8a00-5684bc263823",
        "LabelID" : "MomBy2",
        "ChildAssociations" : [ ],
        "ColumnID" : "5520527a-dae5-4b99-be6a-47fb6d5dfb2c",
        "Code" : "MomBy2",
        "Name" : "备用字段2（Ssbjguid）",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "99bebeb9-78ee-4282-a20f-e6e1fd0da399",
        "LabelID" : "MomBy3",
        "ChildAssociations" : [ ],
        "ColumnID" : "d9adc9b1-2494-432e-a3bf-aa24453e9c35",
        "Code" : "MomBy3",
        "Name" : "备用字段3（解析状态）",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "a5f220b1-ff6b-48d5-9955-5401ae859283",
        "LabelID" : "MomBy4",
        "ChildAssociations" : [ ],
        "ColumnID" : "fa0dcd42-b528-439c-ba43-9508e0c76d8e",
        "Code" : "MomBy4",
        "Name" : "备用字段4",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "247ce810-b050-434b-820f-6d2ba8307b7a",
        "LabelID" : "MomBy5",
        "ChildAssociations" : [ ],
        "ColumnID" : "a449978a-a8f7-4a76-8fd0-f8f1318911c2",
        "Code" : "MomBy5",
        "Name" : "备用字段5",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "2b01d94b-5213-4552-b95a-85cb807c8016",
        "LabelID" : "MomBy6",
        "ChildAssociations" : [ ],
        "ColumnID" : "08b6a21e-3db6-4e87-9be6-c6e7f857054f",
        "Code" : "MomBy6",
        "Name" : "备用字段6",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "23914403-c5bb-431d-bb1f-ff19e0860f7f",
        "LabelID" : "MomBy7",
        "ChildAssociations" : [ ],
        "ColumnID" : "a6adf9cc-50d2-414f-b58e-2c733ec3d041",
        "Code" : "MomBy7",
        "Name" : "备用字段7",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "ad8a96f6-20fe-4442-9769-04c4fe317619",
        "LabelID" : "MomBy8",
        "ChildAssociations" : [ ],
        "ColumnID" : "faedcd47-4faf-4404-b591-d1b84a6f6347",
        "Code" : "MomBy8",
        "Name" : "备用字段8",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "143827f4-cb3a-47b9-8578-cfc8088d7af2",
        "LabelID" : "MomBy9",
        "ChildAssociations" : [ ],
        "ColumnID" : "2dae836d-ea86-4dd8-aa52-efc7e7bf10ed",
        "Code" : "MomBy9",
        "Name" : "备用字段9(母材1序号)",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "85c5a003-ad73-4afd-9e61-a6a51a88f9bd",
        "LabelID" : "MomBy10",
        "ChildAssociations" : [ ],
        "ColumnID" : "e6a12a1f-c6d1-406e-8290-c08ac9c4d5d4",
        "Code" : "MomBy10",
        "Name" : "备用字段10(母材2序号)",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "cb6a5ca4-0437-48a7-a748-28f0722cd553",
        "LabelID" : "MomCreateEdit",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "780cbcf4-ca99-45ae-a755-a633a01f3559",
          "LabelID" : "MomCreateEdit_CreatedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "20eac364-9e98-4e58-88ff-eb878a395534",
          "Code" : "MomCreateEdit_CreatedBy",
          "Name" : "创建人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "87a5f10e-38ae-43e7-8e0b-7ca8c6fa7a34",
          "LabelID" : "MomCreateEdit_CreatedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "4b7b0b80-b8ed-4c00-bde4-87e0aa152a58",
          "Code" : "MomCreateEdit_CreatedOn",
          "Name" : "创建时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "c721133f-84c1-498f-953f-2ca8ef29a258",
          "LabelID" : "MomCreateEdit_LastChangedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "802c2487-bc43-4c1c-9125-822929b3693e",
          "Code" : "MomCreateEdit_LastChangedBy",
          "Name" : "最后修改人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "e9a03e8b-11f8-4d56-96fb-d09690b248d7",
          "LabelID" : "MomCreateEdit_LastChangedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "8823c04e-9b47-4649-ab5c-49d024acc656",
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
          "e9a03e8b-11f8-4d56-96fb-d09690b248d7" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
        }, {
          "780cbcf4-ca99-45ae-a755-a633a01f3559" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
        }, {
          "c721133f-84c1-498f-953f-2ca8ef29a258" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
        }, {
          "87a5f10e-38ae-43e7-8e0b-7ca8c6fa7a34" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
        } ]
      }, {
        "ID" : "d2df4c97-0e7d-4ec6-b7a3-6972f0b691be",
        "LabelID" : "MomDataState",
        "ChildAssociations" : [ ],
        "ColumnID" : "e5db3b86-8d42-4497-a49a-55bb665765ea",
        "Code" : "MomDataState",
        "Name" : "数据状态(0:有效，1:无效)",
        "MDataType" : "Boolean",
        "Length" : 1,
        "EnableRtrim" : true
      }, {
        "ID" : "21f4a544-04cd-4a45-b488-49a4637af39a",
        "LabelID" : "Workshopld",
        "ChildAssociations" : [ ],
        "ColumnID" : "44b1e328-26ed-4e95-9583-32f9dc6a4563",
        "Code" : "Workshopld",
        "Name" : "数据所属车间",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      } ],
      "RefObjectName" : "0fe7e019-a43c-4992-9721-7ae8747a72e7",
      "ColumnGenerateID" : {
        "ColumnParameters" : [ ],
        "ElementID" : "be197242-4116-4cb9-a867-bf820d43a05b",
        "GenerateType" : "Guid"
      },
      "BelongModelID" : "a02fadec-fdac-4ef7-bdf1-c9b840b85188"
    },
    "Variables" : {
      "ID" : "0d86b495-306d-4f56-8975-ee559f262d00",
      "Code" : "DgMomFgmPartWeldVariable",
      "Name" : "部件焊缝BE变量",
      "I18nResourceInfoPrefix" : ""
    },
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